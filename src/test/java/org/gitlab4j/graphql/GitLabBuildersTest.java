package org.gitlab4j.graphql;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import org.gitlab4j.graphql.builder.BoardCgBuilder;
import org.gitlab4j.graphql.builder.BoardListCgBuilder;
import org.gitlab4j.graphql.builder.GitLabCg;
import org.gitlab4j.graphql.builder.QueryCgBuilder;
import org.gitlab4j.graphql.builder.TodoCgBuilder;
import org.junit.jupiter.api.Test;

import fr.jmini.gql.schema.model.Schema;
import fr.jmini.gqlcg.client.DocumentGenerator;
import fr.jmini.gqlcg.query.SelectedOperations;
import fr.jmini.gqlcg.query.SelectedType;
import fr.jmini.gqlcg.schema.Schemas;

class GitLabBuildersTest {

    @Test
    void queryOfAProject() throws IOException {
        // tag::query[]
        SelectedOperations selected = new GitLabCg()
                .query(q -> q.project(p -> p.id().name().labels(l -> l.nodes(n -> n.title()), f -> f.after())))
                .build();
        // end::query[]

        String document = new DocumentGenerator(schema(), "graphql-documents")
                .generate(selected)
                .get(0)
                .getContent();
        assertEquals(
                """
                query project($fullPath: ID!, $labelsAfter: String) {
                    project(fullPath: $fullPath) {
                        id
                        name
                        labels(after: $labelsAfter) {
                            nodes {
                                title
                            }
                        }
                    }
                }
                """,
                document);
    }

    @Test
    void correctedScalars() {
        assertEquals("BoardID", scalarOfId(new BoardCgBuilder().id().$_build()));
        assertEquals("ListID", scalarOfId(new BoardListCgBuilder().id().$_build()));
        assertEquals("TodoID", scalarOfId(new TodoCgBuilder().id().$_build()));
    }

    /** If it fails with a new schema: GitLab describes its experiments in another way, see GenerateBuildersTest. */
    @Test
    void experimentIsNotDeprecated() {
        assertFalse(Arrays.stream(QueryCgBuilder.class.getMethods())
                .filter(method -> method.getName().equals("workItem"))
                .anyMatch(method -> method.isAnnotationPresent(Deprecated.class)));
    }

    private static String scalarOfId(SelectedType type) {
        return type.fields().get(0).scalar();
    }

    private static Schema schema() throws IOException {
        try (InputStream stream = GitLabBuildersTest.class.getResourceAsStream("gitlab-graphqlschema.json")) {
            return Schemas.parse(new String(stream.readAllBytes(), StandardCharsets.UTF_8));
        }
    }
}

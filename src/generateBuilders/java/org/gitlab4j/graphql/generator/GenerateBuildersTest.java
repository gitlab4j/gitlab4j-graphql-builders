package org.gitlab4j.graphql.generator;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.function.Predicate;

import org.junit.jupiter.api.Test;

import fr.jmini.genovify.testing.GeneratedFiles;
import fr.jmini.gql.schema.model.Schema;
import fr.jmini.gqlcg.builder.BuilderGenerator;
import fr.jmini.gqlcg.schema.Schemas;

class GenerateBuildersTest {

    private static final Path SCHEMA = Path.of("src/main/resources/org/gitlab4j/graphql/gitlab-graphqlschema.json");

    /**
     * GitLab returns these ids as <code>ID</code>, but its mutations expect the precise type. Remove a line when the schema has
     * the right type: the generator says so.
     */
    private static final Map<String, String> SCALAR_CORRECTIONS = Map.of(
            "Board.id", "BoardID",
            "BoardList.id", "ListID",
            "Todo.id", "TodoID");

    /**
     * GitLab marks its experiments as deprecated too: only the description says so, with <code>Status</code> in bold in some versions.
     */
    private static final Predicate<String> IS_DEPRECATION =
            reason -> !reason.replace("*", "").contains("Status: Experiment");

    @Test
    void builders() throws IOException {
        Schema schema = Schemas.read(SCHEMA);
        GeneratedFiles.INSTANCE.assertFolderUpToDate(
                Path.of("src/main/java"),
                "org/gitlab4j/graphql/builder",
                new BuilderGenerator(
                                schema, "org.gitlab4j.graphql.builder", "GitLabCg", SCALAR_CORRECTIONS, IS_DEPRECATION)
                        .generate());
    }
}

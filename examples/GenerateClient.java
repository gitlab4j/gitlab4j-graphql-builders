///usr/bin/env jbang "$0" "$@" ; exit $?
//JAVA 17+
//DEPS org.gitlab4j:gitlab4j-graphql-builders-19.5:1.0.0
//DEPS fr.jmini.graphql-client-generator:graphql-client-generator:1.0.0

import java.nio.file.Path;

import org.gitlab4j.graphql.builder.GitLabCg;

import fr.jmini.gql.schema.model.Schema;
import fr.jmini.gqlcg.client.SmallRyeClientGenerator;
import fr.jmini.gqlcg.query.SelectedOperations;
import fr.jmini.gqlcg.schema.Schemas;

public class GenerateClient {

    public static void main(String... args) {
        SelectedOperations queries = new GitLabCg() // <1>
                .query(q -> q.project(p -> p
                        .id()
                        .name()
                        .labels(l -> l.nodes(n -> n.title()), f -> f.after()))) // <2>
                .build();

        Schema schema = Schemas.readResource(GitLabCg.class,
                "/org/gitlab4j/graphql/gitlab-graphqlschema.json"); // <3>

        SmallRyeClientGenerator generator = new SmallRyeClientGenerator(schema,
                "example.gitlab.api", "GitLabApi", "example.gitlab.model"); // <4>
        System.out.println(generator.generateTo(Path.of("src/main/java"), queries)); // <5>
    }
}

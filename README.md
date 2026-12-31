# GitLab4J GraphQL builders

Java builders to write queries for the [GraphQL API of GitLab](https://docs.gitlab.com/api/graphql/), and to generate a client with only the selected fields.

GitLab4J API (`org.gitlab4j:gitlab4j-api`) is a client of the REST API. This library is for the GraphQL API, and does not depend on it.

## Usage

Add the library to the part of your build which generates code. It is not needed when your project runs.

```groovy
org.gitlab4j:gitlab4j-graphql-builders-19.5:1.0.0
```

`19.5` is the version of GitLab: take the one of your server, or the last one before it. `1.0.0` is the version of the library.

Write the queries, with the completion of your IDE:

```java
SelectedOperations selected = new GitLabCg()
        .query(q -> q
                .project(p -> p
                        .id()
                        .name()
                        .labels(l -> l.nodes(n -> n.title()), f -> f.after())))
        .build();
```

Then generate a client with [GraphQL Client Generator](https://github.com/jmini/graphql-client-generator): a type-safe client for SmallRye GraphQL,
GraphQL documents (`.graphql`), or a class for the dynamic client of SmallRye. The schema is in the library:
`/org/gitlab4j/graphql/gitlab-graphqlschema.json`.

## Documentation

In the folder [`docs`](docs/index.adoc): [user guide](docs/user-guide.adoc), [schema and corrections](docs/schema.adoc), [decisions](docs/adr/index.adoc), [build and release](docs/build.adoc).

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class SnippetRepositoryRegistryEdgeCgBuilder extends CgTypeBuilder<SnippetRepositoryRegistryEdgeCgBuilder> {

    public SnippetRepositoryRegistryEdgeCgBuilder() {
        super("SnippetRepositoryRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SnippetRepositoryRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public SnippetRepositoryRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public SnippetRepositoryRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SnippetRepositoryRegistryEdgeCgBuilder node(Consumer<SnippetRepositoryRegistryCgBuilder> selection) {
        return $_field("node", new SnippetRepositoryRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SnippetRepositoryRegistryEdgeCgBuilder node(SnippetRepositoryRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SnippetRepositoryRegistryEdgeCgBuilder node(Consumer<SnippetRepositoryRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new SnippetRepositoryRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SnippetRepositoryRegistryEdgeCgBuilder node(SnippetRepositoryRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

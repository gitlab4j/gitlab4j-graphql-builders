package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class IssuableResourceLinkEdgeCgBuilder extends CgTypeBuilder<IssuableResourceLinkEdgeCgBuilder> {

    public IssuableResourceLinkEdgeCgBuilder() {
        super("IssuableResourceLinkEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IssuableResourceLinkEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public IssuableResourceLinkEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public IssuableResourceLinkEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public IssuableResourceLinkEdgeCgBuilder node(Consumer<IssuableResourceLinkCgBuilder> selection) {
        return $_field("node", new IssuableResourceLinkCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public IssuableResourceLinkEdgeCgBuilder node(IssuableResourceLinkCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public IssuableResourceLinkEdgeCgBuilder node(Consumer<IssuableResourceLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new IssuableResourceLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public IssuableResourceLinkEdgeCgBuilder node(IssuableResourceLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiBuildNeedEdgeCgBuilder extends CgTypeBuilder<CiBuildNeedEdgeCgBuilder> {

    public CiBuildNeedEdgeCgBuilder() {
        super("CiBuildNeedEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiBuildNeedEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiBuildNeedEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiBuildNeedEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiBuildNeedEdgeCgBuilder node(Consumer<CiBuildNeedCgBuilder> selection) {
        return $_field("node", new CiBuildNeedCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiBuildNeedEdgeCgBuilder node(CiBuildNeedCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiBuildNeedEdgeCgBuilder node(Consumer<CiBuildNeedCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiBuildNeedCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiBuildNeedEdgeCgBuilder node(CiBuildNeedCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

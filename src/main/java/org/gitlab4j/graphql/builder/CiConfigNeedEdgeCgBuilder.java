package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiConfigNeedEdgeCgBuilder extends CgTypeBuilder<CiConfigNeedEdgeCgBuilder> {

    public CiConfigNeedEdgeCgBuilder() {
        super("CiConfigNeedEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigNeedEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiConfigNeedEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiConfigNeedEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiConfigNeedEdgeCgBuilder node(Consumer<CiConfigNeedCgBuilder> selection) {
        return $_field("node", new CiConfigNeedCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiConfigNeedEdgeCgBuilder node(CiConfigNeedCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiConfigNeedEdgeCgBuilder node(Consumer<CiConfigNeedCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiConfigNeedCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiConfigNeedEdgeCgBuilder node(CiConfigNeedCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

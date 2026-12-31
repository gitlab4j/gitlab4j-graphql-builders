package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiConfigJobEdgeCgBuilder extends CgTypeBuilder<CiConfigJobEdgeCgBuilder> {

    public CiConfigJobEdgeCgBuilder() {
        super("CiConfigJobEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigJobEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiConfigJobEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiConfigJobEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiConfigJobEdgeCgBuilder node(Consumer<CiConfigJobCgBuilder> selection) {
        return $_field("node", new CiConfigJobCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiConfigJobEdgeCgBuilder node(CiConfigJobCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiConfigJobEdgeCgBuilder node(Consumer<CiConfigJobCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiConfigJobCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiConfigJobEdgeCgBuilder node(CiConfigJobCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

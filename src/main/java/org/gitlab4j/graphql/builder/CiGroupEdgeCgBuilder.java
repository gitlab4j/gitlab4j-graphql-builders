package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiGroupEdgeCgBuilder extends CgTypeBuilder<CiGroupEdgeCgBuilder> {

    public CiGroupEdgeCgBuilder() {
        super("CiGroupEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiGroupEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiGroupEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiGroupEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiGroupEdgeCgBuilder node(Consumer<CiGroupCgBuilder> selection) {
        return $_field("node", new CiGroupCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiGroupEdgeCgBuilder node(CiGroupCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiGroupEdgeCgBuilder node(Consumer<CiGroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiGroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiGroupEdgeCgBuilder node(CiGroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

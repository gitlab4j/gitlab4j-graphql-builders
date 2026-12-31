package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiJobTokenAccessibleGroupEdgeCgBuilder extends CgTypeBuilder<CiJobTokenAccessibleGroupEdgeCgBuilder> {

    public CiJobTokenAccessibleGroupEdgeCgBuilder() {
        super("CiJobTokenAccessibleGroupEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobTokenAccessibleGroupEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiJobTokenAccessibleGroupEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiJobTokenAccessibleGroupEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobTokenAccessibleGroupEdgeCgBuilder node(Consumer<CiJobTokenAccessibleGroupCgBuilder> selection) {
        return $_field("node", new CiJobTokenAccessibleGroupCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobTokenAccessibleGroupEdgeCgBuilder node(CiJobTokenAccessibleGroupCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobTokenAccessibleGroupEdgeCgBuilder node(Consumer<CiJobTokenAccessibleGroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiJobTokenAccessibleGroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobTokenAccessibleGroupEdgeCgBuilder node(CiJobTokenAccessibleGroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

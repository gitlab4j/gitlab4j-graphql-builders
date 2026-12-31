package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiSubscriptionsProjectEdgeCgBuilder extends CgTypeBuilder<CiSubscriptionsProjectEdgeCgBuilder> {

    public CiSubscriptionsProjectEdgeCgBuilder() {
        super("CiSubscriptionsProjectEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiSubscriptionsProjectEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiSubscriptionsProjectEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiSubscriptionsProjectEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiSubscriptionsProjectEdgeCgBuilder node(Consumer<CiSubscriptionsProjectCgBuilder> selection) {
        return $_field("node", new CiSubscriptionsProjectCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiSubscriptionsProjectEdgeCgBuilder node(CiSubscriptionsProjectCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiSubscriptionsProjectEdgeCgBuilder node(Consumer<CiSubscriptionsProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiSubscriptionsProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiSubscriptionsProjectEdgeCgBuilder node(CiSubscriptionsProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

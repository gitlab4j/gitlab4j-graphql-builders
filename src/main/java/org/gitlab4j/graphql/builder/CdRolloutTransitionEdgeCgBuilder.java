package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CdRolloutTransitionEdgeCgBuilder extends CgTypeBuilder<CdRolloutTransitionEdgeCgBuilder> {

    public CdRolloutTransitionEdgeCgBuilder() {
        super("CdRolloutTransitionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdRolloutTransitionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CdRolloutTransitionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CdRolloutTransitionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdRolloutTransitionEdgeCgBuilder node(Consumer<CdRolloutTransitionCgBuilder> selection) {
        return $_field("node", new CdRolloutTransitionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdRolloutTransitionEdgeCgBuilder node(CdRolloutTransitionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdRolloutTransitionEdgeCgBuilder node(Consumer<CdRolloutTransitionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CdRolloutTransitionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdRolloutTransitionEdgeCgBuilder node(CdRolloutTransitionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

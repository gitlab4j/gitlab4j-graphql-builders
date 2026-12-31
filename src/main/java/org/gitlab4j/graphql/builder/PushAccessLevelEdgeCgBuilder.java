package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PushAccessLevelEdgeCgBuilder extends CgTypeBuilder<PushAccessLevelEdgeCgBuilder> {

    public PushAccessLevelEdgeCgBuilder() {
        super("PushAccessLevelEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PushAccessLevelEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PushAccessLevelEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PushAccessLevelEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PushAccessLevelEdgeCgBuilder node(Consumer<PushAccessLevelCgBuilder> selection) {
        return $_field("node", new PushAccessLevelCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PushAccessLevelEdgeCgBuilder node(PushAccessLevelCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PushAccessLevelEdgeCgBuilder node(Consumer<PushAccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PushAccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PushAccessLevelEdgeCgBuilder node(PushAccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

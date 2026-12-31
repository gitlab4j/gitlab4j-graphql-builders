package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class FeatureFlagEdgeCgBuilder extends CgTypeBuilder<FeatureFlagEdgeCgBuilder> {

    public FeatureFlagEdgeCgBuilder() {
        super("FeatureFlagEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public FeatureFlagEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public FeatureFlagEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public FeatureFlagEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public FeatureFlagEdgeCgBuilder node(Consumer<FeatureFlagCgBuilder> selection) {
        return $_field("node", new FeatureFlagCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public FeatureFlagEdgeCgBuilder node(FeatureFlagCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public FeatureFlagEdgeCgBuilder node(Consumer<FeatureFlagCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new FeatureFlagCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public FeatureFlagEdgeCgBuilder node(FeatureFlagCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

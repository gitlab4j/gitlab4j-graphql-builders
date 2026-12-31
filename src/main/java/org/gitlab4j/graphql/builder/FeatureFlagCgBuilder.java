package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class FeatureFlagCgBuilder extends CgTypeBuilder<FeatureFlagCgBuilder> {

    public FeatureFlagCgBuilder() {
        super("FeatureFlag");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public FeatureFlagCgBuilder $_addAllFields() {
        $_field("active");
        $_field("id");
        $_field("name");
        $_field("path");
        $_field("reference");
        return this;
    }

    /**
     * Whether the feature flag is active.
     */
    public FeatureFlagCgBuilder active() {
        return $_field("active");
    }

    /**
     * Whether the feature flag is active.
     */
    public FeatureFlagCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the feature flag.
     */
    public FeatureFlagCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the feature flag.
     */
    public FeatureFlagCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the feature flag.
     */
    public FeatureFlagCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the feature flag.
     */
    public FeatureFlagCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to feature flag.
     */
    public FeatureFlagCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path to feature flag.
     */
    public FeatureFlagCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reference to feature flag.
     */
    public FeatureFlagCgBuilder reference() {
        return $_field("reference");
    }

    /**
     * Reference to feature flag.
     */
    public FeatureFlagCgBuilder reference(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reference", new CgFieldBuilder.WithoutArgs(), options);
    }
}

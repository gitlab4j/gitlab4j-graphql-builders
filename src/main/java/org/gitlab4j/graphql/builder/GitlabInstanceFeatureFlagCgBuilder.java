package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A feature flag for the GitLab instance.
 */
public class GitlabInstanceFeatureFlagCgBuilder extends CgTypeBuilder<GitlabInstanceFeatureFlagCgBuilder> {

    public GitlabInstanceFeatureFlagCgBuilder() {
        super("GitlabInstanceFeatureFlag");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabInstanceFeatureFlagCgBuilder $_addAllFields() {
        $_field("enabled");
        $_field("name");
        return this;
    }

    /**
     * Indicates whether the GitLab instance feature flag is enabled or not.
     */
    public GitlabInstanceFeatureFlagCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the GitLab instance feature flag is enabled or not.
     */
    public GitlabInstanceFeatureFlagCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the GitLab instance feature flag.
     */
    public GitlabInstanceFeatureFlagCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the GitLab instance feature flag.
     */
    public GitlabInstanceFeatureFlagCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}

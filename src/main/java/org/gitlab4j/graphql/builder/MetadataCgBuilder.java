package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class MetadataCgBuilder extends CgTypeBuilder<MetadataCgBuilder> {

    public MetadataCgBuilder() {
        super("Metadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MetadataCgBuilder $_addAllFields() {
        $_field("enterprise");
        $_field("revision");
        $_field("version");
        return this;
    }

    /**
     * Enterprise edition.
     */
    public MetadataCgBuilder enterprise() {
        return $_field("enterprise");
    }

    /**
     * Enterprise edition.
     */
    public MetadataCgBuilder enterprise(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enterprise", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Feature flags for the GitLab instance. External API consumers should read the [feature flag guidance](https://docs.gitlab.com/development/feature_flags/#do-not-use-feature-flags-in-external-api-consumers) before using this field. Introduced in GitLab 17.4: Status: Experiment.
     */
    public MetadataCgBuilder featureFlags(Consumer<GitlabInstanceFeatureFlagCgBuilder> selection) {
        return $_field("featureFlags", new GitlabInstanceFeatureFlagCgBuilder(), selection);
    }

    /**
     * Feature flags for the GitLab instance. External API consumers should read the [feature flag guidance](https://docs.gitlab.com/development/feature_flags/#do-not-use-feature-flags-in-external-api-consumers) before using this field. Introduced in GitLab 17.4: Status: Experiment.
     */
    public MetadataCgBuilder featureFlags(GitlabInstanceFeatureFlagCgBuilder selection) {
        return $_field("featureFlags", selection);
    }

    /**
     * Feature flags for the GitLab instance. External API consumers should read the [feature flag guidance](https://docs.gitlab.com/development/feature_flags/#do-not-use-feature-flags-in-external-api-consumers) before using this field. Introduced in GitLab 17.4: Status: Experiment.
     */
    public MetadataCgBuilder featureFlags(Consumer<GitlabInstanceFeatureFlagCgBuilder> selection, Consumer<FeatureFlagsArgs> options) {
        return $_field("featureFlags", new GitlabInstanceFeatureFlagCgBuilder(), selection, new FeatureFlagsArgs(), options);
    }

    /**
     * Feature flags for the GitLab instance. External API consumers should read the [feature flag guidance](https://docs.gitlab.com/development/feature_flags/#do-not-use-feature-flags-in-external-api-consumers) before using this field. Introduced in GitLab 17.4: Status: Experiment.
     */
    public MetadataCgBuilder featureFlags(GitlabInstanceFeatureFlagCgBuilder selection, Consumer<FeatureFlagsArgs> options) {
        return $_field("featureFlags", selection, new FeatureFlagsArgs(), options);
    }

    /**
     * Metadata about KAS.
     */
    public MetadataCgBuilder kas(Consumer<KasCgBuilder> selection) {
        return $_field("kas", new KasCgBuilder(), selection);
    }

    /**
     * Metadata about KAS.
     */
    public MetadataCgBuilder kas(KasCgBuilder selection) {
        return $_field("kas", selection);
    }

    /**
     * Metadata about KAS.
     */
    public MetadataCgBuilder kas(Consumer<KasCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("kas", new KasCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata about KAS.
     */
    public MetadataCgBuilder kas(KasCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("kas", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Revision.
     */
    public MetadataCgBuilder revision() {
        return $_field("revision");
    }

    /**
     * Revision.
     */
    public MetadataCgBuilder revision(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("revision", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version.
     */
    public MetadataCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version.
     */
    public MetadataCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>featureFlags</code>. The required ones are always parameters of the method.
     */
    public static class FeatureFlagsArgs extends CgFieldBuilder<FeatureFlagsArgs> {

        public FeatureFlagsArgs $_addAllArgs() {
            $_arg("names");
            return this;
        }

        /**
         * Names of the feature flags to lookup (maximum of 20).
         */
        public FeatureFlagsArgs names() {
            return $_arg("names");
        }

        /**
         * Names of the feature flags to lookup (maximum of 20).
         */
        public FeatureFlagsArgs names(Consumer<CgArgBuilder> options) {
            return $_arg("names", options);
        }
    }
}

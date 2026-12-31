package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Auto-remediation configuration for a dependency scanning post-processing scan profile.
 */
public class AutoRemediationConfigurationCgBuilder extends CgTypeBuilder<AutoRemediationConfigurationCgBuilder> {

    public AutoRemediationConfigurationCgBuilder() {
        super("AutoRemediationConfiguration");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AutoRemediationConfigurationCgBuilder $_addAllFields() {
        $_field("cooldown");
        $_field("enabled");
        $_field("openMergeRequestsLimit");
        $_field("runnerTags");
        $_field("severityLevel");
        $_field("upgradePolicy");
        return this;
    }

    /**
     * Minimum number of days after a package is released before it can be used.
     */
    public AutoRemediationConfigurationCgBuilder cooldown() {
        return $_field("cooldown");
    }

    /**
     * Minimum number of days after a package is released before it can be used.
     */
    public AutoRemediationConfigurationCgBuilder cooldown(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cooldown", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether auto-remediation is enabled.
     */
    public AutoRemediationConfigurationCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether auto-remediation is enabled.
     */
    public AutoRemediationConfigurationCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum number of open merge requests the feature may have open at once.
     */
    public AutoRemediationConfigurationCgBuilder openMergeRequestsLimit() {
        return $_field("openMergeRequestsLimit");
    }

    /**
     * Maximum number of open merge requests the feature may have open at once.
     */
    public AutoRemediationConfigurationCgBuilder openMergeRequestsLimit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openMergeRequestsLimit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runner tags used for auto-remediation jobs.
     */
    public AutoRemediationConfigurationCgBuilder runnerTags() {
        return $_field("runnerTags");
    }

    /**
     * Runner tags used for auto-remediation jobs.
     */
    public AutoRemediationConfigurationCgBuilder runnerTags(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("runnerTags", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum vulnerability severity that triggers an automated upgrade.
     */
    public AutoRemediationConfigurationCgBuilder severityLevel() {
        return $_field("severityLevel");
    }

    /**
     * Minimum vulnerability severity that triggers an automated upgrade.
     */
    public AutoRemediationConfigurationCgBuilder severityLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severityLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Highest version bump allowed when remediating.
     */
    public AutoRemediationConfigurationCgBuilder upgradePolicy() {
        return $_field("upgradePolicy");
    }

    /**
     * Highest version bump allowed when remediating.
     */
    public AutoRemediationConfigurationCgBuilder upgradePolicy(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upgradePolicy", new CgFieldBuilder.WithoutArgs(), options);
    }
}

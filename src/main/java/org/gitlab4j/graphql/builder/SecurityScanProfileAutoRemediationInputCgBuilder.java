package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Auto-remediation configuration for a dependency scanning post-processing scan profile.
 */
public class SecurityScanProfileAutoRemediationInputCgBuilder extends CgInputBuilder<SecurityScanProfileAutoRemediationInputCgBuilder> {

    public SecurityScanProfileAutoRemediationInputCgBuilder() {
        super("SecurityScanProfileAutoRemediationInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SecurityScanProfileAutoRemediationInputCgBuilder $_addAllFields() {
        $_field("enabled");
        $_field("cooldown");
        $_field("severityLevel");
        $_field("upgradePolicy");
        $_field("openMergeRequestsLimit");
        return this;
    }

    /**
     * Whether auto-remediation is enabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileAutoRemediationInputCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Whether auto-remediation is enabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileAutoRemediationInputCgBuilder enabled(Consumer<CgInputFieldBuilder> options) {
        return $_field("enabled", options);
    }

    /**
     * Minimum number of days after a package is released before it can be used. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileAutoRemediationInputCgBuilder cooldown() {
        return $_field("cooldown");
    }

    /**
     * Minimum number of days after a package is released before it can be used. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileAutoRemediationInputCgBuilder cooldown(Consumer<CgInputFieldBuilder> options) {
        return $_field("cooldown", options);
    }

    /**
     * Minimum vulnerability severity that triggers an automated upgrade. Findings below this threshold are skipped. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileAutoRemediationInputCgBuilder severityLevel() {
        return $_field("severityLevel");
    }

    /**
     * Minimum vulnerability severity that triggers an automated upgrade. Findings below this threshold are skipped. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileAutoRemediationInputCgBuilder severityLevel(Consumer<CgInputFieldBuilder> options) {
        return $_field("severityLevel", options);
    }

    /**
     * Highest version bump allowed when remediating. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileAutoRemediationInputCgBuilder upgradePolicy() {
        return $_field("upgradePolicy");
    }

    /**
     * Highest version bump allowed when remediating. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileAutoRemediationInputCgBuilder upgradePolicy(Consumer<CgInputFieldBuilder> options) {
        return $_field("upgradePolicy", options);
    }

    /**
     * Maximum number of open auto-remediation merge requests at once. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileAutoRemediationInputCgBuilder openMergeRequestsLimit() {
        return $_field("openMergeRequestsLimit");
    }

    /**
     * Maximum number of open auto-remediation merge requests at once. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileAutoRemediationInputCgBuilder openMergeRequestsLimit(Consumer<CgInputFieldBuilder> options) {
        return $_field("openMergeRequestsLimit", options);
    }
}

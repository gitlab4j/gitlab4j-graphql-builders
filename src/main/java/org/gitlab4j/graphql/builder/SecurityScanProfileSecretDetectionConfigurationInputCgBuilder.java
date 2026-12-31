package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Configuration for a secret detection scan profile.
 */
public class SecurityScanProfileSecretDetectionConfigurationInputCgBuilder extends CgInputBuilder<SecurityScanProfileSecretDetectionConfigurationInputCgBuilder> {

    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder() {
        super("SecurityScanProfileSecretDetectionConfigurationInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder $_addAllFields() {
        $_field("secureAnalyzersPrefix");
        $_field("imageSuffix");
        $_field("historicScan");
        $_field("logOptions");
        $_field("excludedPaths");
        $_field("rulesetGitReference");
        return this;
    }

    /**
     * Prefix for the container registry from which the analyzer image is pulled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder secureAnalyzersPrefix() {
        return $_field("secureAnalyzersPrefix");
    }

    /**
     * Prefix for the container registry from which the analyzer image is pulled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder secureAnalyzersPrefix(Consumer<CgInputFieldBuilder> options) {
        return $_field("secureAnalyzersPrefix", options);
    }

    /**
     * Suffix appended to the analyzer image name. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder imageSuffix() {
        return $_field("imageSuffix");
    }

    /**
     * Suffix appended to the analyzer image name. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder imageSuffix(Consumer<CgInputFieldBuilder> options) {
        return $_field("imageSuffix", options);
    }

    /**
     * Whether to scan the full git history instead of only the current state. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder historicScan() {
        return $_field("historicScan");
    }

    /**
     * Whether to scan the full git history instead of only the current state. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder historicScan(Consumer<CgInputFieldBuilder> options) {
        return $_field("historicScan", options);
    }

    /**
     * Options passed to git log to control the commit range scanned. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder logOptions() {
        return $_field("logOptions");
    }

    /**
     * Options passed to git log to control the commit range scanned. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder logOptions(Consumer<CgInputFieldBuilder> options) {
        return $_field("logOptions", options);
    }

    /**
     * Glob paths excluded from the scan. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder excludedPaths() {
        return $_field("excludedPaths");
    }

    /**
     * Glob paths excluded from the scan. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder excludedPaths(Consumer<CgInputFieldBuilder> options) {
        return $_field("excludedPaths", options);
    }

    /**
     * Git reference of the remote ruleset configuration to use. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder rulesetGitReference() {
        return $_field("rulesetGitReference");
    }

    /**
     * Git reference of the remote ruleset configuration to use. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileSecretDetectionConfigurationInputCgBuilder rulesetGitReference(Consumer<CgInputFieldBuilder> options) {
        return $_field("rulesetGitReference", options);
    }
}

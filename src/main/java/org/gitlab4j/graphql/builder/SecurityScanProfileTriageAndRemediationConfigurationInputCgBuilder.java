package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Configuration for a triage and remediation scan profile trigger. Exactly one member may be set, and it must match the trigger type it is attached to.
 */
public class SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder extends CgInputBuilder<SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder> {

    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder() {
        super("SecurityScanProfileTriageAndRemediationConfigurationInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder $_addAllFields() {
        $_field("sbomIngested");
        $_field("sastFalsePositive");
        $_field("sastVulnerabilityResolution");
        $_field("secretDetectionFalsePositive");
        $_field("vulnerabilityEnrichment");
        return this;
    }

    /**
     * Configuration for the SBOM ingested trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder sbomIngested() {
        return $_field("sbomIngested");
    }

    /**
     * Configuration for the SBOM ingested trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder sbomIngested(Consumer<SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder> selection) {
        return $_field("sbomIngested", new SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder(), selection);
    }

    /**
     * Configuration for the SBOM ingested trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder sbomIngested(Consumer<SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("sbomIngested", new SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder(), selection, options);
    }

    /**
     * Configuration for the SAST false positive detection trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder sastFalsePositive() {
        return $_field("sastFalsePositive");
    }

    /**
     * Configuration for the SAST false positive detection trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder sastFalsePositive(Consumer<SecurityScanProfileSastFalsePositiveInputCgBuilder> selection) {
        return $_field("sastFalsePositive", new SecurityScanProfileSastFalsePositiveInputCgBuilder(), selection);
    }

    /**
     * Configuration for the SAST false positive detection trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder sastFalsePositive(Consumer<SecurityScanProfileSastFalsePositiveInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("sastFalsePositive", new SecurityScanProfileSastFalsePositiveInputCgBuilder(), selection, options);
    }

    /**
     * Configuration for the SAST vulnerability resolution trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder sastVulnerabilityResolution() {
        return $_field("sastVulnerabilityResolution");
    }

    /**
     * Configuration for the SAST vulnerability resolution trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder sastVulnerabilityResolution(Consumer<SecurityScanProfileSastVulnerabilityResolutionInputCgBuilder> selection) {
        return $_field("sastVulnerabilityResolution", new SecurityScanProfileSastVulnerabilityResolutionInputCgBuilder(), selection);
    }

    /**
     * Configuration for the SAST vulnerability resolution trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder sastVulnerabilityResolution(Consumer<SecurityScanProfileSastVulnerabilityResolutionInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("sastVulnerabilityResolution", new SecurityScanProfileSastVulnerabilityResolutionInputCgBuilder(), selection, options);
    }

    /**
     * Configuration for the secret detection false positive detection trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder secretDetectionFalsePositive() {
        return $_field("secretDetectionFalsePositive");
    }

    /**
     * Configuration for the secret detection false positive detection trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder secretDetectionFalsePositive(Consumer<SecurityScanProfileSecretDetectionFalsePositiveInputCgBuilder> selection) {
        return $_field("secretDetectionFalsePositive", new SecurityScanProfileSecretDetectionFalsePositiveInputCgBuilder(), selection);
    }

    /**
     * Configuration for the secret detection false positive detection trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder secretDetectionFalsePositive(Consumer<SecurityScanProfileSecretDetectionFalsePositiveInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("secretDetectionFalsePositive", new SecurityScanProfileSecretDetectionFalsePositiveInputCgBuilder(), selection, options);
    }

    /**
     * Configuration for the vulnerability enrichment trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder vulnerabilityEnrichment() {
        return $_field("vulnerabilityEnrichment");
    }

    /**
     * Configuration for the vulnerability enrichment trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder vulnerabilityEnrichment(Consumer<SecurityScanProfileVulnerabilityEnrichmentInputCgBuilder> selection) {
        return $_field("vulnerabilityEnrichment", new SecurityScanProfileVulnerabilityEnrichmentInputCgBuilder(), selection);
    }

    /**
     * Configuration for the vulnerability enrichment trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder vulnerabilityEnrichment(Consumer<SecurityScanProfileVulnerabilityEnrichmentInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("vulnerabilityEnrichment", new SecurityScanProfileVulnerabilityEnrichmentInputCgBuilder(), selection, options);
    }
}

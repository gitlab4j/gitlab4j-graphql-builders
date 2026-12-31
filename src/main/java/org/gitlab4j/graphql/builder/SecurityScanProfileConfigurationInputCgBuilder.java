package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Typed configuration for a scan profile trigger. Exactly one member may be set, and it must match the scan profile type.
 */
public class SecurityScanProfileConfigurationInputCgBuilder extends CgInputBuilder<SecurityScanProfileConfigurationInputCgBuilder> {

    public SecurityScanProfileConfigurationInputCgBuilder() {
        super("SecurityScanProfileConfigurationInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SecurityScanProfileConfigurationInputCgBuilder $_addAllFields() {
        $_field("dependencyScanning");
        $_field("dependencyScanningPostProcessing");
        $_field("secretDetection");
        $_field("sast");
        $_field("triageAndRemediation");
        return this;
    }

    /**
     * Configuration for a dependency scanning scan profile. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder dependencyScanning() {
        return $_field("dependencyScanning");
    }

    /**
     * Configuration for a dependency scanning scan profile. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder dependencyScanning(Consumer<SecurityScanProfileDependencyScanningConfigurationInputCgBuilder> selection) {
        return $_field("dependencyScanning", new SecurityScanProfileDependencyScanningConfigurationInputCgBuilder(), selection);
    }

    /**
     * Configuration for a dependency scanning scan profile. Introduced in GitLab 19.5: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder dependencyScanning(Consumer<SecurityScanProfileDependencyScanningConfigurationInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("dependencyScanning", new SecurityScanProfileDependencyScanningConfigurationInputCgBuilder(), selection, options);
    }

    /**
     * Configuration for a dependency scanning post-processing scan profile. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder dependencyScanningPostProcessing() {
        return $_field("dependencyScanningPostProcessing");
    }

    /**
     * Configuration for a dependency scanning post-processing scan profile. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder dependencyScanningPostProcessing(Consumer<SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder> selection) {
        return $_field("dependencyScanningPostProcessing", new SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder(), selection);
    }

    /**
     * Configuration for a dependency scanning post-processing scan profile. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder dependencyScanningPostProcessing(Consumer<SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("dependencyScanningPostProcessing", new SecurityScanProfileDependencyScanningPostProcessingConfigurationInputCgBuilder(), selection, options);
    }

    /**
     * Configuration for a secret detection scan profile. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder secretDetection() {
        return $_field("secretDetection");
    }

    /**
     * Configuration for a secret detection scan profile. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder secretDetection(Consumer<SecurityScanProfileSecretDetectionConfigurationInputCgBuilder> selection) {
        return $_field("secretDetection", new SecurityScanProfileSecretDetectionConfigurationInputCgBuilder(), selection);
    }

    /**
     * Configuration for a secret detection scan profile. Introduced in GitLab 19.3: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder secretDetection(Consumer<SecurityScanProfileSecretDetectionConfigurationInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("secretDetection", new SecurityScanProfileSecretDetectionConfigurationInputCgBuilder(), selection, options);
    }

    /**
     * Configuration for a SAST scan profile. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder sast() {
        return $_field("sast");
    }

    /**
     * Configuration for a SAST scan profile. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder sast(Consumer<SecurityScanProfileSastConfigurationInputCgBuilder> selection) {
        return $_field("sast", new SecurityScanProfileSastConfigurationInputCgBuilder(), selection);
    }

    /**
     * Configuration for a SAST scan profile. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder sast(Consumer<SecurityScanProfileSastConfigurationInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("sast", new SecurityScanProfileSastConfigurationInputCgBuilder(), selection, options);
    }

    /**
     * Configuration for a triage and remediation scan profile. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder triageAndRemediation() {
        return $_field("triageAndRemediation");
    }

    /**
     * Configuration for a triage and remediation scan profile. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder triageAndRemediation(Consumer<SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder> selection) {
        return $_field("triageAndRemediation", new SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder(), selection);
    }

    /**
     * Configuration for a triage and remediation scan profile. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileConfigurationInputCgBuilder triageAndRemediation(Consumer<SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("triageAndRemediation", new SecurityScanProfileTriageAndRemediationConfigurationInputCgBuilder(), selection, options);
    }
}

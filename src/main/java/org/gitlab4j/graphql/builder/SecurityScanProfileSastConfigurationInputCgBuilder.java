package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Configuration for a SAST scan profile.
 */
public class SecurityScanProfileSastConfigurationInputCgBuilder extends CgInputBuilder<SecurityScanProfileSastConfigurationInputCgBuilder> {

    public SecurityScanProfileSastConfigurationInputCgBuilder() {
        super("SecurityScanProfileSastConfigurationInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder $_addAllFields() {
        $_field("secureAnalyzersPrefix");
        $_field("imageSuffix");
        $_field("analyzerImageTag");
        $_field("excludedAnalyzers");
        $_field("excludedPaths");
        $_field("advancedSastPartialScan");
        $_field("gitlabAdvSastIncrScan");
        return this;
    }

    /**
     * Prefix for the container registry from which the analyzer image is pulled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder secureAnalyzersPrefix() {
        return $_field("secureAnalyzersPrefix");
    }

    /**
     * Prefix for the container registry from which the analyzer image is pulled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder secureAnalyzersPrefix(Consumer<CgInputFieldBuilder> options) {
        return $_field("secureAnalyzersPrefix", options);
    }

    /**
     * Suffix appended to the analyzer image name. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder imageSuffix() {
        return $_field("imageSuffix");
    }

    /**
     * Suffix appended to the analyzer image name. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder imageSuffix(Consumer<CgInputFieldBuilder> options) {
        return $_field("imageSuffix", options);
    }

    /**
     * Tag of the analyzer image to use. Warning: Setting this value overrides the pinned image tag for all SAST analyzers, which can cause analyzer failures if they require specific versions. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder analyzerImageTag() {
        return $_field("analyzerImageTag");
    }

    /**
     * Tag of the analyzer image to use. Warning: Setting this value overrides the pinned image tag for all SAST analyzers, which can cause analyzer failures if they require specific versions. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder analyzerImageTag(Consumer<CgInputFieldBuilder> options) {
        return $_field("analyzerImageTag", options);
    }

    /**
     * Analyzers excluded from the scan. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder excludedAnalyzers() {
        return $_field("excludedAnalyzers");
    }

    /**
     * Analyzers excluded from the scan. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder excludedAnalyzers(Consumer<CgInputFieldBuilder> options) {
        return $_field("excludedAnalyzers", options);
    }

    /**
     * Glob paths excluded from the scan. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder excludedPaths() {
        return $_field("excludedPaths");
    }

    /**
     * Glob paths excluded from the scan. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder excludedPaths(Consumer<CgInputFieldBuilder> options) {
        return $_field("excludedPaths", options);
    }

    /**
     * Controls GitLab Advanced SAST diff-based scanning. Use 'differential' to enable, 'false' to disable. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder advancedSastPartialScan() {
        return $_field("advancedSastPartialScan");
    }

    /**
     * Controls GitLab Advanced SAST diff-based scanning. Use 'differential' to enable, 'false' to disable. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder advancedSastPartialScan(Consumer<CgInputFieldBuilder> options) {
        return $_field("advancedSastPartialScan", options);
    }

    /**
     * Whether GitLab Advanced SAST incremental scanning is enabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder gitlabAdvSastIncrScan() {
        return $_field("gitlabAdvSastIncrScan");
    }

    /**
     * Whether GitLab Advanced SAST incremental scanning is enabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecurityScanProfileSastConfigurationInputCgBuilder gitlabAdvSastIncrScan(Consumer<CgInputFieldBuilder> options) {
        return $_field("gitlabAdvSastIncrScan", options);
    }
}

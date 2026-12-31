package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Configuration for a SAST scan profile.
 */
public class SastConfigurationCgBuilder extends CgTypeBuilder<SastConfigurationCgBuilder> {

    public SastConfigurationCgBuilder() {
        super("SastConfiguration");
    }

    /**
     * Controls GitLab Advanced SAST diff-based scanning. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder advancedSastPartialScan() {
        return $_field("advancedSastPartialScan");
    }

    /**
     * Controls GitLab Advanced SAST diff-based scanning. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder advancedSastPartialScan(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("advancedSastPartialScan", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tag of the analyzer image to use. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder analyzerImageTag() {
        return $_field("analyzerImageTag");
    }

    /**
     * Tag of the analyzer image to use. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder analyzerImageTag(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analyzerImageTag", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Analyzers excluded from the scan. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder excludedAnalyzers() {
        return $_field("excludedAnalyzers");
    }

    /**
     * Analyzers excluded from the scan. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder excludedAnalyzers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("excludedAnalyzers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Glob paths excluded from the scan. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder excludedPaths() {
        return $_field("excludedPaths");
    }

    /**
     * Glob paths excluded from the scan. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder excludedPaths(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("excludedPaths", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether GitLab Advanced SAST incremental scanning is enabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder gitlabAdvSastIncrScan() {
        return $_field("gitlabAdvSastIncrScan");
    }

    /**
     * Whether GitLab Advanced SAST incremental scanning is enabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder gitlabAdvSastIncrScan(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabAdvSastIncrScan", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Suffix appended to the analyzer image name. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder imageSuffix() {
        return $_field("imageSuffix");
    }

    /**
     * Suffix appended to the analyzer image name. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder imageSuffix(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imageSuffix", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Prefix for the container registry from which the analyzer image is pulled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder secureAnalyzersPrefix() {
        return $_field("secureAnalyzersPrefix");
    }

    /**
     * Prefix for the container registry from which the analyzer image is pulled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastConfigurationCgBuilder secureAnalyzersPrefix(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secureAnalyzersPrefix", new CgFieldBuilder.WithoutArgs(), options);
    }
}

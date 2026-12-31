package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Configuration for the SAST false positive detection trigger of a triage and remediation scan profile.
 */
public class SastFalsePositiveConfigurationCgBuilder extends CgTypeBuilder<SastFalsePositiveConfigurationCgBuilder> {

    public SastFalsePositiveConfigurationCgBuilder() {
        super("SastFalsePositiveConfiguration");
    }

    /**
     * CWE identifiers false positive detection is restricted to. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastFalsePositiveConfigurationCgBuilder cweClasses() {
        return $_field("cweClasses");
    }

    /**
     * CWE identifiers false positive detection is restricted to. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastFalsePositiveConfigurationCgBuilder cweClasses(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cweClasses", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether false positive detection runs automatically or on demand. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastFalsePositiveConfigurationCgBuilder runMode() {
        return $_field("runMode");
    }

    /**
     * Whether false positive detection runs automatically or on demand. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastFalsePositiveConfigurationCgBuilder runMode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("runMode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum vulnerability severity that triggers false positive detection. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastFalsePositiveConfigurationCgBuilder severityLevel() {
        return $_field("severityLevel");
    }

    /**
     * Minimum vulnerability severity that triggers false positive detection. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SastFalsePositiveConfigurationCgBuilder severityLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severityLevel", new CgFieldBuilder.WithoutArgs(), options);
    }
}

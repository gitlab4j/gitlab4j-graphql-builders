package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Configuration for the secret detection false positive detection trigger of a triage and remediation scan profile.
 */
public class SecretDetectionFalsePositiveConfigurationCgBuilder extends CgTypeBuilder<SecretDetectionFalsePositiveConfigurationCgBuilder> {

    public SecretDetectionFalsePositiveConfigurationCgBuilder() {
        super("SecretDetectionFalsePositiveConfiguration");
    }

    /**
     * Whether false positive detection runs automatically or on demand. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecretDetectionFalsePositiveConfigurationCgBuilder runMode() {
        return $_field("runMode");
    }

    /**
     * Whether false positive detection runs automatically or on demand. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecretDetectionFalsePositiveConfigurationCgBuilder runMode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("runMode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum vulnerability severity that triggers false positive detection. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecretDetectionFalsePositiveConfigurationCgBuilder severityLevel() {
        return $_field("severityLevel");
    }

    /**
     * Minimum vulnerability severity that triggers false positive detection. Introduced in GitLab 19.4: Status: Experiment.
     */
    public SecretDetectionFalsePositiveConfigurationCgBuilder severityLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severityLevel", new CgFieldBuilder.WithoutArgs(), options);
    }
}

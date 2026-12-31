package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Settings a remote upstream repository shows in the upstream list of a virtual Artifact Registry repository.
 */
public class ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder extends CgTypeBuilder<ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder> {

    public ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder() {
        super("ArtifactRegistryUpstreamRepositorySummarySettings");
    }

    /**
     * Health verdict the most recent probe of the upstream stored. `UNKNOWN` before the first probe, and for a status this schema does not recognize. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder lastHealthStatus() {
        return $_field("lastHealthStatus");
    }

    /**
     * Health verdict the most recent probe of the upstream stored. `UNKNOWN` before the first probe, and for a status this schema does not recognize. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder lastHealthStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastHealthStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Base URL of the upstream registry, in the canonical form Artifact Registry stores. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder url() {
        return $_field("url");
    }

    /**
     * Base URL of the upstream registry, in the canonical form Artifact Registry stores. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}

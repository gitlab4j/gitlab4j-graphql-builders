package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Read-time statistics for a version in an Artifact Registry repository.
 */
public class ArtifactRegistryVersionStatisticsCgBuilder extends CgTypeBuilder<ArtifactRegistryVersionStatisticsCgBuilder> {

    public ArtifactRegistryVersionStatisticsCgBuilder() {
        super("ArtifactRegistryVersionStatistics");
    }

    /**
     * Number of files the version holds, computed at read time. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryVersionStatisticsCgBuilder filesCount() {
        return $_field("filesCount");
    }

    /**
     * Number of files the version holds, computed at read time. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryVersionStatisticsCgBuilder filesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filesCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Namespace-wide statistics for an Artifact Registry.
 */
public class ArtifactRegistryNamespaceStatisticsCgBuilder extends CgTypeBuilder<ArtifactRegistryNamespaceStatisticsCgBuilder> {

    public ArtifactRegistryNamespaceStatisticsCgBuilder() {
        super("ArtifactRegistryNamespaceStatistics");
    }

    /**
     * Namespace's storage footprint in bytes, counting each distinct blob once. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespaceStatisticsCgBuilder deduplicatedSizeBytes() {
        return $_field("deduplicatedSizeBytes");
    }

    /**
     * Namespace's storage footprint in bytes, counting each distinct blob once. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespaceStatisticsCgBuilder deduplicatedSizeBytes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deduplicatedSizeBytes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of active repositories in the namespace, every format and kind. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespaceStatisticsCgBuilder repositoriesCount() {
        return $_field("repositoriesCount");
    }

    /**
     * Number of active repositories in the namespace, every format and kind. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespaceStatisticsCgBuilder repositoriesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repositoriesCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

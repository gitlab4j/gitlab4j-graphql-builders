package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * One upstream of a virtual Artifact Registry repository: its position and a summary of the repository it points at.
 */
public class ArtifactRegistryUpstreamRepositoryAssociationCgBuilder extends CgTypeBuilder<ArtifactRegistryUpstreamRepositoryAssociationCgBuilder> {

    public ArtifactRegistryUpstreamRepositoryAssociationCgBuilder() {
        super("ArtifactRegistryUpstreamRepositoryAssociation");
    }

    /**
     * ID of the upstream association in Artifact Registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositoryAssociationCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the upstream association in Artifact Registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositoryAssociationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * 1-based resolution position of the upstream, consulted in ascending order. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositoryAssociationCgBuilder position() {
        return $_field("position");
    }

    /**
     * 1-based resolution position of the upstream, consulted in ascending order. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositoryAssociationCgBuilder position(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("position", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summary of the repository the association points at. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositoryAssociationCgBuilder upstreamRepository(Consumer<ArtifactRegistryUpstreamRepositorySummaryCgBuilder> selection) {
        return $_field("upstreamRepository", new ArtifactRegistryUpstreamRepositorySummaryCgBuilder(), selection);
    }

    /**
     * Summary of the repository the association points at. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositoryAssociationCgBuilder upstreamRepository(ArtifactRegistryUpstreamRepositorySummaryCgBuilder selection) {
        return $_field("upstreamRepository", selection);
    }

    /**
     * Summary of the repository the association points at. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositoryAssociationCgBuilder upstreamRepository(Consumer<ArtifactRegistryUpstreamRepositorySummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstreamRepository", new ArtifactRegistryUpstreamRepositorySummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summary of the repository the association points at. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositoryAssociationCgBuilder upstreamRepository(ArtifactRegistryUpstreamRepositorySummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstreamRepository", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

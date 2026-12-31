package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Per-action permissions Artifact Registry reports for the current user on a repository.
 */
public class ArtifactRegistryRepositoryPermissionsCgBuilder extends CgTypeBuilder<ArtifactRegistryRepositoryPermissionsCgBuilder> {

    public ArtifactRegistryRepositoryPermissionsCgBuilder() {
        super("ArtifactRegistryRepositoryPermissions");
    }

    /**
     * Indicates the user can publish artifacts to the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder createArtifact() {
        return $_field("createArtifact");
    }

    /**
     * Indicates the user can publish artifacts to the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder createArtifact(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createArtifact", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can add an upstream to the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder createRepositoryUpstream() {
        return $_field("createRepositoryUpstream");
    }

    /**
     * Indicates the user can add an upstream to the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder createRepositoryUpstream(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createRepositoryUpstream", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can delete artifacts from the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder deleteArtifact() {
        return $_field("deleteArtifact");
    }

    /**
     * Indicates the user can delete artifacts from the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder deleteArtifact(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteArtifact", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can delete the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder deleteRepository() {
        return $_field("deleteRepository");
    }

    /**
     * Indicates the user can delete the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder deleteRepository(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteRepository", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can remove an upstream from the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder deleteRepositoryUpstream() {
        return $_field("deleteRepositoryUpstream");
    }

    /**
     * Indicates the user can remove an upstream from the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder deleteRepositoryUpstream(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteRepositoryUpstream", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can read artifacts held by the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder readArtifact() {
        return $_field("readArtifact");
    }

    /**
     * Indicates the user can read artifacts held by the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder readArtifact(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readArtifact", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can read the repository and its metadata. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder readRepository() {
        return $_field("readRepository");
    }

    /**
     * Indicates the user can read the repository and its metadata. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder readRepository(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readRepository", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can change the repository's settings. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder updateRepository() {
        return $_field("updateRepository");
    }

    /**
     * Indicates the user can change the repository's settings. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder updateRepository(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateRepository", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can change an upstream of the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder updateRepositoryUpstream() {
        return $_field("updateRepositoryUpstream");
    }

    /**
     * Indicates the user can change an upstream of the repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryPermissionsCgBuilder updateRepositoryUpstream(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateRepositoryUpstream", new CgFieldBuilder.WithoutArgs(), options);
    }
}

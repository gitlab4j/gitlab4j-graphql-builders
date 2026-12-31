package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Per-action permissions Artifact Registry reports for the current user on a namespace.
 */
public class ArtifactRegistryNamespacePermissionsCgBuilder extends CgTypeBuilder<ArtifactRegistryNamespacePermissionsCgBuilder> {

    public ArtifactRegistryNamespacePermissionsCgBuilder() {
        super("ArtifactRegistryNamespacePermissions");
    }

    /**
     * Indicates the user can create a repository in the namespace. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder createRepository() {
        return $_field("createRepository");
    }

    /**
     * Indicates the user can create a repository in the namespace. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder createRepository(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createRepository", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can add an upstream to the namespace's repositories. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder createRepositoryUpstream() {
        return $_field("createRepositoryUpstream");
    }

    /**
     * Indicates the user can add an upstream to the namespace's repositories. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder createRepositoryUpstream(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createRepositoryUpstream", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can delete repositories of the namespace. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder deleteRepository() {
        return $_field("deleteRepository");
    }

    /**
     * Indicates the user can delete repositories of the namespace. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder deleteRepository(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteRepository", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can remove an upstream from the namespace's repositories. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder deleteRepositoryUpstream() {
        return $_field("deleteRepositoryUpstream");
    }

    /**
     * Indicates the user can remove an upstream from the namespace's repositories. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder deleteRepositoryUpstream(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteRepositoryUpstream", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can read repositories of the namespace and their metadata. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder readRepository() {
        return $_field("readRepository");
    }

    /**
     * Indicates the user can read repositories of the namespace and their metadata. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder readRepository(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readRepository", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can change the settings of the namespace's repositories. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder updateRepository() {
        return $_field("updateRepository");
    }

    /**
     * Indicates the user can change the settings of the namespace's repositories. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder updateRepository(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateRepository", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the user can change an upstream of the namespace's repositories. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder updateRepositoryUpstream() {
        return $_field("updateRepositoryUpstream");
    }

    /**
     * Indicates the user can change an upstream of the namespace's repositories. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryNamespacePermissionsCgBuilder updateRepositoryUpstream(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateRepositoryUpstream", new CgFieldBuilder.WithoutArgs(), options);
    }
}

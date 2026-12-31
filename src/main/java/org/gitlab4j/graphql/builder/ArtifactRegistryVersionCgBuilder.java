package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Version of a package in an Artifact Registry repository (Maven and npm).
 */
public class ArtifactRegistryVersionCgBuilder extends CgTypeBuilder<ArtifactRegistryVersionCgBuilder> {

    public ArtifactRegistryVersionCgBuilder() {
        super("ArtifactRegistryVersion");
    }

    /**
     * Web path to the publishing commit within the resolved project. Null when there is no SHA or project, or the viewer cannot read the project code. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder commitPath() {
        return $_field("commitPath");
    }

    /**
     * Web path to the publishing commit within the resolved project. Null when there is no SHA or project, or the viewer cannot read the project code. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder commitPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit SHA the version was published from, within the resolved project. Null when there is no SHA or project, or the viewer cannot read the project code. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder commitSha() {
        return $_field("commitSha");
    }

    /**
     * Commit SHA the version was published from, within the resolved project. Null when there is no SHA or project, or the viewer cannot read the project code. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder commitSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the version was published. Null when Artifact Registry stored none. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the version was published. Null when Artifact Registry stored none. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who published the version, resolved from the reference Artifact Registry stores. Null when it stored none or the user no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who published the version, resolved from the reference Artifact Registry stores. Null when it stored none or the user no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User who published the version, resolved from the reference Artifact Registry stores. Null when it stored none or the user no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who published the version, resolved from the reference Artifact Registry stores. Null when it stored none or the user no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Names of the npm dist-tags bound to the version, in ascending name order. Empty for Maven versions. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder distTags() {
        return $_field("distTags");
    }

    /**
     * Names of the npm dist-tags bound to the version, in ascending name order. Empty for Maven versions. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder distTags(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("distTags", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the version in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the version in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the version was published from, resolved from the reference Artifact Registry stores. Null when it stored none, the project no longer exists, or the viewer cannot see the project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the version was published from, resolved from the reference Artifact Registry stores. Null when it stored none, the project no longer exists, or the viewer cannot see the project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the version was published from, resolved from the reference Artifact Registry stores. Null when it stored none, the project no longer exists, or the viewer cannot see the project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the version was published from, resolved from the reference Artifact Registry stores. Null when it stored none, the project no longer exists, or the viewer cannot see the project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stored size of the version in bytes. Null for a Maven version until Artifact Registry serializes the column, and on a remote repository. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder sizeBytes() {
        return $_field("sizeBytes");
    }

    /**
     * Stored size of the version in bytes. Null for a Maven version until Artifact Registry serializes the column, and on a remote repository. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder sizeBytes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sizeBytes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version string of the package. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version string of the package. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}

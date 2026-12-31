package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A container repository
 */
public class ContainerRepositoryCgBuilder extends CgTypeBuilder<ContainerRepositoryCgBuilder> {

    public ContainerRepositoryCgBuilder() {
        super("ContainerRepository");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRepositoryCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("expirationPolicyCleanupStatus");
        $_field("expirationPolicyStartedAt");
        $_field("id");
        $_field("lastCleanupDeletedTagsCount");
        $_field("location");
        $_field("name");
        $_field("path");
        $_field("protectionRuleExists");
        $_field("status");
        $_field("tagsCount");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp when the container repository was created.
     */
    public ContainerRepositoryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the container repository was created.
     */
    public ContainerRepositoryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags cleanup status for the container repository.
     */
    public ContainerRepositoryCgBuilder expirationPolicyCleanupStatus() {
        return $_field("expirationPolicyCleanupStatus");
    }

    /**
     * Tags cleanup status for the container repository.
     */
    public ContainerRepositoryCgBuilder expirationPolicyCleanupStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expirationPolicyCleanupStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the cleanup done by the expiration policy was started on the container repository.
     */
    public ContainerRepositoryCgBuilder expirationPolicyStartedAt() {
        return $_field("expirationPolicyStartedAt");
    }

    /**
     * Timestamp when the cleanup done by the expiration policy was started on the container repository.
     */
    public ContainerRepositoryCgBuilder expirationPolicyStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expirationPolicyStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the container repository.
     */
    public ContainerRepositoryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the container repository.
     */
    public ContainerRepositoryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of deleted tags from the last cleanup.
     */
    public ContainerRepositoryCgBuilder lastCleanupDeletedTagsCount() {
        return $_field("lastCleanupDeletedTagsCount");
    }

    /**
     * Number of deleted tags from the last cleanup.
     */
    public ContainerRepositoryCgBuilder lastCleanupDeletedTagsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastCleanupDeletedTagsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the container repository.
     */
    public ContainerRepositoryCgBuilder location() {
        return $_field("location");
    }

    /**
     * URL of the container repository.
     */
    public ContainerRepositoryCgBuilder location(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Migration state of the container repository. Deprecated in GitLab 17.0: Returns an empty string. This was used for the migration of GitLab.com, which is now complete. Not used by Self-managed instances.
     *
     * @deprecated Returns an empty string. This was used for the migration of GitLab.com, which is now complete. Not used by Self-managed instances. Deprecated in GitLab 17.0.
     */
    @Deprecated
    public ContainerRepositoryCgBuilder migrationState() {
        return $_field("migrationState");
    }

    /**
     * Migration state of the container repository. Deprecated in GitLab 17.0: Returns an empty string. This was used for the migration of GitLab.com, which is now complete. Not used by Self-managed instances.
     *
     * @deprecated Returns an empty string. This was used for the migration of GitLab.com, which is now complete. Not used by Self-managed instances. Deprecated in GitLab 17.0.
     */
    @Deprecated
    public ContainerRepositoryCgBuilder migrationState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("migrationState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the container repository.
     */
    public ContainerRepositoryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the container repository.
     */
    public ContainerRepositoryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the container repository.
     */
    public ContainerRepositoryCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the container repository.
     */
    public ContainerRepositoryCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the container registry.
     */
    public ContainerRepositoryCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the container registry.
     */
    public ContainerRepositoryCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the container registry.
     */
    public ContainerRepositoryCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the container registry.
     */
    public ContainerRepositoryCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether any matching container protection rule exists for the container repository.
     */
    public ContainerRepositoryCgBuilder protectionRuleExists() {
        return $_field("protectionRuleExists");
    }

    /**
     * Whether any matching container protection rule exists for the container repository.
     */
    public ContainerRepositoryCgBuilder protectionRuleExists(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protectionRuleExists", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the container repository.
     */
    public ContainerRepositoryCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the container repository.
     */
    public ContainerRepositoryCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of tags associated with the image.
     */
    public ContainerRepositoryCgBuilder tagsCount() {
        return $_field("tagsCount");
    }

    /**
     * Number of tags associated with the image.
     */
    public ContainerRepositoryCgBuilder tagsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the container repository was updated.
     */
    public ContainerRepositoryCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the container repository was updated.
     */
    public ContainerRepositoryCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryCgBuilder userPermissions(Consumer<ContainerRepositoryPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ContainerRepositoryPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryCgBuilder userPermissions(ContainerRepositoryPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryCgBuilder userPermissions(Consumer<ContainerRepositoryPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ContainerRepositoryPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ContainerRepositoryCgBuilder userPermissions(ContainerRepositoryPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

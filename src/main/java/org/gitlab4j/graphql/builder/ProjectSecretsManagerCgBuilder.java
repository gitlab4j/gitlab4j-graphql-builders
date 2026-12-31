package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of a project secrets manager.
 */
public class ProjectSecretsManagerCgBuilder extends CgTypeBuilder<ProjectSecretsManagerCgBuilder> {

    public ProjectSecretsManagerCgBuilder() {
        super("ProjectSecretsManager");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectSecretsManagerCgBuilder $_addAllFields() {
        $_field("status");
        return this;
    }

    /**
     * Project the secrets manager belong to.
     */
    public ProjectSecretsManagerCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the secrets manager belong to.
     */
    public ProjectSecretsManagerCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the secrets manager belong to.
     */
    public ProjectSecretsManagerCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the secrets manager belong to.
     */
    public ProjectSecretsManagerCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the instance is in strict read-only mode (Geo secondary or maintenance mode). No secrets or permissions can be created, updated, or deleted while it is true. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ProjectSecretsManagerCgBuilder readOnly() {
        return $_field("readOnly");
    }

    /**
     * Whether the instance is in strict read-only mode (Geo secondary or maintenance mode). No secrets or permissions can be created, updated, or deleted while it is true. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ProjectSecretsManagerCgBuilder readOnly(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readOnly", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the project secrets manager.
     */
    public ProjectSecretsManagerCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the project secrets manager.
     */
    public ProjectSecretsManagerCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ProjectSecretsManagerCgBuilder userPermissions(Consumer<ProjectSecretsManagerPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ProjectSecretsManagerPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ProjectSecretsManagerCgBuilder userPermissions(ProjectSecretsManagerPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ProjectSecretsManagerCgBuilder userPermissions(Consumer<ProjectSecretsManagerPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ProjectSecretsManagerPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ProjectSecretsManagerCgBuilder userPermissions(ProjectSecretsManagerPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason the Secrets Manager entitlement does not allow secrets or their permissions to be created or updated. Null when it allows them. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectSecretsManagerCgBuilder writeDenialReason() {
        return $_field("writeDenialReason");
    }

    /**
     * Reason the Secrets Manager entitlement does not allow secrets or their permissions to be created or updated. Null when it allows them. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectSecretsManagerCgBuilder writeDenialReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("writeDenialReason", new CgFieldBuilder.WithoutArgs(), options);
    }
}

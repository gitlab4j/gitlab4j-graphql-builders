package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of a project secrets permission.
 */
public class ProjectSecretsPermissionCgBuilder extends CgTypeBuilder<ProjectSecretsPermissionCgBuilder> {

    public ProjectSecretsPermissionCgBuilder() {
        super("ProjectSecretsPermission");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectSecretsPermissionCgBuilder $_addAllFields() {
        $_field("actions");
        $_field("expiredAt");
        return this;
    }

    /**
     * Actions that can be performed on secrets.
     */
    public ProjectSecretsPermissionCgBuilder actions() {
        return $_field("actions");
    }

    /**
     * Actions that can be performed on secrets.
     */
    public ProjectSecretsPermissionCgBuilder actions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Expiration date for Secret Permission (optional).
     */
    public ProjectSecretsPermissionCgBuilder expiredAt() {
        return $_field("expiredAt");
    }

    /**
     * Expiration date for Secret Permission (optional).
     */
    public ProjectSecretsPermissionCgBuilder expiredAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiredAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the Secret Permission.
     */
    public ProjectSecretsPermissionCgBuilder grantedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("grantedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who created the Secret Permission.
     */
    public ProjectSecretsPermissionCgBuilder grantedBy(UserCoreCgBuilder selection) {
        return $_field("grantedBy", selection);
    }

    /**
     * User who created the Secret Permission.
     */
    public ProjectSecretsPermissionCgBuilder grantedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("grantedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the Secret Permission.
     */
    public ProjectSecretsPermissionCgBuilder grantedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("grantedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Who is provided access to. For eg: User/Role/MemberRole.
     */
    public ProjectSecretsPermissionCgBuilder principal(Consumer<PrincipalCgBuilder> selection) {
        return $_field("principal", new PrincipalCgBuilder(), selection);
    }

    /**
     * Who is provided access to. For eg: User/Role/MemberRole.
     */
    public ProjectSecretsPermissionCgBuilder principal(PrincipalCgBuilder selection) {
        return $_field("principal", selection);
    }

    /**
     * Who is provided access to. For eg: User/Role/MemberRole.
     */
    public ProjectSecretsPermissionCgBuilder principal(Consumer<PrincipalCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("principal", new PrincipalCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Who is provided access to. For eg: User/Role/MemberRole.
     */
    public ProjectSecretsPermissionCgBuilder principal(PrincipalCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("principal", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the secrets permission belongs to.
     */
    public ProjectSecretsPermissionCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the secrets permission belongs to.
     */
    public ProjectSecretsPermissionCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the secrets permission belongs to.
     */
    public ProjectSecretsPermissionCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the secrets permission belongs to.
     */
    public ProjectSecretsPermissionCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

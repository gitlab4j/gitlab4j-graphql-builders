package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of a secret permission.
 */
public class SecretPermissionCgBuilder extends CgTypeBuilder<SecretPermissionCgBuilder> {

    public SecretPermissionCgBuilder() {
        super("SecretPermission");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecretPermissionCgBuilder $_addAllFields() {
        $_field("actions");
        $_field("expiredAt");
        $_field("permissions");
        return this;
    }

    /**
     * Actions that can be performed on secrets.
     */
    public SecretPermissionCgBuilder actions() {
        return $_field("actions");
    }

    /**
     * Actions that can be performed on secrets.
     */
    public SecretPermissionCgBuilder actions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Expiration date for Secret Permission (optional).
     */
    public SecretPermissionCgBuilder expiredAt() {
        return $_field("expiredAt");
    }

    /**
     * Expiration date for Secret Permission (optional).
     */
    public SecretPermissionCgBuilder expiredAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiredAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the Secret Permission.
     */
    public SecretPermissionCgBuilder grantedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("grantedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who created the Secret Permission.
     */
    public SecretPermissionCgBuilder grantedBy(UserCoreCgBuilder selection) {
        return $_field("grantedBy", selection);
    }

    /**
     * User who created the Secret Permission.
     */
    public SecretPermissionCgBuilder grantedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("grantedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the Secret Permission.
     */
    public SecretPermissionCgBuilder grantedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("grantedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions to be provided. ['create', 'update', 'read', 'delete'].
     */
    public SecretPermissionCgBuilder permissions() {
        return $_field("permissions");
    }

    /**
     * Permissions to be provided. ['create', 'update', 'read', 'delete'].
     */
    public SecretPermissionCgBuilder permissions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("permissions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Who is provided access to. For eg: User/Role/MemberRole.
     */
    public SecretPermissionCgBuilder principal(Consumer<PrincipalCgBuilder> selection) {
        return $_field("principal", new PrincipalCgBuilder(), selection);
    }

    /**
     * Who is provided access to. For eg: User/Role/MemberRole.
     */
    public SecretPermissionCgBuilder principal(PrincipalCgBuilder selection) {
        return $_field("principal", selection);
    }

    /**
     * Who is provided access to. For eg: User/Role/MemberRole.
     */
    public SecretPermissionCgBuilder principal(Consumer<PrincipalCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("principal", new PrincipalCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Who is provided access to. For eg: User/Role/MemberRole.
     */
    public SecretPermissionCgBuilder principal(PrincipalCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("principal", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the secret permission belong to.
     */
    public SecretPermissionCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the secret permission belong to.
     */
    public SecretPermissionCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the secret permission belong to.
     */
    public SecretPermissionCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the secret permission belong to.
     */
    public SecretPermissionCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

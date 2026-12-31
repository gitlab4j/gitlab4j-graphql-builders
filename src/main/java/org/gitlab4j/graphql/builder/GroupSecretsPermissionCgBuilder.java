package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of a group secrets permission.
 */
public class GroupSecretsPermissionCgBuilder extends CgTypeBuilder<GroupSecretsPermissionCgBuilder> {

    public GroupSecretsPermissionCgBuilder() {
        super("GroupSecretsPermission");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupSecretsPermissionCgBuilder $_addAllFields() {
        $_field("actions");
        $_field("expiredAt");
        return this;
    }

    /**
     * Actions that can be performed on secrets.
     */
    public GroupSecretsPermissionCgBuilder actions() {
        return $_field("actions");
    }

    /**
     * Actions that can be performed on secrets.
     */
    public GroupSecretsPermissionCgBuilder actions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Expiration date for Secret Permission (optional).
     */
    public GroupSecretsPermissionCgBuilder expiredAt() {
        return $_field("expiredAt");
    }

    /**
     * Expiration date for Secret Permission (optional).
     */
    public GroupSecretsPermissionCgBuilder expiredAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiredAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the Secret Permission.
     */
    public GroupSecretsPermissionCgBuilder grantedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("grantedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who created the Secret Permission.
     */
    public GroupSecretsPermissionCgBuilder grantedBy(UserCoreCgBuilder selection) {
        return $_field("grantedBy", selection);
    }

    /**
     * User who created the Secret Permission.
     */
    public GroupSecretsPermissionCgBuilder grantedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("grantedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the Secret Permission.
     */
    public GroupSecretsPermissionCgBuilder grantedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("grantedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the secret permission belong to.
     */
    public GroupSecretsPermissionCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group the secret permission belong to.
     */
    public GroupSecretsPermissionCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group the secret permission belong to.
     */
    public GroupSecretsPermissionCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the secret permission belong to.
     */
    public GroupSecretsPermissionCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Who is provided access to. For eg: User/Role/MemberRole.
     */
    public GroupSecretsPermissionCgBuilder principal(Consumer<PrincipalCgBuilder> selection) {
        return $_field("principal", new PrincipalCgBuilder(), selection);
    }

    /**
     * Who is provided access to. For eg: User/Role/MemberRole.
     */
    public GroupSecretsPermissionCgBuilder principal(PrincipalCgBuilder selection) {
        return $_field("principal", selection);
    }

    /**
     * Who is provided access to. For eg: User/Role/MemberRole.
     */
    public GroupSecretsPermissionCgBuilder principal(Consumer<PrincipalCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("principal", new PrincipalCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Who is provided access to. For eg: User/Role/MemberRole.
     */
    public GroupSecretsPermissionCgBuilder principal(PrincipalCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("principal", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Limited group data accessible to users without full group read access (e.g. non-members with READ_ADMIN_CICD admin custom role).
 */
public class GroupMinimalAccessCgBuilder extends CgTypeBuilder<GroupMinimalAccessCgBuilder> {

    public GroupMinimalAccessCgBuilder() {
        super("GroupMinimalAccess");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupMinimalAccessCgBuilder $_addAllFields() {
        $_field("avatarUrl");
        $_field("fullName");
        $_field("fullPath");
        $_field("id");
        $_field("name");
        $_field("webUrl");
        return this;
    }

    /**
     * Avatar URL of the group.
     */
    public GroupMinimalAccessCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * Avatar URL of the group.
     */
    public GroupMinimalAccessCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full name of the group.
     */
    public GroupMinimalAccessCgBuilder fullName() {
        return $_field("fullName");
    }

    /**
     * Full name of the group.
     */
    public GroupMinimalAccessCgBuilder fullName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the group.
     */
    public GroupMinimalAccessCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the group.
     */
    public GroupMinimalAccessCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the group.
     */
    public GroupMinimalAccessCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the group.
     */
    public GroupMinimalAccessCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the group.
     */
    public GroupMinimalAccessCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the group.
     */
    public GroupMinimalAccessCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupMinimalAccessCgBuilder userPermissions(Consumer<GroupPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new GroupPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupMinimalAccessCgBuilder userPermissions(GroupPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupMinimalAccessCgBuilder userPermissions(Consumer<GroupPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new GroupPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupMinimalAccessCgBuilder userPermissions(GroupPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the group.
     */
    public GroupMinimalAccessCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the group.
     */
    public GroupMinimalAccessCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}

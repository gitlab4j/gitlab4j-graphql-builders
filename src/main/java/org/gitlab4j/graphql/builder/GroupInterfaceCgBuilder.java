package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Returns either a "Group" type for users with :read_group permission, or a "GroupMinimalAccess" type for users with only :read_group_metadata permission.
 */
public class GroupInterfaceCgBuilder extends CgTypeBuilder<GroupInterfaceCgBuilder> {

    public GroupInterfaceCgBuilder() {
        super("GroupInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupInterfaceCgBuilder $_addAllFields() {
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
    public GroupInterfaceCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * Avatar URL of the group.
     */
    public GroupInterfaceCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full name of the group.
     */
    public GroupInterfaceCgBuilder fullName() {
        return $_field("fullName");
    }

    /**
     * Full name of the group.
     */
    public GroupInterfaceCgBuilder fullName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the group.
     */
    public GroupInterfaceCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the group.
     */
    public GroupInterfaceCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the group.
     */
    public GroupInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the group.
     */
    public GroupInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the group.
     */
    public GroupInterfaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the group.
     */
    public GroupInterfaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the group.
     */
    public GroupInterfaceCgBuilder userPermissions(Consumer<GroupPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new GroupPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the group.
     */
    public GroupInterfaceCgBuilder userPermissions(GroupPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the group.
     */
    public GroupInterfaceCgBuilder userPermissions(Consumer<GroupPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new GroupPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the group.
     */
    public GroupInterfaceCgBuilder userPermissions(GroupPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the group.
     */
    public GroupInterfaceCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the group.
     */
    public GroupInterfaceCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    public GroupInterfaceCgBuilder $_onGroup(Consumer<GroupCgBuilder> selection) {
        return $_on(new GroupCgBuilder(), selection);
    }

    public GroupInterfaceCgBuilder $_onGroup(GroupCgBuilder selection) {
        return $_on(selection);
    }

    public GroupInterfaceCgBuilder $_onGroupMinimalAccess(Consumer<GroupMinimalAccessCgBuilder> selection) {
        return $_on(new GroupMinimalAccessCgBuilder(), selection);
    }

    public GroupInterfaceCgBuilder $_onGroupMinimalAccess(GroupMinimalAccessCgBuilder selection) {
        return $_on(selection);
    }
}

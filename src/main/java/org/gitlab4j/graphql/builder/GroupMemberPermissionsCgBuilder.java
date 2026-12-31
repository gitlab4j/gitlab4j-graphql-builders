package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class GroupMemberPermissionsCgBuilder extends CgTypeBuilder<GroupMemberPermissionsCgBuilder> {

    public GroupMemberPermissionsCgBuilder() {
        super("GroupMemberPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupMemberPermissionsCgBuilder $_addAllFields() {
        $_field("createCustomEmoji");
        $_field("createProjects");
        $_field("readGroup");
        $_field("removeGroup");
        $_field("viewEditPage");
        return this;
    }

    /**
     * If `true`, the user can perform `create_custom_emoji` on this resource
     */
    public GroupMemberPermissionsCgBuilder createCustomEmoji() {
        return $_field("createCustomEmoji");
    }

    /**
     * If `true`, the user can perform `create_custom_emoji` on this resource
     */
    public GroupMemberPermissionsCgBuilder createCustomEmoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createCustomEmoji", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_projects` on this resource
     */
    public GroupMemberPermissionsCgBuilder createProjects() {
        return $_field("createProjects");
    }

    /**
     * If `true`, the user can perform `create_projects` on this resource
     */
    public GroupMemberPermissionsCgBuilder createProjects(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createProjects", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_group` on this resource
     */
    public GroupMemberPermissionsCgBuilder readGroup() {
        return $_field("readGroup");
    }

    /**
     * If `true`, the user can perform `read_group` on this resource
     */
    public GroupMemberPermissionsCgBuilder readGroup(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readGroup", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `remove_group` on this resource
     */
    public GroupMemberPermissionsCgBuilder removeGroup() {
        return $_field("removeGroup");
    }

    /**
     * If `true`, the user can perform `remove_group` on this resource
     */
    public GroupMemberPermissionsCgBuilder removeGroup(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("removeGroup", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `view_edit_page` on this resource
     */
    public GroupMemberPermissionsCgBuilder viewEditPage() {
        return $_field("viewEditPage");
    }

    /**
     * If `true`, the user can perform `view_edit_page` on this resource
     */
    public GroupMemberPermissionsCgBuilder viewEditPage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("viewEditPage", new CgFieldBuilder.WithoutArgs(), options);
    }
}

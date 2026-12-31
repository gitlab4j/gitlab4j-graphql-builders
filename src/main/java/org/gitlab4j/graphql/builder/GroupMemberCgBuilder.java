package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Group Membership
 */
public class GroupMemberCgBuilder extends CgTypeBuilder<GroupMemberCgBuilder> {

    public GroupMemberCgBuilder() {
        super("GroupMember");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupMemberCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("expiresAt");
        $_field("id");
        $_field("notificationEmail");
        $_field("updatedAt");
        return this;
    }

    /**
     * GitLab::Access level.
     */
    public GroupMemberCgBuilder accessLevel(Consumer<AccessLevelCgBuilder> selection) {
        return $_field("accessLevel", new AccessLevelCgBuilder(), selection);
    }

    /**
     * GitLab::Access level.
     */
    public GroupMemberCgBuilder accessLevel(AccessLevelCgBuilder selection) {
        return $_field("accessLevel", selection);
    }

    /**
     * GitLab::Access level.
     */
    public GroupMemberCgBuilder accessLevel(Consumer<AccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", new AccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab::Access level.
     */
    public GroupMemberCgBuilder accessLevel(AccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time the membership was created.
     */
    public GroupMemberCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date and time the membership was created.
     */
    public GroupMemberCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that authorized membership.
     */
    public GroupMemberCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that authorized membership.
     */
    public GroupMemberCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User that authorized membership.
     */
    public GroupMemberCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that authorized membership.
     */
    public GroupMemberCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time the membership expires.
     */
    public GroupMemberCgBuilder expiresAt() {
        return $_field("expiresAt");
    }

    /**
     * Date and time the membership expires.
     */
    public GroupMemberCgBuilder expiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group that a user is a member of.
     */
    public GroupMemberCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group that a user is a member of.
     */
    public GroupMemberCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group that a user is a member of.
     */
    public GroupMemberCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group that a user is a member of.
     */
    public GroupMemberCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the member.
     */
    public GroupMemberCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the member.
     */
    public GroupMemberCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find a merge request.
     */
    public GroupMemberCgBuilder mergeRequestInteraction(Consumer<UserMergeRequestInteractionCgBuilder> selection) {
        return $_field("mergeRequestInteraction", new UserMergeRequestInteractionCgBuilder(), selection);
    }

    /**
     * Find a merge request.
     */
    public GroupMemberCgBuilder mergeRequestInteraction(UserMergeRequestInteractionCgBuilder selection) {
        return $_field("mergeRequestInteraction", selection);
    }

    /**
     * Find a merge request.
     */
    public GroupMemberCgBuilder mergeRequestInteraction(Consumer<UserMergeRequestInteractionCgBuilder> selection, Consumer<MergeRequestInteractionArgs> options) {
        return $_field("mergeRequestInteraction", new UserMergeRequestInteractionCgBuilder(), selection, new MergeRequestInteractionArgs(), options);
    }

    /**
     * Find a merge request.
     */
    public GroupMemberCgBuilder mergeRequestInteraction(UserMergeRequestInteractionCgBuilder selection, Consumer<MergeRequestInteractionArgs> options) {
        return $_field("mergeRequestInteraction", selection, new MergeRequestInteractionArgs(), options);
    }

    /**
     * Group notification email for user. Only available for admins.
     */
    public GroupMemberCgBuilder notificationEmail() {
        return $_field("notificationEmail");
    }

    /**
     * Group notification email for user. Only available for admins.
     */
    public GroupMemberCgBuilder notificationEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("notificationEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time the membership was last updated.
     */
    public GroupMemberCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date and time the membership was last updated.
     */
    public GroupMemberCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the member object.
     */
    public GroupMemberCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that is associated with the member object.
     */
    public GroupMemberCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User that is associated with the member object.
     */
    public GroupMemberCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the member object.
     */
    public GroupMemberCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupMemberCgBuilder userPermissions(Consumer<GroupMemberPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new GroupMemberPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupMemberCgBuilder userPermissions(GroupMemberPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupMemberCgBuilder userPermissions(Consumer<GroupMemberPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new GroupMemberPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupMemberCgBuilder userPermissions(GroupMemberPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>mergeRequestInteraction</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestInteractionArgs extends CgFieldBuilder<MergeRequestInteractionArgs> {

        public MergeRequestInteractionArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the merge request.
         */
        public MergeRequestInteractionArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the merge request.
         */
        public MergeRequestInteractionArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }
}

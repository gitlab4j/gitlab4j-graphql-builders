package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class MemberInterfaceCgBuilder extends CgTypeBuilder<MemberInterfaceCgBuilder> {

    public MemberInterfaceCgBuilder() {
        super("MemberInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MemberInterfaceCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("expiresAt");
        $_field("id");
        $_field("updatedAt");
        return this;
    }

    /**
     * GitLab::Access level.
     */
    public MemberInterfaceCgBuilder accessLevel(Consumer<AccessLevelCgBuilder> selection) {
        return $_field("accessLevel", new AccessLevelCgBuilder(), selection);
    }

    /**
     * GitLab::Access level.
     */
    public MemberInterfaceCgBuilder accessLevel(AccessLevelCgBuilder selection) {
        return $_field("accessLevel", selection);
    }

    /**
     * GitLab::Access level.
     */
    public MemberInterfaceCgBuilder accessLevel(Consumer<AccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", new AccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab::Access level.
     */
    public MemberInterfaceCgBuilder accessLevel(AccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time the membership was created.
     */
    public MemberInterfaceCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date and time the membership was created.
     */
    public MemberInterfaceCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that authorized membership.
     */
    public MemberInterfaceCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that authorized membership.
     */
    public MemberInterfaceCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User that authorized membership.
     */
    public MemberInterfaceCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that authorized membership.
     */
    public MemberInterfaceCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time the membership expires.
     */
    public MemberInterfaceCgBuilder expiresAt() {
        return $_field("expiresAt");
    }

    /**
     * Date and time the membership expires.
     */
    public MemberInterfaceCgBuilder expiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the member.
     */
    public MemberInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the member.
     */
    public MemberInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find a merge request.
     */
    public MemberInterfaceCgBuilder mergeRequestInteraction(Consumer<UserMergeRequestInteractionCgBuilder> selection) {
        return $_field("mergeRequestInteraction", new UserMergeRequestInteractionCgBuilder(), selection);
    }

    /**
     * Find a merge request.
     */
    public MemberInterfaceCgBuilder mergeRequestInteraction(UserMergeRequestInteractionCgBuilder selection) {
        return $_field("mergeRequestInteraction", selection);
    }

    /**
     * Find a merge request.
     */
    public MemberInterfaceCgBuilder mergeRequestInteraction(Consumer<UserMergeRequestInteractionCgBuilder> selection, Consumer<MergeRequestInteractionArgs> options) {
        return $_field("mergeRequestInteraction", new UserMergeRequestInteractionCgBuilder(), selection, new MergeRequestInteractionArgs(), options);
    }

    /**
     * Find a merge request.
     */
    public MemberInterfaceCgBuilder mergeRequestInteraction(UserMergeRequestInteractionCgBuilder selection, Consumer<MergeRequestInteractionArgs> options) {
        return $_field("mergeRequestInteraction", selection, new MergeRequestInteractionArgs(), options);
    }

    /**
     * Date and time the membership was last updated.
     */
    public MemberInterfaceCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date and time the membership was last updated.
     */
    public MemberInterfaceCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the member object.
     */
    public MemberInterfaceCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that is associated with the member object.
     */
    public MemberInterfaceCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User that is associated with the member object.
     */
    public MemberInterfaceCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the member object.
     */
    public MemberInterfaceCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public MemberInterfaceCgBuilder $_onGroupMember(Consumer<GroupMemberCgBuilder> selection) {
        return $_on(new GroupMemberCgBuilder(), selection);
    }

    public MemberInterfaceCgBuilder $_onGroupMember(GroupMemberCgBuilder selection) {
        return $_on(selection);
    }

    public MemberInterfaceCgBuilder $_onPendingGroupMember(Consumer<PendingGroupMemberCgBuilder> selection) {
        return $_on(new PendingGroupMemberCgBuilder(), selection);
    }

    public MemberInterfaceCgBuilder $_onPendingGroupMember(PendingGroupMemberCgBuilder selection) {
        return $_on(selection);
    }

    public MemberInterfaceCgBuilder $_onPendingProjectMember(Consumer<PendingProjectMemberCgBuilder> selection) {
        return $_on(new PendingProjectMemberCgBuilder(), selection);
    }

    public MemberInterfaceCgBuilder $_onPendingProjectMember(PendingProjectMemberCgBuilder selection) {
        return $_on(selection);
    }

    public MemberInterfaceCgBuilder $_onProjectMember(Consumer<ProjectMemberCgBuilder> selection) {
        return $_on(new ProjectMemberCgBuilder(), selection);
    }

    public MemberInterfaceCgBuilder $_onProjectMember(ProjectMemberCgBuilder selection) {
        return $_on(selection);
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

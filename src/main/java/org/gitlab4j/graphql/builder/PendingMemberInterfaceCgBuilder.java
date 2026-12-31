package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PendingMemberInterfaceCgBuilder extends CgTypeBuilder<PendingMemberInterfaceCgBuilder> {

    public PendingMemberInterfaceCgBuilder() {
        super("PendingMemberInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PendingMemberInterfaceCgBuilder $_addAllFields() {
        $_field("approved");
        $_field("avatarUrl");
        $_field("createdAt");
        $_field("email");
        $_field("expiresAt");
        $_field("id");
        $_field("invited");
        $_field("name");
        $_field("updatedAt");
        $_field("username");
        $_field("webUrl");
        return this;
    }

    /**
     * GitLab::Access level.
     */
    public PendingMemberInterfaceCgBuilder accessLevel(Consumer<AccessLevelCgBuilder> selection) {
        return $_field("accessLevel", new AccessLevelCgBuilder(), selection);
    }

    /**
     * GitLab::Access level.
     */
    public PendingMemberInterfaceCgBuilder accessLevel(AccessLevelCgBuilder selection) {
        return $_field("accessLevel", selection);
    }

    /**
     * GitLab::Access level.
     */
    public PendingMemberInterfaceCgBuilder accessLevel(Consumer<AccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", new AccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab::Access level.
     */
    public PendingMemberInterfaceCgBuilder accessLevel(AccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the pending member has been approved.
     */
    public PendingMemberInterfaceCgBuilder approved() {
        return $_field("approved");
    }

    /**
     * Whether the pending member has been approved.
     */
    public PendingMemberInterfaceCgBuilder approved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to avatar image file of the pending member.
     */
    public PendingMemberInterfaceCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * URL to avatar image file of the pending member.
     */
    public PendingMemberInterfaceCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time the membership was created.
     */
    public PendingMemberInterfaceCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date and time the membership was created.
     */
    public PendingMemberInterfaceCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that authorized membership.
     */
    public PendingMemberInterfaceCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that authorized membership.
     */
    public PendingMemberInterfaceCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User that authorized membership.
     */
    public PendingMemberInterfaceCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that authorized membership.
     */
    public PendingMemberInterfaceCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Public email of the pending member.
     */
    public PendingMemberInterfaceCgBuilder email() {
        return $_field("email");
    }

    /**
     * Public email of the pending member.
     */
    public PendingMemberInterfaceCgBuilder email(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time the membership expires.
     */
    public PendingMemberInterfaceCgBuilder expiresAt() {
        return $_field("expiresAt");
    }

    /**
     * Date and time the membership expires.
     */
    public PendingMemberInterfaceCgBuilder expiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the member.
     */
    public PendingMemberInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the member.
     */
    public PendingMemberInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the pending member has been invited.
     */
    public PendingMemberInterfaceCgBuilder invited() {
        return $_field("invited");
    }

    /**
     * Whether the pending member has been invited.
     */
    public PendingMemberInterfaceCgBuilder invited(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("invited", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find a merge request.
     */
    public PendingMemberInterfaceCgBuilder mergeRequestInteraction(Consumer<UserMergeRequestInteractionCgBuilder> selection) {
        return $_field("mergeRequestInteraction", new UserMergeRequestInteractionCgBuilder(), selection);
    }

    /**
     * Find a merge request.
     */
    public PendingMemberInterfaceCgBuilder mergeRequestInteraction(UserMergeRequestInteractionCgBuilder selection) {
        return $_field("mergeRequestInteraction", selection);
    }

    /**
     * Find a merge request.
     */
    public PendingMemberInterfaceCgBuilder mergeRequestInteraction(Consumer<UserMergeRequestInteractionCgBuilder> selection, Consumer<MergeRequestInteractionArgs> options) {
        return $_field("mergeRequestInteraction", new UserMergeRequestInteractionCgBuilder(), selection, new MergeRequestInteractionArgs(), options);
    }

    /**
     * Find a merge request.
     */
    public PendingMemberInterfaceCgBuilder mergeRequestInteraction(UserMergeRequestInteractionCgBuilder selection, Consumer<MergeRequestInteractionArgs> options) {
        return $_field("mergeRequestInteraction", selection, new MergeRequestInteractionArgs(), options);
    }

    /**
     * Name of the pending member.
     */
    public PendingMemberInterfaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the pending member.
     */
    public PendingMemberInterfaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time the membership was last updated.
     */
    public PendingMemberInterfaceCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date and time the membership was last updated.
     */
    public PendingMemberInterfaceCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the member object.
     */
    public PendingMemberInterfaceCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that is associated with the member object.
     */
    public PendingMemberInterfaceCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User that is associated with the member object.
     */
    public PendingMemberInterfaceCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the member object.
     */
    public PendingMemberInterfaceCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username of the pending member.
     */
    public PendingMemberInterfaceCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username of the pending member.
     */
    public PendingMemberInterfaceCgBuilder username(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("username", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the pending member.
     */
    public PendingMemberInterfaceCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the pending member.
     */
    public PendingMemberInterfaceCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    public PendingMemberInterfaceCgBuilder $_onPendingGroupMember(Consumer<PendingGroupMemberCgBuilder> selection) {
        return $_on(new PendingGroupMemberCgBuilder(), selection);
    }

    public PendingMemberInterfaceCgBuilder $_onPendingGroupMember(PendingGroupMemberCgBuilder selection) {
        return $_on(selection);
    }

    public PendingMemberInterfaceCgBuilder $_onPendingProjectMember(Consumer<PendingProjectMemberCgBuilder> selection) {
        return $_on(new PendingProjectMemberCgBuilder(), selection);
    }

    public PendingMemberInterfaceCgBuilder $_onPendingProjectMember(PendingProjectMemberCgBuilder selection) {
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

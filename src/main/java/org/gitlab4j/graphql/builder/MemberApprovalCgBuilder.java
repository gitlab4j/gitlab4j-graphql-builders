package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Member Approval queued for role promotion.
 */
public class MemberApprovalCgBuilder extends CgTypeBuilder<MemberApprovalCgBuilder> {

    public MemberApprovalCgBuilder() {
        super("MemberApproval");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MemberApprovalCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("memberRoleId");
        $_field("status");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp when the member approval was created.
     */
    public MemberApprovalCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the member approval was created.
     */
    public MemberApprovalCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Member associated with the member approval object.
     */
    public MemberApprovalCgBuilder member(Consumer<MemberInterfaceCgBuilder> selection) {
        return $_field("member", new MemberInterfaceCgBuilder(), selection);
    }

    /**
     * Member associated with the member approval object.
     */
    public MemberApprovalCgBuilder member(MemberInterfaceCgBuilder selection) {
        return $_field("member", selection);
    }

    /**
     * Member associated with the member approval object.
     */
    public MemberApprovalCgBuilder member(Consumer<MemberInterfaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("member", new MemberInterfaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Member associated with the member approval object.
     */
    public MemberApprovalCgBuilder member(MemberInterfaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("member", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the member role.
     */
    public MemberApprovalCgBuilder memberRoleId() {
        return $_field("memberRoleId");
    }

    /**
     * ID of the member role.
     */
    public MemberApprovalCgBuilder memberRoleId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("memberRoleId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * New GitLab::Access level requested for the member.
     */
    public MemberApprovalCgBuilder newAccessLevel(Consumer<AccessLevelCgBuilder> selection) {
        return $_field("newAccessLevel", new AccessLevelCgBuilder(), selection);
    }

    /**
     * New GitLab::Access level requested for the member.
     */
    public MemberApprovalCgBuilder newAccessLevel(AccessLevelCgBuilder selection) {
        return $_field("newAccessLevel", selection);
    }

    /**
     * New GitLab::Access level requested for the member.
     */
    public MemberApprovalCgBuilder newAccessLevel(Consumer<AccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newAccessLevel", new AccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * New GitLab::Access level requested for the member.
     */
    public MemberApprovalCgBuilder newAccessLevel(AccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newAccessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Existing GitLab::Access level for the member.
     */
    public MemberApprovalCgBuilder oldAccessLevel(Consumer<AccessLevelCgBuilder> selection) {
        return $_field("oldAccessLevel", new AccessLevelCgBuilder(), selection);
    }

    /**
     * Existing GitLab::Access level for the member.
     */
    public MemberApprovalCgBuilder oldAccessLevel(AccessLevelCgBuilder selection) {
        return $_field("oldAccessLevel", selection);
    }

    /**
     * Existing GitLab::Access level for the member.
     */
    public MemberApprovalCgBuilder oldAccessLevel(Consumer<AccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oldAccessLevel", new AccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Existing GitLab::Access level for the member.
     */
    public MemberApprovalCgBuilder oldAccessLevel(AccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oldAccessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who requested the member promotion.
     */
    public MemberApprovalCgBuilder requestedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("requestedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who requested the member promotion.
     */
    public MemberApprovalCgBuilder requestedBy(UserCoreCgBuilder selection) {
        return $_field("requestedBy", selection);
    }

    /**
     * User who requested the member promotion.
     */
    public MemberApprovalCgBuilder requestedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who requested the member promotion.
     */
    public MemberApprovalCgBuilder requestedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who reviewed the member promotion.
     */
    public MemberApprovalCgBuilder reviewedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("reviewedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who reviewed the member promotion.
     */
    public MemberApprovalCgBuilder reviewedBy(UserCoreCgBuilder selection) {
        return $_field("reviewedBy", selection);
    }

    /**
     * User who reviewed the member promotion.
     */
    public MemberApprovalCgBuilder reviewedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reviewedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who reviewed the member promotion.
     */
    public MemberApprovalCgBuilder reviewedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reviewedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status for the member approval request (approved, denied, pending).
     */
    public MemberApprovalCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status for the member approval request (approved, denied, pending).
     */
    public MemberApprovalCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the member approval was last updated.
     */
    public MemberApprovalCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the member approval was last updated.
     */
    public MemberApprovalCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the member approval object.
     */
    public MemberApprovalCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that is associated with the member approval object.
     */
    public MemberApprovalCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User that is associated with the member approval object.
     */
    public MemberApprovalCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that is associated with the member approval object.
     */
    public MemberApprovalCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Multiple approvers action
 */
public class PolicyApproversTypeCgBuilder extends CgTypeBuilder<PolicyApproversTypeCgBuilder> {

    public PolicyApproversTypeCgBuilder() {
        super("PolicyApproversType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyApproversTypeCgBuilder $_addAllFields() {
        $_field("roles");
        return this;
    }

    /**
     * All potential approvers of the group type, including groups inaccessible to the user.
     */
    public PolicyApproversTypeCgBuilder allGroups(Consumer<PolicyApprovalGroupCgBuilder> selection) {
        return $_field("allGroups", new PolicyApprovalGroupCgBuilder(), selection);
    }

    /**
     * All potential approvers of the group type, including groups inaccessible to the user.
     */
    public PolicyApproversTypeCgBuilder allGroups(PolicyApprovalGroupCgBuilder selection) {
        return $_field("allGroups", selection);
    }

    /**
     * All potential approvers of the group type, including groups inaccessible to the user.
     */
    public PolicyApproversTypeCgBuilder allGroups(Consumer<PolicyApprovalGroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allGroups", new PolicyApprovalGroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All potential approvers of the group type, including groups inaccessible to the user.
     */
    public PolicyApproversTypeCgBuilder allGroups(PolicyApprovalGroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allGroups", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the custom role type. Users belonging to these role(s) alone will be approvers.
     */
    public PolicyApproversTypeCgBuilder customRoles(Consumer<MemberRoleCgBuilder> selection) {
        return $_field("customRoles", new MemberRoleCgBuilder(), selection);
    }

    /**
     * Approvers of the custom role type. Users belonging to these role(s) alone will be approvers.
     */
    public PolicyApproversTypeCgBuilder customRoles(MemberRoleCgBuilder selection) {
        return $_field("customRoles", selection);
    }

    /**
     * Approvers of the custom role type. Users belonging to these role(s) alone will be approvers.
     */
    public PolicyApproversTypeCgBuilder customRoles(Consumer<MemberRoleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customRoles", new MemberRoleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the custom role type. Users belonging to these role(s) alone will be approvers.
     */
    public PolicyApproversTypeCgBuilder customRoles(MemberRoleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customRoles", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the role type. Users belonging to these role(s) alone will be approvers.
     */
    public PolicyApproversTypeCgBuilder roles() {
        return $_field("roles");
    }

    /**
     * Approvers of the role type. Users belonging to these role(s) alone will be approvers.
     */
    public PolicyApproversTypeCgBuilder roles(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("roles", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the user type.
     */
    public PolicyApproversTypeCgBuilder users(Consumer<UserCoreCgBuilder> selection) {
        return $_field("users", new UserCoreCgBuilder(), selection);
    }

    /**
     * Approvers of the user type.
     */
    public PolicyApproversTypeCgBuilder users(UserCoreCgBuilder selection) {
        return $_field("users", selection);
    }

    /**
     * Approvers of the user type.
     */
    public PolicyApproversTypeCgBuilder users(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("users", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the user type.
     */
    public PolicyApproversTypeCgBuilder users(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("users", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

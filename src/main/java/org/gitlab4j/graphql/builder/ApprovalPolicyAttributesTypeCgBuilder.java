package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents policy fields related to the approval policy.
 */
public class ApprovalPolicyAttributesTypeCgBuilder extends CgTypeBuilder<ApprovalPolicyAttributesTypeCgBuilder> {

    public ApprovalPolicyAttributesTypeCgBuilder() {
        super("ApprovalPolicyAttributesType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ApprovalPolicyAttributesTypeCgBuilder $_addAllFields() {
        $_field("enforcementType");
        $_field("roleApprovers");
        return this;
    }

    /**
     * Multiple approvers action.
     */
    public ApprovalPolicyAttributesTypeCgBuilder actionApprovers(Consumer<PolicyApproversTypeCgBuilder> selection) {
        return $_field("actionApprovers", new PolicyApproversTypeCgBuilder(), selection);
    }

    /**
     * Multiple approvers action.
     */
    public ApprovalPolicyAttributesTypeCgBuilder actionApprovers(PolicyApproversTypeCgBuilder selection) {
        return $_field("actionApprovers", selection);
    }

    /**
     * Multiple approvers action.
     */
    public ApprovalPolicyAttributesTypeCgBuilder actionApprovers(Consumer<PolicyApproversTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actionApprovers", new PolicyApproversTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Multiple approvers action.
     */
    public ApprovalPolicyAttributesTypeCgBuilder actionApprovers(PolicyApproversTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actionApprovers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All potential approvers of the group type, including groups inaccessible to the user.
     */
    public ApprovalPolicyAttributesTypeCgBuilder allGroupApprovers(Consumer<PolicyApprovalGroupCgBuilder> selection) {
        return $_field("allGroupApprovers", new PolicyApprovalGroupCgBuilder(), selection);
    }

    /**
     * All potential approvers of the group type, including groups inaccessible to the user.
     */
    public ApprovalPolicyAttributesTypeCgBuilder allGroupApprovers(PolicyApprovalGroupCgBuilder selection) {
        return $_field("allGroupApprovers", selection);
    }

    /**
     * All potential approvers of the group type, including groups inaccessible to the user.
     */
    public ApprovalPolicyAttributesTypeCgBuilder allGroupApprovers(Consumer<PolicyApprovalGroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allGroupApprovers", new PolicyApprovalGroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All potential approvers of the group type, including groups inaccessible to the user.
     */
    public ApprovalPolicyAttributesTypeCgBuilder allGroupApprovers(PolicyApprovalGroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allGroupApprovers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the custom role type. Users belonging to these role(s) alone will be approvers.
     */
    public ApprovalPolicyAttributesTypeCgBuilder customRoles(Consumer<MemberRoleCgBuilder> selection) {
        return $_field("customRoles", new MemberRoleCgBuilder(), selection);
    }

    /**
     * Approvers of the custom role type. Users belonging to these role(s) alone will be approvers.
     */
    public ApprovalPolicyAttributesTypeCgBuilder customRoles(MemberRoleCgBuilder selection) {
        return $_field("customRoles", selection);
    }

    /**
     * Approvers of the custom role type. Users belonging to these role(s) alone will be approvers.
     */
    public ApprovalPolicyAttributesTypeCgBuilder customRoles(Consumer<MemberRoleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customRoles", new MemberRoleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the custom role type. Users belonging to these role(s) alone will be approvers.
     */
    public ApprovalPolicyAttributesTypeCgBuilder customRoles(MemberRoleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customRoles", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All deprecated properties in the policy. Introduced in GitLab 16.10: Status: Experiment.
     */
    public ApprovalPolicyAttributesTypeCgBuilder deprecatedProperties() {
        return $_field("deprecatedProperties");
    }

    /**
     * All deprecated properties in the policy. Introduced in GitLab 16.10: Status: Experiment.
     */
    public ApprovalPolicyAttributesTypeCgBuilder deprecatedProperties(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deprecatedProperties", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Enforcement type of the policy. Can be "enforce" or "warn".
     */
    public ApprovalPolicyAttributesTypeCgBuilder enforcementType() {
        return $_field("enforcementType");
    }

    /**
     * Enforcement type of the policy. Can be "enforce" or "warn".
     */
    public ApprovalPolicyAttributesTypeCgBuilder enforcementType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enforcementType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the role type. Users belonging to these role(s) alone will be approvers.
     */
    public ApprovalPolicyAttributesTypeCgBuilder roleApprovers() {
        return $_field("roleApprovers");
    }

    /**
     * Approvers of the role type. Users belonging to these role(s) alone will be approvers.
     */
    public ApprovalPolicyAttributesTypeCgBuilder roleApprovers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("roleApprovers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public ApprovalPolicyAttributesTypeCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public ApprovalPolicyAttributesTypeCgBuilder source(SecurityPolicySourceCgBuilder selection) {
        return $_field("source", selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public ApprovalPolicyAttributesTypeCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public ApprovalPolicyAttributesTypeCgBuilder source(SecurityPolicySourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the user type.
     */
    public ApprovalPolicyAttributesTypeCgBuilder userApprovers(Consumer<UserCoreCgBuilder> selection) {
        return $_field("userApprovers", new UserCoreCgBuilder(), selection);
    }

    /**
     * Approvers of the user type.
     */
    public ApprovalPolicyAttributesTypeCgBuilder userApprovers(UserCoreCgBuilder selection) {
        return $_field("userApprovers", selection);
    }

    /**
     * Approvers of the user type.
     */
    public ApprovalPolicyAttributesTypeCgBuilder userApprovers(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userApprovers", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the user type.
     */
    public ApprovalPolicyAttributesTypeCgBuilder userApprovers(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userApprovers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

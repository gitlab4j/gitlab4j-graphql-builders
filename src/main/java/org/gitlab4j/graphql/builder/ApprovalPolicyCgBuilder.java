package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the approval policy
 */
public class ApprovalPolicyCgBuilder extends CgTypeBuilder<ApprovalPolicyCgBuilder> {

    public ApprovalPolicyCgBuilder() {
        super("ApprovalPolicy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ApprovalPolicyCgBuilder $_addAllFields() {
        $_field("description");
        $_field("editPath");
        $_field("enabled");
        $_field("enforcementType");
        $_field("name");
        $_field("roleApprovers");
        $_field("updatedAt");
        $_field("yaml");
        return this;
    }

    /**
     * Multiple approvers action.
     */
    public ApprovalPolicyCgBuilder actionApprovers(Consumer<PolicyApproversTypeCgBuilder> selection) {
        return $_field("actionApprovers", new PolicyApproversTypeCgBuilder(), selection);
    }

    /**
     * Multiple approvers action.
     */
    public ApprovalPolicyCgBuilder actionApprovers(PolicyApproversTypeCgBuilder selection) {
        return $_field("actionApprovers", selection);
    }

    /**
     * Multiple approvers action.
     */
    public ApprovalPolicyCgBuilder actionApprovers(Consumer<PolicyApproversTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actionApprovers", new PolicyApproversTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Multiple approvers action.
     */
    public ApprovalPolicyCgBuilder actionApprovers(PolicyApproversTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actionApprovers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All potential approvers of the group type, including groups inaccessible to the user.
     */
    public ApprovalPolicyCgBuilder allGroupApprovers(Consumer<PolicyApprovalGroupCgBuilder> selection) {
        return $_field("allGroupApprovers", new PolicyApprovalGroupCgBuilder(), selection);
    }

    /**
     * All potential approvers of the group type, including groups inaccessible to the user.
     */
    public ApprovalPolicyCgBuilder allGroupApprovers(PolicyApprovalGroupCgBuilder selection) {
        return $_field("allGroupApprovers", selection);
    }

    /**
     * All potential approvers of the group type, including groups inaccessible to the user.
     */
    public ApprovalPolicyCgBuilder allGroupApprovers(Consumer<PolicyApprovalGroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allGroupApprovers", new PolicyApprovalGroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All potential approvers of the group type, including groups inaccessible to the user.
     */
    public ApprovalPolicyCgBuilder allGroupApprovers(PolicyApprovalGroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allGroupApprovers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the policy comes from a centralized security policy group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ApprovalPolicyCgBuilder csp() {
        return $_field("csp");
    }

    /**
     * Indicates whether the policy comes from a centralized security policy group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ApprovalPolicyCgBuilder csp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("csp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the custom role type. Users belonging to these role(s) alone will be approvers.
     */
    public ApprovalPolicyCgBuilder customRoles(Consumer<MemberRoleCgBuilder> selection) {
        return $_field("customRoles", new MemberRoleCgBuilder(), selection);
    }

    /**
     * Approvers of the custom role type. Users belonging to these role(s) alone will be approvers.
     */
    public ApprovalPolicyCgBuilder customRoles(MemberRoleCgBuilder selection) {
        return $_field("customRoles", selection);
    }

    /**
     * Approvers of the custom role type. Users belonging to these role(s) alone will be approvers.
     */
    public ApprovalPolicyCgBuilder customRoles(Consumer<MemberRoleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customRoles", new MemberRoleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the custom role type. Users belonging to these role(s) alone will be approvers.
     */
    public ApprovalPolicyCgBuilder customRoles(MemberRoleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customRoles", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All deprecated properties in the policy. Introduced in GitLab 16.10: Status: Experiment.
     */
    public ApprovalPolicyCgBuilder deprecatedProperties() {
        return $_field("deprecatedProperties");
    }

    /**
     * All deprecated properties in the policy. Introduced in GitLab 16.10: Status: Experiment.
     */
    public ApprovalPolicyCgBuilder deprecatedProperties(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deprecatedProperties", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the policy.
     */
    public ApprovalPolicyCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the policy.
     */
    public ApprovalPolicyCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of policy edit page.
     */
    public ApprovalPolicyCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * URL of policy edit page.
     */
    public ApprovalPolicyCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the policy is enabled.
     */
    public ApprovalPolicyCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the policy is enabled.
     */
    public ApprovalPolicyCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Enforcement type of the policy. Can be "enforce" or "warn".
     */
    public ApprovalPolicyCgBuilder enforcementType() {
        return $_field("enforcementType");
    }

    /**
     * Enforcement type of the policy. Can be "enforce" or "warn".
     */
    public ApprovalPolicyCgBuilder enforcementType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enforcementType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy. Returns null if the policy has not been synced to the database yet. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ApprovalPolicyCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the policy. Returns null if the policy has not been synced to the database yet. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ApprovalPolicyCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the policy.
     */
    public ApprovalPolicyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the policy.
     */
    public ApprovalPolicyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy configuration the policy belongs to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ApprovalPolicyCgBuilder policyConfigurationId() {
        return $_field("policyConfigurationId");
    }

    /**
     * ID of the policy configuration the policy belongs to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ApprovalPolicyCgBuilder policyConfigurationId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyConfigurationId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy.
     */
    public ApprovalPolicyCgBuilder policyScope(Consumer<PolicyScopeCgBuilder> selection) {
        return $_field("policyScope", new PolicyScopeCgBuilder(), selection);
    }

    /**
     * Scope of the policy.
     */
    public ApprovalPolicyCgBuilder policyScope(PolicyScopeCgBuilder selection) {
        return $_field("policyScope", selection);
    }

    /**
     * Scope of the policy.
     */
    public ApprovalPolicyCgBuilder policyScope(Consumer<PolicyScopeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyScope", new PolicyScopeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy.
     */
    public ApprovalPolicyCgBuilder policyScope(PolicyScopeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyScope", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the role type. Users belonging to these role(s) alone will be approvers.
     */
    public ApprovalPolicyCgBuilder roleApprovers() {
        return $_field("roleApprovers");
    }

    /**
     * Approvers of the role type. Users belonging to these role(s) alone will be approvers.
     */
    public ApprovalPolicyCgBuilder roleApprovers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("roleApprovers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public ApprovalPolicyCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public ApprovalPolicyCgBuilder source(SecurityPolicySourceCgBuilder selection) {
        return $_field("source", selection);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public ApprovalPolicyCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the policy. Its fields depend on the source type.
     */
    public ApprovalPolicyCgBuilder source(SecurityPolicySourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the policy YAML was last updated.
     */
    public ApprovalPolicyCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the policy YAML was last updated.
     */
    public ApprovalPolicyCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the user type.
     */
    public ApprovalPolicyCgBuilder userApprovers(Consumer<UserCoreCgBuilder> selection) {
        return $_field("userApprovers", new UserCoreCgBuilder(), selection);
    }

    /**
     * Approvers of the user type.
     */
    public ApprovalPolicyCgBuilder userApprovers(UserCoreCgBuilder selection) {
        return $_field("userApprovers", selection);
    }

    /**
     * Approvers of the user type.
     */
    public ApprovalPolicyCgBuilder userApprovers(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userApprovers", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approvers of the user type.
     */
    public ApprovalPolicyCgBuilder userApprovers(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userApprovers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * YAML definition of the policy.
     */
    public ApprovalPolicyCgBuilder yaml() {
        return $_field("yaml");
    }

    /**
     * YAML definition of the policy.
     */
    public ApprovalPolicyCgBuilder yaml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("yaml", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Which group, user, or role is allowed to approve deployments to the environment.
 */
public class ProtectedEnvironmentApprovalRuleForSummaryCgBuilder extends CgTypeBuilder<ProtectedEnvironmentApprovalRuleForSummaryCgBuilder> {

    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder() {
        super("ProtectedEnvironmentApprovalRuleForSummary");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder $_addAllFields() {
        $_field("approvedCount");
        $_field("canApprove");
        $_field("pendingApprovalCount");
        $_field("requiredApprovals");
        $_field("status");
        return this;
    }

    /**
     * Role details. Present if it's role specific access control.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder accessLevel(Consumer<AccessLevelCgBuilder> selection) {
        return $_field("accessLevel", new AccessLevelCgBuilder(), selection);
    }

    /**
     * Role details. Present if it's role specific access control.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder accessLevel(AccessLevelCgBuilder selection) {
        return $_field("accessLevel", selection);
    }

    /**
     * Role details. Present if it's role specific access control.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder accessLevel(Consumer<AccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", new AccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Role details. Present if it's role specific access control.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder accessLevel(AccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current approvals of the deployment.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder approvals(Consumer<DeploymentApprovalCgBuilder> selection) {
        return $_field("approvals", new DeploymentApprovalCgBuilder(), selection);
    }

    /**
     * Current approvals of the deployment.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder approvals(DeploymentApprovalCgBuilder selection) {
        return $_field("approvals", selection);
    }

    /**
     * Current approvals of the deployment.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder approvals(Consumer<DeploymentApprovalCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvals", new DeploymentApprovalCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current approvals of the deployment.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder approvals(DeploymentApprovalCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvals", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approved count.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder approvedCount() {
        return $_field("approvedCount");
    }

    /**
     * Approved count.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder approvedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether a user is authorized to approve.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder canApprove() {
        return $_field("canApprove");
    }

    /**
     * Indicates whether a user is authorized to approve.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder canApprove(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canApprove", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group details. Present if it's group specific access control.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group details. Present if it's group specific access control.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group details. Present if it's group specific access control.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group details. Present if it's group specific access control.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pending approval count.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder pendingApprovalCount() {
        return $_field("pendingApprovalCount");
    }

    /**
     * Pending approval count.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder pendingApprovalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pendingApprovalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of required approvals.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder requiredApprovals() {
        return $_field("requiredApprovals");
    }

    /**
     * Number of required approvals.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder requiredApprovals(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requiredApprovals", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the approval summary.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the approval summary.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User details. Present if it's user specific access control.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User details. Present if it's user specific access control.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User details. Present if it's user specific access control.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User details. Present if it's user specific access control.
     */
    public ProtectedEnvironmentApprovalRuleForSummaryCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

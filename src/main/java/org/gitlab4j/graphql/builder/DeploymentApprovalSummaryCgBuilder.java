package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Approval summary of the deployment.
 */
public class DeploymentApprovalSummaryCgBuilder extends CgTypeBuilder<DeploymentApprovalSummaryCgBuilder> {

    public DeploymentApprovalSummaryCgBuilder() {
        super("DeploymentApprovalSummary");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DeploymentApprovalSummaryCgBuilder $_addAllFields() {
        $_field("status");
        $_field("totalPendingApprovalCount");
        $_field("totalRequiredApprovals");
        return this;
    }

    /**
     * Approval Rules for the deployment.
     */
    public DeploymentApprovalSummaryCgBuilder rules(Consumer<ProtectedEnvironmentApprovalRuleForSummaryCgBuilder> selection) {
        return $_field("rules", new ProtectedEnvironmentApprovalRuleForSummaryCgBuilder(), selection);
    }

    /**
     * Approval Rules for the deployment.
     */
    public DeploymentApprovalSummaryCgBuilder rules(ProtectedEnvironmentApprovalRuleForSummaryCgBuilder selection) {
        return $_field("rules", selection);
    }

    /**
     * Approval Rules for the deployment.
     */
    public DeploymentApprovalSummaryCgBuilder rules(Consumer<ProtectedEnvironmentApprovalRuleForSummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rules", new ProtectedEnvironmentApprovalRuleForSummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approval Rules for the deployment.
     */
    public DeploymentApprovalSummaryCgBuilder rules(ProtectedEnvironmentApprovalRuleForSummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rules", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the approvals.
     */
    public DeploymentApprovalSummaryCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the approvals.
     */
    public DeploymentApprovalSummaryCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total pending approval count.
     */
    public DeploymentApprovalSummaryCgBuilder totalPendingApprovalCount() {
        return $_field("totalPendingApprovalCount");
    }

    /**
     * Total pending approval count.
     */
    public DeploymentApprovalSummaryCgBuilder totalPendingApprovalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalPendingApprovalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of required approvals.
     */
    public DeploymentApprovalSummaryCgBuilder totalRequiredApprovals() {
        return $_field("totalRequiredApprovals");
    }

    /**
     * Total number of required approvals.
     */
    public DeploymentApprovalSummaryCgBuilder totalRequiredApprovals(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalRequiredApprovals", new CgFieldBuilder.WithoutArgs(), options);
    }
}

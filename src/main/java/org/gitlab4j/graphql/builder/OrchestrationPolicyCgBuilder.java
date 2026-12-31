package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class OrchestrationPolicyCgBuilder extends CgTypeBuilder<OrchestrationPolicyCgBuilder> {

    public OrchestrationPolicyCgBuilder() {
        super("OrchestrationPolicy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrchestrationPolicyCgBuilder $_addAllFields() {
        $_field("description");
        $_field("editPath");
        $_field("enabled");
        $_field("name");
        $_field("updatedAt");
        $_field("yaml");
        return this;
    }

    /**
     * Indicates whether the policy comes from a centralized security policy group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public OrchestrationPolicyCgBuilder csp() {
        return $_field("csp");
    }

    /**
     * Indicates whether the policy comes from a centralized security policy group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public OrchestrationPolicyCgBuilder csp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("csp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the policy.
     */
    public OrchestrationPolicyCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the policy.
     */
    public OrchestrationPolicyCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of policy edit page.
     */
    public OrchestrationPolicyCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * URL of policy edit page.
     */
    public OrchestrationPolicyCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the policy is enabled.
     */
    public OrchestrationPolicyCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the policy is enabled.
     */
    public OrchestrationPolicyCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy. Returns null if the policy has not been synced to the database yet. Introduced in GitLab 18.11: Status: Experiment.
     */
    public OrchestrationPolicyCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the policy. Returns null if the policy has not been synced to the database yet. Introduced in GitLab 18.11: Status: Experiment.
     */
    public OrchestrationPolicyCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the policy.
     */
    public OrchestrationPolicyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the policy.
     */
    public OrchestrationPolicyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy configuration the policy belongs to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public OrchestrationPolicyCgBuilder policyConfigurationId() {
        return $_field("policyConfigurationId");
    }

    /**
     * ID of the policy configuration the policy belongs to. Introduced in GitLab 18.11: Status: Experiment.
     */
    public OrchestrationPolicyCgBuilder policyConfigurationId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyConfigurationId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy.
     */
    public OrchestrationPolicyCgBuilder policyScope(Consumer<PolicyScopeCgBuilder> selection) {
        return $_field("policyScope", new PolicyScopeCgBuilder(), selection);
    }

    /**
     * Scope of the policy.
     */
    public OrchestrationPolicyCgBuilder policyScope(PolicyScopeCgBuilder selection) {
        return $_field("policyScope", selection);
    }

    /**
     * Scope of the policy.
     */
    public OrchestrationPolicyCgBuilder policyScope(Consumer<PolicyScopeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyScope", new PolicyScopeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope of the policy.
     */
    public OrchestrationPolicyCgBuilder policyScope(PolicyScopeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyScope", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the policy YAML was last updated.
     */
    public OrchestrationPolicyCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the policy YAML was last updated.
     */
    public OrchestrationPolicyCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * YAML definition of the policy.
     */
    public OrchestrationPolicyCgBuilder yaml() {
        return $_field("yaml");
    }

    /**
     * YAML definition of the policy.
     */
    public OrchestrationPolicyCgBuilder yaml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("yaml", new CgFieldBuilder.WithoutArgs(), options);
    }

    public OrchestrationPolicyCgBuilder $_onApprovalPolicy(Consumer<ApprovalPolicyCgBuilder> selection) {
        return $_on(new ApprovalPolicyCgBuilder(), selection);
    }

    public OrchestrationPolicyCgBuilder $_onApprovalPolicy(ApprovalPolicyCgBuilder selection) {
        return $_on(selection);
    }

    public OrchestrationPolicyCgBuilder $_onPipelineExecutionPolicy(Consumer<PipelineExecutionPolicyCgBuilder> selection) {
        return $_on(new PipelineExecutionPolicyCgBuilder(), selection);
    }

    public OrchestrationPolicyCgBuilder $_onPipelineExecutionPolicy(PipelineExecutionPolicyCgBuilder selection) {
        return $_on(selection);
    }

    public OrchestrationPolicyCgBuilder $_onPipelineExecutionSchedulePolicy(Consumer<PipelineExecutionSchedulePolicyCgBuilder> selection) {
        return $_on(new PipelineExecutionSchedulePolicyCgBuilder(), selection);
    }

    public OrchestrationPolicyCgBuilder $_onPipelineExecutionSchedulePolicy(PipelineExecutionSchedulePolicyCgBuilder selection) {
        return $_on(selection);
    }

    public OrchestrationPolicyCgBuilder $_onScanExecutionPolicy(Consumer<ScanExecutionPolicyCgBuilder> selection) {
        return $_on(new ScanExecutionPolicyCgBuilder(), selection);
    }

    public OrchestrationPolicyCgBuilder $_onScanExecutionPolicy(ScanExecutionPolicyCgBuilder selection) {
        return $_on(selection);
    }

    public OrchestrationPolicyCgBuilder $_onScanResultPolicy(Consumer<ScanResultPolicyCgBuilder> selection) {
        return $_on(new ScanResultPolicyCgBuilder(), selection);
    }

    public OrchestrationPolicyCgBuilder $_onScanResultPolicy(ScanResultPolicyCgBuilder selection) {
        return $_on(selection);
    }

    public OrchestrationPolicyCgBuilder $_onSecurityPolicyType(Consumer<SecurityPolicyTypeCgBuilder> selection) {
        return $_on(new SecurityPolicyTypeCgBuilder(), selection);
    }

    public OrchestrationPolicyCgBuilder $_onSecurityPolicyType(SecurityPolicyTypeCgBuilder selection) {
        return $_on(selection);
    }

    public OrchestrationPolicyCgBuilder $_onVulnerabilityManagementPolicy(Consumer<VulnerabilityManagementPolicyCgBuilder> selection) {
        return $_on(new VulnerabilityManagementPolicyCgBuilder(), selection);
    }

    public OrchestrationPolicyCgBuilder $_onVulnerabilityManagementPolicy(VulnerabilityManagementPolicyCgBuilder selection) {
        return $_on(selection);
    }
}

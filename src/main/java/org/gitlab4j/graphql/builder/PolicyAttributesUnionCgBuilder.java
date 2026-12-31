package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents specific policy types. Its fields depend on the policy type.
 */
public class PolicyAttributesUnionCgBuilder extends CgTypeBuilder<PolicyAttributesUnionCgBuilder> {

    public PolicyAttributesUnionCgBuilder() {
        super("PolicyAttributesUnion");
    }

    public PolicyAttributesUnionCgBuilder $_onApprovalPolicyAttributesType(Consumer<ApprovalPolicyAttributesTypeCgBuilder> selection) {
        return $_on(new ApprovalPolicyAttributesTypeCgBuilder(), selection);
    }

    public PolicyAttributesUnionCgBuilder $_onApprovalPolicyAttributesType(ApprovalPolicyAttributesTypeCgBuilder selection) {
        return $_on(selection);
    }

    public PolicyAttributesUnionCgBuilder $_onDependencyFirewallPolicyAttributesType(Consumer<DependencyFirewallPolicyAttributesTypeCgBuilder> selection) {
        return $_on(new DependencyFirewallPolicyAttributesTypeCgBuilder(), selection);
    }

    public PolicyAttributesUnionCgBuilder $_onDependencyFirewallPolicyAttributesType(DependencyFirewallPolicyAttributesTypeCgBuilder selection) {
        return $_on(selection);
    }

    public PolicyAttributesUnionCgBuilder $_onPipelineExecutionPolicyAttributesType(Consumer<PipelineExecutionPolicyAttributesTypeCgBuilder> selection) {
        return $_on(new PipelineExecutionPolicyAttributesTypeCgBuilder(), selection);
    }

    public PolicyAttributesUnionCgBuilder $_onPipelineExecutionPolicyAttributesType(PipelineExecutionPolicyAttributesTypeCgBuilder selection) {
        return $_on(selection);
    }

    public PolicyAttributesUnionCgBuilder $_onPipelineExecutionScheduledPolicyAttributesType(Consumer<PipelineExecutionScheduledPolicyAttributesTypeCgBuilder> selection) {
        return $_on(new PipelineExecutionScheduledPolicyAttributesTypeCgBuilder(), selection);
    }

    public PolicyAttributesUnionCgBuilder $_onPipelineExecutionScheduledPolicyAttributesType(PipelineExecutionScheduledPolicyAttributesTypeCgBuilder selection) {
        return $_on(selection);
    }

    public PolicyAttributesUnionCgBuilder $_onScanExecutionPolicyAttributesType(Consumer<ScanExecutionPolicyAttributesTypeCgBuilder> selection) {
        return $_on(new ScanExecutionPolicyAttributesTypeCgBuilder(), selection);
    }

    public PolicyAttributesUnionCgBuilder $_onScanExecutionPolicyAttributesType(ScanExecutionPolicyAttributesTypeCgBuilder selection) {
        return $_on(selection);
    }

    public PolicyAttributesUnionCgBuilder $_onVulnerabilityManagementPolicyAttributesType(Consumer<VulnerabilityManagementPolicyAttributesTypeCgBuilder> selection) {
        return $_on(new VulnerabilityManagementPolicyAttributesTypeCgBuilder(), selection);
    }

    public PolicyAttributesUnionCgBuilder $_onVulnerabilityManagementPolicyAttributesType(VulnerabilityManagementPolicyAttributesTypeCgBuilder selection) {
        return $_on(selection);
    }
}

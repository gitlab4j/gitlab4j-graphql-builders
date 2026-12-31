package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the details of merge request approval policy violations.
 */
public class PolicyViolationDetailsCgBuilder extends CgTypeBuilder<PolicyViolationDetailsCgBuilder> {

    public PolicyViolationDetailsCgBuilder() {
        super("PolicyViolationDetails");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyViolationDetailsCgBuilder $_addAllFields() {
        $_field("violationsCount");
        return this;
    }

    /**
     * Represents the violations of `any_merge_request` rules.
     */
    public PolicyViolationDetailsCgBuilder anyMergeRequest(Consumer<PolicyAnyMergeRequestViolationCgBuilder> selection) {
        return $_field("anyMergeRequest", new PolicyAnyMergeRequestViolationCgBuilder(), selection);
    }

    /**
     * Represents the violations of `any_merge_request` rules.
     */
    public PolicyViolationDetailsCgBuilder anyMergeRequest(PolicyAnyMergeRequestViolationCgBuilder selection) {
        return $_field("anyMergeRequest", selection);
    }

    /**
     * Represents the violations of `any_merge_request` rules.
     */
    public PolicyViolationDetailsCgBuilder anyMergeRequest(Consumer<PolicyAnyMergeRequestViolationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("anyMergeRequest", new PolicyAnyMergeRequestViolationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the violations of `any_merge_request` rules.
     */
    public PolicyViolationDetailsCgBuilder anyMergeRequest(PolicyAnyMergeRequestViolationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("anyMergeRequest", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the pipelines used for comparison in the policy evaluation.
     */
    public PolicyViolationDetailsCgBuilder comparisonPipelines(Consumer<PolicyComparisonPipelineCgBuilder> selection) {
        return $_field("comparisonPipelines", new PolicyComparisonPipelineCgBuilder(), selection);
    }

    /**
     * Represents the pipelines used for comparison in the policy evaluation.
     */
    public PolicyViolationDetailsCgBuilder comparisonPipelines(PolicyComparisonPipelineCgBuilder selection) {
        return $_field("comparisonPipelines", selection);
    }

    /**
     * Represents the pipelines used for comparison in the policy evaluation.
     */
    public PolicyViolationDetailsCgBuilder comparisonPipelines(Consumer<PolicyComparisonPipelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("comparisonPipelines", new PolicyComparisonPipelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the pipelines used for comparison in the policy evaluation.
     */
    public PolicyViolationDetailsCgBuilder comparisonPipelines(PolicyComparisonPipelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("comparisonPipelines", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the policy errors.
     */
    public PolicyViolationDetailsCgBuilder errors(Consumer<PolicyErrorCgBuilder> selection) {
        return $_field("errors", new PolicyErrorCgBuilder(), selection);
    }

    /**
     * Represents the policy errors.
     */
    public PolicyViolationDetailsCgBuilder errors(PolicyErrorCgBuilder selection) {
        return $_field("errors", selection);
    }

    /**
     * Represents the policy errors.
     */
    public PolicyViolationDetailsCgBuilder errors(Consumer<PolicyErrorCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new PolicyErrorCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the policy errors.
     */
    public PolicyViolationDetailsCgBuilder errors(PolicyErrorCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the violations of `license_scanning` rules.
     */
    public PolicyViolationDetailsCgBuilder licenseScanning(Consumer<PolicyLicenseScanningViolationCgBuilder> selection) {
        return $_field("licenseScanning", new PolicyLicenseScanningViolationCgBuilder(), selection);
    }

    /**
     * Represents the violations of `license_scanning` rules.
     */
    public PolicyViolationDetailsCgBuilder licenseScanning(PolicyLicenseScanningViolationCgBuilder selection) {
        return $_field("licenseScanning", selection);
    }

    /**
     * Represents the violations of `license_scanning` rules.
     */
    public PolicyViolationDetailsCgBuilder licenseScanning(Consumer<PolicyLicenseScanningViolationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licenseScanning", new PolicyLicenseScanningViolationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the violations of `license_scanning` rules.
     */
    public PolicyViolationDetailsCgBuilder licenseScanning(PolicyLicenseScanningViolationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licenseScanning", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the newly detected violations of `scan_finding` rules.
     */
    public PolicyViolationDetailsCgBuilder newScanFinding(Consumer<PolicyScanFindingViolationCgBuilder> selection) {
        return $_field("newScanFinding", new PolicyScanFindingViolationCgBuilder(), selection);
    }

    /**
     * Represents the newly detected violations of `scan_finding` rules.
     */
    public PolicyViolationDetailsCgBuilder newScanFinding(PolicyScanFindingViolationCgBuilder selection) {
        return $_field("newScanFinding", selection);
    }

    /**
     * Represents the newly detected violations of `scan_finding` rules.
     */
    public PolicyViolationDetailsCgBuilder newScanFinding(Consumer<PolicyScanFindingViolationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newScanFinding", new PolicyScanFindingViolationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the newly detected violations of `scan_finding` rules.
     */
    public PolicyViolationDetailsCgBuilder newScanFinding(PolicyScanFindingViolationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newScanFinding", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about policies that were violated.
     */
    public PolicyViolationDetailsCgBuilder policies(Consumer<PolicyViolationInfoCgBuilder> selection) {
        return $_field("policies", new PolicyViolationInfoCgBuilder(), selection);
    }

    /**
     * Information about policies that were violated.
     */
    public PolicyViolationDetailsCgBuilder policies(PolicyViolationInfoCgBuilder selection) {
        return $_field("policies", selection);
    }

    /**
     * Information about policies that were violated.
     */
    public PolicyViolationDetailsCgBuilder policies(Consumer<PolicyViolationInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policies", new PolicyViolationInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about policies that were violated.
     */
    public PolicyViolationDetailsCgBuilder policies(PolicyViolationInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policies", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the violations of `scan_finding` rules for previously existing vulnerabilities.
     */
    public PolicyViolationDetailsCgBuilder previousScanFinding(Consumer<PolicyScanFindingViolationCgBuilder> selection) {
        return $_field("previousScanFinding", new PolicyScanFindingViolationCgBuilder(), selection);
    }

    /**
     * Represents the violations of `scan_finding` rules for previously existing vulnerabilities.
     */
    public PolicyViolationDetailsCgBuilder previousScanFinding(PolicyScanFindingViolationCgBuilder selection) {
        return $_field("previousScanFinding", selection);
    }

    /**
     * Represents the violations of `scan_finding` rules for previously existing vulnerabilities.
     */
    public PolicyViolationDetailsCgBuilder previousScanFinding(Consumer<PolicyScanFindingViolationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("previousScanFinding", new PolicyScanFindingViolationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the violations of `scan_finding` rules for previously existing vulnerabilities.
     */
    public PolicyViolationDetailsCgBuilder previousScanFinding(PolicyScanFindingViolationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("previousScanFinding", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of violations.
     */
    public PolicyViolationDetailsCgBuilder violationsCount() {
        return $_field("violationsCount");
    }

    /**
     * Total count of violations.
     */
    public PolicyViolationDetailsCgBuilder violationsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("violationsCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

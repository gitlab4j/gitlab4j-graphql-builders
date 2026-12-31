package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the scan result policy
 */
public class ApprovalScanResultPolicyCgBuilder extends CgTypeBuilder<ApprovalScanResultPolicyCgBuilder> {

    public ApprovalScanResultPolicyCgBuilder() {
        super("ApprovalScanResultPolicy");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ApprovalScanResultPolicyCgBuilder $_addAllFields() {
        $_field("approvalsRequired");
        $_field("name");
        $_field("reportType");
        return this;
    }

    /**
     * Represents the required approvals defined in the policy.
     */
    public ApprovalScanResultPolicyCgBuilder approvalsRequired() {
        return $_field("approvalsRequired");
    }

    /**
     * Represents the required approvals defined in the policy.
     */
    public ApprovalScanResultPolicyCgBuilder approvalsRequired(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvalsRequired", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the name of the policy.
     */
    public ApprovalScanResultPolicyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Represents the name of the policy.
     */
    public ApprovalScanResultPolicyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the report_type of the approval rule.
     */
    public ApprovalScanResultPolicyCgBuilder reportType() {
        return $_field("reportType");
    }

    /**
     * Represents the report_type of the approval rule.
     */
    public ApprovalScanResultPolicyCgBuilder reportType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportType", new CgFieldBuilder.WithoutArgs(), options);
    }
}

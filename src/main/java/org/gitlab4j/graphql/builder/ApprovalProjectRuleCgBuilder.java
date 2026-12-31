package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes a project approval rule regarding who can approve merge requests.
 */
public class ApprovalProjectRuleCgBuilder extends CgTypeBuilder<ApprovalProjectRuleCgBuilder> {

    public ApprovalProjectRuleCgBuilder() {
        super("ApprovalProjectRule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ApprovalProjectRuleCgBuilder $_addAllFields() {
        $_field("approvalsRequired");
        $_field("coverageMinimumThreshold");
        $_field("id");
        $_field("name");
        $_field("type");
        return this;
    }

    /**
     * Number of required approvals.
     */
    public ApprovalProjectRuleCgBuilder approvalsRequired() {
        return $_field("approvalsRequired");
    }

    /**
     * Number of required approvals.
     */
    public ApprovalProjectRuleCgBuilder approvalsRequired(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvalsRequired", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum code coverage threshold (0-100). Approval is required if coverage falls below the specified threshold.
     */
    public ApprovalProjectRuleCgBuilder coverageMinimumThreshold() {
        return $_field("coverageMinimumThreshold");
    }

    /**
     * Minimum code coverage threshold (0-100). Approval is required if coverage falls below the specified threshold.
     */
    public ApprovalProjectRuleCgBuilder coverageMinimumThreshold(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("coverageMinimumThreshold", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of users eligible to approve merge requests for the approval rule.
     */
    public ApprovalProjectRuleCgBuilder eligibleApprovers(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("eligibleApprovers", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * List of users eligible to approve merge requests for the approval rule.
     */
    public ApprovalProjectRuleCgBuilder eligibleApprovers(UserCoreConnectionCgBuilder selection) {
        return $_field("eligibleApprovers", selection);
    }

    /**
     * List of users eligible to approve merge requests for the approval rule.
     */
    public ApprovalProjectRuleCgBuilder eligibleApprovers(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<EligibleApproversArgs> options) {
        return $_field("eligibleApprovers", new UserCoreConnectionCgBuilder(), selection, new EligibleApproversArgs(), options);
    }

    /**
     * List of users eligible to approve merge requests for the approval rule.
     */
    public ApprovalProjectRuleCgBuilder eligibleApprovers(UserCoreConnectionCgBuilder selection, Consumer<EligibleApproversArgs> options) {
        return $_field("eligibleApprovers", selection, new EligibleApproversArgs(), options);
    }

    /**
     * ID of the rule.
     */
    public ApprovalProjectRuleCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the rule.
     */
    public ApprovalProjectRuleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the rule.
     */
    public ApprovalProjectRuleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the rule.
     */
    public ApprovalProjectRuleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the rule.
     */
    public ApprovalProjectRuleCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the rule.
     */
    public ApprovalProjectRuleCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>eligibleApprovers</code>. The required ones are always parameters of the method.
     */
    public static class EligibleApproversArgs extends CgFieldBuilder<EligibleApproversArgs> {

        public EligibleApproversArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EligibleApproversArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EligibleApproversArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EligibleApproversArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EligibleApproversArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EligibleApproversArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EligibleApproversArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EligibleApproversArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EligibleApproversArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

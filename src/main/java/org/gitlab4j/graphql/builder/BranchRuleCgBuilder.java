package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Branch rules configured for a rule target.
 */
public class BranchRuleCgBuilder extends CgTypeBuilder<BranchRuleCgBuilder> {

    public BranchRuleCgBuilder() {
        super("BranchRule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BranchRuleCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("isDefault");
        $_field("isProtected");
        $_field("matchingBranchesCount");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Merge request approval rules configured for the branch rule.
     */
    public BranchRuleCgBuilder approvalRules(Consumer<ApprovalProjectRuleConnectionCgBuilder> selection) {
        return $_field("approvalRules", new ApprovalProjectRuleConnectionCgBuilder(), selection);
    }

    /**
     * Merge request approval rules configured for the branch rule.
     */
    public BranchRuleCgBuilder approvalRules(ApprovalProjectRuleConnectionCgBuilder selection) {
        return $_field("approvalRules", selection);
    }

    /**
     * Merge request approval rules configured for the branch rule.
     */
    public BranchRuleCgBuilder approvalRules(Consumer<ApprovalProjectRuleConnectionCgBuilder> selection, Consumer<ApprovalRulesArgs> options) {
        return $_field("approvalRules", new ApprovalProjectRuleConnectionCgBuilder(), selection, new ApprovalRulesArgs(), options);
    }

    /**
     * Merge request approval rules configured for the branch rule.
     */
    public BranchRuleCgBuilder approvalRules(ApprovalProjectRuleConnectionCgBuilder selection, Consumer<ApprovalRulesArgs> options) {
        return $_field("approvalRules", selection, new ApprovalRulesArgs(), options);
    }

    /**
     * Branch protections configured for the branch rule.
     */
    public BranchRuleCgBuilder branchProtection(Consumer<BranchProtectionCgBuilder> selection) {
        return $_field("branchProtection", new BranchProtectionCgBuilder(), selection);
    }

    /**
     * Branch protections configured for the branch rule.
     */
    public BranchRuleCgBuilder branchProtection(BranchProtectionCgBuilder selection) {
        return $_field("branchProtection", selection);
    }

    /**
     * Branch protections configured for the branch rule.
     */
    public BranchRuleCgBuilder branchProtection(Consumer<BranchProtectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("branchProtection", new BranchProtectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Branch protections configured for the branch rule.
     */
    public BranchRuleCgBuilder branchProtection(BranchProtectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("branchProtection", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the branch rule was created.
     */
    public BranchRuleCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the branch rule was created.
     */
    public BranchRuleCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * External status checks configured for the branch rule.
     */
    public BranchRuleCgBuilder externalStatusChecks(Consumer<ExternalStatusCheckConnectionCgBuilder> selection) {
        return $_field("externalStatusChecks", new ExternalStatusCheckConnectionCgBuilder(), selection);
    }

    /**
     * External status checks configured for the branch rule.
     */
    public BranchRuleCgBuilder externalStatusChecks(ExternalStatusCheckConnectionCgBuilder selection) {
        return $_field("externalStatusChecks", selection);
    }

    /**
     * External status checks configured for the branch rule.
     */
    public BranchRuleCgBuilder externalStatusChecks(Consumer<ExternalStatusCheckConnectionCgBuilder> selection, Consumer<ExternalStatusChecksArgs> options) {
        return $_field("externalStatusChecks", new ExternalStatusCheckConnectionCgBuilder(), selection, new ExternalStatusChecksArgs(), options);
    }

    /**
     * External status checks configured for the branch rule.
     */
    public BranchRuleCgBuilder externalStatusChecks(ExternalStatusCheckConnectionCgBuilder selection, Consumer<ExternalStatusChecksArgs> options) {
        return $_field("externalStatusChecks", selection, new ExternalStatusChecksArgs(), options);
    }

    /**
     * ID of the branch rule.
     */
    public BranchRuleCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the branch rule.
     */
    public BranchRuleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Check if the branch rule protects the project's default branch.
     */
    public BranchRuleCgBuilder isDefault() {
        return $_field("isDefault");
    }

    /**
     * Check if the branch rule protects the project's default branch.
     */
    public BranchRuleCgBuilder isDefault(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isDefault", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the branch rule was created at the group level. Unlike the equivalent field on `BranchProtection`, this field is readable by every user who can read the branch rule. Introduced in GitLab 19.3: Status: Experiment.
     */
    public BranchRuleCgBuilder isGroupLevel() {
        return $_field("isGroupLevel");
    }

    /**
     * Indicates whether the branch rule was created at the group level. Unlike the equivalent field on `BranchProtection`, this field is readable by every user who can read the branch rule. Introduced in GitLab 19.3: Status: Experiment.
     */
    public BranchRuleCgBuilder isGroupLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isGroupLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Check if the branch rule protects access for the branch.
     */
    public BranchRuleCgBuilder isProtected() {
        return $_field("isProtected");
    }

    /**
     * Check if the branch rule protects access for the branch.
     */
    public BranchRuleCgBuilder isProtected(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isProtected", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of existing branches that match the branch rule.
     */
    public BranchRuleCgBuilder matchingBranchesCount() {
        return $_field("matchingBranchesCount");
    }

    /**
     * Number of existing branches that match the branch rule.
     */
    public BranchRuleCgBuilder matchingBranchesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("matchingBranchesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the branch rule target. Includes wildcards.
     */
    public BranchRuleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the branch rule target. Includes wildcards.
     */
    public BranchRuleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default behavior for squashing in merge requests. Introduced in GitLab 17.9: Status: Experiment.
     */
    public BranchRuleCgBuilder squashOption(Consumer<SquashOptionCgBuilder> selection) {
        return $_field("squashOption", new SquashOptionCgBuilder(), selection);
    }

    /**
     * Default behavior for squashing in merge requests. Introduced in GitLab 17.9: Status: Experiment.
     */
    public BranchRuleCgBuilder squashOption(SquashOptionCgBuilder selection) {
        return $_field("squashOption", selection);
    }

    /**
     * Default behavior for squashing in merge requests. Introduced in GitLab 17.9: Status: Experiment.
     */
    public BranchRuleCgBuilder squashOption(Consumer<SquashOptionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("squashOption", new SquashOptionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default behavior for squashing in merge requests. Introduced in GitLab 17.9: Status: Experiment.
     */
    public BranchRuleCgBuilder squashOption(SquashOptionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("squashOption", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the branch rule was last updated.
     */
    public BranchRuleCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the branch rule was last updated.
     */
    public BranchRuleCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>approvalRules</code>. The required ones are always parameters of the method.
     */
    public static class ApprovalRulesArgs extends CgFieldBuilder<ApprovalRulesArgs> {

        public ApprovalRulesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApprovalRulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApprovalRulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApprovalRulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApprovalRulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApprovalRulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApprovalRulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApprovalRulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApprovalRulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>externalStatusChecks</code>. The required ones are always parameters of the method.
     */
    public static class ExternalStatusChecksArgs extends CgFieldBuilder<ExternalStatusChecksArgs> {

        public ExternalStatusChecksArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExternalStatusChecksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExternalStatusChecksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExternalStatusChecksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExternalStatusChecksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExternalStatusChecksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExternalStatusChecksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExternalStatusChecksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExternalStatusChecksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

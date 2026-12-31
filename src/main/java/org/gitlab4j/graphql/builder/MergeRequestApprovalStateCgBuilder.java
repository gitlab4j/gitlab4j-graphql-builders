package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Information relating to rules that must be satisfied to merge this merge request.
 */
public class MergeRequestApprovalStateCgBuilder extends CgTypeBuilder<MergeRequestApprovalStateCgBuilder> {

    public MergeRequestApprovalStateCgBuilder() {
        super("MergeRequestApprovalState");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestApprovalStateCgBuilder $_addAllFields() {
        $_field("approvalRulesOverwritten");
        return this;
    }

    /**
     * Indicates if the merge request approval rules are overwritten for the merge request.
     */
    public MergeRequestApprovalStateCgBuilder approvalRulesOverwritten() {
        return $_field("approvalRulesOverwritten");
    }

    /**
     * Indicates if the merge request approval rules are overwritten for the merge request.
     */
    public MergeRequestApprovalStateCgBuilder approvalRulesOverwritten(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvalRulesOverwritten", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of approval rules that are associated with the merge request, but invalid.
     */
    public MergeRequestApprovalStateCgBuilder invalidApproversRules(Consumer<ApprovalRuleCgBuilder> selection) {
        return $_field("invalidApproversRules", new ApprovalRuleCgBuilder(), selection);
    }

    /**
     * List of approval rules that are associated with the merge request, but invalid.
     */
    public MergeRequestApprovalStateCgBuilder invalidApproversRules(ApprovalRuleCgBuilder selection) {
        return $_field("invalidApproversRules", selection);
    }

    /**
     * List of approval rules that are associated with the merge request, but invalid.
     */
    public MergeRequestApprovalStateCgBuilder invalidApproversRules(Consumer<ApprovalRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("invalidApproversRules", new ApprovalRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of approval rules that are associated with the merge request, but invalid.
     */
    public MergeRequestApprovalStateCgBuilder invalidApproversRules(ApprovalRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("invalidApproversRules", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of approval rules associated with the merge request.
     */
    public MergeRequestApprovalStateCgBuilder rules(Consumer<ApprovalRuleCgBuilder> selection) {
        return $_field("rules", new ApprovalRuleCgBuilder(), selection);
    }

    /**
     * List of approval rules associated with the merge request.
     */
    public MergeRequestApprovalStateCgBuilder rules(ApprovalRuleCgBuilder selection) {
        return $_field("rules", selection);
    }

    /**
     * List of approval rules associated with the merge request.
     */
    public MergeRequestApprovalStateCgBuilder rules(Consumer<ApprovalRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rules", new ApprovalRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of approval rules associated with the merge request.
     */
    public MergeRequestApprovalStateCgBuilder rules(ApprovalRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rules", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of suggested approvers.
     */
    public MergeRequestApprovalStateCgBuilder suggestedApprovers(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("suggestedApprovers", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * List of suggested approvers.
     */
    public MergeRequestApprovalStateCgBuilder suggestedApprovers(UserCoreConnectionCgBuilder selection) {
        return $_field("suggestedApprovers", selection);
    }

    /**
     * List of suggested approvers.
     */
    public MergeRequestApprovalStateCgBuilder suggestedApprovers(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<SuggestedApproversArgs> options) {
        return $_field("suggestedApprovers", new UserCoreConnectionCgBuilder(), selection, new SuggestedApproversArgs(), options);
    }

    /**
     * List of suggested approvers.
     */
    public MergeRequestApprovalStateCgBuilder suggestedApprovers(UserCoreConnectionCgBuilder selection, Consumer<SuggestedApproversArgs> options) {
        return $_field("suggestedApprovers", selection, new SuggestedApproversArgs(), options);
    }

    /**
     * Arguments of <code>suggestedApprovers</code>. The required ones are always parameters of the method.
     */
    public static class SuggestedApproversArgs extends CgFieldBuilder<SuggestedApproversArgs> {

        public SuggestedApproversArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SuggestedApproversArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SuggestedApproversArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SuggestedApproversArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SuggestedApproversArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SuggestedApproversArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SuggestedApproversArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SuggestedApproversArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SuggestedApproversArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

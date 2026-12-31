package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes a rule for who can approve merge requests.
 */
public class ApprovalRuleCgBuilder extends CgTypeBuilder<ApprovalRuleCgBuilder> {

    public ApprovalRuleCgBuilder() {
        super("ApprovalRule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ApprovalRuleCgBuilder $_addAllFields() {
        $_field("allowMergeWhenInvalid");
        $_field("approvalsRequired");
        $_field("approved");
        $_field("containsHiddenGroups");
        $_field("id");
        $_field("invalid");
        $_field("name");
        $_field("overridden");
        $_field("section");
        $_field("type");
        return this;
    }

    /**
     * Indicates if the rule can be ignored if it is invalid.
     */
    public ApprovalRuleCgBuilder allowMergeWhenInvalid() {
        return $_field("allowMergeWhenInvalid");
    }

    /**
     * Indicates if the rule can be ignored if it is invalid.
     */
    public ApprovalRuleCgBuilder allowMergeWhenInvalid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowMergeWhenInvalid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of required approvals.
     */
    public ApprovalRuleCgBuilder approvalsRequired() {
        return $_field("approvalsRequired");
    }

    /**
     * Number of required approvals.
     */
    public ApprovalRuleCgBuilder approvalsRequired(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvalsRequired", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the rule is satisfied.
     */
    public ApprovalRuleCgBuilder approved() {
        return $_field("approved");
    }

    /**
     * Indicates if the rule is satisfied.
     */
    public ApprovalRuleCgBuilder approved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of users defined in the rule that approved the merge request.
     */
    public ApprovalRuleCgBuilder approvedBy(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("approvedBy", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * List of users defined in the rule that approved the merge request.
     */
    public ApprovalRuleCgBuilder approvedBy(UserCoreConnectionCgBuilder selection) {
        return $_field("approvedBy", selection);
    }

    /**
     * List of users defined in the rule that approved the merge request.
     */
    public ApprovalRuleCgBuilder approvedBy(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<ApprovedByArgs> options) {
        return $_field("approvedBy", new UserCoreConnectionCgBuilder(), selection, new ApprovedByArgs(), options);
    }

    /**
     * List of users defined in the rule that approved the merge request.
     */
    public ApprovalRuleCgBuilder approvedBy(UserCoreConnectionCgBuilder selection, Consumer<ApprovedByArgs> options) {
        return $_field("approvedBy", selection, new ApprovedByArgs(), options);
    }

    /**
     * List of users, defined in the rule, who commented on the merge request.
     */
    public ApprovalRuleCgBuilder commentedBy(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("commentedBy", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * List of users, defined in the rule, who commented on the merge request.
     */
    public ApprovalRuleCgBuilder commentedBy(UserCoreConnectionCgBuilder selection) {
        return $_field("commentedBy", selection);
    }

    /**
     * List of users, defined in the rule, who commented on the merge request.
     */
    public ApprovalRuleCgBuilder commentedBy(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<CommentedByArgs> options) {
        return $_field("commentedBy", new UserCoreConnectionCgBuilder(), selection, new CommentedByArgs(), options);
    }

    /**
     * List of users, defined in the rule, who commented on the merge request.
     */
    public ApprovalRuleCgBuilder commentedBy(UserCoreConnectionCgBuilder selection, Consumer<CommentedByArgs> options) {
        return $_field("commentedBy", selection, new CommentedByArgs(), options);
    }

    /**
     * Indicates if the rule contains approvers from a hidden group.
     */
    public ApprovalRuleCgBuilder containsHiddenGroups() {
        return $_field("containsHiddenGroups");
    }

    /**
     * Indicates if the rule contains approvers from a hidden group.
     */
    public ApprovalRuleCgBuilder containsHiddenGroups(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containsHiddenGroups", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of all users eligible to approve the merge request (defined explicitly and from associated groups).
     */
    public ApprovalRuleCgBuilder eligibleApprovers(Consumer<UserCoreCgBuilder> selection) {
        return $_field("eligibleApprovers", new UserCoreCgBuilder(), selection);
    }

    /**
     * List of all users eligible to approve the merge request (defined explicitly and from associated groups).
     */
    public ApprovalRuleCgBuilder eligibleApprovers(UserCoreCgBuilder selection) {
        return $_field("eligibleApprovers", selection);
    }

    /**
     * List of all users eligible to approve the merge request (defined explicitly and from associated groups).
     */
    public ApprovalRuleCgBuilder eligibleApprovers(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eligibleApprovers", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of all users eligible to approve the merge request (defined explicitly and from associated groups).
     */
    public ApprovalRuleCgBuilder eligibleApprovers(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eligibleApprovers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of groups added as approvers for the rule.
     */
    public ApprovalRuleCgBuilder groups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("groups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * List of groups added as approvers for the rule.
     */
    public ApprovalRuleCgBuilder groups(GroupConnectionCgBuilder selection) {
        return $_field("groups", selection);
    }

    /**
     * List of groups added as approvers for the rule.
     */
    public ApprovalRuleCgBuilder groups(Consumer<GroupConnectionCgBuilder> selection, Consumer<GroupsArgs> options) {
        return $_field("groups", new GroupConnectionCgBuilder(), selection, new GroupsArgs(), options);
    }

    /**
     * List of groups added as approvers for the rule.
     */
    public ApprovalRuleCgBuilder groups(GroupConnectionCgBuilder selection, Consumer<GroupsArgs> options) {
        return $_field("groups", selection, new GroupsArgs(), options);
    }

    /**
     * ID of the rule.
     */
    public ApprovalRuleCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the rule.
     */
    public ApprovalRuleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the rule is invalid and cannot be approved.
     */
    public ApprovalRuleCgBuilder invalid() {
        return $_field("invalid");
    }

    /**
     * Indicates if the rule is invalid and cannot be approved.
     */
    public ApprovalRuleCgBuilder invalid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("invalid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the rule.
     */
    public ApprovalRuleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the rule.
     */
    public ApprovalRuleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the rule was overridden for the merge request.
     */
    public ApprovalRuleCgBuilder overridden() {
        return $_field("overridden");
    }

    /**
     * Indicates if the rule was overridden for the merge request.
     */
    public ApprovalRuleCgBuilder overridden(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("overridden", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CODEOWNERS patterns grouped into this rule. Returns null when the rule is not a grouped Code Owner rule. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ApprovalRuleCgBuilder patterns() {
        return $_field("patterns");
    }

    /**
     * CODEOWNERS patterns grouped into this rule. Returns null when the rule is not a grouped Code Owner rule. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ApprovalRuleCgBuilder patterns(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("patterns", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of scan result policies associated with the rule.
     */
    public ApprovalRuleCgBuilder scanResultPolicies(Consumer<ApprovalScanResultPolicyCgBuilder> selection) {
        return $_field("scanResultPolicies", new ApprovalScanResultPolicyCgBuilder(), selection);
    }

    /**
     * List of scan result policies associated with the rule.
     */
    public ApprovalRuleCgBuilder scanResultPolicies(ApprovalScanResultPolicyCgBuilder selection) {
        return $_field("scanResultPolicies", selection);
    }

    /**
     * List of scan result policies associated with the rule.
     */
    public ApprovalRuleCgBuilder scanResultPolicies(Consumer<ApprovalScanResultPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanResultPolicies", new ApprovalScanResultPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of scan result policies associated with the rule.
     */
    public ApprovalRuleCgBuilder scanResultPolicies(ApprovalScanResultPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanResultPolicies", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Named section of the Code Owners file that the rule applies to.
     */
    public ApprovalRuleCgBuilder section() {
        return $_field("section");
    }

    /**
     * Named section of the Code Owners file that the rule applies to.
     */
    public ApprovalRuleCgBuilder section(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("section", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source rule used to create the rule.
     */
    public ApprovalRuleCgBuilder sourceRule(Consumer<ApprovalRuleCgBuilder> selection) {
        return $_field("sourceRule", new ApprovalRuleCgBuilder(), selection);
    }

    /**
     * Source rule used to create the rule.
     */
    public ApprovalRuleCgBuilder sourceRule(ApprovalRuleCgBuilder selection) {
        return $_field("sourceRule", selection);
    }

    /**
     * Source rule used to create the rule.
     */
    public ApprovalRuleCgBuilder sourceRule(Consumer<ApprovalRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceRule", new ApprovalRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source rule used to create the rule.
     */
    public ApprovalRuleCgBuilder sourceRule(ApprovalRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceRule", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the rule.
     */
    public ApprovalRuleCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the rule.
     */
    public ApprovalRuleCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of users added as approvers for the rule.
     */
    public ApprovalRuleCgBuilder users(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("users", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * List of users added as approvers for the rule.
     */
    public ApprovalRuleCgBuilder users(UserCoreConnectionCgBuilder selection) {
        return $_field("users", selection);
    }

    /**
     * List of users added as approvers for the rule.
     */
    public ApprovalRuleCgBuilder users(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<UsersArgs> options) {
        return $_field("users", new UserCoreConnectionCgBuilder(), selection, new UsersArgs(), options);
    }

    /**
     * List of users added as approvers for the rule.
     */
    public ApprovalRuleCgBuilder users(UserCoreConnectionCgBuilder selection, Consumer<UsersArgs> options) {
        return $_field("users", selection, new UsersArgs(), options);
    }

    /**
     * Arguments of <code>approvedBy</code>. The required ones are always parameters of the method.
     */
    public static class ApprovedByArgs extends CgFieldBuilder<ApprovedByArgs> {

        public ApprovedByArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApprovedByArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApprovedByArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApprovedByArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApprovedByArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApprovedByArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApprovedByArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApprovedByArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApprovedByArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>commentedBy</code>. The required ones are always parameters of the method.
     */
    public static class CommentedByArgs extends CgFieldBuilder<CommentedByArgs> {

        public CommentedByArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommentedByArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommentedByArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommentedByArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommentedByArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommentedByArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommentedByArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommentedByArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommentedByArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>groups</code>. The required ones are always parameters of the method.
     */
    public static class GroupsArgs extends CgFieldBuilder<GroupsArgs> {

        public GroupsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>users</code>. The required ones are always parameters of the method.
     */
    public static class UsersArgs extends CgFieldBuilder<UsersArgs> {

        public UsersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UsersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UsersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UsersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UsersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UsersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UsersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UsersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UsersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

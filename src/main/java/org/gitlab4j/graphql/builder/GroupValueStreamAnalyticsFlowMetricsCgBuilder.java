package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Exposes aggregated value stream flow metrics
 */
public class GroupValueStreamAnalyticsFlowMetricsCgBuilder extends CgTypeBuilder<GroupValueStreamAnalyticsFlowMetricsCgBuilder> {

    public GroupValueStreamAnalyticsFlowMetricsCgBuilder() {
        super("GroupValueStreamAnalyticsFlowMetrics");
    }

    /**
     * Median time from first commit to issue closed
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder cycleTime(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection) {
        return $_field("cycleTime", new ValueStreamAnalyticsMetricCgBuilder(), selection);
    }

    /**
     * Median time from first commit to issue closed
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder cycleTime(ValueStreamAnalyticsMetricCgBuilder selection) {
        return $_field("cycleTime", selection);
    }

    /**
     * Median time from first commit to issue closed
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder cycleTime(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection, Consumer<CycleTimeArgs> options) {
        return $_field("cycleTime", new ValueStreamAnalyticsMetricCgBuilder(), selection, new CycleTimeArgs(), options);
    }

    /**
     * Median time from first commit to issue closed
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder cycleTime(ValueStreamAnalyticsMetricCgBuilder selection, Consumer<CycleTimeArgs> options) {
        return $_field("cycleTime", selection, new CycleTimeArgs(), options);
    }

    /**
     * Number of production deployments in the given period.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder deploymentCount(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection) {
        return $_field("deploymentCount", new ValueStreamAnalyticsMetricCgBuilder(), selection);
    }

    /**
     * Number of production deployments in the given period.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder deploymentCount(ValueStreamAnalyticsMetricCgBuilder selection) {
        return $_field("deploymentCount", selection);
    }

    /**
     * Number of production deployments in the given period.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder deploymentCount(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection, Consumer<DeploymentCountArgs> options) {
        return $_field("deploymentCount", new ValueStreamAnalyticsMetricCgBuilder(), selection, new DeploymentCountArgs(), options);
    }

    /**
     * Number of production deployments in the given period.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder deploymentCount(ValueStreamAnalyticsMetricCgBuilder selection, Consumer<DeploymentCountArgs> options) {
        return $_field("deploymentCount", selection, new DeploymentCountArgs(), options);
    }

    /**
     * Number of issues opened in the given period.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder issueCount(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection) {
        return $_field("issueCount", new ValueStreamAnalyticsMetricCgBuilder(), selection);
    }

    /**
     * Number of issues opened in the given period.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder issueCount(ValueStreamAnalyticsMetricCgBuilder selection) {
        return $_field("issueCount", selection);
    }

    /**
     * Number of issues opened in the given period.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder issueCount(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection, Consumer<IssueCountArgs> options) {
        return $_field("issueCount", new ValueStreamAnalyticsMetricCgBuilder(), selection, new IssueCountArgs(), options);
    }

    /**
     * Number of issues opened in the given period.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder issueCount(ValueStreamAnalyticsMetricCgBuilder selection, Consumer<IssueCountArgs> options) {
        return $_field("issueCount", selection, new IssueCountArgs(), options);
    }

    /**
     * Number of open issues closed (completed) in the given period. Maximum value is 10,001.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder issuesCompletedCount(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection) {
        return $_field("issuesCompletedCount", new ValueStreamAnalyticsMetricCgBuilder(), selection);
    }

    /**
     * Number of open issues closed (completed) in the given period. Maximum value is 10,001.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder issuesCompletedCount(ValueStreamAnalyticsMetricCgBuilder selection) {
        return $_field("issuesCompletedCount", selection);
    }

    /**
     * Number of open issues closed (completed) in the given period. Maximum value is 10,001.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder issuesCompletedCount(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection, Consumer<IssuesCompletedCountArgs> options) {
        return $_field("issuesCompletedCount", new ValueStreamAnalyticsMetricCgBuilder(), selection, new IssuesCompletedCountArgs(), options);
    }

    /**
     * Number of open issues closed (completed) in the given period. Maximum value is 10,001.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder issuesCompletedCount(ValueStreamAnalyticsMetricCgBuilder selection, Consumer<IssuesCompletedCountArgs> options) {
        return $_field("issuesCompletedCount", selection, new IssuesCompletedCountArgs(), options);
    }

    /**
     * Median time from when the issue was created to when it was closed.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder leadTime(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection) {
        return $_field("leadTime", new ValueStreamAnalyticsMetricCgBuilder(), selection);
    }

    /**
     * Median time from when the issue was created to when it was closed.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder leadTime(ValueStreamAnalyticsMetricCgBuilder selection) {
        return $_field("leadTime", selection);
    }

    /**
     * Median time from when the issue was created to when it was closed.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder leadTime(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection, Consumer<LeadTimeArgs> options) {
        return $_field("leadTime", new ValueStreamAnalyticsMetricCgBuilder(), selection, new LeadTimeArgs(), options);
    }

    /**
     * Median time from when the issue was created to when it was closed.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder leadTime(ValueStreamAnalyticsMetricCgBuilder selection, Consumer<LeadTimeArgs> options) {
        return $_field("leadTime", selection, new LeadTimeArgs(), options);
    }

    /**
     * Median time from merge request creation to merge request merged.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder timeToMerge(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection) {
        return $_field("timeToMerge", new ValueStreamAnalyticsMetricCgBuilder(), selection);
    }

    /**
     * Median time from merge request creation to merge request merged.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder timeToMerge(ValueStreamAnalyticsMetricCgBuilder selection) {
        return $_field("timeToMerge", selection);
    }

    /**
     * Median time from merge request creation to merge request merged.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder timeToMerge(Consumer<ValueStreamAnalyticsMetricCgBuilder> selection, Consumer<TimeToMergeArgs> options) {
        return $_field("timeToMerge", new ValueStreamAnalyticsMetricCgBuilder(), selection, new TimeToMergeArgs(), options);
    }

    /**
     * Median time from merge request creation to merge request merged.
     */
    public GroupValueStreamAnalyticsFlowMetricsCgBuilder timeToMerge(ValueStreamAnalyticsMetricCgBuilder selection, Consumer<TimeToMergeArgs> options) {
        return $_field("timeToMerge", selection, new TimeToMergeArgs(), options);
    }

    /**
     * Arguments of <code>cycleTime</code>. The required ones are always parameters of the method.
     */
    public static class CycleTimeArgs extends CgFieldBuilder<CycleTimeArgs> {

        public CycleTimeArgs $_addAllArgs() {
            $_arg("from");
            $_arg("to");
            $_arg("assigneeUsernames");
            $_arg("authorUsername");
            $_arg("milestoneTitle");
            $_arg("labelNames");
            $_arg("epicId");
            $_arg("iterationId");
            $_arg("weight");
            $_arg("myReactionEmoji");
            $_arg("not");
            $_arg("projectIds");
            return this;
        }

        /**
         * Timestamp marking the start date and time.
         */
        public CycleTimeArgs from() {
            return $_arg("from");
        }

        /**
         * Timestamp marking the start date and time.
         */
        public CycleTimeArgs from(Consumer<CgArgBuilder> options) {
            return $_arg("from", options);
        }

        /**
         * Timestamp marking the end date and time.
         */
        public CycleTimeArgs to() {
            return $_arg("to");
        }

        /**
         * Timestamp marking the end date and time.
         */
        public CycleTimeArgs to(Consumer<CgArgBuilder> options) {
            return $_arg("to", options);
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public CycleTimeArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public CycleTimeArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Username of the author of the issue.
         */
        public CycleTimeArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Username of the author of the issue.
         */
        public CycleTimeArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Milestone applied to the issue.
         */
        public CycleTimeArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Milestone applied to the issue.
         */
        public CycleTimeArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Labels applied to the issue.
         */
        public CycleTimeArgs labelNames() {
            return $_arg("labelNames");
        }

        /**
         * Labels applied to the issue.
         */
        public CycleTimeArgs labelNames(Consumer<CgArgBuilder> options) {
            return $_arg("labelNames", options);
        }

        /**
         * ID of an epic associated with the issues.
         */
        public CycleTimeArgs epicId() {
            return $_arg("epicId");
        }

        /**
         * ID of an epic associated with the issues.
         */
        public CycleTimeArgs epicId(Consumer<CgArgBuilder> options) {
            return $_arg("epicId", options);
        }

        /**
         * ID of an iteration associated with the issues.
         */
        public CycleTimeArgs iterationId() {
            return $_arg("iterationId");
        }

        /**
         * ID of an iteration associated with the issues.
         */
        public CycleTimeArgs iterationId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationId", options);
        }

        /**
         * Weight applied to the issue.
         */
        public CycleTimeArgs weight() {
            return $_arg("weight");
        }

        /**
         * Weight applied to the issue.
         */
        public CycleTimeArgs weight(Consumer<CgArgBuilder> options) {
            return $_arg("weight", options);
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public CycleTimeArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public CycleTimeArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * Argument used for adding negated filters.
         */
        public CycleTimeArgs not() {
            return $_arg("not");
        }

        /**
         * Argument used for adding negated filters.
         */
        public CycleTimeArgs not(Consumer<NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder(), selection);
        }

        /**
         * Argument used for adding negated filters.
         */
        public CycleTimeArgs not(Consumer<NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder(), selection, options);
        }

        /**
         * Project IDs within the group hierarchy.
         */
        public CycleTimeArgs projectIds() {
            return $_arg("projectIds");
        }

        /**
         * Project IDs within the group hierarchy.
         */
        public CycleTimeArgs projectIds(Consumer<CgArgBuilder> options) {
            return $_arg("projectIds", options);
        }
    }

    /**
     * Arguments of <code>deploymentCount</code>. The required ones are always parameters of the method.
     */
    public static class DeploymentCountArgs extends CgFieldBuilder<DeploymentCountArgs> {

        public DeploymentCountArgs $_addAllArgs() {
            $_arg("from");
            $_arg("to");
            $_arg("projectIds");
            return this;
        }

        /**
         * Timestamp marking the start date and time.
         */
        public DeploymentCountArgs from() {
            return $_arg("from");
        }

        /**
         * Timestamp marking the start date and time.
         */
        public DeploymentCountArgs from(Consumer<CgArgBuilder> options) {
            return $_arg("from", options);
        }

        /**
         * Timestamp marking the end date and time.
         */
        public DeploymentCountArgs to() {
            return $_arg("to");
        }

        /**
         * Timestamp marking the end date and time.
         */
        public DeploymentCountArgs to(Consumer<CgArgBuilder> options) {
            return $_arg("to", options);
        }

        /**
         * Project IDs within the group hierarchy.
         */
        public DeploymentCountArgs projectIds() {
            return $_arg("projectIds");
        }

        /**
         * Project IDs within the group hierarchy.
         */
        public DeploymentCountArgs projectIds(Consumer<CgArgBuilder> options) {
            return $_arg("projectIds", options);
        }
    }

    /**
     * Arguments of <code>issueCount</code>. The required ones are always parameters of the method.
     */
    public static class IssueCountArgs extends CgFieldBuilder<IssueCountArgs> {

        public IssueCountArgs $_addAllArgs() {
            $_arg("from");
            $_arg("to");
            $_arg("assigneeUsernames");
            $_arg("authorUsername");
            $_arg("milestoneTitle");
            $_arg("labelNames");
            $_arg("epicId");
            $_arg("iterationId");
            $_arg("weight");
            $_arg("myReactionEmoji");
            $_arg("not");
            $_arg("projectIds");
            return this;
        }

        /**
         * Timestamp marking the start date and time.
         */
        public IssueCountArgs from() {
            return $_arg("from");
        }

        /**
         * Timestamp marking the start date and time.
         */
        public IssueCountArgs from(Consumer<CgArgBuilder> options) {
            return $_arg("from", options);
        }

        /**
         * Timestamp marking the end date and time.
         */
        public IssueCountArgs to() {
            return $_arg("to");
        }

        /**
         * Timestamp marking the end date and time.
         */
        public IssueCountArgs to(Consumer<CgArgBuilder> options) {
            return $_arg("to", options);
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public IssueCountArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public IssueCountArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Username of the author of the issue.
         */
        public IssueCountArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Username of the author of the issue.
         */
        public IssueCountArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Milestone applied to the issue.
         */
        public IssueCountArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Milestone applied to the issue.
         */
        public IssueCountArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Labels applied to the issue.
         */
        public IssueCountArgs labelNames() {
            return $_arg("labelNames");
        }

        /**
         * Labels applied to the issue.
         */
        public IssueCountArgs labelNames(Consumer<CgArgBuilder> options) {
            return $_arg("labelNames", options);
        }

        /**
         * ID of an epic associated with the issues.
         */
        public IssueCountArgs epicId() {
            return $_arg("epicId");
        }

        /**
         * ID of an epic associated with the issues.
         */
        public IssueCountArgs epicId(Consumer<CgArgBuilder> options) {
            return $_arg("epicId", options);
        }

        /**
         * ID of an iteration associated with the issues.
         */
        public IssueCountArgs iterationId() {
            return $_arg("iterationId");
        }

        /**
         * ID of an iteration associated with the issues.
         */
        public IssueCountArgs iterationId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationId", options);
        }

        /**
         * Weight applied to the issue.
         */
        public IssueCountArgs weight() {
            return $_arg("weight");
        }

        /**
         * Weight applied to the issue.
         */
        public IssueCountArgs weight(Consumer<CgArgBuilder> options) {
            return $_arg("weight", options);
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public IssueCountArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public IssueCountArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * Argument used for adding negated filters.
         */
        public IssueCountArgs not() {
            return $_arg("not");
        }

        /**
         * Argument used for adding negated filters.
         */
        public IssueCountArgs not(Consumer<NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder(), selection);
        }

        /**
         * Argument used for adding negated filters.
         */
        public IssueCountArgs not(Consumer<NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder(), selection, options);
        }

        /**
         * Project IDs within the group hierarchy.
         */
        public IssueCountArgs projectIds() {
            return $_arg("projectIds");
        }

        /**
         * Project IDs within the group hierarchy.
         */
        public IssueCountArgs projectIds(Consumer<CgArgBuilder> options) {
            return $_arg("projectIds", options);
        }
    }

    /**
     * Arguments of <code>issuesCompletedCount</code>. The required ones are always parameters of the method.
     */
    public static class IssuesCompletedCountArgs extends CgFieldBuilder<IssuesCompletedCountArgs> {

        public IssuesCompletedCountArgs $_addAllArgs() {
            $_arg("from");
            $_arg("to");
            $_arg("assigneeUsernames");
            $_arg("authorUsername");
            $_arg("milestoneTitle");
            $_arg("labelNames");
            $_arg("epicId");
            $_arg("iterationId");
            $_arg("weight");
            $_arg("myReactionEmoji");
            $_arg("not");
            $_arg("projectIds");
            return this;
        }

        /**
         * Timestamp marking the start date and time.
         */
        public IssuesCompletedCountArgs from() {
            return $_arg("from");
        }

        /**
         * Timestamp marking the start date and time.
         */
        public IssuesCompletedCountArgs from(Consumer<CgArgBuilder> options) {
            return $_arg("from", options);
        }

        /**
         * Timestamp marking the end date and time.
         */
        public IssuesCompletedCountArgs to() {
            return $_arg("to");
        }

        /**
         * Timestamp marking the end date and time.
         */
        public IssuesCompletedCountArgs to(Consumer<CgArgBuilder> options) {
            return $_arg("to", options);
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public IssuesCompletedCountArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public IssuesCompletedCountArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Username of the author of the issue.
         */
        public IssuesCompletedCountArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Username of the author of the issue.
         */
        public IssuesCompletedCountArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Milestone applied to the issue.
         */
        public IssuesCompletedCountArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Milestone applied to the issue.
         */
        public IssuesCompletedCountArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Labels applied to the issue.
         */
        public IssuesCompletedCountArgs labelNames() {
            return $_arg("labelNames");
        }

        /**
         * Labels applied to the issue.
         */
        public IssuesCompletedCountArgs labelNames(Consumer<CgArgBuilder> options) {
            return $_arg("labelNames", options);
        }

        /**
         * ID of an epic associated with the issues.
         */
        public IssuesCompletedCountArgs epicId() {
            return $_arg("epicId");
        }

        /**
         * ID of an epic associated with the issues.
         */
        public IssuesCompletedCountArgs epicId(Consumer<CgArgBuilder> options) {
            return $_arg("epicId", options);
        }

        /**
         * ID of an iteration associated with the issues.
         */
        public IssuesCompletedCountArgs iterationId() {
            return $_arg("iterationId");
        }

        /**
         * ID of an iteration associated with the issues.
         */
        public IssuesCompletedCountArgs iterationId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationId", options);
        }

        /**
         * Weight applied to the issue.
         */
        public IssuesCompletedCountArgs weight() {
            return $_arg("weight");
        }

        /**
         * Weight applied to the issue.
         */
        public IssuesCompletedCountArgs weight(Consumer<CgArgBuilder> options) {
            return $_arg("weight", options);
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public IssuesCompletedCountArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public IssuesCompletedCountArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * Argument used for adding negated filters.
         */
        public IssuesCompletedCountArgs not() {
            return $_arg("not");
        }

        /**
         * Argument used for adding negated filters.
         */
        public IssuesCompletedCountArgs not(Consumer<NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder(), selection);
        }

        /**
         * Argument used for adding negated filters.
         */
        public IssuesCompletedCountArgs not(Consumer<NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder(), selection, options);
        }

        /**
         * Project IDs within the group hierarchy.
         */
        public IssuesCompletedCountArgs projectIds() {
            return $_arg("projectIds");
        }

        /**
         * Project IDs within the group hierarchy.
         */
        public IssuesCompletedCountArgs projectIds(Consumer<CgArgBuilder> options) {
            return $_arg("projectIds", options);
        }
    }

    /**
     * Arguments of <code>leadTime</code>. The required ones are always parameters of the method.
     */
    public static class LeadTimeArgs extends CgFieldBuilder<LeadTimeArgs> {

        public LeadTimeArgs $_addAllArgs() {
            $_arg("from");
            $_arg("to");
            $_arg("assigneeUsernames");
            $_arg("authorUsername");
            $_arg("milestoneTitle");
            $_arg("labelNames");
            $_arg("epicId");
            $_arg("iterationId");
            $_arg("weight");
            $_arg("myReactionEmoji");
            $_arg("not");
            $_arg("projectIds");
            return this;
        }

        /**
         * Timestamp marking the start date and time.
         */
        public LeadTimeArgs from() {
            return $_arg("from");
        }

        /**
         * Timestamp marking the start date and time.
         */
        public LeadTimeArgs from(Consumer<CgArgBuilder> options) {
            return $_arg("from", options);
        }

        /**
         * Timestamp marking the end date and time.
         */
        public LeadTimeArgs to() {
            return $_arg("to");
        }

        /**
         * Timestamp marking the end date and time.
         */
        public LeadTimeArgs to(Consumer<CgArgBuilder> options) {
            return $_arg("to", options);
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public LeadTimeArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public LeadTimeArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Username of the author of the issue.
         */
        public LeadTimeArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Username of the author of the issue.
         */
        public LeadTimeArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Milestone applied to the issue.
         */
        public LeadTimeArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Milestone applied to the issue.
         */
        public LeadTimeArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Labels applied to the issue.
         */
        public LeadTimeArgs labelNames() {
            return $_arg("labelNames");
        }

        /**
         * Labels applied to the issue.
         */
        public LeadTimeArgs labelNames(Consumer<CgArgBuilder> options) {
            return $_arg("labelNames", options);
        }

        /**
         * ID of an epic associated with the issues.
         */
        public LeadTimeArgs epicId() {
            return $_arg("epicId");
        }

        /**
         * ID of an epic associated with the issues.
         */
        public LeadTimeArgs epicId(Consumer<CgArgBuilder> options) {
            return $_arg("epicId", options);
        }

        /**
         * ID of an iteration associated with the issues.
         */
        public LeadTimeArgs iterationId() {
            return $_arg("iterationId");
        }

        /**
         * ID of an iteration associated with the issues.
         */
        public LeadTimeArgs iterationId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationId", options);
        }

        /**
         * Weight applied to the issue.
         */
        public LeadTimeArgs weight() {
            return $_arg("weight");
        }

        /**
         * Weight applied to the issue.
         */
        public LeadTimeArgs weight(Consumer<CgArgBuilder> options) {
            return $_arg("weight", options);
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public LeadTimeArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public LeadTimeArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * Argument used for adding negated filters.
         */
        public LeadTimeArgs not() {
            return $_arg("not");
        }

        /**
         * Argument used for adding negated filters.
         */
        public LeadTimeArgs not(Consumer<NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder(), selection);
        }

        /**
         * Argument used for adding negated filters.
         */
        public LeadTimeArgs not(Consumer<NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder(), selection, options);
        }

        /**
         * Project IDs within the group hierarchy.
         */
        public LeadTimeArgs projectIds() {
            return $_arg("projectIds");
        }

        /**
         * Project IDs within the group hierarchy.
         */
        public LeadTimeArgs projectIds(Consumer<CgArgBuilder> options) {
            return $_arg("projectIds", options);
        }
    }

    /**
     * Arguments of <code>timeToMerge</code>. The required ones are always parameters of the method.
     */
    public static class TimeToMergeArgs extends CgFieldBuilder<TimeToMergeArgs> {

        public TimeToMergeArgs $_addAllArgs() {
            $_arg("from");
            $_arg("to");
            $_arg("assigneeUsernames");
            $_arg("authorUsername");
            $_arg("milestoneTitle");
            $_arg("labelNames");
            $_arg("projectIds");
            return this;
        }

        /**
         * Timestamp marking the start date and time.
         */
        public TimeToMergeArgs from() {
            return $_arg("from");
        }

        /**
         * Timestamp marking the start date and time.
         */
        public TimeToMergeArgs from(Consumer<CgArgBuilder> options) {
            return $_arg("from", options);
        }

        /**
         * Timestamp marking the end date and time.
         */
        public TimeToMergeArgs to() {
            return $_arg("to");
        }

        /**
         * Timestamp marking the end date and time.
         */
        public TimeToMergeArgs to(Consumer<CgArgBuilder> options) {
            return $_arg("to", options);
        }

        /**
         * Usernames of users assigned to the merge request.
         */
        public TimeToMergeArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the merge request.
         */
        public TimeToMergeArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Username of the author of the merge request.
         */
        public TimeToMergeArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Username of the author of the merge request.
         */
        public TimeToMergeArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Milestone applied to the merge request.
         */
        public TimeToMergeArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Milestone applied to the merge request.
         */
        public TimeToMergeArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Labels applied to the merge request.
         */
        public TimeToMergeArgs labelNames() {
            return $_arg("labelNames");
        }

        /**
         * Labels applied to the merge request.
         */
        public TimeToMergeArgs labelNames(Consumer<CgArgBuilder> options) {
            return $_arg("labelNames", options);
        }

        /**
         * Project IDs within the group hierarchy.
         */
        public TimeToMergeArgs projectIds() {
            return $_arg("projectIds");
        }

        /**
         * Project IDs within the group hierarchy.
         */
        public TimeToMergeArgs projectIds(Consumer<CgArgBuilder> options) {
            return $_arg("projectIds", options);
        }
    }
}

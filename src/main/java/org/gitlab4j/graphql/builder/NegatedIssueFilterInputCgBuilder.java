package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class NegatedIssueFilterInputCgBuilder extends CgInputBuilder<NegatedIssueFilterInputCgBuilder> {

    public NegatedIssueFilterInputCgBuilder() {
        super("NegatedIssueFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public NegatedIssueFilterInputCgBuilder $_addAllFields() {
        $_field("assigneeId");
        $_field("assigneeUsernames");
        $_field("authorUsername");
        $_field("iids");
        $_field("labelName");
        $_field("milestoneTitle");
        $_field("milestoneWildcardId");
        $_field("myReactionEmoji");
        $_field("releaseTag");
        $_field("types");
        $_field("epicId");
        $_field("weight");
        $_field("iterationId");
        $_field("iterationWildcardId");
        $_field("healthStatusFilter");
        $_field("customField");
        return this;
    }

    /**
     * ID of a user not assigned to the issues.
     */
    public NegatedIssueFilterInputCgBuilder assigneeId() {
        return $_field("assigneeId");
    }

    /**
     * ID of a user not assigned to the issues.
     */
    public NegatedIssueFilterInputCgBuilder assigneeId(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeId", options);
    }

    /**
     * Usernames of users not assigned to the issue.
     */
    public NegatedIssueFilterInputCgBuilder assigneeUsernames() {
        return $_field("assigneeUsernames");
    }

    /**
     * Usernames of users not assigned to the issue.
     */
    public NegatedIssueFilterInputCgBuilder assigneeUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsernames", options);
    }

    /**
     * Username of a user who didn't author the issue.
     */
    public NegatedIssueFilterInputCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Username of a user who didn't author the issue.
     */
    public NegatedIssueFilterInputCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * List of IIDs of issues to exclude. For example, `[1, 2]`.
     */
    public NegatedIssueFilterInputCgBuilder iids() {
        return $_field("iids");
    }

    /**
     * List of IIDs of issues to exclude. For example, `[1, 2]`.
     */
    public NegatedIssueFilterInputCgBuilder iids(Consumer<CgInputFieldBuilder> options) {
        return $_field("iids", options);
    }

    /**
     * Labels not applied to the issue.
     */
    public NegatedIssueFilterInputCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Labels not applied to the issue.
     */
    public NegatedIssueFilterInputCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Milestone not applied to the issue.
     */
    public NegatedIssueFilterInputCgBuilder milestoneTitle() {
        return $_field("milestoneTitle");
    }

    /**
     * Milestone not applied to the issue.
     */
    public NegatedIssueFilterInputCgBuilder milestoneTitle(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneTitle", options);
    }

    /**
     * Filter by negated milestone wildcard values.
     */
    public NegatedIssueFilterInputCgBuilder milestoneWildcardId() {
        return $_field("milestoneWildcardId");
    }

    /**
     * Filter by negated milestone wildcard values.
     */
    public NegatedIssueFilterInputCgBuilder milestoneWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneWildcardId", options);
    }

    /**
     * Filter by reaction emoji applied by the current user.
     */
    public NegatedIssueFilterInputCgBuilder myReactionEmoji() {
        return $_field("myReactionEmoji");
    }

    /**
     * Filter by reaction emoji applied by the current user.
     */
    public NegatedIssueFilterInputCgBuilder myReactionEmoji(Consumer<CgInputFieldBuilder> options) {
        return $_field("myReactionEmoji", options);
    }

    /**
     * Release tag not associated with the issue's milestone. Ignored when parent is a group.
     */
    public NegatedIssueFilterInputCgBuilder releaseTag() {
        return $_field("releaseTag");
    }

    /**
     * Release tag not associated with the issue's milestone. Ignored when parent is a group.
     */
    public NegatedIssueFilterInputCgBuilder releaseTag(Consumer<CgInputFieldBuilder> options) {
        return $_field("releaseTag", options);
    }

    /**
     * Filters out issues by the given issue types.
     */
    public NegatedIssueFilterInputCgBuilder types() {
        return $_field("types");
    }

    /**
     * Filters out issues by the given issue types.
     */
    public NegatedIssueFilterInputCgBuilder types(Consumer<CgInputFieldBuilder> options) {
        return $_field("types", options);
    }

    /**
     * ID of an epic not associated with the issues.
     */
    public NegatedIssueFilterInputCgBuilder epicId() {
        return $_field("epicId");
    }

    /**
     * ID of an epic not associated with the issues.
     */
    public NegatedIssueFilterInputCgBuilder epicId(Consumer<CgInputFieldBuilder> options) {
        return $_field("epicId", options);
    }

    /**
     * Weight not applied to the issue.
     */
    public NegatedIssueFilterInputCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Weight not applied to the issue.
     */
    public NegatedIssueFilterInputCgBuilder weight(Consumer<CgInputFieldBuilder> options) {
        return $_field("weight", options);
    }

    /**
     * List of iteration Global IDs not applied to the issue.
     */
    public NegatedIssueFilterInputCgBuilder iterationId() {
        return $_field("iterationId");
    }

    /**
     * List of iteration Global IDs not applied to the issue.
     */
    public NegatedIssueFilterInputCgBuilder iterationId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationId", options);
    }

    /**
     * Filter by negated iteration ID wildcard.
     */
    public NegatedIssueFilterInputCgBuilder iterationWildcardId() {
        return $_field("iterationWildcardId");
    }

    /**
     * Filter by negated iteration ID wildcard.
     */
    public NegatedIssueFilterInputCgBuilder iterationWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationWildcardId", options);
    }

    /**
     * Health status not applied to the issue.<br>
     *                     Includes issues where health status is not set.
     */
    public NegatedIssueFilterInputCgBuilder healthStatusFilter() {
        return $_field("healthStatusFilter");
    }

    /**
     * Health status not applied to the issue.<br>
     *                     Includes issues where health status is not set.
     */
    public NegatedIssueFilterInputCgBuilder healthStatusFilter(Consumer<CgInputFieldBuilder> options) {
        return $_field("healthStatusFilter", options);
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedIssueFilterInputCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedIssueFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedIssueFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class NegatedWorkItemFilterInputCgBuilder extends CgInputBuilder<NegatedWorkItemFilterInputCgBuilder> {

    public NegatedWorkItemFilterInputCgBuilder() {
        super("NegatedWorkItemFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public NegatedWorkItemFilterInputCgBuilder $_addAllFields() {
        $_field("assigneeUsernames");
        $_field("authorUsername");
        $_field("labelName");
        $_field("milestoneTitle");
        $_field("milestoneWildcardId");
        $_field("myReactionEmoji");
        $_field("parentIds");
        $_field("releaseTag");
        $_field("types");
        $_field("workItemTypeIds");
        $_field("healthStatusFilter");
        $_field("weight");
        $_field("iterationId");
        $_field("iterationWildcardId");
        $_field("customField");
        return this;
    }

    /**
     * Usernames of users not assigned to the work item (maximum is 100 usernames).
     */
    public NegatedWorkItemFilterInputCgBuilder assigneeUsernames() {
        return $_field("assigneeUsernames");
    }

    /**
     * Usernames of users not assigned to the work item (maximum is 100 usernames).
     */
    public NegatedWorkItemFilterInputCgBuilder assigneeUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsernames", options);
    }

    /**
     * Username of a user who didn't author the work item (maximum is 100 usernames).
     */
    public NegatedWorkItemFilterInputCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Username of a user who didn't author the work item (maximum is 100 usernames).
     */
    public NegatedWorkItemFilterInputCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Labels not applied to the work item (maximum is 100 labels).
     */
    public NegatedWorkItemFilterInputCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Labels not applied to the work item (maximum is 100 labels).
     */
    public NegatedWorkItemFilterInputCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Milestone not applied to the work item (maximum is 100 milestones).
     */
    public NegatedWorkItemFilterInputCgBuilder milestoneTitle() {
        return $_field("milestoneTitle");
    }

    /**
     * Milestone not applied to the work item (maximum is 100 milestones).
     */
    public NegatedWorkItemFilterInputCgBuilder milestoneTitle(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneTitle", options);
    }

    /**
     * Filter by negated milestone wildcard values.
     */
    public NegatedWorkItemFilterInputCgBuilder milestoneWildcardId() {
        return $_field("milestoneWildcardId");
    }

    /**
     * Filter by negated milestone wildcard values.
     */
    public NegatedWorkItemFilterInputCgBuilder milestoneWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneWildcardId", options);
    }

    /**
     * Filter by reaction emoji not applied by the current user.
     */
    public NegatedWorkItemFilterInputCgBuilder myReactionEmoji() {
        return $_field("myReactionEmoji");
    }

    /**
     * Filter by reaction emoji not applied by the current user.
     */
    public NegatedWorkItemFilterInputCgBuilder myReactionEmoji(Consumer<CgInputFieldBuilder> options) {
        return $_field("myReactionEmoji", options);
    }

    /**
     * Filter work items by global IDs who don't belong to parent items (maximum is 100 IDs). Introduced in GitLab 18.3: Status: Experiment.
     */
    public NegatedWorkItemFilterInputCgBuilder parentIds() {
        return $_field("parentIds");
    }

    /**
     * Filter work items by global IDs who don't belong to parent items (maximum is 100 IDs). Introduced in GitLab 18.3: Status: Experiment.
     */
    public NegatedWorkItemFilterInputCgBuilder parentIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("parentIds", options);
    }

    /**
     * Release tag not associated with the work items's milestone (maximum is 100 tags). Ignored when parent is a group .
     */
    public NegatedWorkItemFilterInputCgBuilder releaseTag() {
        return $_field("releaseTag");
    }

    /**
     * Release tag not associated with the work items's milestone (maximum is 100 tags). Ignored when parent is a group .
     */
    public NegatedWorkItemFilterInputCgBuilder releaseTag(Consumer<CgInputFieldBuilder> options) {
        return $_field("releaseTag", options);
    }

    /**
     * Filter out work items by the given types.
     */
    public NegatedWorkItemFilterInputCgBuilder types() {
        return $_field("types");
    }

    /**
     * Filter out work items by the given types.
     */
    public NegatedWorkItemFilterInputCgBuilder types(Consumer<CgInputFieldBuilder> options) {
        return $_field("types", options);
    }

    /**
     * Filter out work items by work item type global IDs.
     */
    public NegatedWorkItemFilterInputCgBuilder workItemTypeIds() {
        return $_field("workItemTypeIds");
    }

    /**
     * Filter out work items by work item type global IDs.
     */
    public NegatedWorkItemFilterInputCgBuilder workItemTypeIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("workItemTypeIds", options);
    }

    /**
     * Health status not applied to the work items.<br>
     *                     Includes work items where health status is not set.
     */
    public NegatedWorkItemFilterInputCgBuilder healthStatusFilter() {
        return $_field("healthStatusFilter");
    }

    /**
     * Health status not applied to the work items.<br>
     *                     Includes work items where health status is not set.
     */
    public NegatedWorkItemFilterInputCgBuilder healthStatusFilter(Consumer<CgInputFieldBuilder> options) {
        return $_field("healthStatusFilter", options);
    }

    /**
     * Weight not applied to the work items.
     */
    public NegatedWorkItemFilterInputCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Weight not applied to the work items.
     */
    public NegatedWorkItemFilterInputCgBuilder weight(Consumer<CgInputFieldBuilder> options) {
        return $_field("weight", options);
    }

    /**
     * List of iteration Global IDs not applied to the work items (maximum is 100 IDs).
     */
    public NegatedWorkItemFilterInputCgBuilder iterationId() {
        return $_field("iterationId");
    }

    /**
     * List of iteration Global IDs not applied to the work items (maximum is 100 IDs).
     */
    public NegatedWorkItemFilterInputCgBuilder iterationId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationId", options);
    }

    /**
     * Filter by negated iteration ID wildcard.
     */
    public NegatedWorkItemFilterInputCgBuilder iterationWildcardId() {
        return $_field("iterationWildcardId");
    }

    /**
     * Filter by negated iteration ID wildcard.
     */
    public NegatedWorkItemFilterInputCgBuilder iterationWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationWildcardId", options);
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedWorkItemFilterInputCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedWorkItemFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedWorkItemFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }
}

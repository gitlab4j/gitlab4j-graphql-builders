package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemSavedViewNegatedFilterInputCgBuilder extends CgInputBuilder<WorkItemSavedViewNegatedFilterInputCgBuilder> {

    public WorkItemSavedViewNegatedFilterInputCgBuilder() {
        super("WorkItemSavedViewNegatedFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder $_addAllFields() {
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
     * Filter value for not assignee username filter. (maximum is 100 usernames).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder assigneeUsernames() {
        return $_field("assigneeUsernames");
    }

    /**
     * Filter value for not assignee username filter. (maximum is 100 usernames).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder assigneeUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsernames", options);
    }

    /**
     * Filter value for not author username filter. (maximum is 100 usernames).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Filter value for not author username filter. (maximum is 100 usernames).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Filter value for not label name filter. (maximum is 100 labels).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Filter value for not label name filter. (maximum is 100 labels).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Filter value for not milestone title filter.(maximum is 100 milestones).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder milestoneTitle() {
        return $_field("milestoneTitle");
    }

    /**
     * Filter value for not milestone title filter.(maximum is 100 milestones).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder milestoneTitle(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneTitle", options);
    }

    /**
     * Filter value for not milestone wildcard id filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder milestoneWildcardId() {
        return $_field("milestoneWildcardId");
    }

    /**
     * Filter value for not milestone wildcard id filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder milestoneWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneWildcardId", options);
    }

    /**
     * Filter value for not my reaction emoji filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder myReactionEmoji() {
        return $_field("myReactionEmoji");
    }

    /**
     * Filter value for not my reaction emoji filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder myReactionEmoji(Consumer<CgInputFieldBuilder> options) {
        return $_field("myReactionEmoji", options);
    }

    /**
     * Filter work items by global IDs who don't belong to parent items (maximum is 100 IDs).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder parentIds() {
        return $_field("parentIds");
    }

    /**
     * Filter work items by global IDs who don't belong to parent items (maximum is 100 IDs).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder parentIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("parentIds", options);
    }

    /**
     * File value for not release tag filter. (maximum is 100 tags).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder releaseTag() {
        return $_field("releaseTag");
    }

    /**
     * File value for not release tag filter. (maximum is 100 tags).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder releaseTag(Consumer<CgInputFieldBuilder> options) {
        return $_field("releaseTag", options);
    }

    /**
     * Filter value for not types filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder types() {
        return $_field("types");
    }

    /**
     * Filter value for not types filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder types(Consumer<CgInputFieldBuilder> options) {
        return $_field("types", options);
    }

    /**
     * Filter value for not work item type global IDs filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder workItemTypeIds() {
        return $_field("workItemTypeIds");
    }

    /**
     * Filter value for not work item type global IDs filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder workItemTypeIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("workItemTypeIds", options);
    }

    /**
     * Filter values for not health status filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder healthStatusFilter() {
        return $_field("healthStatusFilter");
    }

    /**
     * Filter values for not health status filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder healthStatusFilter(Consumer<CgInputFieldBuilder> options) {
        return $_field("healthStatusFilter", options);
    }

    /**
     * Filter values for not weight filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Filter values for not weight filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder weight(Consumer<CgInputFieldBuilder> options) {
        return $_field("weight", options);
    }

    /**
     * Filter values for not iteration id filter. (maximum is 100 IDs).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder iterationId() {
        return $_field("iterationId");
    }

    /**
     * Filter values for not iteration id filter. (maximum is 100 IDs).
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder iterationId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationId", options);
    }

    /**
     * Filter value for not iteration wildcard id filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder iterationWildcardId() {
        return $_field("iterationWildcardId");
    }

    /**
     * Filter value for not iteration wildcard id filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder iterationWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationWildcardId", options);
    }

    /**
     * Filter value for not custom field filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter value for not custom field filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter value for not custom field filter.
     */
    public WorkItemSavedViewNegatedFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }
}

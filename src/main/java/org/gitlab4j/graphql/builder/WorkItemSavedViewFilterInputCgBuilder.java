package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemSavedViewFilterInputCgBuilder extends CgInputBuilder<WorkItemSavedViewFilterInputCgBuilder> {

    public WorkItemSavedViewFilterInputCgBuilder() {
        super("WorkItemSavedViewFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemSavedViewFilterInputCgBuilder $_addAllFields() {
        $_field("assigneeUsernames");
        $_field("assigneeWildcardId");
        $_field("authorUsername");
        $_field("closedAfter");
        $_field("closedBefore");
        $_field("confidential");
        $_field("createdAfter");
        $_field("createdBefore");
        $_field("crmContactId");
        $_field("crmOrganizationId");
        $_field("dueAfter");
        $_field("dueBefore");
        $_field("excludeGroupWorkItems");
        $_field("excludeProjects");
        $_field("fullPath");
        $_field("hierarchyFilters");
        $_field("iid");
        $_field("in");
        $_field("includeDescendantWorkItems");
        $_field("includeDescendants");
        $_field("labelName");
        $_field("milestoneTitle");
        $_field("milestoneWildcardId");
        $_field("myReactionEmoji");
        $_field("not");
        $_field("or");
        $_field("releaseTag");
        $_field("releaseTagWildcardId");
        $_field("search");
        $_field("state");
        $_field("subscribed");
        $_field("types");
        $_field("updatedAfter");
        $_field("updatedBefore");
        $_field("workItemTypeIds");
        $_field("customField");
        $_field("healthStatusFilter");
        $_field("iterationId");
        $_field("iterationWildcardId");
        $_field("status");
        $_field("weight");
        $_field("weightWildcardId");
        $_field("iterationCadenceId");
        return this;
    }

    /**
     * Filter values for assignee usernames filter(maximum is 100 usernames).
     */
    public WorkItemSavedViewFilterInputCgBuilder assigneeUsernames() {
        return $_field("assigneeUsernames");
    }

    /**
     * Filter values for assignee usernames filter(maximum is 100 usernames).
     */
    public WorkItemSavedViewFilterInputCgBuilder assigneeUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsernames", options);
    }

    /**
     * Filter values for assignee wildcard id filter. Incompatible with `assigneeUsernames`.
     */
    public WorkItemSavedViewFilterInputCgBuilder assigneeWildcardId() {
        return $_field("assigneeWildcardId");
    }

    /**
     * Filter values for assignee wildcard id filter. Incompatible with `assigneeUsernames`.
     */
    public WorkItemSavedViewFilterInputCgBuilder assigneeWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeWildcardId", options);
    }

    /**
     * Filter value for author username filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Filter value for author username filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Filter value for closed after filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder closedAfter() {
        return $_field("closedAfter");
    }

    /**
     * Filter value for closed after filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder closedAfter(Consumer<CgInputFieldBuilder> options) {
        return $_field("closedAfter", options);
    }

    /**
     * Filter value for closed before filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder closedBefore() {
        return $_field("closedBefore");
    }

    /**
     * Filter value for closed before filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder closedBefore(Consumer<CgInputFieldBuilder> options) {
        return $_field("closedBefore", options);
    }

    /**
     * Filter value for confidential filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder confidential() {
        return $_field("confidential");
    }

    /**
     * Filter value for confidential filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder confidential(Consumer<CgInputFieldBuilder> options) {
        return $_field("confidential", options);
    }

    /**
     * Filter value for created after filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder createdAfter() {
        return $_field("createdAfter");
    }

    /**
     * Filter value for created after filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder createdAfter(Consumer<CgInputFieldBuilder> options) {
        return $_field("createdAfter", options);
    }

    /**
     * Filter value for created before filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder createdBefore() {
        return $_field("createdBefore");
    }

    /**
     * Filter value for created before filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder createdBefore(Consumer<CgInputFieldBuilder> options) {
        return $_field("createdBefore", options);
    }

    /**
     * Filter value for crm contact id filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder crmContactId() {
        return $_field("crmContactId");
    }

    /**
     * Filter value for crm contact id filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder crmContactId(Consumer<CgInputFieldBuilder> options) {
        return $_field("crmContactId", options);
    }

    /**
     * Filter value for crm organization id filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder crmOrganizationId() {
        return $_field("crmOrganizationId");
    }

    /**
     * Filter value for crm organization id filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder crmOrganizationId(Consumer<CgInputFieldBuilder> options) {
        return $_field("crmOrganizationId", options);
    }

    /**
     * Filter value for due after filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder dueAfter() {
        return $_field("dueAfter");
    }

    /**
     * Filter value for due after filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder dueAfter(Consumer<CgInputFieldBuilder> options) {
        return $_field("dueAfter", options);
    }

    /**
     * Filter value for due before filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder dueBefore() {
        return $_field("dueBefore");
    }

    /**
     * Filter value for due before filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder dueBefore(Consumer<CgInputFieldBuilder> options) {
        return $_field("dueBefore", options);
    }

    /**
     * Filter value for exclude group work items filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder excludeGroupWorkItems() {
        return $_field("excludeGroupWorkItems");
    }

    /**
     * Filter value for exclude group work items filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder excludeGroupWorkItems(Consumer<CgInputFieldBuilder> options) {
        return $_field("excludeGroupWorkItems", options);
    }

    /**
     * Filter value for exclude projects filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder excludeProjects() {
        return $_field("excludeProjects");
    }

    /**
     * Filter value for exclude projects filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder excludeProjects(Consumer<CgInputFieldBuilder> options) {
        return $_field("excludeProjects", options);
    }

    /**
     * Filter value for full path filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Filter value for full path filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder fullPath(Consumer<CgInputFieldBuilder> options) {
        return $_field("fullPath", options);
    }

    /**
     * Filter value for hierarchy filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder hierarchyFilters() {
        return $_field("hierarchyFilters");
    }

    /**
     * Filter value for hierarchy filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder hierarchyFilters(Consumer<HierarchyFilterInputCgBuilder> selection) {
        return $_field("hierarchyFilters", new HierarchyFilterInputCgBuilder(), selection);
    }

    /**
     * Filter value for hierarchy filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder hierarchyFilters(Consumer<HierarchyFilterInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("hierarchyFilters", new HierarchyFilterInputCgBuilder(), selection, options);
    }

    /**
     * Filter value for IID filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Filter value for IID filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder iid(Consumer<CgInputFieldBuilder> options) {
        return $_field("iid", options);
    }

    /**
     * "Filter value for in filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder in() {
        return $_field("in");
    }

    /**
     * "Filter value for in filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder in(Consumer<CgInputFieldBuilder> options) {
        return $_field("in", options);
    }

    /**
     * Filter value for include descendant work items filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder includeDescendantWorkItems() {
        return $_field("includeDescendantWorkItems");
    }

    /**
     * Filter value for include descendant work items filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder includeDescendantWorkItems(Consumer<CgInputFieldBuilder> options) {
        return $_field("includeDescendantWorkItems", options);
    }

    /**
     * Filter value for include descendants filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder includeDescendants() {
        return $_field("includeDescendants");
    }

    /**
     * Filter value for include descendants filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder includeDescendants(Consumer<CgInputFieldBuilder> options) {
        return $_field("includeDescendants", options);
    }

    /**
     * Filter value for label name filter. (maximum is 100 labels).
     */
    public WorkItemSavedViewFilterInputCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Filter value for label name filter. (maximum is 100 labels).
     */
    public WorkItemSavedViewFilterInputCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Filter value for milestone title filter. (maximum is 100 milestones).
     */
    public WorkItemSavedViewFilterInputCgBuilder milestoneTitle() {
        return $_field("milestoneTitle");
    }

    /**
     * Filter value for milestone title filter. (maximum is 100 milestones).
     */
    public WorkItemSavedViewFilterInputCgBuilder milestoneTitle(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneTitle", options);
    }

    /**
     * Filter value for milestone wildcard id filter. Incompatible with `milestoneTitle`.
     */
    public WorkItemSavedViewFilterInputCgBuilder milestoneWildcardId() {
        return $_field("milestoneWildcardId");
    }

    /**
     * Filter value for milestone wildcard id filter. Incompatible with `milestoneTitle`.
     */
    public WorkItemSavedViewFilterInputCgBuilder milestoneWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneWildcardId", options);
    }

    /**
     * Filter value for my reaction emoji filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder myReactionEmoji() {
        return $_field("myReactionEmoji");
    }

    /**
     * Filter value for my reaction emoji filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder myReactionEmoji(Consumer<CgInputFieldBuilder> options) {
        return $_field("myReactionEmoji", options);
    }

    /**
     * Filter value for not filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder not() {
        return $_field("not");
    }

    /**
     * Filter value for not filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder not(Consumer<WorkItemSavedViewNegatedFilterInputCgBuilder> selection) {
        return $_field("not", new WorkItemSavedViewNegatedFilterInputCgBuilder(), selection);
    }

    /**
     * Filter value for not filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder not(Consumer<WorkItemSavedViewNegatedFilterInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("not", new WorkItemSavedViewNegatedFilterInputCgBuilder(), selection, options);
    }

    /**
     * Filter values for or filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder or() {
        return $_field("or");
    }

    /**
     * Filter values for or filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder or(Consumer<WorkItemSavedViewUnionedFilterInputCgBuilder> selection) {
        return $_field("or", new WorkItemSavedViewUnionedFilterInputCgBuilder(), selection);
    }

    /**
     * Filter values for or filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder or(Consumer<WorkItemSavedViewUnionedFilterInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("or", new WorkItemSavedViewUnionedFilterInputCgBuilder(), selection, options);
    }

    /**
     * Filter value for release tag filter (maximum is 100 tags).
     */
    public WorkItemSavedViewFilterInputCgBuilder releaseTag() {
        return $_field("releaseTag");
    }

    /**
     * Filter value for release tag filter (maximum is 100 tags).
     */
    public WorkItemSavedViewFilterInputCgBuilder releaseTag(Consumer<CgInputFieldBuilder> options) {
        return $_field("releaseTag", options);
    }

    /**
     * Filter value for release tag wildcard id filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder releaseTagWildcardId() {
        return $_field("releaseTagWildcardId");
    }

    /**
     * Filter value for release tag wildcard id filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder releaseTagWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("releaseTagWildcardId", options);
    }

    /**
     * Filter value for search filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder search() {
        return $_field("search");
    }

    /**
     * Filter value for search filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder search(Consumer<CgInputFieldBuilder> options) {
        return $_field("search", options);
    }

    /**
     * Filter value for state filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder state() {
        return $_field("state");
    }

    /**
     * Filter value for state filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder state(Consumer<CgInputFieldBuilder> options) {
        return $_field("state", options);
    }

    /**
     * Filter value for subscribed filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder subscribed() {
        return $_field("subscribed");
    }

    /**
     * Filter value for subscribed filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder subscribed(Consumer<CgInputFieldBuilder> options) {
        return $_field("subscribed", options);
    }

    /**
     * Filter value for types filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder types() {
        return $_field("types");
    }

    /**
     * Filter value for types filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder types(Consumer<CgInputFieldBuilder> options) {
        return $_field("types", options);
    }

    /**
     * Filter value for updated after filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder updatedAfter() {
        return $_field("updatedAfter");
    }

    /**
     * Filter value for updated after filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder updatedAfter(Consumer<CgInputFieldBuilder> options) {
        return $_field("updatedAfter", options);
    }

    /**
     * Filter value for updated before filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder updatedBefore() {
        return $_field("updatedBefore");
    }

    /**
     * Filter value for updated before filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder updatedBefore(Consumer<CgInputFieldBuilder> options) {
        return $_field("updatedBefore", options);
    }

    /**
     * Filter value for work item type global IDs.
     */
    public WorkItemSavedViewFilterInputCgBuilder workItemTypeIds() {
        return $_field("workItemTypeIds");
    }

    /**
     * Filter value for work item type global IDs.
     */
    public WorkItemSavedViewFilterInputCgBuilder workItemTypeIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("workItemTypeIds", options);
    }

    /**
     * Filter value for custom field filter. (maximum is 100 fields).
     */
    public WorkItemSavedViewFilterInputCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter value for custom field filter. (maximum is 100 fields).
     */
    public WorkItemSavedViewFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter value for custom field filter. (maximum is 100 fields).
     */
    public WorkItemSavedViewFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }

    /**
     * Filter value for health status filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder healthStatusFilter() {
        return $_field("healthStatusFilter");
    }

    /**
     * Filter value for health status filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder healthStatusFilter(Consumer<CgInputFieldBuilder> options) {
        return $_field("healthStatusFilter", options);
    }

    /**
     * Filter value for iteration id filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder iterationId() {
        return $_field("iterationId");
    }

    /**
     * Filter value for iteration id filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder iterationId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationId", options);
    }

    /**
     * Filter value for iteration wildcard id filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder iterationWildcardId() {
        return $_field("iterationWildcardId");
    }

    /**
     * Filter value for iteration wildcard id filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder iterationWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationWildcardId", options);
    }

    /**
     * Filter value for status filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder status() {
        return $_field("status");
    }

    /**
     * Filter value for status filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection) {
        return $_field("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection);
    }

    /**
     * Filter value for status filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection, options);
    }

    /**
     * Filter value for weight filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Filter value for weight filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder weight(Consumer<CgInputFieldBuilder> options) {
        return $_field("weight", options);
    }

    /**
     * Filter value for weight wildcard id filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder weightWildcardId() {
        return $_field("weightWildcardId");
    }

    /**
     * Filter value for weight wildcard id filter.
     */
    public WorkItemSavedViewFilterInputCgBuilder weightWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("weightWildcardId", options);
    }

    /**
     * Filter value for iteration cadence id filter. (maximum is 100 IDs).
     */
    public WorkItemSavedViewFilterInputCgBuilder iterationCadenceId() {
        return $_field("iterationCadenceId");
    }

    /**
     * Filter value for iteration cadence id filter. (maximum is 100 IDs).
     */
    public WorkItemSavedViewFilterInputCgBuilder iterationCadenceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationCadenceId", options);
    }
}

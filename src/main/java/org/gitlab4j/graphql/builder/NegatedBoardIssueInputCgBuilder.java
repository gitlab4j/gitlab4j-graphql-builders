package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class NegatedBoardIssueInputCgBuilder extends CgInputBuilder<NegatedBoardIssueInputCgBuilder> {

    public NegatedBoardIssueInputCgBuilder() {
        super("NegatedBoardIssueInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public NegatedBoardIssueInputCgBuilder $_addAllFields() {
        $_field("labelName");
        $_field("authorUsername");
        $_field("myReactionEmoji");
        $_field("iids");
        $_field("milestoneTitle");
        $_field("assigneeUsername");
        $_field("releaseTag");
        $_field("types");
        $_field("workItemTypeIds");
        $_field("milestoneWildcardId");
        $_field("epicId");
        $_field("iterationTitle");
        $_field("weight");
        $_field("iterationId");
        $_field("authorUsernames");
        $_field("iterationWildcardId");
        $_field("healthStatusFilter");
        $_field("customField");
        return this;
    }

    /**
     * Filter by label name.
     */
    public NegatedBoardIssueInputCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Filter by label name.
     */
    public NegatedBoardIssueInputCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Filter by author username.
     */
    public NegatedBoardIssueInputCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Filter by author username.
     */
    public NegatedBoardIssueInputCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
     */
    public NegatedBoardIssueInputCgBuilder myReactionEmoji() {
        return $_field("myReactionEmoji");
    }

    /**
     * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
     */
    public NegatedBoardIssueInputCgBuilder myReactionEmoji(Consumer<CgInputFieldBuilder> options) {
        return $_field("myReactionEmoji", options);
    }

    /**
     * List of IIDs of issues. For example `["1", "2"]`.
     */
    public NegatedBoardIssueInputCgBuilder iids() {
        return $_field("iids");
    }

    /**
     * List of IIDs of issues. For example `["1", "2"]`.
     */
    public NegatedBoardIssueInputCgBuilder iids(Consumer<CgInputFieldBuilder> options) {
        return $_field("iids", options);
    }

    /**
     * Filter by milestone title.
     */
    public NegatedBoardIssueInputCgBuilder milestoneTitle() {
        return $_field("milestoneTitle");
    }

    /**
     * Filter by milestone title.
     */
    public NegatedBoardIssueInputCgBuilder milestoneTitle(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneTitle", options);
    }

    /**
     * Filter by assignee username.
     */
    public NegatedBoardIssueInputCgBuilder assigneeUsername() {
        return $_field("assigneeUsername");
    }

    /**
     * Filter by assignee username.
     */
    public NegatedBoardIssueInputCgBuilder assigneeUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsername", options);
    }

    /**
     * Filter by release tag.
     */
    public NegatedBoardIssueInputCgBuilder releaseTag() {
        return $_field("releaseTag");
    }

    /**
     * Filter by release tag.
     */
    public NegatedBoardIssueInputCgBuilder releaseTag(Consumer<CgInputFieldBuilder> options) {
        return $_field("releaseTag", options);
    }

    /**
     * Filter by the given issue types.
     */
    public NegatedBoardIssueInputCgBuilder types() {
        return $_field("types");
    }

    /**
     * Filter by the given issue types.
     */
    public NegatedBoardIssueInputCgBuilder types(Consumer<CgInputFieldBuilder> options) {
        return $_field("types", options);
    }

    /**
     * Filter by work item type global IDs.
     */
    public NegatedBoardIssueInputCgBuilder workItemTypeIds() {
        return $_field("workItemTypeIds");
    }

    /**
     * Filter by work item type global IDs.
     */
    public NegatedBoardIssueInputCgBuilder workItemTypeIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("workItemTypeIds", options);
    }

    /**
     * Filter by milestone ID wildcard.
     */
    public NegatedBoardIssueInputCgBuilder milestoneWildcardId() {
        return $_field("milestoneWildcardId");
    }

    /**
     * Filter by milestone ID wildcard.
     */
    public NegatedBoardIssueInputCgBuilder milestoneWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneWildcardId", options);
    }

    /**
     * Filter by epic ID. Incompatible with epicWildcardId. Deprecated in GitLab 17.5: This will be replaced by WorkItem hierarchyWidget.
     *
     * @deprecated This will be replaced by WorkItem hierarchyWidget. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public NegatedBoardIssueInputCgBuilder epicId() {
        return $_field("epicId");
    }

    /**
     * Filter by epic ID. Incompatible with epicWildcardId. Deprecated in GitLab 17.5: This will be replaced by WorkItem hierarchyWidget.
     *
     * @deprecated This will be replaced by WorkItem hierarchyWidget. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public NegatedBoardIssueInputCgBuilder epicId(Consumer<CgInputFieldBuilder> options) {
        return $_field("epicId", options);
    }

    /**
     * Filter by iteration title.
     */
    public NegatedBoardIssueInputCgBuilder iterationTitle() {
        return $_field("iterationTitle");
    }

    /**
     * Filter by iteration title.
     */
    public NegatedBoardIssueInputCgBuilder iterationTitle(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationTitle", options);
    }

    /**
     * Filter by weight.
     */
    public NegatedBoardIssueInputCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Filter by weight.
     */
    public NegatedBoardIssueInputCgBuilder weight(Consumer<CgInputFieldBuilder> options) {
        return $_field("weight", options);
    }

    /**
     * Filter by a list of iteration IDs. Incompatible with iterationWildcardId.
     */
    public NegatedBoardIssueInputCgBuilder iterationId() {
        return $_field("iterationId");
    }

    /**
     * Filter by a list of iteration IDs. Incompatible with iterationWildcardId.
     */
    public NegatedBoardIssueInputCgBuilder iterationId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationId", options);
    }

    /**
     * Filter by author usernames (maximum is 100 usernames).
     */
    public NegatedBoardIssueInputCgBuilder authorUsernames() {
        return $_field("authorUsernames");
    }

    /**
     * Filter by author usernames (maximum is 100 usernames).
     */
    public NegatedBoardIssueInputCgBuilder authorUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsernames", options);
    }

    /**
     * Filter by iteration ID wildcard.
     */
    public NegatedBoardIssueInputCgBuilder iterationWildcardId() {
        return $_field("iterationWildcardId");
    }

    /**
     * Filter by iteration ID wildcard.
     */
    public NegatedBoardIssueInputCgBuilder iterationWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationWildcardId", options);
    }

    /**
     * Health status not applied to the issue.<br>
     *                     Includes issues where health status is not set.
     */
    public NegatedBoardIssueInputCgBuilder healthStatusFilter() {
        return $_field("healthStatusFilter");
    }

    /**
     * Health status not applied to the issue.<br>
     *                     Includes issues where health status is not set.
     */
    public NegatedBoardIssueInputCgBuilder healthStatusFilter(Consumer<CgInputFieldBuilder> options) {
        return $_field("healthStatusFilter", options);
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedBoardIssueInputCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedBoardIssueInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedBoardIssueInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }
}

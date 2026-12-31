package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class BoardIssueInputCgBuilder extends CgInputBuilder<BoardIssueInputCgBuilder> {

    public BoardIssueInputCgBuilder() {
        super("BoardIssueInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public BoardIssueInputCgBuilder $_addAllFields() {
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
        $_field("not");
        $_field("or");
        $_field("search");
        $_field("assigneeWildcardId");
        $_field("confidential");
        $_field("epicWildcardId");
        $_field("includeSubepics");
        $_field("iterationWildcardId");
        $_field("iterationCadenceId");
        $_field("weightWildcardId");
        $_field("healthStatusFilter");
        $_field("customField");
        $_field("status");
        return this;
    }

    /**
     * Filter by label name.
     */
    public BoardIssueInputCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Filter by label name.
     */
    public BoardIssueInputCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Filter by author username.
     */
    public BoardIssueInputCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Filter by author username.
     */
    public BoardIssueInputCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
     */
    public BoardIssueInputCgBuilder myReactionEmoji() {
        return $_field("myReactionEmoji");
    }

    /**
     * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
     */
    public BoardIssueInputCgBuilder myReactionEmoji(Consumer<CgInputFieldBuilder> options) {
        return $_field("myReactionEmoji", options);
    }

    /**
     * List of IIDs of issues. For example `["1", "2"]`.
     */
    public BoardIssueInputCgBuilder iids() {
        return $_field("iids");
    }

    /**
     * List of IIDs of issues. For example `["1", "2"]`.
     */
    public BoardIssueInputCgBuilder iids(Consumer<CgInputFieldBuilder> options) {
        return $_field("iids", options);
    }

    /**
     * Filter by milestone title.
     */
    public BoardIssueInputCgBuilder milestoneTitle() {
        return $_field("milestoneTitle");
    }

    /**
     * Filter by milestone title.
     */
    public BoardIssueInputCgBuilder milestoneTitle(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneTitle", options);
    }

    /**
     * Filter by assignee username.
     */
    public BoardIssueInputCgBuilder assigneeUsername() {
        return $_field("assigneeUsername");
    }

    /**
     * Filter by assignee username.
     */
    public BoardIssueInputCgBuilder assigneeUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsername", options);
    }

    /**
     * Filter by release tag.
     */
    public BoardIssueInputCgBuilder releaseTag() {
        return $_field("releaseTag");
    }

    /**
     * Filter by release tag.
     */
    public BoardIssueInputCgBuilder releaseTag(Consumer<CgInputFieldBuilder> options) {
        return $_field("releaseTag", options);
    }

    /**
     * Filter by the given issue types.
     */
    public BoardIssueInputCgBuilder types() {
        return $_field("types");
    }

    /**
     * Filter by the given issue types.
     */
    public BoardIssueInputCgBuilder types(Consumer<CgInputFieldBuilder> options) {
        return $_field("types", options);
    }

    /**
     * Filter by work item type global IDs.
     */
    public BoardIssueInputCgBuilder workItemTypeIds() {
        return $_field("workItemTypeIds");
    }

    /**
     * Filter by work item type global IDs.
     */
    public BoardIssueInputCgBuilder workItemTypeIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("workItemTypeIds", options);
    }

    /**
     * Filter by milestone ID wildcard.
     */
    public BoardIssueInputCgBuilder milestoneWildcardId() {
        return $_field("milestoneWildcardId");
    }

    /**
     * Filter by milestone ID wildcard.
     */
    public BoardIssueInputCgBuilder milestoneWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneWildcardId", options);
    }

    /**
     * Filter by epic ID. Incompatible with epicWildcardId. Deprecated in GitLab 17.5: This will be replaced by WorkItem hierarchyWidget.
     *
     * @deprecated This will be replaced by WorkItem hierarchyWidget. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public BoardIssueInputCgBuilder epicId() {
        return $_field("epicId");
    }

    /**
     * Filter by epic ID. Incompatible with epicWildcardId. Deprecated in GitLab 17.5: This will be replaced by WorkItem hierarchyWidget.
     *
     * @deprecated This will be replaced by WorkItem hierarchyWidget. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public BoardIssueInputCgBuilder epicId(Consumer<CgInputFieldBuilder> options) {
        return $_field("epicId", options);
    }

    /**
     * Filter by iteration title.
     */
    public BoardIssueInputCgBuilder iterationTitle() {
        return $_field("iterationTitle");
    }

    /**
     * Filter by iteration title.
     */
    public BoardIssueInputCgBuilder iterationTitle(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationTitle", options);
    }

    /**
     * Filter by weight.
     */
    public BoardIssueInputCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Filter by weight.
     */
    public BoardIssueInputCgBuilder weight(Consumer<CgInputFieldBuilder> options) {
        return $_field("weight", options);
    }

    /**
     * Filter by a list of iteration IDs. Incompatible with iterationWildcardId.
     */
    public BoardIssueInputCgBuilder iterationId() {
        return $_field("iterationId");
    }

    /**
     * Filter by a list of iteration IDs. Incompatible with iterationWildcardId.
     */
    public BoardIssueInputCgBuilder iterationId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationId", options);
    }

    /**
     * List of negated arguments.
     */
    public BoardIssueInputCgBuilder not() {
        return $_field("not");
    }

    /**
     * List of negated arguments.
     */
    public BoardIssueInputCgBuilder not(Consumer<NegatedBoardIssueInputCgBuilder> selection) {
        return $_field("not", new NegatedBoardIssueInputCgBuilder(), selection);
    }

    /**
     * List of negated arguments.
     */
    public BoardIssueInputCgBuilder not(Consumer<NegatedBoardIssueInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("not", new NegatedBoardIssueInputCgBuilder(), selection, options);
    }

    /**
     * List of arguments with inclusive OR.
     */
    public BoardIssueInputCgBuilder or() {
        return $_field("or");
    }

    /**
     * List of arguments with inclusive OR.
     */
    public BoardIssueInputCgBuilder or(Consumer<UnionedIssueFilterInputCgBuilder> selection) {
        return $_field("or", new UnionedIssueFilterInputCgBuilder(), selection);
    }

    /**
     * List of arguments with inclusive OR.
     */
    public BoardIssueInputCgBuilder or(Consumer<UnionedIssueFilterInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("or", new UnionedIssueFilterInputCgBuilder(), selection, options);
    }

    /**
     * Search query for issue title or description.
     */
    public BoardIssueInputCgBuilder search() {
        return $_field("search");
    }

    /**
     * Search query for issue title or description.
     */
    public BoardIssueInputCgBuilder search(Consumer<CgInputFieldBuilder> options) {
        return $_field("search", options);
    }

    /**
     * Filter by assignee wildcard. Incompatible with assigneeUsername and assigneeUsernames.
     */
    public BoardIssueInputCgBuilder assigneeWildcardId() {
        return $_field("assigneeWildcardId");
    }

    /**
     * Filter by assignee wildcard. Incompatible with assigneeUsername and assigneeUsernames.
     */
    public BoardIssueInputCgBuilder assigneeWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeWildcardId", options);
    }

    /**
     * Filter by confidentiality.
     */
    public BoardIssueInputCgBuilder confidential() {
        return $_field("confidential");
    }

    /**
     * Filter by confidentiality.
     */
    public BoardIssueInputCgBuilder confidential(Consumer<CgInputFieldBuilder> options) {
        return $_field("confidential", options);
    }

    /**
     * Filter by epic ID wildcard. Incompatible with epicId.
     */
    public BoardIssueInputCgBuilder epicWildcardId() {
        return $_field("epicWildcardId");
    }

    /**
     * Filter by epic ID wildcard. Incompatible with epicId.
     */
    public BoardIssueInputCgBuilder epicWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("epicWildcardId", options);
    }

    /**
     * Whether to include subepics when filtering issues by epicId.
     */
    public BoardIssueInputCgBuilder includeSubepics() {
        return $_field("includeSubepics");
    }

    /**
     * Whether to include subepics when filtering issues by epicId.
     */
    public BoardIssueInputCgBuilder includeSubepics(Consumer<CgInputFieldBuilder> options) {
        return $_field("includeSubepics", options);
    }

    /**
     * Filter by iteration ID wildcard.
     */
    public BoardIssueInputCgBuilder iterationWildcardId() {
        return $_field("iterationWildcardId");
    }

    /**
     * Filter by iteration ID wildcard.
     */
    public BoardIssueInputCgBuilder iterationWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationWildcardId", options);
    }

    /**
     * Filter by a list of iteration cadence IDs.
     */
    public BoardIssueInputCgBuilder iterationCadenceId() {
        return $_field("iterationCadenceId");
    }

    /**
     * Filter by a list of iteration cadence IDs.
     */
    public BoardIssueInputCgBuilder iterationCadenceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationCadenceId", options);
    }

    /**
     * Filter by weight ID wildcard. Incompatible with weight.
     */
    public BoardIssueInputCgBuilder weightWildcardId() {
        return $_field("weightWildcardId");
    }

    /**
     * Filter by weight ID wildcard. Incompatible with weight.
     */
    public BoardIssueInputCgBuilder weightWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("weightWildcardId", options);
    }

    /**
     * Health status of the issue, "none" and "any" values are supported.
     */
    public BoardIssueInputCgBuilder healthStatusFilter() {
        return $_field("healthStatusFilter");
    }

    /**
     * Health status of the issue, "none" and "any" values are supported.
     */
    public BoardIssueInputCgBuilder healthStatusFilter(Consumer<CgInputFieldBuilder> options) {
        return $_field("healthStatusFilter", options);
    }

    /**
     * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
     */
    public BoardIssueInputCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
     */
    public BoardIssueInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
     */
    public BoardIssueInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }

    /**
     * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
     */
    public BoardIssueInputCgBuilder status() {
        return $_field("status");
    }

    /**
     * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
     */
    public BoardIssueInputCgBuilder status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection) {
        return $_field("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection);
    }

    /**
     * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
     */
    public BoardIssueInputCgBuilder status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection, options);
    }
}

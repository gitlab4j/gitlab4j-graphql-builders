package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class NegatedEpicBoardIssueInputCgBuilder extends CgInputBuilder<NegatedEpicBoardIssueInputCgBuilder> {

    public NegatedEpicBoardIssueInputCgBuilder() {
        super("NegatedEpicBoardIssueInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public NegatedEpicBoardIssueInputCgBuilder $_addAllFields() {
        $_field("labelName");
        $_field("authorUsername");
        $_field("myReactionEmoji");
        $_field("authorUsernames");
        $_field("customField");
        return this;
    }

    /**
     * Filter by label name.
     */
    public NegatedEpicBoardIssueInputCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Filter by label name.
     */
    public NegatedEpicBoardIssueInputCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Filter by author username.
     */
    public NegatedEpicBoardIssueInputCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Filter by author username.
     */
    public NegatedEpicBoardIssueInputCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
     */
    public NegatedEpicBoardIssueInputCgBuilder myReactionEmoji() {
        return $_field("myReactionEmoji");
    }

    /**
     * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
     */
    public NegatedEpicBoardIssueInputCgBuilder myReactionEmoji(Consumer<CgInputFieldBuilder> options) {
        return $_field("myReactionEmoji", options);
    }

    /**
     * Filter by author usernames (maximum is 100 usernames).
     */
    public NegatedEpicBoardIssueInputCgBuilder authorUsernames() {
        return $_field("authorUsernames");
    }

    /**
     * Filter by author usernames (maximum is 100 usernames).
     */
    public NegatedEpicBoardIssueInputCgBuilder authorUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsernames", options);
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedEpicBoardIssueInputCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedEpicBoardIssueInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter by negated custom fields. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NegatedEpicBoardIssueInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }
}

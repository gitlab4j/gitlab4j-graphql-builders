package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class EpicFiltersCgBuilder extends CgInputBuilder<EpicFiltersCgBuilder> {

    public EpicFiltersCgBuilder() {
        super("EpicFilters");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public EpicFiltersCgBuilder $_addAllFields() {
        $_field("labelName");
        $_field("authorUsername");
        $_field("myReactionEmoji");
        $_field("not");
        $_field("or");
        $_field("search");
        $_field("confidential");
        $_field("customField");
        return this;
    }

    /**
     * Filter by label name.
     */
    public EpicFiltersCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Filter by label name.
     */
    public EpicFiltersCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Filter by author username.
     */
    public EpicFiltersCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Filter by author username.
     */
    public EpicFiltersCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
     */
    public EpicFiltersCgBuilder myReactionEmoji() {
        return $_field("myReactionEmoji");
    }

    /**
     * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
     */
    public EpicFiltersCgBuilder myReactionEmoji(Consumer<CgInputFieldBuilder> options) {
        return $_field("myReactionEmoji", options);
    }

    /**
     * Negated epic arguments.
     */
    public EpicFiltersCgBuilder not() {
        return $_field("not");
    }

    /**
     * Negated epic arguments.
     */
    public EpicFiltersCgBuilder not(Consumer<NegatedEpicBoardIssueInputCgBuilder> selection) {
        return $_field("not", new NegatedEpicBoardIssueInputCgBuilder(), selection);
    }

    /**
     * Negated epic arguments.
     */
    public EpicFiltersCgBuilder not(Consumer<NegatedEpicBoardIssueInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("not", new NegatedEpicBoardIssueInputCgBuilder(), selection, options);
    }

    /**
     * List of arguments with inclusive OR.
     */
    public EpicFiltersCgBuilder or() {
        return $_field("or");
    }

    /**
     * List of arguments with inclusive OR.
     */
    public EpicFiltersCgBuilder or(Consumer<UnionedEpicFilterInputCgBuilder> selection) {
        return $_field("or", new UnionedEpicFilterInputCgBuilder(), selection);
    }

    /**
     * List of arguments with inclusive OR.
     */
    public EpicFiltersCgBuilder or(Consumer<UnionedEpicFilterInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("or", new UnionedEpicFilterInputCgBuilder(), selection, options);
    }

    /**
     * Search query for epic title or description.
     */
    public EpicFiltersCgBuilder search() {
        return $_field("search");
    }

    /**
     * Search query for epic title or description.
     */
    public EpicFiltersCgBuilder search(Consumer<CgInputFieldBuilder> options) {
        return $_field("search", options);
    }

    /**
     * Filter by confidentiality.
     */
    public EpicFiltersCgBuilder confidential() {
        return $_field("confidential");
    }

    /**
     * Filter by confidentiality.
     */
    public EpicFiltersCgBuilder confidential(Consumer<CgInputFieldBuilder> options) {
        return $_field("confidential", options);
    }

    /**
     * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
     */
    public EpicFiltersCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
     */
    public EpicFiltersCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
     */
    public EpicFiltersCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }
}

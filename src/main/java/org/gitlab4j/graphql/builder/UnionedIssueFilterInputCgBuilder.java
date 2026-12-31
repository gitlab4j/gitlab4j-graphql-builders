package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class UnionedIssueFilterInputCgBuilder extends CgInputBuilder<UnionedIssueFilterInputCgBuilder> {

    public UnionedIssueFilterInputCgBuilder() {
        super("UnionedIssueFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public UnionedIssueFilterInputCgBuilder $_addAllFields() {
        $_field("assigneeUsernames");
        $_field("authorUsernames");
        $_field("labelNames");
        $_field("customField");
        return this;
    }

    /**
     * Filters issues that are assigned to at least one of the given users.
     */
    public UnionedIssueFilterInputCgBuilder assigneeUsernames() {
        return $_field("assigneeUsernames");
    }

    /**
     * Filters issues that are assigned to at least one of the given users.
     */
    public UnionedIssueFilterInputCgBuilder assigneeUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsernames", options);
    }

    /**
     * Filters issues that are authored by one of the given users.
     */
    public UnionedIssueFilterInputCgBuilder authorUsernames() {
        return $_field("authorUsernames");
    }

    /**
     * Filters issues that are authored by one of the given users.
     */
    public UnionedIssueFilterInputCgBuilder authorUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsernames", options);
    }

    /**
     * Filters issues that have at least one of the given labels.
     */
    public UnionedIssueFilterInputCgBuilder labelNames() {
        return $_field("labelNames");
    }

    /**
     * Filters issues that have at least one of the given labels.
     */
    public UnionedIssueFilterInputCgBuilder labelNames(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelNames", options);
    }

    /**
     * Filter custom fields by one of the given values. Introduced in GitLab 18.4: Status: Experiment.
     */
    public UnionedIssueFilterInputCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter custom fields by one of the given values. Introduced in GitLab 18.4: Status: Experiment.
     */
    public UnionedIssueFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter custom fields by one of the given values. Introduced in GitLab 18.4: Status: Experiment.
     */
    public UnionedIssueFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }
}

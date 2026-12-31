package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class UnionedWorkItemFilterInputCgBuilder extends CgInputBuilder<UnionedWorkItemFilterInputCgBuilder> {

    public UnionedWorkItemFilterInputCgBuilder() {
        super("UnionedWorkItemFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public UnionedWorkItemFilterInputCgBuilder $_addAllFields() {
        $_field("assigneeUsernames");
        $_field("authorUsernames");
        $_field("labelNames");
        $_field("customField");
        return this;
    }

    /**
     * Filters work items that are assigned to at least one of the given users (maximum is 100 usernames).
     */
    public UnionedWorkItemFilterInputCgBuilder assigneeUsernames() {
        return $_field("assigneeUsernames");
    }

    /**
     * Filters work items that are assigned to at least one of the given users (maximum is 100 usernames).
     */
    public UnionedWorkItemFilterInputCgBuilder assigneeUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsernames", options);
    }

    /**
     * Filters work items that are authored by one of the given users (maximum is 100 usernames).
     */
    public UnionedWorkItemFilterInputCgBuilder authorUsernames() {
        return $_field("authorUsernames");
    }

    /**
     * Filters work items that are authored by one of the given users (maximum is 100 usernames).
     */
    public UnionedWorkItemFilterInputCgBuilder authorUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsernames", options);
    }

    /**
     * Filters work items that have at least one of the given labels (maximum is 100 labels).
     */
    public UnionedWorkItemFilterInputCgBuilder labelNames() {
        return $_field("labelNames");
    }

    /**
     * Filters work items that have at least one of the given labels (maximum is 100 labels).
     */
    public UnionedWorkItemFilterInputCgBuilder labelNames(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelNames", options);
    }

    /**
     * Filter custom fields by one of the given values. Introduced in GitLab 18.4: Status: Experiment.
     */
    public UnionedWorkItemFilterInputCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter custom fields by one of the given values. Introduced in GitLab 18.4: Status: Experiment.
     */
    public UnionedWorkItemFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter custom fields by one of the given values. Introduced in GitLab 18.4: Status: Experiment.
     */
    public UnionedWorkItemFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemSavedViewUnionedFilterInputCgBuilder extends CgInputBuilder<WorkItemSavedViewUnionedFilterInputCgBuilder> {

    public WorkItemSavedViewUnionedFilterInputCgBuilder() {
        super("WorkItemSavedViewUnionedFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemSavedViewUnionedFilterInputCgBuilder $_addAllFields() {
        $_field("assigneeUsernames");
        $_field("authorUsernames");
        $_field("labelNames");
        $_field("customField");
        return this;
    }

    /**
     * Filter value for unioned assignee usernames filter. (maximum is 100 usernames).
     */
    public WorkItemSavedViewUnionedFilterInputCgBuilder assigneeUsernames() {
        return $_field("assigneeUsernames");
    }

    /**
     * Filter value for unioned assignee usernames filter. (maximum is 100 usernames).
     */
    public WorkItemSavedViewUnionedFilterInputCgBuilder assigneeUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsernames", options);
    }

    /**
     * Filter value for unioned author usernames filter. (maximum is 100 usernames).
     */
    public WorkItemSavedViewUnionedFilterInputCgBuilder authorUsernames() {
        return $_field("authorUsernames");
    }

    /**
     * Filter value for unioned author usernames filter. (maximum is 100 usernames).
     */
    public WorkItemSavedViewUnionedFilterInputCgBuilder authorUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsernames", options);
    }

    /**
     * Filter value for unioned label names filter.(maximum is 100 labels).
     */
    public WorkItemSavedViewUnionedFilterInputCgBuilder labelNames() {
        return $_field("labelNames");
    }

    /**
     * Filter value for unioned label names filter.(maximum is 100 labels).
     */
    public WorkItemSavedViewUnionedFilterInputCgBuilder labelNames(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelNames", options);
    }

    /**
     * Filter value for unioned custom field filter.
     */
    public WorkItemSavedViewUnionedFilterInputCgBuilder customField() {
        return $_field("customField");
    }

    /**
     * Filter value for unioned custom field filter.
     */
    public WorkItemSavedViewUnionedFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
    }

    /**
     * Filter value for unioned custom field filter.
     */
    public WorkItemSavedViewUnionedFilterInputCgBuilder customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
    }
}

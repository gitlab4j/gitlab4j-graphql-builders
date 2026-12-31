package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetStartAndDueDateUpdateInputCgBuilder extends CgInputBuilder<WorkItemWidgetStartAndDueDateUpdateInputCgBuilder> {

    public WorkItemWidgetStartAndDueDateUpdateInputCgBuilder() {
        super("WorkItemWidgetStartAndDueDateUpdateInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetStartAndDueDateUpdateInputCgBuilder $_addAllFields() {
        $_field("dueDate");
        $_field("startDate");
        $_field("isFixed");
        return this;
    }

    /**
     * Due date for the work item.
     */
    public WorkItemWidgetStartAndDueDateUpdateInputCgBuilder dueDate() {
        return $_field("dueDate");
    }

    /**
     * Due date for the work item.
     */
    public WorkItemWidgetStartAndDueDateUpdateInputCgBuilder dueDate(Consumer<CgInputFieldBuilder> options) {
        return $_field("dueDate", options);
    }

    /**
     * Start date for the work item.
     */
    public WorkItemWidgetStartAndDueDateUpdateInputCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Start date for the work item.
     */
    public WorkItemWidgetStartAndDueDateUpdateInputCgBuilder startDate(Consumer<CgInputFieldBuilder> options) {
        return $_field("startDate", options);
    }

    /**
     * Indicates if the work item is using fixed dates.
     */
    public WorkItemWidgetStartAndDueDateUpdateInputCgBuilder isFixed() {
        return $_field("isFixed");
    }

    /**
     * Indicates if the work item is using fixed dates.
     */
    public WorkItemWidgetStartAndDueDateUpdateInputCgBuilder isFixed(Consumer<CgInputFieldBuilder> options) {
        return $_field("isFixed", options);
    }
}

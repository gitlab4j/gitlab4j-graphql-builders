package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetDescriptionInputCgBuilder extends CgInputBuilder<WorkItemWidgetDescriptionInputCgBuilder> {

    public WorkItemWidgetDescriptionInputCgBuilder() {
        super("WorkItemWidgetDescriptionInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetDescriptionInputCgBuilder $_addAllFields() {
        $_field("description");
        $_field("taskListToggle");
        return this;
    }

    /**
     * Description of the work item.
     */
    public WorkItemWidgetDescriptionInputCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the work item.
     */
    public WorkItemWidgetDescriptionInputCgBuilder description(Consumer<CgInputFieldBuilder> options) {
        return $_field("description", options);
    }

    /**
     * Toggle a single task list item instead of replacing the full description. Only supported when updating a work item.
     */
    public WorkItemWidgetDescriptionInputCgBuilder taskListToggle() {
        return $_field("taskListToggle");
    }

    /**
     * Toggle a single task list item instead of replacing the full description. Only supported when updating a work item.
     */
    public WorkItemWidgetDescriptionInputCgBuilder taskListToggle(Consumer<TaskListToggleInputCgBuilder> selection) {
        return $_field("taskListToggle", new TaskListToggleInputCgBuilder(), selection);
    }

    /**
     * Toggle a single task list item instead of replacing the full description. Only supported when updating a work item.
     */
    public WorkItemWidgetDescriptionInputCgBuilder taskListToggle(Consumer<TaskListToggleInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("taskListToggle", new TaskListToggleInputCgBuilder(), selection, options);
    }
}

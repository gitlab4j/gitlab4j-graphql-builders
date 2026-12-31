package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetCurrentUserTodosInputCgBuilder extends CgInputBuilder<WorkItemWidgetCurrentUserTodosInputCgBuilder> {

    public WorkItemWidgetCurrentUserTodosInputCgBuilder() {
        super("WorkItemWidgetCurrentUserTodosInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetCurrentUserTodosInputCgBuilder $_addAllFields() {
        $_field("action");
        $_field("todoId");
        return this;
    }

    /**
     * Action for the update.
     */
    public WorkItemWidgetCurrentUserTodosInputCgBuilder action() {
        return $_field("action");
    }

    /**
     * Action for the update.
     */
    public WorkItemWidgetCurrentUserTodosInputCgBuilder action(Consumer<CgInputFieldBuilder> options) {
        return $_field("action", options);
    }

    /**
     * Global ID of the to-do. If not present, all to-dos of the work item will be updated.
     */
    public WorkItemWidgetCurrentUserTodosInputCgBuilder todoId() {
        return $_field("todoId");
    }

    /**
     * Global ID of the to-do. If not present, all to-dos of the work item will be updated.
     */
    public WorkItemWidgetCurrentUserTodosInputCgBuilder todoId(Consumer<CgInputFieldBuilder> options) {
        return $_field("todoId", options);
    }
}

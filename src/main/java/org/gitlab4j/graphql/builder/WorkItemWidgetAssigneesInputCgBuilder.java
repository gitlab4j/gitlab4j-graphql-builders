package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetAssigneesInputCgBuilder extends CgInputBuilder<WorkItemWidgetAssigneesInputCgBuilder> {

    public WorkItemWidgetAssigneesInputCgBuilder() {
        super("WorkItemWidgetAssigneesInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetAssigneesInputCgBuilder $_addAllFields() {
        $_field("assigneeIds");
        return this;
    }

    /**
     * Global IDs of assignees.
     */
    public WorkItemWidgetAssigneesInputCgBuilder assigneeIds() {
        return $_field("assigneeIds");
    }

    /**
     * Global IDs of assignees.
     */
    public WorkItemWidgetAssigneesInputCgBuilder assigneeIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeIds", options);
    }
}

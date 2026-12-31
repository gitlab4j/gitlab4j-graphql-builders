package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetIterationInputCgBuilder extends CgInputBuilder<WorkItemWidgetIterationInputCgBuilder> {

    public WorkItemWidgetIterationInputCgBuilder() {
        super("WorkItemWidgetIterationInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetIterationInputCgBuilder $_addAllFields() {
        $_field("iterationId");
        return this;
    }

    /**
     * Iteration to assign to the work item.
     */
    public WorkItemWidgetIterationInputCgBuilder iterationId() {
        return $_field("iterationId");
    }

    /**
     * Iteration to assign to the work item.
     */
    public WorkItemWidgetIterationInputCgBuilder iterationId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationId", options);
    }
}

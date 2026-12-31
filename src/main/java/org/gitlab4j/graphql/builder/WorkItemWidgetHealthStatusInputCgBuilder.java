package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetHealthStatusInputCgBuilder extends CgInputBuilder<WorkItemWidgetHealthStatusInputCgBuilder> {

    public WorkItemWidgetHealthStatusInputCgBuilder() {
        super("WorkItemWidgetHealthStatusInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetHealthStatusInputCgBuilder $_addAllFields() {
        $_field("healthStatus");
        return this;
    }

    /**
     * Health status to be assigned to the work item.
     */
    public WorkItemWidgetHealthStatusInputCgBuilder healthStatus() {
        return $_field("healthStatus");
    }

    /**
     * Health status to be assigned to the work item.
     */
    public WorkItemWidgetHealthStatusInputCgBuilder healthStatus(Consumer<CgInputFieldBuilder> options) {
        return $_field("healthStatus", options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetColorInputCgBuilder extends CgInputBuilder<WorkItemWidgetColorInputCgBuilder> {

    public WorkItemWidgetColorInputCgBuilder() {
        super("WorkItemWidgetColorInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetColorInputCgBuilder $_addAllFields() {
        $_field("color");
        return this;
    }

    /**
     * Color of the work item.
     */
    public WorkItemWidgetColorInputCgBuilder color() {
        return $_field("color");
    }

    /**
     * Color of the work item.
     */
    public WorkItemWidgetColorInputCgBuilder color(Consumer<CgInputFieldBuilder> options) {
        return $_field("color", options);
    }
}

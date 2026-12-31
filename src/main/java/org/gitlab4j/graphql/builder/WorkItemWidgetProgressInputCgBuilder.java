package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetProgressInputCgBuilder extends CgInputBuilder<WorkItemWidgetProgressInputCgBuilder> {

    public WorkItemWidgetProgressInputCgBuilder() {
        super("WorkItemWidgetProgressInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetProgressInputCgBuilder $_addAllFields() {
        $_field("currentValue");
        $_field("startValue");
        $_field("endValue");
        return this;
    }

    /**
     * Current progress value of the work item.
     */
    public WorkItemWidgetProgressInputCgBuilder currentValue() {
        return $_field("currentValue");
    }

    /**
     * Current progress value of the work item.
     */
    public WorkItemWidgetProgressInputCgBuilder currentValue(Consumer<CgInputFieldBuilder> options) {
        return $_field("currentValue", options);
    }

    /**
     * Start value of the work item.
     */
    public WorkItemWidgetProgressInputCgBuilder startValue() {
        return $_field("startValue");
    }

    /**
     * Start value of the work item.
     */
    public WorkItemWidgetProgressInputCgBuilder startValue(Consumer<CgInputFieldBuilder> options) {
        return $_field("startValue", options);
    }

    /**
     * End value of the work item.
     */
    public WorkItemWidgetProgressInputCgBuilder endValue() {
        return $_field("endValue");
    }

    /**
     * End value of the work item.
     */
    public WorkItemWidgetProgressInputCgBuilder endValue(Consumer<CgInputFieldBuilder> options) {
        return $_field("endValue", options);
    }
}

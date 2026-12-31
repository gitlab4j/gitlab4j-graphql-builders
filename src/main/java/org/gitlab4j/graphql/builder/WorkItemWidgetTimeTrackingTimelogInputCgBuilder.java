package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetTimeTrackingTimelogInputCgBuilder extends CgInputBuilder<WorkItemWidgetTimeTrackingTimelogInputCgBuilder> {

    public WorkItemWidgetTimeTrackingTimelogInputCgBuilder() {
        super("WorkItemWidgetTimeTrackingTimelogInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetTimeTrackingTimelogInputCgBuilder $_addAllFields() {
        $_field("timeSpent");
        $_field("spentAt");
        $_field("summary");
        return this;
    }

    /**
     * Amount of time spent in human readable format. For example: 1h 30m.
     */
    public WorkItemWidgetTimeTrackingTimelogInputCgBuilder timeSpent() {
        return $_field("timeSpent");
    }

    /**
     * Amount of time spent in human readable format. For example: 1h 30m.
     */
    public WorkItemWidgetTimeTrackingTimelogInputCgBuilder timeSpent(Consumer<CgInputFieldBuilder> options) {
        return $_field("timeSpent", options);
    }

    /**
     * Timestamp of when the time tracked was spent at, if not provided would be set to current timestamp.
     */
    public WorkItemWidgetTimeTrackingTimelogInputCgBuilder spentAt() {
        return $_field("spentAt");
    }

    /**
     * Timestamp of when the time tracked was spent at, if not provided would be set to current timestamp.
     */
    public WorkItemWidgetTimeTrackingTimelogInputCgBuilder spentAt(Consumer<CgInputFieldBuilder> options) {
        return $_field("spentAt", options);
    }

    /**
     * Summary of how the time was spent.
     */
    public WorkItemWidgetTimeTrackingTimelogInputCgBuilder summary() {
        return $_field("summary");
    }

    /**
     * Summary of how the time was spent.
     */
    public WorkItemWidgetTimeTrackingTimelogInputCgBuilder summary(Consumer<CgInputFieldBuilder> options) {
        return $_field("summary", options);
    }
}

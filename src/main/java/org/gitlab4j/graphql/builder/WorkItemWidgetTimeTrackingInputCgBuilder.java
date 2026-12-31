package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetTimeTrackingInputCgBuilder extends CgInputBuilder<WorkItemWidgetTimeTrackingInputCgBuilder> {

    public WorkItemWidgetTimeTrackingInputCgBuilder() {
        super("WorkItemWidgetTimeTrackingInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetTimeTrackingInputCgBuilder $_addAllFields() {
        $_field("timeEstimate");
        $_field("timelog");
        return this;
    }

    /**
     * Time estimate for the work item in human readable format. For example: 1h 30m.
     */
    public WorkItemWidgetTimeTrackingInputCgBuilder timeEstimate() {
        return $_field("timeEstimate");
    }

    /**
     * Time estimate for the work item in human readable format. For example: 1h 30m.
     */
    public WorkItemWidgetTimeTrackingInputCgBuilder timeEstimate(Consumer<CgInputFieldBuilder> options) {
        return $_field("timeEstimate", options);
    }

    /**
     * Timelog data for time spent on the work item.
     */
    public WorkItemWidgetTimeTrackingInputCgBuilder timelog() {
        return $_field("timelog");
    }

    /**
     * Timelog data for time spent on the work item.
     */
    public WorkItemWidgetTimeTrackingInputCgBuilder timelog(Consumer<WorkItemWidgetTimeTrackingTimelogInputCgBuilder> selection) {
        return $_field("timelog", new WorkItemWidgetTimeTrackingTimelogInputCgBuilder(), selection);
    }

    /**
     * Timelog data for time spent on the work item.
     */
    public WorkItemWidgetTimeTrackingInputCgBuilder timelog(Consumer<WorkItemWidgetTimeTrackingTimelogInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("timelog", new WorkItemWidgetTimeTrackingTimelogInputCgBuilder(), selection, options);
    }
}

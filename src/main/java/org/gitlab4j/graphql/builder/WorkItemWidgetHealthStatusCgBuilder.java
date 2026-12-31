package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a health status widget
 */
public class WorkItemWidgetHealthStatusCgBuilder extends CgTypeBuilder<WorkItemWidgetHealthStatusCgBuilder> {

    public WorkItemWidgetHealthStatusCgBuilder() {
        super("WorkItemWidgetHealthStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetHealthStatusCgBuilder $_addAllFields() {
        $_field("healthStatus");
        $_field("type");
        return this;
    }

    /**
     * Health status of the work item.
     */
    public WorkItemWidgetHealthStatusCgBuilder healthStatus() {
        return $_field("healthStatus");
    }

    /**
     * Health status of the work item.
     */
    public WorkItemWidgetHealthStatusCgBuilder healthStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("healthStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rolled up health status of the work item. Introduced in GitLab 17.3: Status: Experiment.
     */
    public WorkItemWidgetHealthStatusCgBuilder rolledUpHealthStatus(Consumer<WorkItemWidgetHealthStatusCountCgBuilder> selection) {
        return $_field("rolledUpHealthStatus", new WorkItemWidgetHealthStatusCountCgBuilder(), selection);
    }

    /**
     * Rolled up health status of the work item. Introduced in GitLab 17.3: Status: Experiment.
     */
    public WorkItemWidgetHealthStatusCgBuilder rolledUpHealthStatus(WorkItemWidgetHealthStatusCountCgBuilder selection) {
        return $_field("rolledUpHealthStatus", selection);
    }

    /**
     * Rolled up health status of the work item. Introduced in GitLab 17.3: Status: Experiment.
     */
    public WorkItemWidgetHealthStatusCgBuilder rolledUpHealthStatus(Consumer<WorkItemWidgetHealthStatusCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rolledUpHealthStatus", new WorkItemWidgetHealthStatusCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rolled up health status of the work item. Introduced in GitLab 17.3: Status: Experiment.
     */
    public WorkItemWidgetHealthStatusCgBuilder rolledUpHealthStatus(WorkItemWidgetHealthStatusCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rolledUpHealthStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetHealthStatusCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetHealthStatusCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}

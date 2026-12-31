package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents status widget
 */
public class WorkItemWidgetStatusCgBuilder extends CgTypeBuilder<WorkItemWidgetStatusCgBuilder> {

    public WorkItemWidgetStatusCgBuilder() {
        super("WorkItemWidgetStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetStatusCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Status assigned to work item. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemWidgetStatusCgBuilder status(Consumer<WorkItemStatusCgBuilder> selection) {
        return $_field("status", new WorkItemStatusCgBuilder(), selection);
    }

    /**
     * Status assigned to work item. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemWidgetStatusCgBuilder status(WorkItemStatusCgBuilder selection) {
        return $_field("status", selection);
    }

    /**
     * Status assigned to work item. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemWidgetStatusCgBuilder status(Consumer<WorkItemStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new WorkItemStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status assigned to work item. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemWidgetStatusCgBuilder status(WorkItemStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetStatusCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetStatusCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}

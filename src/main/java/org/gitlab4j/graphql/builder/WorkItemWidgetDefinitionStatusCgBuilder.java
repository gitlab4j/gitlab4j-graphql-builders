package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Status widget definition
 */
public class WorkItemWidgetDefinitionStatusCgBuilder extends CgTypeBuilder<WorkItemWidgetDefinitionStatusCgBuilder> {

    public WorkItemWidgetDefinitionStatusCgBuilder() {
        super("WorkItemWidgetDefinitionStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Allowed statuses for the work item type. Introduced in GitLab 17.8: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder allowedStatuses(Consumer<WorkItemStatusCgBuilder> selection) {
        return $_field("allowedStatuses", new WorkItemStatusCgBuilder(), selection);
    }

    /**
     * Allowed statuses for the work item type. Introduced in GitLab 17.8: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder allowedStatuses(WorkItemStatusCgBuilder selection) {
        return $_field("allowedStatuses", selection);
    }

    /**
     * Allowed statuses for the work item type. Introduced in GitLab 17.8: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder allowedStatuses(Consumer<WorkItemStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowedStatuses", new WorkItemStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Allowed statuses for the work item type. Introduced in GitLab 17.8: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder allowedStatuses(WorkItemStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowedStatuses", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default status for the `Closed` state for given work item type. Introduced in GitLab 18.0: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder defaultClosedStatus(Consumer<WorkItemStatusCgBuilder> selection) {
        return $_field("defaultClosedStatus", new WorkItemStatusCgBuilder(), selection);
    }

    /**
     * Default status for the `Closed` state for given work item type. Introduced in GitLab 18.0: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder defaultClosedStatus(WorkItemStatusCgBuilder selection) {
        return $_field("defaultClosedStatus", selection);
    }

    /**
     * Default status for the `Closed` state for given work item type. Introduced in GitLab 18.0: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder defaultClosedStatus(Consumer<WorkItemStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultClosedStatus", new WorkItemStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default status for the `Closed` state for given work item type. Introduced in GitLab 18.0: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder defaultClosedStatus(WorkItemStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultClosedStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default status for the `Open` state for given work item type. Introduced in GitLab 18.0: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder defaultOpenStatus(Consumer<WorkItemStatusCgBuilder> selection) {
        return $_field("defaultOpenStatus", new WorkItemStatusCgBuilder(), selection);
    }

    /**
     * Default status for the `Open` state for given work item type. Introduced in GitLab 18.0: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder defaultOpenStatus(WorkItemStatusCgBuilder selection) {
        return $_field("defaultOpenStatus", selection);
    }

    /**
     * Default status for the `Open` state for given work item type. Introduced in GitLab 18.0: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder defaultOpenStatus(Consumer<WorkItemStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultOpenStatus", new WorkItemStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default status for the `Open` state for given work item type. Introduced in GitLab 18.0: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder defaultOpenStatus(WorkItemStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultOpenStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionStatusCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}

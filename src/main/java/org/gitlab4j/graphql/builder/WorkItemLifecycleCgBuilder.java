package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a lifecycle for work items
 */
public class WorkItemLifecycleCgBuilder extends CgTypeBuilder<WorkItemLifecycleCgBuilder> {

    public WorkItemLifecycleCgBuilder() {
        super("WorkItemLifecycle");
    }

    /**
     * Default closed status of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder defaultClosedStatus(Consumer<WorkItemStatusCgBuilder> selection) {
        return $_field("defaultClosedStatus", new WorkItemStatusCgBuilder(), selection);
    }

    /**
     * Default closed status of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder defaultClosedStatus(WorkItemStatusCgBuilder selection) {
        return $_field("defaultClosedStatus", selection);
    }

    /**
     * Default closed status of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder defaultClosedStatus(Consumer<WorkItemStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultClosedStatus", new WorkItemStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default closed status of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder defaultClosedStatus(WorkItemStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultClosedStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default duplicate status of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder defaultDuplicateStatus(Consumer<WorkItemStatusCgBuilder> selection) {
        return $_field("defaultDuplicateStatus", new WorkItemStatusCgBuilder(), selection);
    }

    /**
     * Default duplicate status of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder defaultDuplicateStatus(WorkItemStatusCgBuilder selection) {
        return $_field("defaultDuplicateStatus", selection);
    }

    /**
     * Default duplicate status of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder defaultDuplicateStatus(Consumer<WorkItemStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultDuplicateStatus", new WorkItemStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default duplicate status of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder defaultDuplicateStatus(WorkItemStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultDuplicateStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default open status of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder defaultOpenStatus(Consumer<WorkItemStatusCgBuilder> selection) {
        return $_field("defaultOpenStatus", new WorkItemStatusCgBuilder(), selection);
    }

    /**
     * Default open status of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder defaultOpenStatus(WorkItemStatusCgBuilder selection) {
        return $_field("defaultOpenStatus", selection);
    }

    /**
     * Default open status of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder defaultOpenStatus(Consumer<WorkItemStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultOpenStatus", new WorkItemStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default open status of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder defaultOpenStatus(WorkItemStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultOpenStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item counts by status for the lifecycle. Introduced in GitLab 18.4: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder statusCounts(Consumer<WorkItemStatusCountCgBuilder> selection) {
        return $_field("statusCounts", new WorkItemStatusCountCgBuilder(), selection);
    }

    /**
     * Work item counts by status for the lifecycle. Introduced in GitLab 18.4: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder statusCounts(WorkItemStatusCountCgBuilder selection) {
        return $_field("statusCounts", selection);
    }

    /**
     * Work item counts by status for the lifecycle. Introduced in GitLab 18.4: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder statusCounts(Consumer<WorkItemStatusCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statusCounts", new WorkItemStatusCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item counts by status for the lifecycle. Introduced in GitLab 18.4: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder statusCounts(WorkItemStatusCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statusCounts", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All available statuses of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder statuses(Consumer<WorkItemStatusCgBuilder> selection) {
        return $_field("statuses", new WorkItemStatusCgBuilder(), selection);
    }

    /**
     * All available statuses of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder statuses(WorkItemStatusCgBuilder selection) {
        return $_field("statuses", selection);
    }

    /**
     * All available statuses of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder statuses(Consumer<WorkItemStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statuses", new WorkItemStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All available statuses of the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder statuses(WorkItemStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statuses", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item types associated to the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder workItemTypes(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("workItemTypes", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * Work item types associated to the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder workItemTypes(WorkItemTypeCgBuilder selection) {
        return $_field("workItemTypes", selection);
    }

    /**
     * Work item types associated to the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder workItemTypes(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemTypes", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item types associated to the lifecycle. Introduced in GitLab 18.1: Status: Experiment.
     */
    public WorkItemLifecycleCgBuilder workItemTypes(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemTypes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

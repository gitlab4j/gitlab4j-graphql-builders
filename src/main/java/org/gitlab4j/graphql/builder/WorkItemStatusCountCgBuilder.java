package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a status with its work item count
 */
public class WorkItemStatusCountCgBuilder extends CgTypeBuilder<WorkItemStatusCountCgBuilder> {

    public WorkItemStatusCountCgBuilder() {
        super("WorkItemStatusCount");
    }

    /**
     * Work item count for the status. Shows "999+" when count exceeds 999. Introduced in GitLab 18.4: Status: Experiment.
     */
    public WorkItemStatusCountCgBuilder count() {
        return $_field("count");
    }

    /**
     * Work item count for the status. Shows "999+" when count exceeds 999. Introduced in GitLab 18.4: Status: Experiment.
     */
    public WorkItemStatusCountCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the work items. Introduced in GitLab 18.4: Status: Experiment.
     */
    public WorkItemStatusCountCgBuilder status(Consumer<WorkItemStatusCgBuilder> selection) {
        return $_field("status", new WorkItemStatusCgBuilder(), selection);
    }

    /**
     * Status of the work items. Introduced in GitLab 18.4: Status: Experiment.
     */
    public WorkItemStatusCountCgBuilder status(WorkItemStatusCgBuilder selection) {
        return $_field("status", selection);
    }

    /**
     * Status of the work items. Introduced in GitLab 18.4: Status: Experiment.
     */
    public WorkItemStatusCountCgBuilder status(Consumer<WorkItemStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new WorkItemStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the work items. Introduced in GitLab 18.4: Status: Experiment.
     */
    public WorkItemStatusCountCgBuilder status(WorkItemStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

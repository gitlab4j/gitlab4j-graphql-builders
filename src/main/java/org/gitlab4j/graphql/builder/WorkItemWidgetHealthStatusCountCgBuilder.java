package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents work item counts for the health status
 */
public class WorkItemWidgetHealthStatusCountCgBuilder extends CgTypeBuilder<WorkItemWidgetHealthStatusCountCgBuilder> {

    public WorkItemWidgetHealthStatusCountCgBuilder() {
        super("WorkItemWidgetHealthStatusCount");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetHealthStatusCountCgBuilder $_addAllFields() {
        $_field("count");
        $_field("healthStatus");
        return this;
    }

    /**
     * Number of work items with the health status.
     */
    public WorkItemWidgetHealthStatusCountCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of work items with the health status.
     */
    public WorkItemWidgetHealthStatusCountCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Health status of the work items.
     */
    public WorkItemWidgetHealthStatusCountCgBuilder healthStatus() {
        return $_field("healthStatus");
    }

    /**
     * Health status of the work items.
     */
    public WorkItemWidgetHealthStatusCountCgBuilder healthStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("healthStatus", new CgFieldBuilder.WithoutArgs(), options);
    }
}

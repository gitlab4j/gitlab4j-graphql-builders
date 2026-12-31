package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a time tracking human readable attributes
 */
public class WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder extends CgTypeBuilder<WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder> {

    public WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder() {
        super("WorkItemWidgetTimeTrackingHumanReadableAttributes");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder $_addAllFields() {
        $_field("timeEstimate");
        $_field("totalTimeSpent");
        return this;
    }

    /**
     * Human-readable time estimate of the work item.
     */
    public WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder timeEstimate() {
        return $_field("timeEstimate");
    }

    /**
     * Human-readable time estimate of the work item.
     */
    public WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder timeEstimate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeEstimate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable total time reported as spent on the work item.
     */
    public WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder totalTimeSpent() {
        return $_field("totalTimeSpent");
    }

    /**
     * Human-readable total time reported as spent on the work item.
     */
    public WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder totalTimeSpent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalTimeSpent", new CgFieldBuilder.WithoutArgs(), options);
    }
}

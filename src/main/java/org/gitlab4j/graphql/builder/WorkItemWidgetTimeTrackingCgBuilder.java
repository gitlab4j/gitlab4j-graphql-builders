package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the time tracking widget on the work item
 */
public class WorkItemWidgetTimeTrackingCgBuilder extends CgTypeBuilder<WorkItemWidgetTimeTrackingCgBuilder> {

    public WorkItemWidgetTimeTrackingCgBuilder() {
        super("WorkItemWidgetTimeTracking");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetTimeTrackingCgBuilder $_addAllFields() {
        $_field("timeEstimate");
        $_field("totalTimeSpent");
        $_field("type");
        return this;
    }

    /**
     * Human-readable attributes of the work item.
     */
    public WorkItemWidgetTimeTrackingCgBuilder humanReadableAttributes(Consumer<WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder> selection) {
        return $_field("humanReadableAttributes", new WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder(), selection);
    }

    /**
     * Human-readable attributes of the work item.
     */
    public WorkItemWidgetTimeTrackingCgBuilder humanReadableAttributes(WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder selection) {
        return $_field("humanReadableAttributes", selection);
    }

    /**
     * Human-readable attributes of the work item.
     */
    public WorkItemWidgetTimeTrackingCgBuilder humanReadableAttributes(Consumer<WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanReadableAttributes", new WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable attributes of the work item.
     */
    public WorkItemWidgetTimeTrackingCgBuilder humanReadableAttributes(WorkItemWidgetTimeTrackingHumanReadableAttributesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanReadableAttributes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time estimate of the work item.
     */
    public WorkItemWidgetTimeTrackingCgBuilder timeEstimate() {
        return $_field("timeEstimate");
    }

    /**
     * Time estimate of the work item.
     */
    public WorkItemWidgetTimeTrackingCgBuilder timeEstimate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeEstimate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timelogs on the work item.
     */
    public WorkItemWidgetTimeTrackingCgBuilder timelogs(Consumer<WorkItemTimelogConnectionCgBuilder> selection) {
        return $_field("timelogs", new WorkItemTimelogConnectionCgBuilder(), selection);
    }

    /**
     * Timelogs on the work item.
     */
    public WorkItemWidgetTimeTrackingCgBuilder timelogs(WorkItemTimelogConnectionCgBuilder selection) {
        return $_field("timelogs", selection);
    }

    /**
     * Timelogs on the work item.
     */
    public WorkItemWidgetTimeTrackingCgBuilder timelogs(Consumer<WorkItemTimelogConnectionCgBuilder> selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", new WorkItemTimelogConnectionCgBuilder(), selection, new TimelogsArgs(), options);
    }

    /**
     * Timelogs on the work item.
     */
    public WorkItemWidgetTimeTrackingCgBuilder timelogs(WorkItemTimelogConnectionCgBuilder selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", selection, new TimelogsArgs(), options);
    }

    /**
     * Total time (in seconds) reported as spent on the work item.
     */
    public WorkItemWidgetTimeTrackingCgBuilder totalTimeSpent() {
        return $_field("totalTimeSpent");
    }

    /**
     * Total time (in seconds) reported as spent on the work item.
     */
    public WorkItemWidgetTimeTrackingCgBuilder totalTimeSpent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalTimeSpent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetTimeTrackingCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetTimeTrackingCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>timelogs</code>. The required ones are always parameters of the method.
     */
    public static class TimelogsArgs extends CgFieldBuilder<TimelogsArgs> {

        public TimelogsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TimelogsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TimelogsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TimelogsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TimelogsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TimelogsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TimelogsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TimelogsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TimelogsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

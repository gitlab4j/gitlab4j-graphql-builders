package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the error tracking widget
 */
public class WorkItemWidgetErrorTrackingCgBuilder extends CgTypeBuilder<WorkItemWidgetErrorTrackingCgBuilder> {

    public WorkItemWidgetErrorTrackingCgBuilder() {
        super("WorkItemWidgetErrorTracking");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetErrorTrackingCgBuilder $_addAllFields() {
        $_field("identifier");
        $_field("status");
        $_field("type");
        return this;
    }

    /**
     * Error tracking issue id.This field can only be resolved for one work item in any single request.
     */
    public WorkItemWidgetErrorTrackingCgBuilder identifier() {
        return $_field("identifier");
    }

    /**
     * Error tracking issue id.This field can only be resolved for one work item in any single request.
     */
    public WorkItemWidgetErrorTrackingCgBuilder identifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stack trace details of the error.This field can only be resolved for one work item in any single request.
     */
    public WorkItemWidgetErrorTrackingCgBuilder stackTrace(Consumer<ErrorTrackingStackTraceConnectionCgBuilder> selection) {
        return $_field("stackTrace", new ErrorTrackingStackTraceConnectionCgBuilder(), selection);
    }

    /**
     * Stack trace details of the error.This field can only be resolved for one work item in any single request.
     */
    public WorkItemWidgetErrorTrackingCgBuilder stackTrace(ErrorTrackingStackTraceConnectionCgBuilder selection) {
        return $_field("stackTrace", selection);
    }

    /**
     * Stack trace details of the error.This field can only be resolved for one work item in any single request.
     */
    public WorkItemWidgetErrorTrackingCgBuilder stackTrace(Consumer<ErrorTrackingStackTraceConnectionCgBuilder> selection, Consumer<StackTraceArgs> options) {
        return $_field("stackTrace", new ErrorTrackingStackTraceConnectionCgBuilder(), selection, new StackTraceArgs(), options);
    }

    /**
     * Stack trace details of the error.This field can only be resolved for one work item in any single request.
     */
    public WorkItemWidgetErrorTrackingCgBuilder stackTrace(ErrorTrackingStackTraceConnectionCgBuilder selection, Consumer<StackTraceArgs> options) {
        return $_field("stackTrace", selection, new StackTraceArgs(), options);
    }

    /**
     * Response status of error service.This field can only be resolved for one work item in any single request.
     */
    public WorkItemWidgetErrorTrackingCgBuilder status() {
        return $_field("status");
    }

    /**
     * Response status of error service.This field can only be resolved for one work item in any single request.
     */
    public WorkItemWidgetErrorTrackingCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetErrorTrackingCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetErrorTrackingCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>stackTrace</code>. The required ones are always parameters of the method.
     */
    public static class StackTraceArgs extends CgFieldBuilder<StackTraceArgs> {

        public StackTraceArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public StackTraceArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public StackTraceArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public StackTraceArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public StackTraceArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public StackTraceArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public StackTraceArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public StackTraceArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public StackTraceArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

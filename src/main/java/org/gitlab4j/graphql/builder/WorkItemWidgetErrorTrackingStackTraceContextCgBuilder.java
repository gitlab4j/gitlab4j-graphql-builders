package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents details about a line of code of the stack trace
 */
public class WorkItemWidgetErrorTrackingStackTraceContextCgBuilder extends CgTypeBuilder<WorkItemWidgetErrorTrackingStackTraceContextCgBuilder> {

    public WorkItemWidgetErrorTrackingStackTraceContextCgBuilder() {
        super("WorkItemWidgetErrorTrackingStackTraceContext");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetErrorTrackingStackTraceContextCgBuilder $_addAllFields() {
        $_field("line");
        $_field("lineNumber");
        return this;
    }

    /**
     * Line of code.
     */
    public WorkItemWidgetErrorTrackingStackTraceContextCgBuilder line() {
        return $_field("line");
    }

    /**
     * Line of code.
     */
    public WorkItemWidgetErrorTrackingStackTraceContextCgBuilder line(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("line", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Line number of code.
     */
    public WorkItemWidgetErrorTrackingStackTraceContextCgBuilder lineNumber() {
        return $_field("lineNumber");
    }

    /**
     * Line number of code.
     */
    public WorkItemWidgetErrorTrackingStackTraceContextCgBuilder lineNumber(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lineNumber", new CgFieldBuilder.WithoutArgs(), options);
    }
}

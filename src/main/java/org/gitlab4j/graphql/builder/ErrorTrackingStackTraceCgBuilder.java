package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a stack trace
 */
public class ErrorTrackingStackTraceCgBuilder extends CgTypeBuilder<ErrorTrackingStackTraceCgBuilder> {

    public ErrorTrackingStackTraceCgBuilder() {
        super("ErrorTrackingStackTrace");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ErrorTrackingStackTraceCgBuilder $_addAllFields() {
        $_field("absolutePath");
        $_field("columnNumber");
        $_field("filename");
        $_field("function");
        $_field("lineNumber");
        return this;
    }

    /**
     * Absolute path of the stack trace.
     */
    public ErrorTrackingStackTraceCgBuilder absolutePath() {
        return $_field("absolutePath");
    }

    /**
     * Absolute path of the stack trace.
     */
    public ErrorTrackingStackTraceCgBuilder absolutePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("absolutePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Column number of the stack trace.
     */
    public ErrorTrackingStackTraceCgBuilder columnNumber() {
        return $_field("columnNumber");
    }

    /**
     * Column number of the stack trace.
     */
    public ErrorTrackingStackTraceCgBuilder columnNumber(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("columnNumber", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Context of the stack trace.
     */
    public ErrorTrackingStackTraceCgBuilder context(Consumer<WorkItemWidgetErrorTrackingStackTraceContextCgBuilder> selection) {
        return $_field("context", new WorkItemWidgetErrorTrackingStackTraceContextCgBuilder(), selection);
    }

    /**
     * Context of the stack trace.
     */
    public ErrorTrackingStackTraceCgBuilder context(WorkItemWidgetErrorTrackingStackTraceContextCgBuilder selection) {
        return $_field("context", selection);
    }

    /**
     * Context of the stack trace.
     */
    public ErrorTrackingStackTraceCgBuilder context(Consumer<WorkItemWidgetErrorTrackingStackTraceContextCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("context", new WorkItemWidgetErrorTrackingStackTraceContextCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Context of the stack trace.
     */
    public ErrorTrackingStackTraceCgBuilder context(WorkItemWidgetErrorTrackingStackTraceContextCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("context", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Filename of the stack trace.
     */
    public ErrorTrackingStackTraceCgBuilder filename() {
        return $_field("filename");
    }

    /**
     * Filename of the stack trace.
     */
    public ErrorTrackingStackTraceCgBuilder filename(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filename", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the function where the error occurred.
     */
    public ErrorTrackingStackTraceCgBuilder function() {
        return $_field("function");
    }

    /**
     * Name of the function where the error occurred.
     */
    public ErrorTrackingStackTraceCgBuilder function(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("function", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Line number of the stack trace.
     */
    public ErrorTrackingStackTraceCgBuilder lineNumber() {
        return $_field("lineNumber");
    }

    /**
     * Line number of the stack trace.
     */
    public ErrorTrackingStackTraceCgBuilder lineNumber(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lineNumber", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An object containing a stack trace entry for a Sentry error
 */
public class SentryErrorStackTraceEntryCgBuilder extends CgTypeBuilder<SentryErrorStackTraceEntryCgBuilder> {

    public SentryErrorStackTraceEntryCgBuilder() {
        super("SentryErrorStackTraceEntry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SentryErrorStackTraceEntryCgBuilder $_addAllFields() {
        $_field("col");
        $_field("fileName");
        $_field("function");
        $_field("line");
        return this;
    }

    /**
     * Function in which the Sentry error occurred.
     */
    public SentryErrorStackTraceEntryCgBuilder col() {
        return $_field("col");
    }

    /**
     * Function in which the Sentry error occurred.
     */
    public SentryErrorStackTraceEntryCgBuilder col(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("col", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * File in which the Sentry error occurred.
     */
    public SentryErrorStackTraceEntryCgBuilder fileName() {
        return $_field("fileName");
    }

    /**
     * File in which the Sentry error occurred.
     */
    public SentryErrorStackTraceEntryCgBuilder fileName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Function in which the Sentry error occurred.
     */
    public SentryErrorStackTraceEntryCgBuilder function() {
        return $_field("function");
    }

    /**
     * Function in which the Sentry error occurred.
     */
    public SentryErrorStackTraceEntryCgBuilder function(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("function", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Function in which the Sentry error occurred.
     */
    public SentryErrorStackTraceEntryCgBuilder line() {
        return $_field("line");
    }

    /**
     * Function in which the Sentry error occurred.
     */
    public SentryErrorStackTraceEntryCgBuilder line(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("line", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Context of the Sentry error.
     */
    public SentryErrorStackTraceEntryCgBuilder traceContext(Consumer<SentryErrorStackTraceContextCgBuilder> selection) {
        return $_field("traceContext", new SentryErrorStackTraceContextCgBuilder(), selection);
    }

    /**
     * Context of the Sentry error.
     */
    public SentryErrorStackTraceEntryCgBuilder traceContext(SentryErrorStackTraceContextCgBuilder selection) {
        return $_field("traceContext", selection);
    }

    /**
     * Context of the Sentry error.
     */
    public SentryErrorStackTraceEntryCgBuilder traceContext(Consumer<SentryErrorStackTraceContextCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("traceContext", new SentryErrorStackTraceContextCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Context of the Sentry error.
     */
    public SentryErrorStackTraceEntryCgBuilder traceContext(SentryErrorStackTraceContextCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("traceContext", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

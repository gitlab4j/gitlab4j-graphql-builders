package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An object containing a stack trace entry for a Sentry error
 */
public class SentryErrorStackTraceCgBuilder extends CgTypeBuilder<SentryErrorStackTraceCgBuilder> {

    public SentryErrorStackTraceCgBuilder() {
        super("SentryErrorStackTrace");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SentryErrorStackTraceCgBuilder $_addAllFields() {
        $_field("dateReceived");
        $_field("issueId");
        return this;
    }

    /**
     * Time the stack trace was received by Sentry.
     */
    public SentryErrorStackTraceCgBuilder dateReceived() {
        return $_field("dateReceived");
    }

    /**
     * Time the stack trace was received by Sentry.
     */
    public SentryErrorStackTraceCgBuilder dateReceived(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dateReceived", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Sentry error.
     */
    public SentryErrorStackTraceCgBuilder issueId() {
        return $_field("issueId");
    }

    /**
     * ID of the Sentry error.
     */
    public SentryErrorStackTraceCgBuilder issueId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issueId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stack trace entries for the Sentry error.
     */
    public SentryErrorStackTraceCgBuilder stackTraceEntries(Consumer<SentryErrorStackTraceEntryCgBuilder> selection) {
        return $_field("stackTraceEntries", new SentryErrorStackTraceEntryCgBuilder(), selection);
    }

    /**
     * Stack trace entries for the Sentry error.
     */
    public SentryErrorStackTraceCgBuilder stackTraceEntries(SentryErrorStackTraceEntryCgBuilder selection) {
        return $_field("stackTraceEntries", selection);
    }

    /**
     * Stack trace entries for the Sentry error.
     */
    public SentryErrorStackTraceCgBuilder stackTraceEntries(Consumer<SentryErrorStackTraceEntryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stackTraceEntries", new SentryErrorStackTraceEntryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stack trace entries for the Sentry error.
     */
    public SentryErrorStackTraceCgBuilder stackTraceEntries(SentryErrorStackTraceEntryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stackTraceEntries", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An object context for a Sentry error stack trace
 */
public class SentryErrorStackTraceContextCgBuilder extends CgTypeBuilder<SentryErrorStackTraceContextCgBuilder> {

    public SentryErrorStackTraceContextCgBuilder() {
        super("SentryErrorStackTraceContext");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SentryErrorStackTraceContextCgBuilder $_addAllFields() {
        $_field("code");
        $_field("line");
        return this;
    }

    /**
     * Code number of the context.
     */
    public SentryErrorStackTraceContextCgBuilder code() {
        return $_field("code");
    }

    /**
     * Code number of the context.
     */
    public SentryErrorStackTraceContextCgBuilder code(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("code", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Line number of the context.
     */
    public SentryErrorStackTraceContextCgBuilder line() {
        return $_field("line");
    }

    /**
     * Line number of the context.
     */
    public SentryErrorStackTraceContextCgBuilder line(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("line", new CgFieldBuilder.WithoutArgs(), options);
    }
}

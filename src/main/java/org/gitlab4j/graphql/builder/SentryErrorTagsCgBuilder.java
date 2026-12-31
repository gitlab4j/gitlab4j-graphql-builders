package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * State of a Sentry error
 */
public class SentryErrorTagsCgBuilder extends CgTypeBuilder<SentryErrorTagsCgBuilder> {

    public SentryErrorTagsCgBuilder() {
        super("SentryErrorTags");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SentryErrorTagsCgBuilder $_addAllFields() {
        $_field("level");
        $_field("logger");
        return this;
    }

    /**
     * Severity level of the Sentry Error.
     */
    public SentryErrorTagsCgBuilder level() {
        return $_field("level");
    }

    /**
     * Severity level of the Sentry Error.
     */
    public SentryErrorTagsCgBuilder level(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("level", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Logger of the Sentry Error.
     */
    public SentryErrorTagsCgBuilder logger() {
        return $_field("logger");
    }

    /**
     * Logger of the Sentry Error.
     */
    public SentryErrorTagsCgBuilder logger(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("logger", new CgFieldBuilder.WithoutArgs(), options);
    }
}

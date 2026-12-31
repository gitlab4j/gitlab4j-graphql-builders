package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Explains why we could not generate a timebox report.
 */
public class TimeboxReportErrorCgBuilder extends CgTypeBuilder<TimeboxReportErrorCgBuilder> {

    public TimeboxReportErrorCgBuilder() {
        super("TimeboxReportError");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TimeboxReportErrorCgBuilder $_addAllFields() {
        $_field("code");
        $_field("message");
        return this;
    }

    /**
     * Machine readable code, categorizing the error.
     */
    public TimeboxReportErrorCgBuilder code() {
        return $_field("code");
    }

    /**
     * Machine readable code, categorizing the error.
     */
    public TimeboxReportErrorCgBuilder code(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("code", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human readable message explaining what happened.
     */
    public TimeboxReportErrorCgBuilder message() {
        return $_field("message");
    }

    /**
     * Human readable message explaining what happened.
     */
    public TimeboxReportErrorCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an error that can occur during policy evaluation.
 */
public class PolicyErrorCgBuilder extends CgTypeBuilder<PolicyErrorCgBuilder> {

    public PolicyErrorCgBuilder() {
        super("PolicyError");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyErrorCgBuilder $_addAllFields() {
        $_field("data");
        $_field("error");
        $_field("message");
        $_field("reportType");
        return this;
    }

    /**
     * Represents the error-specific data.
     */
    public PolicyErrorCgBuilder data() {
        return $_field("data");
    }

    /**
     * Represents the error-specific data.
     */
    public PolicyErrorCgBuilder data(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("data", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents error code.
     */
    public PolicyErrorCgBuilder error() {
        return $_field("error");
    }

    /**
     * Represents error code.
     */
    public PolicyErrorCgBuilder error(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("error", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the error message.
     */
    public PolicyErrorCgBuilder message() {
        return $_field("message");
    }

    /**
     * Represents the error message.
     */
    public PolicyErrorCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the report type.
     */
    public PolicyErrorCgBuilder reportType() {
        return $_field("reportType");
    }

    /**
     * Represents the report type.
     */
    public PolicyErrorCgBuilder reportType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportType", new CgFieldBuilder.WithoutArgs(), options);
    }
}

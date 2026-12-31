package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Security policy validation error
 */
public class SecurityPolicyValidationErrorCgBuilder extends CgTypeBuilder<SecurityPolicyValidationErrorCgBuilder> {

    public SecurityPolicyValidationErrorCgBuilder() {
        super("SecurityPolicyValidationError");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityPolicyValidationErrorCgBuilder $_addAllFields() {
        $_field("field");
        $_field("index");
        $_field("level");
        $_field("message");
        $_field("title");
        return this;
    }

    /**
     * Error field.
     */
    public SecurityPolicyValidationErrorCgBuilder field() {
        return $_field("field");
    }

    /**
     * Error field.
     */
    public SecurityPolicyValidationErrorCgBuilder field(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("field", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Index of the errored action.
     */
    public SecurityPolicyValidationErrorCgBuilder index() {
        return $_field("index");
    }

    /**
     * Index of the errored action.
     */
    public SecurityPolicyValidationErrorCgBuilder index(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("index", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error level.
     */
    public SecurityPolicyValidationErrorCgBuilder level() {
        return $_field("level");
    }

    /**
     * Error level.
     */
    public SecurityPolicyValidationErrorCgBuilder level(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("level", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message.
     */
    public SecurityPolicyValidationErrorCgBuilder message() {
        return $_field("message");
    }

    /**
     * Error message.
     */
    public SecurityPolicyValidationErrorCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error title.
     */
    public SecurityPolicyValidationErrorCgBuilder title() {
        return $_field("title");
    }

    /**
     * Error title.
     */
    public SecurityPolicyValidationErrorCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}

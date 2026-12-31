package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Status of a GitLab Duo Agent Platform functional verification check.
 */
public class FunctionalVerificationStatusCgBuilder extends CgTypeBuilder<FunctionalVerificationStatusCgBuilder> {

    public FunctionalVerificationStatusCgBuilder() {
        super("FunctionalVerificationStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public FunctionalVerificationStatusCgBuilder $_addAllFields() {
        $_field("message");
        $_field("state");
        $_field("updatedAt");
        return this;
    }

    /**
     * Message describing the result of the latest failed run.
     */
    public FunctionalVerificationStatusCgBuilder message() {
        return $_field("message");
    }

    /**
     * Message describing the result of the latest failed run.
     */
    public FunctionalVerificationStatusCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the verification run.
     */
    public FunctionalVerificationStatusCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the verification run.
     */
    public FunctionalVerificationStatusCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the latest run was last updated at.
     */
    public FunctionalVerificationStatusCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp the latest run was last updated at.
     */
    public FunctionalVerificationStatusCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class QuickActionsStatusCgBuilder extends CgTypeBuilder<QuickActionsStatusCgBuilder> {

    public QuickActionsStatusCgBuilder() {
        super("QuickActionsStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public QuickActionsStatusCgBuilder $_addAllFields() {
        $_field("commandNames");
        $_field("commandsOnly");
        $_field("errorMessages");
        $_field("messages");
        return this;
    }

    /**
     * Quick action command names.
     */
    public QuickActionsStatusCgBuilder commandNames() {
        return $_field("commandNames");
    }

    /**
     * Quick action command names.
     */
    public QuickActionsStatusCgBuilder commandNames(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commandNames", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Returns true if only quick action commands were in the note.
     */
    public QuickActionsStatusCgBuilder commandsOnly() {
        return $_field("commandsOnly");
    }

    /**
     * Returns true if only quick action commands were in the note.
     */
    public QuickActionsStatusCgBuilder commandsOnly(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commandsOnly", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error messages from quick actions that failed to apply.
     */
    public QuickActionsStatusCgBuilder errorMessages() {
        return $_field("errorMessages");
    }

    /**
     * Error messages from quick actions that failed to apply.
     */
    public QuickActionsStatusCgBuilder errorMessages(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errorMessages", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Response messages from quick actions.
     */
    public QuickActionsStatusCgBuilder messages() {
        return $_field("messages");
    }

    /**
     * Response messages from quick actions.
     */
    public QuickActionsStatusCgBuilder messages(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("messages", new CgFieldBuilder.WithoutArgs(), options);
    }
}

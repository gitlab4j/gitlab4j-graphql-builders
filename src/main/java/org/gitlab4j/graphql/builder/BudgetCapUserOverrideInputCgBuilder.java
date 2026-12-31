package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Input for a per-user budget cap override.
 */
public class BudgetCapUserOverrideInputCgBuilder extends CgInputBuilder<BudgetCapUserOverrideInputCgBuilder> {

    public BudgetCapUserOverrideInputCgBuilder() {
        super("BudgetCapUserOverrideInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public BudgetCapUserOverrideInputCgBuilder $_addAllFields() {
        $_field("userId");
        $_field("username");
        $_field("cap");
        $_field("enabled");
        return this;
    }

    /**
     * Global ID of the user. Exactly one of `userId` or `username` must be provided.
     */
    public BudgetCapUserOverrideInputCgBuilder userId() {
        return $_field("userId");
    }

    /**
     * Global ID of the user. Exactly one of `userId` or `username` must be provided.
     */
    public BudgetCapUserOverrideInputCgBuilder userId(Consumer<CgInputFieldBuilder> options) {
        return $_field("userId", options);
    }

    /**
     * Username of the user. Exactly one of `userId` or `username` must be provided. Introduced in GitLab 19.5: Status: Experiment.
     */
    public BudgetCapUserOverrideInputCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username of the user. Exactly one of `userId` or `username` must be provided. Introduced in GitLab 19.5: Status: Experiment.
     */
    public BudgetCapUserOverrideInputCgBuilder username(Consumer<CgInputFieldBuilder> options) {
        return $_field("username", options);
    }

    /**
     * Budget cap amount for the user.
     */
    public BudgetCapUserOverrideInputCgBuilder cap() {
        return $_field("cap");
    }

    /**
     * Budget cap amount for the user.
     */
    public BudgetCapUserOverrideInputCgBuilder cap(Consumer<CgInputFieldBuilder> options) {
        return $_field("cap", options);
    }

    /**
     * Whether the budget cap is enabled for the user.
     */
    public BudgetCapUserOverrideInputCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Whether the budget cap is enabled for the user.
     */
    public BudgetCapUserOverrideInputCgBuilder enabled(Consumer<CgInputFieldBuilder> options) {
        return $_field("enabled", options);
    }
}

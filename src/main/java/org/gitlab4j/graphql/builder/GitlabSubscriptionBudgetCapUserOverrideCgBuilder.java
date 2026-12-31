package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Per-user budget cap override.
 */
public class GitlabSubscriptionBudgetCapUserOverrideCgBuilder extends CgTypeBuilder<GitlabSubscriptionBudgetCapUserOverrideCgBuilder> {

    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder() {
        super("GitlabSubscriptionBudgetCapUserOverride");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder $_addAllFields() {
        $_field("cap");
        $_field("capEnabled");
        $_field("createdAt");
        $_field("updatedAt");
        return this;
    }

    /**
     * Budget cap amount for the user.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder cap() {
        return $_field("cap");
    }

    /**
     * Budget cap amount for the user.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder cap(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cap", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the budget cap is enabled for the user.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder capEnabled() {
        return $_field("capEnabled");
    }

    /**
     * Whether the budget cap is enabled for the user.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder capEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("capEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the override was created.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the override was created.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the override was last updated.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * When the override was last updated.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab user the override applies to.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * GitLab user the override applies to.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * GitLab user the override applies to.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab user the override applies to.
     */
    public GitlabSubscriptionBudgetCapUserOverrideCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

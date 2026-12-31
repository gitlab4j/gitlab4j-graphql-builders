package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Budget cap controls for a subscription.
 */
public class GitlabSubscriptionBudgetCapsCgBuilder extends CgTypeBuilder<GitlabSubscriptionBudgetCapsCgBuilder> {

    public GitlabSubscriptionBudgetCapsCgBuilder() {
        super("GitlabSubscriptionBudgetCaps");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder $_addAllFields() {
        $_field("flatUserCap");
        $_field("flatUserCapEnabled");
        $_field("subscriptionCap");
        $_field("subscriptionCapEnabled");
        return this;
    }

    /**
     * Default per-user budget cap applied to all users.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder flatUserCap() {
        return $_field("flatUserCap");
    }

    /**
     * Default per-user budget cap applied to all users.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder flatUserCap(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flatUserCap", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the flat per-user budget cap is enabled.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder flatUserCapEnabled() {
        return $_field("flatUserCapEnabled");
    }

    /**
     * Whether the flat per-user budget cap is enabled.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder flatUserCapEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flatUserCapEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum budget cap for the subscription.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder subscriptionCap() {
        return $_field("subscriptionCap");
    }

    /**
     * Maximum budget cap for the subscription.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder subscriptionCap(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subscriptionCap", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the subscription-level budget cap is enabled.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder subscriptionCapEnabled() {
        return $_field("subscriptionCapEnabled");
    }

    /**
     * Whether the subscription-level budget cap is enabled.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder subscriptionCapEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subscriptionCapEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Per-user budget cap overrides. CDot returns a maximum of 20 overrides per page.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder userOverrides(Consumer<GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder> selection) {
        return $_field("userOverrides", new GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder(), selection);
    }

    /**
     * Per-user budget cap overrides. CDot returns a maximum of 20 overrides per page.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder userOverrides(GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder selection) {
        return $_field("userOverrides", selection);
    }

    /**
     * Per-user budget cap overrides. CDot returns a maximum of 20 overrides per page.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder userOverrides(Consumer<GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder> selection, Consumer<UserOverridesArgs> options) {
        return $_field("userOverrides", new GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder(), selection, new UserOverridesArgs(), options);
    }

    /**
     * Per-user budget cap overrides. CDot returns a maximum of 20 overrides per page.
     */
    public GitlabSubscriptionBudgetCapsCgBuilder userOverrides(GitlabSubscriptionBudgetCapUserOverrideConnectionCgBuilder selection, Consumer<UserOverridesArgs> options) {
        return $_field("userOverrides", selection, new UserOverridesArgs(), options);
    }

    /**
     * Arguments of <code>userOverrides</code>. The required ones are always parameters of the method.
     */
    public static class UserOverridesArgs extends CgFieldBuilder<UserOverridesArgs> {

        public UserOverridesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("userIds");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserOverridesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserOverridesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserOverridesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserOverridesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserOverridesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserOverridesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserOverridesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserOverridesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * Filter overrides to specific users.
         */
        public UserOverridesArgs userIds() {
            return $_arg("userIds");
        }

        /**
         * Filter overrides to specific users.
         */
        public UserOverridesArgs userIds(Consumer<CgArgBuilder> options) {
            return $_arg("userIds", options);
        }
    }
}

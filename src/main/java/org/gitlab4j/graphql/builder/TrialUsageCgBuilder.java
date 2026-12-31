package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Trial usage statistics
 */
public class TrialUsageCgBuilder extends CgTypeBuilder<TrialUsageCgBuilder> {

    public TrialUsageCgBuilder() {
        super("TrialUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TrialUsageCgBuilder $_addAllFields() {
        $_field("creditsUsed");
        $_field("totalUsersUsingCredits");
        return this;
    }

    /**
     * Total credits used during a trial.
     */
    public TrialUsageCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * Total credits used during a trial.
     */
    public TrialUsageCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of users who have used credits during a trial.
     */
    public TrialUsageCgBuilder totalUsersUsingCredits() {
        return $_field("totalUsersUsingCredits");
    }

    /**
     * Number of users who have used credits during a trial.
     */
    public TrialUsageCgBuilder totalUsersUsingCredits(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalUsersUsingCredits", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of users with their trial usage data.
     */
    public TrialUsageCgBuilder users(Consumer<GitlabTrialUsageUserConnectionCgBuilder> selection) {
        return $_field("users", new GitlabTrialUsageUserConnectionCgBuilder(), selection);
    }

    /**
     * List of users with their trial usage data.
     */
    public TrialUsageCgBuilder users(GitlabTrialUsageUserConnectionCgBuilder selection) {
        return $_field("users", selection);
    }

    /**
     * List of users with their trial usage data.
     */
    public TrialUsageCgBuilder users(Consumer<GitlabTrialUsageUserConnectionCgBuilder> selection, Consumer<UsersArgs> options) {
        return $_field("users", new GitlabTrialUsageUserConnectionCgBuilder(), selection, new UsersArgs(), options);
    }

    /**
     * List of users with their trial usage data.
     */
    public TrialUsageCgBuilder users(GitlabTrialUsageUserConnectionCgBuilder selection, Consumer<UsersArgs> options) {
        return $_field("users", selection, new UsersArgs(), options);
    }

    /**
     * Arguments of <code>users</code>. The required ones are always parameters of the method.
     */
    public static class UsersArgs extends CgFieldBuilder<UsersArgs> {

        public UsersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("username");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UsersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UsersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UsersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UsersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UsersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UsersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UsersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UsersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * Username of the User.
         */
        public UsersArgs username() {
            return $_arg("username");
        }

        /**
         * Username of the User.
         */
        public UsersArgs username(Consumer<CgArgBuilder> options) {
            return $_arg("username", options);
        }
    }
}

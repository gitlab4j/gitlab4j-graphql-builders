package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes the usage of consumables by users under the subscription
 */
public class GitlabSubscriptionUsageUsersUsageCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageUsersUsageCgBuilder> {

    public GitlabSubscriptionUsageUsersUsageCgBuilder() {
        super("GitlabSubscriptionUsageUsersUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder $_addAllFields() {
        $_field("creditsUsed");
        $_field("totalActiveUsers");
        $_field("totalUsersUsingCredits");
        $_field("totalUsersUsingMonthlyCommitment");
        $_field("totalUsersUsingOverage");
        return this;
    }

    /**
     * GitLab Credits used by consumers of the subscription.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * GitLab Credits used by consumers of the subscription.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of daily usage of GitLab Credits.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection);
    }

    /**
     * Array of daily usage of GitLab Credits.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection) {
        return $_field("dailyUsage", selection);
    }

    /**
     * Array of daily usage of GitLab Credits.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of daily usage of GitLab Credits.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of users with usage in the subscription.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder totalActiveUsers() {
        return $_field("totalActiveUsers");
    }

    /**
     * Total number of users with usage in the subscription.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder totalActiveUsers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalActiveUsers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of users consuming GitLab Credits from their included allocation.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder totalUsersUsingCredits() {
        return $_field("totalUsersUsingCredits");
    }

    /**
     * Total number of users consuming GitLab Credits from their included allocation.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder totalUsersUsingCredits(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalUsersUsingCredits", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of users consuming GitLab Credits from the subscription monthly commitment.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder totalUsersUsingMonthlyCommitment() {
        return $_field("totalUsersUsingMonthlyCommitment");
    }

    /**
     * Total number of users consuming GitLab Credits from the subscription monthly commitment.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder totalUsersUsingMonthlyCommitment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalUsersUsingMonthlyCommitment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of users consuming overage.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder totalUsersUsingOverage() {
        return $_field("totalUsersUsingOverage");
    }

    /**
     * Total number of users consuming overage.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder totalUsersUsingOverage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalUsersUsingOverage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of users with their usage data.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder users(Consumer<GitlabSubscriptionUsageUserConnectionCgBuilder> selection) {
        return $_field("users", new GitlabSubscriptionUsageUserConnectionCgBuilder(), selection);
    }

    /**
     * List of users with their usage data.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder users(GitlabSubscriptionUsageUserConnectionCgBuilder selection) {
        return $_field("users", selection);
    }

    /**
     * List of users with their usage data.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder users(Consumer<GitlabSubscriptionUsageUserConnectionCgBuilder> selection, Consumer<UsersArgs> options) {
        return $_field("users", new GitlabSubscriptionUsageUserConnectionCgBuilder(), selection, new UsersArgs(), options);
    }

    /**
     * List of users with their usage data.
     */
    public GitlabSubscriptionUsageUsersUsageCgBuilder users(GitlabSubscriptionUsageUserConnectionCgBuilder selection, Consumer<UsersArgs> options) {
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
            $_arg("searchQuery");
            $_arg("sort");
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
         * Filter users with a matching name, username, or email. Ignored when username is provided or when sorting by total credits used.
         */
        public UsersArgs searchQuery() {
            return $_arg("searchQuery");
        }

        /**
         * Filter users with a matching name, username, or email. Ignored when username is provided or when sorting by total credits used.
         */
        public UsersArgs searchQuery(Consumer<CgArgBuilder> options) {
            return $_arg("searchQuery", options);
        }

        /**
         * Sort users by the criteria.
         */
        public UsersArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort users by the criteria.
         */
        public UsersArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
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

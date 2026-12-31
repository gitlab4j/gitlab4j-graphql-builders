package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes the user with their usage data
 */
public class GitlabSubscriptionUsageUserCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageUserCgBuilder> {

    public GitlabSubscriptionUsageUserCgBuilder() {
        super("GitlabSubscriptionUsageUser");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUsageUserCgBuilder $_addAllFields() {
        $_field("avatarUrl");
        $_field("entityType");
        $_field("id");
        $_field("name");
        $_field("username");
        return this;
    }

    /**
     * URL of the user's avatar.
     */
    public GitlabSubscriptionUsageUserCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * URL of the user's avatar.
     */
    public GitlabSubscriptionUsageUserCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blocked status of the user under the subscription budget cap.
     */
    public GitlabSubscriptionUsageUserCgBuilder blockedStatus(Consumer<GitlabSubscriptionUsageBlockedStatusCgBuilder> selection) {
        return $_field("blockedStatus", new GitlabSubscriptionUsageBlockedStatusCgBuilder(), selection);
    }

    /**
     * Blocked status of the user under the subscription budget cap.
     */
    public GitlabSubscriptionUsageUserCgBuilder blockedStatus(GitlabSubscriptionUsageBlockedStatusCgBuilder selection) {
        return $_field("blockedStatus", selection);
    }

    /**
     * Blocked status of the user under the subscription budget cap.
     */
    public GitlabSubscriptionUsageUserCgBuilder blockedStatus(Consumer<GitlabSubscriptionUsageBlockedStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockedStatus", new GitlabSubscriptionUsageBlockedStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blocked status of the user under the subscription budget cap.
     */
    public GitlabSubscriptionUsageUserCgBuilder blockedStatus(GitlabSubscriptionUsageBlockedStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockedStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of consumer for the user usage.
     */
    public GitlabSubscriptionUsageUserCgBuilder entityType() {
        return $_field("entityType");
    }

    /**
     * Type of consumer for the user usage.
     */
    public GitlabSubscriptionUsageUserCgBuilder entityType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("entityType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Usage events from the user. Billable events only, unless `includeNonBillable` is true.
     */
    public GitlabSubscriptionUsageUserCgBuilder events(Consumer<GitlabSubscriptionUsageUserEventConnectionCgBuilder> selection) {
        return $_field("events", new GitlabSubscriptionUsageUserEventConnectionCgBuilder(), selection);
    }

    /**
     * Usage events from the user. Billable events only, unless `includeNonBillable` is true.
     */
    public GitlabSubscriptionUsageUserCgBuilder events(GitlabSubscriptionUsageUserEventConnectionCgBuilder selection) {
        return $_field("events", selection);
    }

    /**
     * Usage events from the user. Billable events only, unless `includeNonBillable` is true.
     */
    public GitlabSubscriptionUsageUserCgBuilder events(Consumer<GitlabSubscriptionUsageUserEventConnectionCgBuilder> selection, Consumer<EventsArgs> options) {
        return $_field("events", new GitlabSubscriptionUsageUserEventConnectionCgBuilder(), selection, new EventsArgs(), options);
    }

    /**
     * Usage events from the user. Billable events only, unless `includeNonBillable` is true.
     */
    public GitlabSubscriptionUsageUserCgBuilder events(GitlabSubscriptionUsageUserEventConnectionCgBuilder selection, Consumer<EventsArgs> options) {
        return $_field("events", selection, new EventsArgs(), options);
    }

    /**
     * Global ID of the user.
     */
    public GitlabSubscriptionUsageUserCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the user.
     */
    public GitlabSubscriptionUsageUserCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable name of the user.
     */
    public GitlabSubscriptionUsageUserCgBuilder name() {
        return $_field("name");
    }

    /**
     * Human-readable name of the user.
     */
    public GitlabSubscriptionUsageUserCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Usage of consumables for a user under the subscription.
     */
    public GitlabSubscriptionUsageUserCgBuilder usage(Consumer<GitlabSubscriptionUsageUserUsageCgBuilder> selection) {
        return $_field("usage", new GitlabSubscriptionUsageUserUsageCgBuilder(), selection);
    }

    /**
     * Usage of consumables for a user under the subscription.
     */
    public GitlabSubscriptionUsageUserCgBuilder usage(GitlabSubscriptionUsageUserUsageCgBuilder selection) {
        return $_field("usage", selection);
    }

    /**
     * Usage of consumables for a user under the subscription.
     */
    public GitlabSubscriptionUsageUserCgBuilder usage(Consumer<GitlabSubscriptionUsageUserUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usage", new GitlabSubscriptionUsageUserUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Usage of consumables for a user under the subscription.
     */
    public GitlabSubscriptionUsageUserCgBuilder usage(GitlabSubscriptionUsageUserUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow types used by the user during the billing period.
     */
    public GitlabSubscriptionUsageUserCgBuilder usedFlowTypes(Consumer<GitlabSubscriptionUsageFlowTypeInfoCgBuilder> selection) {
        return $_field("usedFlowTypes", new GitlabSubscriptionUsageFlowTypeInfoCgBuilder(), selection);
    }

    /**
     * Flow types used by the user during the billing period.
     */
    public GitlabSubscriptionUsageUserCgBuilder usedFlowTypes(GitlabSubscriptionUsageFlowTypeInfoCgBuilder selection) {
        return $_field("usedFlowTypes", selection);
    }

    /**
     * Flow types used by the user during the billing period.
     */
    public GitlabSubscriptionUsageUserCgBuilder usedFlowTypes(Consumer<GitlabSubscriptionUsageFlowTypeInfoCgBuilder> selection, Consumer<UsedFlowTypesArgs> options) {
        return $_field("usedFlowTypes", new GitlabSubscriptionUsageFlowTypeInfoCgBuilder(), selection, new UsedFlowTypesArgs(), options);
    }

    /**
     * Flow types used by the user during the billing period.
     */
    public GitlabSubscriptionUsageUserCgBuilder usedFlowTypes(GitlabSubscriptionUsageFlowTypeInfoCgBuilder selection, Consumer<UsedFlowTypesArgs> options) {
        return $_field("usedFlowTypes", selection, new UsedFlowTypesArgs(), options);
    }

    /**
     * Username of the user. Unique within the instance of GitLab.
     */
    public GitlabSubscriptionUsageUserCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username of the user. Unique within the instance of GitLab.
     */
    public GitlabSubscriptionUsageUserCgBuilder username(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("username", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>events</code>. The required ones are always parameters of the method.
     */
    public static class EventsArgs extends CgFieldBuilder<EventsArgs> {

        public EventsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("flowTypes");
            $_arg("includeNonBillable");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EventsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EventsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EventsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EventsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EventsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EventsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EventsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EventsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * Filter events by one or more flow type IDs.
         */
        public EventsArgs flowTypes() {
            return $_arg("flowTypes");
        }

        /**
         * Filter events by one or more flow type IDs.
         */
        public EventsArgs flowTypes(Consumer<CgArgBuilder> options) {
            return $_arg("flowTypes", options);
        }

        /**
         * Also list events that were not billed. Each event then says whether it was billed (`billable`) and why not (`skipReason`); `eventType` is null.
         */
        public EventsArgs includeNonBillable() {
            return $_arg("includeNonBillable");
        }

        /**
         * Also list events that were not billed. Each event then says whether it was billed (`billable`) and why not (`skipReason`); `eventType` is null.
         */
        public EventsArgs includeNonBillable(Consumer<CgArgBuilder> options) {
            return $_arg("includeNonBillable", options);
        }
    }

    /**
     * Arguments of <code>usedFlowTypes</code>. The required ones are always parameters of the method.
     */
    public static class UsedFlowTypesArgs extends CgFieldBuilder<UsedFlowTypesArgs> {

        public UsedFlowTypesArgs $_addAllArgs() {
            $_arg("includeNonBillable");
            return this;
        }

        /**
         * Also include flow types the user only used without being billed.
         */
        public UsedFlowTypesArgs includeNonBillable() {
            return $_arg("includeNonBillable");
        }

        /**
         * Also include flow types the user only used without being billed.
         */
        public UsedFlowTypesArgs includeNonBillable(Consumer<CgArgBuilder> options) {
            return $_arg("includeNonBillable", options);
        }
    }
}

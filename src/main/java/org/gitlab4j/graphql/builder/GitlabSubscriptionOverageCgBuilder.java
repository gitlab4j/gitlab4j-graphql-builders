package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes the overage of consumables for the subscription
 */
public class GitlabSubscriptionOverageCgBuilder extends CgTypeBuilder<GitlabSubscriptionOverageCgBuilder> {

    public GitlabSubscriptionOverageCgBuilder() {
        super("GitlabSubscriptionOverage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionOverageCgBuilder $_addAllFields() {
        $_field("creditsUsed");
        $_field("isAllowed");
        return this;
    }

    /**
     * Overage consumed by the subscription.
     */
    public GitlabSubscriptionOverageCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * Overage consumed by the subscription.
     */
    public GitlabSubscriptionOverageCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of daily overage usage.
     */
    public GitlabSubscriptionOverageCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection);
    }

    /**
     * Array of daily overage usage.
     */
    public GitlabSubscriptionOverageCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection) {
        return $_field("dailyUsage", selection);
    }

    /**
     * Array of daily overage usage.
     */
    public GitlabSubscriptionOverageCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of daily overage usage.
     */
    public GitlabSubscriptionOverageCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether GitLab Credits overage is allowed for the subscription.
     */
    public GitlabSubscriptionOverageCgBuilder isAllowed() {
        return $_field("isAllowed");
    }

    /**
     * Whether GitLab Credits overage is allowed for the subscription.
     */
    public GitlabSubscriptionOverageCgBuilder isAllowed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isAllowed", new CgFieldBuilder.WithoutArgs(), options);
    }
}

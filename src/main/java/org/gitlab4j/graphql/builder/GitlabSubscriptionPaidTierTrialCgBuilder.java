package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes paid tier trial information for the subscription
 */
public class GitlabSubscriptionPaidTierTrialCgBuilder extends CgTypeBuilder<GitlabSubscriptionPaidTierTrialCgBuilder> {

    public GitlabSubscriptionPaidTierTrialCgBuilder() {
        super("GitlabSubscriptionPaidTierTrial");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionPaidTierTrialCgBuilder $_addAllFields() {
        $_field("isActive");
        return this;
    }

    /**
     * Array of daily usage of the subscription's paid tier trial.
     */
    public GitlabSubscriptionPaidTierTrialCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection);
    }

    /**
     * Array of daily usage of the subscription's paid tier trial.
     */
    public GitlabSubscriptionPaidTierTrialCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection) {
        return $_field("dailyUsage", selection);
    }

    /**
     * Array of daily usage of the subscription's paid tier trial.
     */
    public GitlabSubscriptionPaidTierTrialCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of daily usage of the subscription's paid tier trial.
     */
    public GitlabSubscriptionPaidTierTrialCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the subscription is currently in a paid tier trial for GitLab Credits.
     */
    public GitlabSubscriptionPaidTierTrialCgBuilder isActive() {
        return $_field("isActive");
    }

    /**
     * Indicates whether the subscription is currently in a paid tier trial for GitLab Credits.
     */
    public GitlabSubscriptionPaidTierTrialCgBuilder isActive(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isActive", new CgFieldBuilder.WithoutArgs(), options);
    }
}

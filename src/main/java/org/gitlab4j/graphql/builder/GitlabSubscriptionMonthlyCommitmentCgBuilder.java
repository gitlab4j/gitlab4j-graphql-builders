package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes the usage of GitLab Credits for the subscription's monthly commitment
 */
public class GitlabSubscriptionMonthlyCommitmentCgBuilder extends CgTypeBuilder<GitlabSubscriptionMonthlyCommitmentCgBuilder> {

    public GitlabSubscriptionMonthlyCommitmentCgBuilder() {
        super("GitlabSubscriptionMonthlyCommitment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionMonthlyCommitmentCgBuilder $_addAllFields() {
        $_field("creditsUsed");
        $_field("totalCredits");
        return this;
    }

    /**
     * Total of GitLab Credits consumed from the subscription's monthly commitment.
     */
    public GitlabSubscriptionMonthlyCommitmentCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * Total of GitLab Credits consumed from the subscription's monthly commitment.
     */
    public GitlabSubscriptionMonthlyCommitmentCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of daily usage of the subscription's monthly commitment.
     */
    public GitlabSubscriptionMonthlyCommitmentCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection);
    }

    /**
     * Array of daily usage of the subscription's monthly commitment.
     */
    public GitlabSubscriptionMonthlyCommitmentCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection) {
        return $_field("dailyUsage", selection);
    }

    /**
     * Array of daily usage of the subscription's monthly commitment.
     */
    public GitlabSubscriptionMonthlyCommitmentCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of daily usage of the subscription's monthly commitment.
     */
    public GitlabSubscriptionMonthlyCommitmentCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total of GitLab Credits allocated as a subscription's monthly commitment.
     */
    public GitlabSubscriptionMonthlyCommitmentCgBuilder totalCredits() {
        return $_field("totalCredits");
    }

    /**
     * Total of GitLab Credits allocated as a subscription's monthly commitment.
     */
    public GitlabSubscriptionMonthlyCommitmentCgBuilder totalCredits(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCredits", new CgFieldBuilder.WithoutArgs(), options);
    }
}

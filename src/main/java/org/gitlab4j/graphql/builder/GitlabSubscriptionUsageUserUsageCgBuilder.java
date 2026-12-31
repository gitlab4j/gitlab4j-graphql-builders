package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes the usage of consumables for a user under the subscription
 */
public class GitlabSubscriptionUsageUserUsageCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageUserUsageCgBuilder> {

    public GitlabSubscriptionUsageUserUsageCgBuilder() {
        super("GitlabSubscriptionUsageUserUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder $_addAllFields() {
        $_field("creditsUsed");
        $_field("monthlyCommitmentCreditsUsed");
        $_field("monthlyWaiverCreditsUsed");
        $_field("nonBillableCreditsUsed");
        $_field("overageCreditsUsed");
        $_field("paidTierTrialCreditsUsed");
        $_field("totalCredits");
        $_field("totalCreditsUsed");
        return this;
    }

    /**
     * GitLab Credits used by the user.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * GitLab Credits used by the user.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Monthly Commitment GitLab Credits used by the user.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder monthlyCommitmentCreditsUsed() {
        return $_field("monthlyCommitmentCreditsUsed");
    }

    /**
     * Monthly Commitment GitLab Credits used by the user.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder monthlyCommitmentCreditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("monthlyCommitmentCreditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Monthly Waiver GitLab Credits used by the user.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder monthlyWaiverCreditsUsed() {
        return $_field("monthlyWaiverCreditsUsed");
    }

    /**
     * Monthly Waiver GitLab Credits used by the user.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder monthlyWaiverCreditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("monthlyWaiverCreditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Credits used by the user that were not billed. Not included in `creditsUsed` or `totalCreditsUsed`. Null when the usage cannot be read.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder nonBillableCreditsUsed() {
        return $_field("nonBillableCreditsUsed");
    }

    /**
     * GitLab Credits used by the user that were not billed. Not included in `creditsUsed` or `totalCreditsUsed`. Null when the usage cannot be read.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder nonBillableCreditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nonBillableCreditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Overage GitLab Credits used by the user.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder overageCreditsUsed() {
        return $_field("overageCreditsUsed");
    }

    /**
     * Overage GitLab Credits used by the user.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder overageCreditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("overageCreditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Paid Tier Trial GitLab Credits used by the user.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder paidTierTrialCreditsUsed() {
        return $_field("paidTierTrialCreditsUsed");
    }

    /**
     * Paid Tier Trial GitLab Credits used by the user.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder paidTierTrialCreditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("paidTierTrialCreditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total GitLab Credits available for the user.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder totalCredits() {
        return $_field("totalCredits");
    }

    /**
     * Total GitLab Credits available for the user.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder totalCredits(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCredits", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total GitLab Credits used by the user across all wallets.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder totalCreditsUsed() {
        return $_field("totalCreditsUsed");
    }

    /**
     * Total GitLab Credits used by the user across all wallets.
     */
    public GitlabSubscriptionUsageUserUsageCgBuilder totalCreditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCreditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }
}

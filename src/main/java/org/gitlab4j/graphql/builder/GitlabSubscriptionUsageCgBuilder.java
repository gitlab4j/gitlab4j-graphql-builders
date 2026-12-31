package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes the usage of consumables under the subscription
 */
public class GitlabSubscriptionUsageCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageCgBuilder> {

    public GitlabSubscriptionUsageCgBuilder() {
        super("GitlabSubscriptionUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUsageCgBuilder $_addAllFields() {
        $_field("canAcceptOverageTerms");
        $_field("creditsUsed");
        $_field("dailyAverage");
        $_field("dapPromoEnabled");
        $_field("enabled");
        $_field("endDate");
        $_field("isOutdatedClient");
        $_field("lastEventTransactionAt");
        $_field("overageTermsAccepted");
        $_field("purchaseCreditsPath");
        $_field("startDate");
        $_field("subscriptionPortalUsageDashboardUrl");
        return this;
    }

    /**
     * Budget cap controls for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder budgetCaps(Consumer<GitlabSubscriptionBudgetCapsCgBuilder> selection) {
        return $_field("budgetCaps", new GitlabSubscriptionBudgetCapsCgBuilder(), selection);
    }

    /**
     * Budget cap controls for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder budgetCaps(GitlabSubscriptionBudgetCapsCgBuilder selection) {
        return $_field("budgetCaps", selection);
    }

    /**
     * Budget cap controls for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder budgetCaps(Consumer<GitlabSubscriptionBudgetCapsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("budgetCaps", new GitlabSubscriptionBudgetCapsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Budget cap controls for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder budgetCaps(GitlabSubscriptionBudgetCapsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("budgetCaps", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the subscription is currently eligible to accept overage terms.
     */
    public GitlabSubscriptionUsageCgBuilder canAcceptOverageTerms() {
        return $_field("canAcceptOverageTerms");
    }

    /**
     * Indicates whether the subscription is currently eligible to accept overage terms.
     */
    public GitlabSubscriptionUsageCgBuilder canAcceptOverageTerms(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canAcceptOverageTerms", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total credits used for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * Total credits used for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Average daily credits used for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder dailyAverage() {
        return $_field("dailyAverage");
    }

    /**
     * Average daily credits used for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder dailyAverage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyAverage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Daily usage for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection);
    }

    /**
     * Daily usage for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection) {
        return $_field("dailyUsage", selection);
    }

    /**
     * Daily usage for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection, Consumer<DailyUsageArgs> options) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection, new DailyUsageArgs(), options);
    }

    /**
     * Daily usage for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection, Consumer<DailyUsageArgs> options) {
        return $_field("dailyUsage", selection, new DailyUsageArgs(), options);
    }

    /**
     * Indicates whether the Duo AI promo (DAP) is enabled for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder dapPromoEnabled() {
        return $_field("dapPromoEnabled");
    }

    /**
     * Indicates whether the Duo AI promo (DAP) is enabled for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder dapPromoEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dapPromoEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the Customer Portal GitLab Credits API is enabled.
     */
    public GitlabSubscriptionUsageCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates if the Customer Portal GitLab Credits API is enabled.
     */
    public GitlabSubscriptionUsageCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * End date of the period covered by the usage data.
     */
    public GitlabSubscriptionUsageCgBuilder endDate() {
        return $_field("endDate");
    }

    /**
     * End date of the period covered by the usage data.
     */
    public GitlabSubscriptionUsageCgBuilder endDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the GitLab instance has an outdated API contract with the Customer Portal.
     */
    public GitlabSubscriptionUsageCgBuilder isOutdatedClient() {
        return $_field("isOutdatedClient");
    }

    /**
     * Indicates if the GitLab instance has an outdated API contract with the Customer Portal.
     */
    public GitlabSubscriptionUsageCgBuilder isOutdatedClient(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isOutdatedClient", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date and time when the last usage event resulted in a wallet transaction.
     */
    public GitlabSubscriptionUsageCgBuilder lastEventTransactionAt() {
        return $_field("lastEventTransactionAt");
    }

    /**
     * Date and time when the last usage event resulted in a wallet transaction.
     */
    public GitlabSubscriptionUsageCgBuilder lastEventTransactionAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastEventTransactionAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Monthly commitment usage for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder monthlyCommitment(Consumer<GitlabSubscriptionMonthlyCommitmentCgBuilder> selection) {
        return $_field("monthlyCommitment", new GitlabSubscriptionMonthlyCommitmentCgBuilder(), selection);
    }

    /**
     * Monthly commitment usage for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder monthlyCommitment(GitlabSubscriptionMonthlyCommitmentCgBuilder selection) {
        return $_field("monthlyCommitment", selection);
    }

    /**
     * Monthly commitment usage for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder monthlyCommitment(Consumer<GitlabSubscriptionMonthlyCommitmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("monthlyCommitment", new GitlabSubscriptionMonthlyCommitmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Monthly commitment usage for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder monthlyCommitment(GitlabSubscriptionMonthlyCommitmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("monthlyCommitment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Monthly waiver usage for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder monthlyWaiver(Consumer<GitlabSubscriptionMonthlyWaiverCgBuilder> selection) {
        return $_field("monthlyWaiver", new GitlabSubscriptionMonthlyWaiverCgBuilder(), selection);
    }

    /**
     * Monthly waiver usage for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder monthlyWaiver(GitlabSubscriptionMonthlyWaiverCgBuilder selection) {
        return $_field("monthlyWaiver", selection);
    }

    /**
     * Monthly waiver usage for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder monthlyWaiver(Consumer<GitlabSubscriptionMonthlyWaiverCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("monthlyWaiver", new GitlabSubscriptionMonthlyWaiverCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Monthly waiver usage for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder monthlyWaiver(GitlabSubscriptionMonthlyWaiverCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("monthlyWaiver", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Credits usage that was not billed, grouped by product and skip reason. Not included in `creditsUsed` or `dailyUsage`. Null when the usage cannot be read.
     */
    public GitlabSubscriptionUsageCgBuilder nonBillableUsage(Consumer<GitlabSubscriptionUsageNonBillableUsageCgBuilder> selection) {
        return $_field("nonBillableUsage", new GitlabSubscriptionUsageNonBillableUsageCgBuilder(), selection);
    }

    /**
     * GitLab Credits usage that was not billed, grouped by product and skip reason. Not included in `creditsUsed` or `dailyUsage`. Null when the usage cannot be read.
     */
    public GitlabSubscriptionUsageCgBuilder nonBillableUsage(GitlabSubscriptionUsageNonBillableUsageCgBuilder selection) {
        return $_field("nonBillableUsage", selection);
    }

    /**
     * GitLab Credits usage that was not billed, grouped by product and skip reason. Not included in `creditsUsed` or `dailyUsage`. Null when the usage cannot be read.
     */
    public GitlabSubscriptionUsageCgBuilder nonBillableUsage(Consumer<GitlabSubscriptionUsageNonBillableUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nonBillableUsage", new GitlabSubscriptionUsageNonBillableUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Credits usage that was not billed, grouped by product and skip reason. Not included in `creditsUsed` or `dailyUsage`. Null when the usage cannot be read.
     */
    public GitlabSubscriptionUsageCgBuilder nonBillableUsage(GitlabSubscriptionUsageNonBillableUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nonBillableUsage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Overage statistics.
     */
    public GitlabSubscriptionUsageCgBuilder overage(Consumer<GitlabSubscriptionOverageCgBuilder> selection) {
        return $_field("overage", new GitlabSubscriptionOverageCgBuilder(), selection);
    }

    /**
     * Overage statistics.
     */
    public GitlabSubscriptionUsageCgBuilder overage(GitlabSubscriptionOverageCgBuilder selection) {
        return $_field("overage", selection);
    }

    /**
     * Overage statistics.
     */
    public GitlabSubscriptionUsageCgBuilder overage(Consumer<GitlabSubscriptionOverageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("overage", new GitlabSubscriptionOverageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Overage statistics.
     */
    public GitlabSubscriptionUsageCgBuilder overage(GitlabSubscriptionOverageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("overage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether overage terms have been accepted for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder overageTermsAccepted() {
        return $_field("overageTermsAccepted");
    }

    /**
     * Indicates whether overage terms have been accepted for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder overageTermsAccepted(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("overageTermsAccepted", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Paid tier trial data for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder paidTierTrial(Consumer<GitlabSubscriptionPaidTierTrialCgBuilder> selection) {
        return $_field("paidTierTrial", new GitlabSubscriptionPaidTierTrialCgBuilder(), selection);
    }

    /**
     * Paid tier trial data for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder paidTierTrial(GitlabSubscriptionPaidTierTrialCgBuilder selection) {
        return $_field("paidTierTrial", selection);
    }

    /**
     * Paid tier trial data for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder paidTierTrial(Consumer<GitlabSubscriptionPaidTierTrialCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("paidTierTrial", new GitlabSubscriptionPaidTierTrialCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Paid tier trial data for the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder paidTierTrial(GitlabSubscriptionPaidTierTrialCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("paidTierTrial", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All supported products with their associated flow types.
     */
    public GitlabSubscriptionUsageCgBuilder products(Consumer<GitlabSubscriptionUsageProductCgBuilder> selection) {
        return $_field("products", new GitlabSubscriptionUsageProductCgBuilder(), selection);
    }

    /**
     * All supported products with their associated flow types.
     */
    public GitlabSubscriptionUsageCgBuilder products(GitlabSubscriptionUsageProductCgBuilder selection) {
        return $_field("products", selection);
    }

    /**
     * All supported products with their associated flow types.
     */
    public GitlabSubscriptionUsageCgBuilder products(Consumer<GitlabSubscriptionUsageProductCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("products", new GitlabSubscriptionUsageProductCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All supported products with their associated flow types.
     */
    public GitlabSubscriptionUsageCgBuilder products(GitlabSubscriptionUsageProductCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("products", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to purchase GitLab Credits.
     */
    public GitlabSubscriptionUsageCgBuilder purchaseCreditsPath() {
        return $_field("purchaseCreditsPath");
    }

    /**
     * URL to purchase GitLab Credits.
     */
    public GitlabSubscriptionUsageCgBuilder purchaseCreditsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("purchaseCreditsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start date of the period covered by the usage data.
     */
    public GitlabSubscriptionUsageCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Start date of the period covered by the usage data.
     */
    public GitlabSubscriptionUsageCgBuilder startDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full URL to the GitLab Credits usage dashboard in the Customer Portal.
     */
    public GitlabSubscriptionUsageCgBuilder subscriptionPortalUsageDashboardUrl() {
        return $_field("subscriptionPortalUsageDashboardUrl");
    }

    /**
     * Full URL to the GitLab Credits usage dashboard in the Customer Portal.
     */
    public GitlabSubscriptionUsageCgBuilder subscriptionPortalUsageDashboardUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subscriptionPortalUsageDashboardUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Consumption usage for users under the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder usersUsage(Consumer<GitlabSubscriptionUsageUsersUsageCgBuilder> selection) {
        return $_field("usersUsage", new GitlabSubscriptionUsageUsersUsageCgBuilder(), selection);
    }

    /**
     * Consumption usage for users under the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder usersUsage(GitlabSubscriptionUsageUsersUsageCgBuilder selection) {
        return $_field("usersUsage", selection);
    }

    /**
     * Consumption usage for users under the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder usersUsage(Consumer<GitlabSubscriptionUsageUsersUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersUsage", new GitlabSubscriptionUsageUsersUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Consumption usage for users under the subscription.
     */
    public GitlabSubscriptionUsageCgBuilder usersUsage(GitlabSubscriptionUsageUsersUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersUsage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>dailyUsage</code>. The required ones are always parameters of the method.
     */
    public static class DailyUsageArgs extends CgFieldBuilder<DailyUsageArgs> {

        public DailyUsageArgs $_addAllArgs() {
            $_arg("limit");
            $_arg("sort");
            return this;
        }

        /**
         * Maximum number of daily usage entries to return. Defaults to every day in the date range.
         */
        public DailyUsageArgs limit() {
            return $_arg("limit");
        }

        /**
         * Maximum number of daily usage entries to return. Defaults to every day in the date range.
         */
        public DailyUsageArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }

        /**
         * Sort daily usage entries by the selected criteria.
         */
        public DailyUsageArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort daily usage entries by the selected criteria.
         */
        public DailyUsageArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }
    }
}

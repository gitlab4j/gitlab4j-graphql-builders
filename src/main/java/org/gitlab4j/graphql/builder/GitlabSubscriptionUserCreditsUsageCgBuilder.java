package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * GitLab Credits usage for the current user
 */
public class GitlabSubscriptionUserCreditsUsageCgBuilder extends CgTypeBuilder<GitlabSubscriptionUserCreditsUsageCgBuilder> {

    public GitlabSubscriptionUserCreditsUsageCgBuilder() {
        super("GitlabSubscriptionUserCreditsUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder $_addAllFields() {
        $_field("creditsUsed");
        $_field("enabled");
        $_field("endDate");
        $_field("isOutdatedClient");
        $_field("startDate");
        return this;
    }

    /**
     * Blocked status of the current user under the subscription budget cap.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder blockedStatus(Consumer<GitlabSubscriptionUsageBlockedStatusCgBuilder> selection) {
        return $_field("blockedStatus", new GitlabSubscriptionUsageBlockedStatusCgBuilder(), selection);
    }

    /**
     * Blocked status of the current user under the subscription budget cap.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder blockedStatus(GitlabSubscriptionUsageBlockedStatusCgBuilder selection) {
        return $_field("blockedStatus", selection);
    }

    /**
     * Blocked status of the current user under the subscription budget cap.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder blockedStatus(Consumer<GitlabSubscriptionUsageBlockedStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockedStatus", new GitlabSubscriptionUsageBlockedStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blocked status of the current user under the subscription budget cap.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder blockedStatus(GitlabSubscriptionUsageBlockedStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockedStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total GitLab Credits consumed by the current user.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * Total GitLab Credits consumed by the current user.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Daily GitLab Credits usage for the current user.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder dailyUsage(Consumer<GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder> selection) {
        return $_field("dailyUsage", new GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder(), selection);
    }

    /**
     * Daily GitLab Credits usage for the current user.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder dailyUsage(GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder selection) {
        return $_field("dailyUsage", selection);
    }

    /**
     * Daily GitLab Credits usage for the current user.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder dailyUsage(Consumer<GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", new GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Daily GitLab Credits usage for the current user.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder dailyUsage(GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the Customer Portal GitLab Credits API is enabled.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates if the Customer Portal GitLab Credits API is enabled.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * End date of the period covered by the usage data.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder endDate() {
        return $_field("endDate");
    }

    /**
     * End date of the period covered by the usage data.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder endDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the GitLab instance has an outdated API contract with the Customer Portal.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder isOutdatedClient() {
        return $_field("isOutdatedClient");
    }

    /**
     * Indicates if the GitLab instance has an outdated API contract with the Customer Portal.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder isOutdatedClient(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isOutdatedClient", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Credits usage by the current user that was not billed, grouped by product and skip reason. Not included in `creditsUsed` or `dailyUsage`. Null when the usage cannot be read.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder nonBillableUsage(Consumer<GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder> selection) {
        return $_field("nonBillableUsage", new GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder(), selection);
    }

    /**
     * GitLab Credits usage by the current user that was not billed, grouped by product and skip reason. Not included in `creditsUsed` or `dailyUsage`. Null when the usage cannot be read.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder nonBillableUsage(GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder selection) {
        return $_field("nonBillableUsage", selection);
    }

    /**
     * GitLab Credits usage by the current user that was not billed, grouped by product and skip reason. Not included in `creditsUsed` or `dailyUsage`. Null when the usage cannot be read.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder nonBillableUsage(Consumer<GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nonBillableUsage", new GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Credits usage by the current user that was not billed, grouped by product and skip reason. Not included in `creditsUsed` or `dailyUsage`. Null when the usage cannot be read.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder nonBillableUsage(GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nonBillableUsage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All supported products with their associated flow types.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder products(Consumer<GitlabSubscriptionUserCreditsUsageProductCgBuilder> selection) {
        return $_field("products", new GitlabSubscriptionUserCreditsUsageProductCgBuilder(), selection);
    }

    /**
     * All supported products with their associated flow types.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder products(GitlabSubscriptionUserCreditsUsageProductCgBuilder selection) {
        return $_field("products", selection);
    }

    /**
     * All supported products with their associated flow types.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder products(Consumer<GitlabSubscriptionUserCreditsUsageProductCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("products", new GitlabSubscriptionUserCreditsUsageProductCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All supported products with their associated flow types.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder products(GitlabSubscriptionUserCreditsUsageProductCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("products", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start date of the period covered by the usage data.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Start date of the period covered by the usage data.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder startDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow types the current user consumed credits under during the period.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder usedFlowTypes(Consumer<GitlabSubscriptionUsageFlowTypeInfoCgBuilder> selection) {
        return $_field("usedFlowTypes", new GitlabSubscriptionUsageFlowTypeInfoCgBuilder(), selection);
    }

    /**
     * Flow types the current user consumed credits under during the period.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder usedFlowTypes(GitlabSubscriptionUsageFlowTypeInfoCgBuilder selection) {
        return $_field("usedFlowTypes", selection);
    }

    /**
     * Flow types the current user consumed credits under during the period.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder usedFlowTypes(Consumer<GitlabSubscriptionUsageFlowTypeInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usedFlowTypes", new GitlabSubscriptionUsageFlowTypeInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow types the current user consumed credits under during the period.
     */
    public GitlabSubscriptionUserCreditsUsageCgBuilder usedFlowTypes(GitlabSubscriptionUsageFlowTypeInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usedFlowTypes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

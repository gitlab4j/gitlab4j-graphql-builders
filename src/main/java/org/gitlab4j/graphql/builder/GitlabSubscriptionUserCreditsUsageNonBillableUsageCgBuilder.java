package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * GitLab Credits usage by the current user that was not billed, for one product and skip reason.
 */
public class GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder extends CgTypeBuilder<GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder> {

    public GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder() {
        super("GitlabSubscriptionUserCreditsUsageNonBillableUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder $_addAllFields() {
        $_field("productId");
        $_field("skipReason");
        $_field("totalCreditsUsed");
        return this;
    }

    /**
     * Daily non-billable GitLab Credits of the current user for the product and skip reason.
     */
    public GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder dailyUsage(Consumer<GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder> selection) {
        return $_field("dailyUsage", new GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder(), selection);
    }

    /**
     * Daily non-billable GitLab Credits of the current user for the product and skip reason.
     */
    public GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder dailyUsage(GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder selection) {
        return $_field("dailyUsage", selection);
    }

    /**
     * Daily non-billable GitLab Credits of the current user for the product and skip reason.
     */
    public GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder dailyUsage(Consumer<GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", new GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Daily non-billable GitLab Credits of the current user for the product and skip reason.
     */
    public GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder dailyUsage(GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier of the product the usage belongs to. Matches `GitlabSubscriptionUserCreditsUsageProduct.id`.
     */
    public GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder productId() {
        return $_field("productId");
    }

    /**
     * Identifier of the product the usage belongs to. Matches `GitlabSubscriptionUserCreditsUsageProduct.id`.
     */
    public GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder productId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("productId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason the usage was not billed, as recorded on the usage event. Null when the event has no recorded reason.
     */
    public GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder skipReason() {
        return $_field("skipReason");
    }

    /**
     * Reason the usage was not billed, as recorded on the usage event. Null when the event has no recorded reason.
     */
    public GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder skipReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("skipReason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total non-billable GitLab Credits of the current user for the product and skip reason in the date range.
     */
    public GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder totalCreditsUsed() {
        return $_field("totalCreditsUsed");
    }

    /**
     * Total non-billable GitLab Credits of the current user for the product and skip reason in the date range.
     */
    public GitlabSubscriptionUserCreditsUsageNonBillableUsageCgBuilder totalCreditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCreditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }
}

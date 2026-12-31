package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * GitLab Credits usage that was not billed, for one product and skip reason.
 */
public class GitlabSubscriptionUsageNonBillableUsageCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageNonBillableUsageCgBuilder> {

    public GitlabSubscriptionUsageNonBillableUsageCgBuilder() {
        super("GitlabSubscriptionUsageNonBillableUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUsageNonBillableUsageCgBuilder $_addAllFields() {
        $_field("productId");
        $_field("skipReason");
        $_field("totalCreditsUsed");
        return this;
    }

    /**
     * Daily non-billable GitLab Credits for the product and skip reason.
     */
    public GitlabSubscriptionUsageNonBillableUsageCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection);
    }

    /**
     * Daily non-billable GitLab Credits for the product and skip reason.
     */
    public GitlabSubscriptionUsageNonBillableUsageCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection) {
        return $_field("dailyUsage", selection);
    }

    /**
     * Daily non-billable GitLab Credits for the product and skip reason.
     */
    public GitlabSubscriptionUsageNonBillableUsageCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Daily non-billable GitLab Credits for the product and skip reason.
     */
    public GitlabSubscriptionUsageNonBillableUsageCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier of the product the usage belongs to. Matches `GitlabSubscriptionUsageProduct.id`.
     */
    public GitlabSubscriptionUsageNonBillableUsageCgBuilder productId() {
        return $_field("productId");
    }

    /**
     * Identifier of the product the usage belongs to. Matches `GitlabSubscriptionUsageProduct.id`.
     */
    public GitlabSubscriptionUsageNonBillableUsageCgBuilder productId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("productId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason the usage was not billed, as recorded on the usage event. Null when the event has no recorded reason.
     */
    public GitlabSubscriptionUsageNonBillableUsageCgBuilder skipReason() {
        return $_field("skipReason");
    }

    /**
     * Reason the usage was not billed, as recorded on the usage event. Null when the event has no recorded reason.
     */
    public GitlabSubscriptionUsageNonBillableUsageCgBuilder skipReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("skipReason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total non-billable GitLab Credits for the product and skip reason in the date range.
     */
    public GitlabSubscriptionUsageNonBillableUsageCgBuilder totalCreditsUsed() {
        return $_field("totalCreditsUsed");
    }

    /**
     * Total non-billable GitLab Credits for the product and skip reason in the date range.
     */
    public GitlabSubscriptionUsageNonBillableUsageCgBuilder totalCreditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCreditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }
}

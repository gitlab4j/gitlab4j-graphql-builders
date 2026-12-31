package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * GitLab Credits used from the Monthly Waiver allocation
 */
public class GitlabSubscriptionMonthlyWaiverCgBuilder extends CgTypeBuilder<GitlabSubscriptionMonthlyWaiverCgBuilder> {

    public GitlabSubscriptionMonthlyWaiverCgBuilder() {
        super("GitlabSubscriptionMonthlyWaiver");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionMonthlyWaiverCgBuilder $_addAllFields() {
        $_field("creditsUsed");
        $_field("totalCredits");
        return this;
    }

    /**
     * GitLab Credits used from the Monthly Waiver allocation.
     */
    public GitlabSubscriptionMonthlyWaiverCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * GitLab Credits used from the Monthly Waiver allocation.
     */
    public GitlabSubscriptionMonthlyWaiverCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of daily usage of the Monthly Waiver allocation.
     */
    public GitlabSubscriptionMonthlyWaiverCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection);
    }

    /**
     * Array of daily usage of the Monthly Waiver allocation.
     */
    public GitlabSubscriptionMonthlyWaiverCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection) {
        return $_field("dailyUsage", selection);
    }

    /**
     * Array of daily usage of the Monthly Waiver allocation.
     */
    public GitlabSubscriptionMonthlyWaiverCgBuilder dailyUsage(Consumer<GitlabSubscriptionDailyUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", new GitlabSubscriptionDailyUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of daily usage of the Monthly Waiver allocation.
     */
    public GitlabSubscriptionMonthlyWaiverCgBuilder dailyUsage(GitlabSubscriptionDailyUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dailyUsage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total of GitLab Credits allocated as Monthly Waiver.
     */
    public GitlabSubscriptionMonthlyWaiverCgBuilder totalCredits() {
        return $_field("totalCredits");
    }

    /**
     * Total of GitLab Credits allocated as Monthly Waiver.
     */
    public GitlabSubscriptionMonthlyWaiverCgBuilder totalCredits(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCredits", new CgFieldBuilder.WithoutArgs(), options);
    }
}

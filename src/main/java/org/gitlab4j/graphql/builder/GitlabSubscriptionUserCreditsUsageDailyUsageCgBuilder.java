package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Daily GitLab Credits usage for the current user.
 */
public class GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder extends CgTypeBuilder<GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder> {

    public GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder() {
        super("GitlabSubscriptionUserCreditsUsageDailyUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder $_addAllFields() {
        $_field("creditsUsed");
        $_field("date");
        return this;
    }

    /**
     * GitLab Credits consumed by the current user on the date.
     */
    public GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * GitLab Credits consumed by the current user on the date.
     */
    public GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when credits were used.
     */
    public GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder date() {
        return $_field("date");
    }

    /**
     * Date when credits were used.
     */
    public GitlabSubscriptionUserCreditsUsageDailyUsageCgBuilder date(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("date", new CgFieldBuilder.WithoutArgs(), options);
    }
}

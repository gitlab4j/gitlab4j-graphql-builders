package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes daily the usage of GitLab Credits
 */
public class GitlabSubscriptionDailyUsageCgBuilder extends CgTypeBuilder<GitlabSubscriptionDailyUsageCgBuilder> {

    public GitlabSubscriptionDailyUsageCgBuilder() {
        super("GitlabSubscriptionDailyUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionDailyUsageCgBuilder $_addAllFields() {
        $_field("creditsUsed");
        $_field("date");
        return this;
    }

    /**
     * GitLab Credits consumed on the date.
     */
    public GitlabSubscriptionDailyUsageCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * GitLab Credits consumed on the date.
     */
    public GitlabSubscriptionDailyUsageCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when credits were used.
     */
    public GitlabSubscriptionDailyUsageCgBuilder date() {
        return $_field("date");
    }

    /**
     * Date when credits were used.
     */
    public GitlabSubscriptionDailyUsageCgBuilder date(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("date", new CgFieldBuilder.WithoutArgs(), options);
    }
}

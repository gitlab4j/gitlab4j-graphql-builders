package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes any credit usage for a user during a trial
 */
public class GitlabTrialUsageUserUsageCgBuilder extends CgTypeBuilder<GitlabTrialUsageUserUsageCgBuilder> {

    public GitlabTrialUsageUserUsageCgBuilder() {
        super("GitlabTrialUsageUserUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabTrialUsageUserUsageCgBuilder $_addAllFields() {
        $_field("creditsUsed");
        $_field("totalCredits");
        return this;
    }

    /**
     * GitLab Credits consumed by the user during a trial.
     */
    public GitlabTrialUsageUserUsageCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * GitLab Credits consumed by the user during a trial.
     */
    public GitlabTrialUsageUserUsageCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total GitLab Credits available to the user during a trial.
     */
    public GitlabTrialUsageUserUsageCgBuilder totalCredits() {
        return $_field("totalCredits");
    }

    /**
     * Total GitLab Credits available to the user during a trial.
     */
    public GitlabTrialUsageUserUsageCgBuilder totalCredits(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCredits", new CgFieldBuilder.WithoutArgs(), options);
    }
}

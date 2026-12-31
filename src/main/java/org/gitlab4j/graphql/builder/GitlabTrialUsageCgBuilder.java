package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes the usage and details of a trial subscription
 */
public class GitlabTrialUsageCgBuilder extends CgTypeBuilder<GitlabTrialUsageCgBuilder> {

    public GitlabTrialUsageCgBuilder() {
        super("GitlabTrialUsage");
    }

    /**
     * Active trial information if the subscription has an active trial.
     */
    public GitlabTrialUsageCgBuilder activeTrial(Consumer<ActiveTrialCgBuilder> selection) {
        return $_field("activeTrial", new ActiveTrialCgBuilder(), selection);
    }

    /**
     * Active trial information if the subscription has an active trial.
     */
    public GitlabTrialUsageCgBuilder activeTrial(ActiveTrialCgBuilder selection) {
        return $_field("activeTrial", selection);
    }

    /**
     * Active trial information if the subscription has an active trial.
     */
    public GitlabTrialUsageCgBuilder activeTrial(Consumer<ActiveTrialCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("activeTrial", new ActiveTrialCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Active trial information if the subscription has an active trial.
     */
    public GitlabTrialUsageCgBuilder activeTrial(ActiveTrialCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("activeTrial", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trial usage statistics for users.
     */
    public GitlabTrialUsageCgBuilder usersUsage(Consumer<TrialUsageCgBuilder> selection) {
        return $_field("usersUsage", new TrialUsageCgBuilder(), selection);
    }

    /**
     * Trial usage statistics for users.
     */
    public GitlabTrialUsageCgBuilder usersUsage(TrialUsageCgBuilder selection) {
        return $_field("usersUsage", selection);
    }

    /**
     * Trial usage statistics for users.
     */
    public GitlabTrialUsageCgBuilder usersUsage(Consumer<TrialUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersUsage", new TrialUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trial usage statistics for users.
     */
    public GitlabTrialUsageCgBuilder usersUsage(TrialUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersUsage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

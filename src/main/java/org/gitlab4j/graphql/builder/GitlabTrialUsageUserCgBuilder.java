package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes the user with their trial usage data
 */
public class GitlabTrialUsageUserCgBuilder extends CgTypeBuilder<GitlabTrialUsageUserCgBuilder> {

    public GitlabTrialUsageUserCgBuilder() {
        super("GitlabTrialUsageUser");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabTrialUsageUserCgBuilder $_addAllFields() {
        $_field("avatarUrl");
        $_field("id");
        $_field("name");
        $_field("username");
        return this;
    }

    /**
     * URL of the user's avatar.
     */
    public GitlabTrialUsageUserCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * URL of the user's avatar.
     */
    public GitlabTrialUsageUserCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the user.
     */
    public GitlabTrialUsageUserCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the user.
     */
    public GitlabTrialUsageUserCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable name of the user.
     */
    public GitlabTrialUsageUserCgBuilder name() {
        return $_field("name");
    }

    /**
     * Human-readable name of the user.
     */
    public GitlabTrialUsageUserCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Credit usage for a user during a trial.
     */
    public GitlabTrialUsageUserCgBuilder usage(Consumer<GitlabTrialUsageUserUsageCgBuilder> selection) {
        return $_field("usage", new GitlabTrialUsageUserUsageCgBuilder(), selection);
    }

    /**
     * Credit usage for a user during a trial.
     */
    public GitlabTrialUsageUserCgBuilder usage(GitlabTrialUsageUserUsageCgBuilder selection) {
        return $_field("usage", selection);
    }

    /**
     * Credit usage for a user during a trial.
     */
    public GitlabTrialUsageUserCgBuilder usage(Consumer<GitlabTrialUsageUserUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usage", new GitlabTrialUsageUserUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Credit usage for a user during a trial.
     */
    public GitlabTrialUsageUserCgBuilder usage(GitlabTrialUsageUserUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username of the user. Unique within the instance of GitLab.
     */
    public GitlabTrialUsageUserCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username of the user. Unique within the instance of GitLab.
     */
    public GitlabTrialUsageUserCgBuilder username(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("username", new CgFieldBuilder.WithoutArgs(), options);
    }
}

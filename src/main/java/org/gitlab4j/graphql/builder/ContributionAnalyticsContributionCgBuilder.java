package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the contributions of a user.
 */
public class ContributionAnalyticsContributionCgBuilder extends CgTypeBuilder<ContributionAnalyticsContributionCgBuilder> {

    public ContributionAnalyticsContributionCgBuilder() {
        super("ContributionAnalyticsContribution");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContributionAnalyticsContributionCgBuilder $_addAllFields() {
        $_field("issuesClosed");
        $_field("issuesCreated");
        $_field("mergeRequestsApproved");
        $_field("mergeRequestsClosed");
        $_field("mergeRequestsCreated");
        $_field("mergeRequestsMerged");
        $_field("repoPushed");
        $_field("totalEvents");
        return this;
    }

    /**
     * Number of issues closed by the user.
     */
    public ContributionAnalyticsContributionCgBuilder issuesClosed() {
        return $_field("issuesClosed");
    }

    /**
     * Number of issues closed by the user.
     */
    public ContributionAnalyticsContributionCgBuilder issuesClosed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesClosed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of issues created by the user.
     */
    public ContributionAnalyticsContributionCgBuilder issuesCreated() {
        return $_field("issuesCreated");
    }

    /**
     * Number of issues created by the user.
     */
    public ContributionAnalyticsContributionCgBuilder issuesCreated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesCreated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of merge requests approved by the user.
     */
    public ContributionAnalyticsContributionCgBuilder mergeRequestsApproved() {
        return $_field("mergeRequestsApproved");
    }

    /**
     * Number of merge requests approved by the user.
     */
    public ContributionAnalyticsContributionCgBuilder mergeRequestsApproved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsApproved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of merge requests closed by the user.
     */
    public ContributionAnalyticsContributionCgBuilder mergeRequestsClosed() {
        return $_field("mergeRequestsClosed");
    }

    /**
     * Number of merge requests closed by the user.
     */
    public ContributionAnalyticsContributionCgBuilder mergeRequestsClosed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsClosed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of merge requests created by the user.
     */
    public ContributionAnalyticsContributionCgBuilder mergeRequestsCreated() {
        return $_field("mergeRequestsCreated");
    }

    /**
     * Number of merge requests created by the user.
     */
    public ContributionAnalyticsContributionCgBuilder mergeRequestsCreated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsCreated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of merge requests merged by the user.
     */
    public ContributionAnalyticsContributionCgBuilder mergeRequestsMerged() {
        return $_field("mergeRequestsMerged");
    }

    /**
     * Number of merge requests merged by the user.
     */
    public ContributionAnalyticsContributionCgBuilder mergeRequestsMerged(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsMerged", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of repository pushes the user made.
     */
    public ContributionAnalyticsContributionCgBuilder repoPushed() {
        return $_field("repoPushed");
    }

    /**
     * Number of repository pushes the user made.
     */
    public ContributionAnalyticsContributionCgBuilder repoPushed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repoPushed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of events contributed by the user.
     */
    public ContributionAnalyticsContributionCgBuilder totalEvents() {
        return $_field("totalEvents");
    }

    /**
     * Total number of events contributed by the user.
     */
    public ContributionAnalyticsContributionCgBuilder totalEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Contributor User object.
     */
    public ContributionAnalyticsContributionCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * Contributor User object.
     */
    public ContributionAnalyticsContributionCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * Contributor User object.
     */
    public ContributionAnalyticsContributionCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Contributor User object.
     */
    public ContributionAnalyticsContributionCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class MergeRequestsResolverNegatedParamsCgBuilder extends CgInputBuilder<MergeRequestsResolverNegatedParamsCgBuilder> {

    public MergeRequestsResolverNegatedParamsCgBuilder() {
        super("MergeRequestsResolverNegatedParams");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder $_addAllFields() {
        $_field("approvedBy");
        $_field("assigneeUsernames");
        $_field("authorUsername");
        $_field("labelName");
        $_field("labels");
        $_field("milestoneTitle");
        $_field("myReactionEmoji");
        $_field("onlyReviewer");
        $_field("releaseTag");
        $_field("reviewStates");
        $_field("reviewerUsername");
        $_field("sourceBranches");
        $_field("targetBranches");
        return this;
    }

    /**
     * Filters merge requests to exclude any that are approved by usernames in the given array.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder approvedBy() {
        return $_field("approvedBy");
    }

    /**
     * Filters merge requests to exclude any that are approved by usernames in the given array.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder approvedBy(Consumer<CgInputFieldBuilder> options) {
        return $_field("approvedBy", options);
    }

    /**
     * Filters merge requests to exclude any that are assigned to the usernames in the given array.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder assigneeUsernames() {
        return $_field("assigneeUsernames");
    }

    /**
     * Filters merge requests to exclude any that are assigned to the usernames in the given array.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder assigneeUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsernames", options);
    }

    /**
     * Filters merge requests to exclude any that are authored by the given user.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Filters merge requests to exclude any that are authored by the given user.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Filters merge requests to exclude any that have the labels provided in the given array.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Filters merge requests to exclude any that have the labels provided in the given array.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Filters merge requests to exclude any that have the labels provided in the given array. Deprecated in GitLab 17.7: Use `labelName`.
     *
     * @deprecated Use `labelName`. Deprecated in GitLab 17.7.
     */
    @Deprecated
    public MergeRequestsResolverNegatedParamsCgBuilder labels() {
        return $_field("labels");
    }

    /**
     * Filters merge requests to exclude any that have the labels provided in the given array. Deprecated in GitLab 17.7: Use `labelName`.
     *
     * @deprecated Use `labelName`. Deprecated in GitLab 17.7.
     */
    @Deprecated
    public MergeRequestsResolverNegatedParamsCgBuilder labels(Consumer<CgInputFieldBuilder> options) {
        return $_field("labels", options);
    }

    /**
     * Filters merge requests to those not in the given milestone.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder milestoneTitle() {
        return $_field("milestoneTitle");
    }

    /**
     * Filters merge requests to those not in the given milestone.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder milestoneTitle(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneTitle", options);
    }

    /**
     * Filters merge requests to those without the given reaction from the authenticated user.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder myReactionEmoji() {
        return $_field("myReactionEmoji");
    }

    /**
     * Filters merge requests to those without the given reaction from the authenticated user.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder myReactionEmoji(Consumer<CgInputFieldBuilder> options) {
        return $_field("myReactionEmoji", options);
    }

    /**
     * Filters out merge requests to those that do not have the reviewer as the only assigned reviewer. Introduced in GitLab 17.11: Status: Experiment.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder onlyReviewer() {
        return $_field("onlyReviewer");
    }

    /**
     * Filters out merge requests to those that do not have the reviewer as the only assigned reviewer. Introduced in GitLab 17.11: Status: Experiment.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder onlyReviewer(Consumer<CgInputFieldBuilder> options) {
        return $_field("onlyReviewer", options);
    }

    /**
     * Filters merge requests to those without the given release tag.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder releaseTag() {
        return $_field("releaseTag");
    }

    /**
     * Filters merge requests to those without the given release tag.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder releaseTag(Consumer<CgInputFieldBuilder> options) {
        return $_field("releaseTag", options);
    }

    /**
     * Filters merge requests to those where a reviewer does not have the provided state. Introduced in GitLab 17.9: Status: Experiment.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder reviewStates() {
        return $_field("reviewStates");
    }

    /**
     * Filters merge requests to those where a reviewer does not have the provided state. Introduced in GitLab 17.9: Status: Experiment.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder reviewStates(Consumer<CgInputFieldBuilder> options) {
        return $_field("reviewStates", options);
    }

    /**
     * Filters merge requests to those not reviewed by the given user.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder reviewerUsername() {
        return $_field("reviewerUsername");
    }

    /**
     * Filters merge requests to those not reviewed by the given user.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder reviewerUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("reviewerUsername", options);
    }

    /**
     * Filters merge requests to exclude the source branch names provided in the given array.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder sourceBranches() {
        return $_field("sourceBranches");
    }

    /**
     * Filters merge requests to exclude the source branch names provided in the given array.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder sourceBranches(Consumer<CgInputFieldBuilder> options) {
        return $_field("sourceBranches", options);
    }

    /**
     * Filters merge requests to exclude the target branch names provided in the given array.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder targetBranches() {
        return $_field("targetBranches");
    }

    /**
     * Filters merge requests to exclude the target branch names provided in the given array.
     */
    public MergeRequestsResolverNegatedParamsCgBuilder targetBranches(Consumer<CgInputFieldBuilder> options) {
        return $_field("targetBranches", options);
    }
}

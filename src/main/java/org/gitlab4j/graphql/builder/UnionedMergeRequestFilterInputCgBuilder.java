package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class UnionedMergeRequestFilterInputCgBuilder extends CgInputBuilder<UnionedMergeRequestFilterInputCgBuilder> {

    public UnionedMergeRequestFilterInputCgBuilder() {
        super("UnionedMergeRequestFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public UnionedMergeRequestFilterInputCgBuilder $_addAllFields() {
        $_field("reviewerWildcard");
        $_field("onlyReviewerUsername");
        $_field("assigneeUsernames");
        $_field("reviewStates");
        return this;
    }

    /**
     * Filter by reviewer presence. Introduced in GitLab 17.11: Status: Experiment.
     */
    public UnionedMergeRequestFilterInputCgBuilder reviewerWildcard() {
        return $_field("reviewerWildcard");
    }

    /**
     * Filter by reviewer presence. Introduced in GitLab 17.11: Status: Experiment.
     */
    public UnionedMergeRequestFilterInputCgBuilder reviewerWildcard(Consumer<CgInputFieldBuilder> options) {
        return $_field("reviewerWildcard", options);
    }

    /**
     * Filters merge requests that have no reviewer OR only reviewer. Only compatible with reviewerWildcard. Introduced in GitLab 17.11: Status: Experiment.
     */
    public UnionedMergeRequestFilterInputCgBuilder onlyReviewerUsername() {
        return $_field("onlyReviewerUsername");
    }

    /**
     * Filters merge requests that have no reviewer OR only reviewer. Only compatible with reviewerWildcard. Introduced in GitLab 17.11: Status: Experiment.
     */
    public UnionedMergeRequestFilterInputCgBuilder onlyReviewerUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("onlyReviewerUsername", options);
    }

    /**
     * Filters MRs that are assigned to at least one of the given users.
     */
    public UnionedMergeRequestFilterInputCgBuilder assigneeUsernames() {
        return $_field("assigneeUsernames");
    }

    /**
     * Filters MRs that are assigned to at least one of the given users.
     */
    public UnionedMergeRequestFilterInputCgBuilder assigneeUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsernames", options);
    }

    /**
     * Filters merge requests that have been reviewed. Only compatible with reviewerWildcard. Introduced in GitLab 18.0: Status: Experiment.
     */
    public UnionedMergeRequestFilterInputCgBuilder reviewStates() {
        return $_field("reviewStates");
    }

    /**
     * Filters merge requests that have been reviewed. Only compatible with reviewerWildcard. Introduced in GitLab 18.0: Status: Experiment.
     */
    public UnionedMergeRequestFilterInputCgBuilder reviewStates(Consumer<CgInputFieldBuilder> options) {
        return $_field("reviewStates", options);
    }
}

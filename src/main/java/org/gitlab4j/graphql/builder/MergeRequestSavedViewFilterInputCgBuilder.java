package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Merge request filter values that can be stored in a saved view.
 */
public class MergeRequestSavedViewFilterInputCgBuilder extends CgInputBuilder<MergeRequestSavedViewFilterInputCgBuilder> {

    public MergeRequestSavedViewFilterInputCgBuilder() {
        super("MergeRequestSavedViewFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public MergeRequestSavedViewFilterInputCgBuilder $_addAllFields() {
        $_field("approvedBy");
        $_field("assigneeUsernames");
        $_field("authorUsername");
        $_field("draft");
        $_field("labelName");
        $_field("mergedAfter");
        $_field("mergedBefore");
        $_field("milestoneTitle");
        $_field("not");
        $_field("reviewerUsername");
        $_field("sort");
        $_field("sourceBranches");
        $_field("state");
        $_field("targetBranches");
        return this;
    }

    /**
     * Usernames of the approvers.
     */
    public MergeRequestSavedViewFilterInputCgBuilder approvedBy() {
        return $_field("approvedBy");
    }

    /**
     * Usernames of the approvers.
     */
    public MergeRequestSavedViewFilterInputCgBuilder approvedBy(Consumer<CgInputFieldBuilder> options) {
        return $_field("approvedBy", options);
    }

    /**
     * Usernames of users assigned to the merge request.
     */
    public MergeRequestSavedViewFilterInputCgBuilder assigneeUsernames() {
        return $_field("assigneeUsernames");
    }

    /**
     * Usernames of users assigned to the merge request.
     */
    public MergeRequestSavedViewFilterInputCgBuilder assigneeUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsernames", options);
    }

    /**
     * Username of the author.
     */
    public MergeRequestSavedViewFilterInputCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Username of the author.
     */
    public MergeRequestSavedViewFilterInputCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Limit results to draft merge requests.
     */
    public MergeRequestSavedViewFilterInputCgBuilder draft() {
        return $_field("draft");
    }

    /**
     * Limit results to draft merge requests.
     */
    public MergeRequestSavedViewFilterInputCgBuilder draft(Consumer<CgInputFieldBuilder> options) {
        return $_field("draft", options);
    }

    /**
     * Labels applied to the merge request.
     */
    public MergeRequestSavedViewFilterInputCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Labels applied to the merge request.
     */
    public MergeRequestSavedViewFilterInputCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Merge requests merged after the timestamp.
     */
    public MergeRequestSavedViewFilterInputCgBuilder mergedAfter() {
        return $_field("mergedAfter");
    }

    /**
     * Merge requests merged after the timestamp.
     */
    public MergeRequestSavedViewFilterInputCgBuilder mergedAfter(Consumer<CgInputFieldBuilder> options) {
        return $_field("mergedAfter", options);
    }

    /**
     * Merge requests merged before the timestamp.
     */
    public MergeRequestSavedViewFilterInputCgBuilder mergedBefore() {
        return $_field("mergedBefore");
    }

    /**
     * Merge requests merged before the timestamp.
     */
    public MergeRequestSavedViewFilterInputCgBuilder mergedBefore(Consumer<CgInputFieldBuilder> options) {
        return $_field("mergedBefore", options);
    }

    /**
     * Title of the milestone.
     */
    public MergeRequestSavedViewFilterInputCgBuilder milestoneTitle() {
        return $_field("milestoneTitle");
    }

    /**
     * Title of the milestone.
     */
    public MergeRequestSavedViewFilterInputCgBuilder milestoneTitle(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneTitle", options);
    }

    /**
     * Filter values to exclude.
     */
    public MergeRequestSavedViewFilterInputCgBuilder not() {
        return $_field("not");
    }

    /**
     * Filter values to exclude.
     */
    public MergeRequestSavedViewFilterInputCgBuilder not(Consumer<MergeRequestSavedViewNegatedFilterInputCgBuilder> selection) {
        return $_field("not", new MergeRequestSavedViewNegatedFilterInputCgBuilder(), selection);
    }

    /**
     * Filter values to exclude.
     */
    public MergeRequestSavedViewFilterInputCgBuilder not(Consumer<MergeRequestSavedViewNegatedFilterInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("not", new MergeRequestSavedViewNegatedFilterInputCgBuilder(), selection, options);
    }

    /**
     * Username of the reviewer.
     */
    public MergeRequestSavedViewFilterInputCgBuilder reviewerUsername() {
        return $_field("reviewerUsername");
    }

    /**
     * Username of the reviewer.
     */
    public MergeRequestSavedViewFilterInputCgBuilder reviewerUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("reviewerUsername", options);
    }

    /**
     * Sort order for the merge requests.
     */
    public MergeRequestSavedViewFilterInputCgBuilder sort() {
        return $_field("sort");
    }

    /**
     * Sort order for the merge requests.
     */
    public MergeRequestSavedViewFilterInputCgBuilder sort(Consumer<CgInputFieldBuilder> options) {
        return $_field("sort", options);
    }

    /**
     * Source branch names.
     */
    public MergeRequestSavedViewFilterInputCgBuilder sourceBranches() {
        return $_field("sourceBranches");
    }

    /**
     * Source branch names.
     */
    public MergeRequestSavedViewFilterInputCgBuilder sourceBranches(Consumer<CgInputFieldBuilder> options) {
        return $_field("sourceBranches", options);
    }

    /**
     * Merge request state.
     */
    public MergeRequestSavedViewFilterInputCgBuilder state() {
        return $_field("state");
    }

    /**
     * Merge request state.
     */
    public MergeRequestSavedViewFilterInputCgBuilder state(Consumer<CgInputFieldBuilder> options) {
        return $_field("state", options);
    }

    /**
     * Target branch names.
     */
    public MergeRequestSavedViewFilterInputCgBuilder targetBranches() {
        return $_field("targetBranches");
    }

    /**
     * Target branch names.
     */
    public MergeRequestSavedViewFilterInputCgBuilder targetBranches(Consumer<CgInputFieldBuilder> options) {
        return $_field("targetBranches", options);
    }
}

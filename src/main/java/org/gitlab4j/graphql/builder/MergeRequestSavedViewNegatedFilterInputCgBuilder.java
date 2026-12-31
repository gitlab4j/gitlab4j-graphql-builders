package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Merge request filter values to exclude in a saved view.
 */
public class MergeRequestSavedViewNegatedFilterInputCgBuilder extends CgInputBuilder<MergeRequestSavedViewNegatedFilterInputCgBuilder> {

    public MergeRequestSavedViewNegatedFilterInputCgBuilder() {
        super("MergeRequestSavedViewNegatedFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder $_addAllFields() {
        $_field("approvedBy");
        $_field("assigneeUsernames");
        $_field("authorUsername");
        $_field("labelName");
        $_field("milestoneTitle");
        $_field("reviewerUsername");
        $_field("sourceBranches");
        $_field("targetBranches");
        return this;
    }

    /**
     * Usernames of approvers to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder approvedBy() {
        return $_field("approvedBy");
    }

    /**
     * Usernames of approvers to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder approvedBy(Consumer<CgInputFieldBuilder> options) {
        return $_field("approvedBy", options);
    }

    /**
     * Usernames of assignees to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder assigneeUsernames() {
        return $_field("assigneeUsernames");
    }

    /**
     * Usernames of assignees to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder assigneeUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsernames", options);
    }

    /**
     * Username of the author to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Username of the author to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Labels to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder labelName() {
        return $_field("labelName");
    }

    /**
     * Labels to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder labelName(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelName", options);
    }

    /**
     * Title of the milestone to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder milestoneTitle() {
        return $_field("milestoneTitle");
    }

    /**
     * Title of the milestone to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder milestoneTitle(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneTitle", options);
    }

    /**
     * Username of the reviewer to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder reviewerUsername() {
        return $_field("reviewerUsername");
    }

    /**
     * Username of the reviewer to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder reviewerUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("reviewerUsername", options);
    }

    /**
     * Source branch names to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder sourceBranches() {
        return $_field("sourceBranches");
    }

    /**
     * Source branch names to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder sourceBranches(Consumer<CgInputFieldBuilder> options) {
        return $_field("sourceBranches", options);
    }

    /**
     * Target branch names to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder targetBranches() {
        return $_field("targetBranches");
    }

    /**
     * Target branch names to exclude.
     */
    public MergeRequestSavedViewNegatedFilterInputCgBuilder targetBranches(Consumer<CgInputFieldBuilder> options) {
        return $_field("targetBranches", options);
    }
}

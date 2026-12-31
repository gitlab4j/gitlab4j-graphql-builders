package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Information about a merge request given a specific user.
 *
 * This object has two parts to its state: a `User` and a `MergeRequest`. All<br>
 * fields relate to interactions between the two entities.
 */
public class UserMergeRequestInteractionCgBuilder extends CgTypeBuilder<UserMergeRequestInteractionCgBuilder> {

    public UserMergeRequestInteractionCgBuilder() {
        super("UserMergeRequestInteraction");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserMergeRequestInteractionCgBuilder $_addAllFields() {
        $_field("approved");
        $_field("approvedAt");
        $_field("canMerge");
        $_field("canUpdate");
        $_field("reviewState");
        $_field("reviewed");
        $_field("updatedAt");
        return this;
    }

    /**
     * Approval rules that apply to the user for the merge request.
     */
    public UserMergeRequestInteractionCgBuilder applicableApprovalRules(Consumer<ApprovalRuleCgBuilder> selection) {
        return $_field("applicableApprovalRules", new ApprovalRuleCgBuilder(), selection);
    }

    /**
     * Approval rules that apply to the user for the merge request.
     */
    public UserMergeRequestInteractionCgBuilder applicableApprovalRules(ApprovalRuleCgBuilder selection) {
        return $_field("applicableApprovalRules", selection);
    }

    /**
     * Approval rules that apply to the user for the merge request.
     */
    public UserMergeRequestInteractionCgBuilder applicableApprovalRules(Consumer<ApprovalRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("applicableApprovalRules", new ApprovalRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approval rules that apply to the user for the merge request.
     */
    public UserMergeRequestInteractionCgBuilder applicableApprovalRules(ApprovalRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("applicableApprovalRules", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the user has approved the merge request.
     */
    public UserMergeRequestInteractionCgBuilder approved() {
        return $_field("approved");
    }

    /**
     * Whether the user has approved the merge request.
     */
    public UserMergeRequestInteractionCgBuilder approved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the user approved the merge request. Returns `null` if the user has not approved it.
     */
    public UserMergeRequestInteractionCgBuilder approvedAt() {
        return $_field("approvedAt");
    }

    /**
     * Timestamp of when the user approved the merge request. Returns `null` if the user has not approved it.
     */
    public UserMergeRequestInteractionCgBuilder approvedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the user can merge the merge request.
     */
    public UserMergeRequestInteractionCgBuilder canMerge() {
        return $_field("canMerge");
    }

    /**
     * Whether the user can merge the merge request.
     */
    public UserMergeRequestInteractionCgBuilder canMerge(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canMerge", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the user can update the merge request.
     */
    public UserMergeRequestInteractionCgBuilder canUpdate() {
        return $_field("canUpdate");
    }

    /**
     * Whether the user can update the merge request.
     */
    public UserMergeRequestInteractionCgBuilder canUpdate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canUpdate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the review by the user.
     */
    public UserMergeRequestInteractionCgBuilder reviewState() {
        return $_field("reviewState");
    }

    /**
     * State of the review by the user.
     */
    public UserMergeRequestInteractionCgBuilder reviewState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reviewState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the user has provided a review for the merge request.
     */
    public UserMergeRequestInteractionCgBuilder reviewed() {
        return $_field("reviewed");
    }

    /**
     * Whether the user has provided a review for the merge request.
     */
    public UserMergeRequestInteractionCgBuilder reviewed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reviewed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the reviewer was last updated. `null` for records that have not transitioned state since GitLab 19.2.
     */
    public UserMergeRequestInteractionCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the reviewer was last updated. `null` for records that have not transitioned state since GitLab 19.2.
     */
    public UserMergeRequestInteractionCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}

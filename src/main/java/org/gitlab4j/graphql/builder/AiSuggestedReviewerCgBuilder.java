package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * AI-recommended reviewer for a merge request.
 */
public class AiSuggestedReviewerCgBuilder extends CgTypeBuilder<AiSuggestedReviewerCgBuilder> {

    public AiSuggestedReviewerCgBuilder() {
        super("AiSuggestedReviewer");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiSuggestedReviewerCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("reason");
        return this;
    }

    /**
     * Approval rule the user was suggested as a reviewer for.
     */
    public AiSuggestedReviewerCgBuilder approvalRule(Consumer<ApprovalRuleCgBuilder> selection) {
        return $_field("approvalRule", new ApprovalRuleCgBuilder(), selection);
    }

    /**
     * Approval rule the user was suggested as a reviewer for.
     */
    public AiSuggestedReviewerCgBuilder approvalRule(ApprovalRuleCgBuilder selection) {
        return $_field("approvalRule", selection);
    }

    /**
     * Approval rule the user was suggested as a reviewer for.
     */
    public AiSuggestedReviewerCgBuilder approvalRule(Consumer<ApprovalRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvalRule", new ApprovalRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approval rule the user was suggested as a reviewer for.
     */
    public AiSuggestedReviewerCgBuilder approvalRule(ApprovalRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvalRule", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the suggestion was created.
     */
    public AiSuggestedReviewerCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the suggestion was created.
     */
    public AiSuggestedReviewerCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the suggested reviewer.
     */
    public AiSuggestedReviewerCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the suggested reviewer.
     */
    public AiSuggestedReviewerCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Model rationale for recommending the user.
     */
    public AiSuggestedReviewerCgBuilder reason() {
        return $_field("reason");
    }

    /**
     * Model rationale for recommending the user.
     */
    public AiSuggestedReviewerCgBuilder reason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User recommended as a reviewer.
     */
    public AiSuggestedReviewerCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User recommended as a reviewer.
     */
    public AiSuggestedReviewerCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User recommended as a reviewer.
     */
    public AiSuggestedReviewerCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User recommended as a reviewer.
     */
    public AiSuggestedReviewerCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

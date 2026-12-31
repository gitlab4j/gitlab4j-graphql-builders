package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Requires ClickHouse. Premium and Ultimate only.
 */
public class codeReviewMetricsCgBuilder extends CgTypeBuilder<codeReviewMetricsCgBuilder> {

    public codeReviewMetricsCgBuilder() {
        super("codeReviewMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public codeReviewMetricsCgBuilder $_addAllFields() {
        $_field("assignDuoSuggestedReviewerEventCount");
        $_field("createDuoSuggestedReviewersEventCount");
        $_field("encounterDuoCodeReviewErrorDuringReviewEventCount");
        $_field("excludedFilesFromDuoCodeReviewEventCount");
        $_field("findNoIssuesDuoCodeReviewAfterReviewEventCount");
        $_field("findNothingToReviewDuoCodeReviewOnMrEventCount");
        $_field("postCommentDuoCodeReviewOnDiffEventCount");
        $_field("publishDuoCodeReviewCommentsEventCount");
        $_field("reactThumbsDownOnDuoCodeReviewCommentEventCount");
        $_field("reactThumbsUpOnDuoCodeReviewCommentEventCount");
        $_field("requestReviewDuoCodeReviewOnMrByAuthorEventCount");
        $_field("requestReviewDuoCodeReviewOnMrByNonAuthorEventCount");
        return this;
    }

    /**
     * Total count of `assign_duo_suggested_reviewer` event.
     */
    public codeReviewMetricsCgBuilder assignDuoSuggestedReviewerEventCount() {
        return $_field("assignDuoSuggestedReviewerEventCount");
    }

    /**
     * Total count of `assign_duo_suggested_reviewer` event.
     */
    public codeReviewMetricsCgBuilder assignDuoSuggestedReviewerEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assignDuoSuggestedReviewerEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `create_duo_suggested_reviewers` event.
     */
    public codeReviewMetricsCgBuilder createDuoSuggestedReviewersEventCount() {
        return $_field("createDuoSuggestedReviewersEventCount");
    }

    /**
     * Total count of `create_duo_suggested_reviewers` event.
     */
    public codeReviewMetricsCgBuilder createDuoSuggestedReviewersEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createDuoSuggestedReviewersEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `encounter_duo_code_review_error_during_review` event.
     */
    public codeReviewMetricsCgBuilder encounterDuoCodeReviewErrorDuringReviewEventCount() {
        return $_field("encounterDuoCodeReviewErrorDuringReviewEventCount");
    }

    /**
     * Total count of `encounter_duo_code_review_error_during_review` event.
     */
    public codeReviewMetricsCgBuilder encounterDuoCodeReviewErrorDuringReviewEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("encounterDuoCodeReviewErrorDuringReviewEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `excluded_files_from_duo_code_review` event.
     */
    public codeReviewMetricsCgBuilder excludedFilesFromDuoCodeReviewEventCount() {
        return $_field("excludedFilesFromDuoCodeReviewEventCount");
    }

    /**
     * Total count of `excluded_files_from_duo_code_review` event.
     */
    public codeReviewMetricsCgBuilder excludedFilesFromDuoCodeReviewEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("excludedFilesFromDuoCodeReviewEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `find_no_issues_duo_code_review_after_review` event.
     */
    public codeReviewMetricsCgBuilder findNoIssuesDuoCodeReviewAfterReviewEventCount() {
        return $_field("findNoIssuesDuoCodeReviewAfterReviewEventCount");
    }

    /**
     * Total count of `find_no_issues_duo_code_review_after_review` event.
     */
    public codeReviewMetricsCgBuilder findNoIssuesDuoCodeReviewAfterReviewEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("findNoIssuesDuoCodeReviewAfterReviewEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `find_nothing_to_review_duo_code_review_on_mr` event.
     */
    public codeReviewMetricsCgBuilder findNothingToReviewDuoCodeReviewOnMrEventCount() {
        return $_field("findNothingToReviewDuoCodeReviewOnMrEventCount");
    }

    /**
     * Total count of `find_nothing_to_review_duo_code_review_on_mr` event.
     */
    public codeReviewMetricsCgBuilder findNothingToReviewDuoCodeReviewOnMrEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("findNothingToReviewDuoCodeReviewOnMrEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `post_comment_duo_code_review_on_diff` event.
     */
    public codeReviewMetricsCgBuilder postCommentDuoCodeReviewOnDiffEventCount() {
        return $_field("postCommentDuoCodeReviewOnDiffEventCount");
    }

    /**
     * Total count of `post_comment_duo_code_review_on_diff` event.
     */
    public codeReviewMetricsCgBuilder postCommentDuoCodeReviewOnDiffEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("postCommentDuoCodeReviewOnDiffEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `publish_duo_code_review_comments` event.
     */
    public codeReviewMetricsCgBuilder publishDuoCodeReviewCommentsEventCount() {
        return $_field("publishDuoCodeReviewCommentsEventCount");
    }

    /**
     * Total count of `publish_duo_code_review_comments` event.
     */
    public codeReviewMetricsCgBuilder publishDuoCodeReviewCommentsEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("publishDuoCodeReviewCommentsEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `react_thumbs_down_on_duo_code_review_comment` event.
     */
    public codeReviewMetricsCgBuilder reactThumbsDownOnDuoCodeReviewCommentEventCount() {
        return $_field("reactThumbsDownOnDuoCodeReviewCommentEventCount");
    }

    /**
     * Total count of `react_thumbs_down_on_duo_code_review_comment` event.
     */
    public codeReviewMetricsCgBuilder reactThumbsDownOnDuoCodeReviewCommentEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reactThumbsDownOnDuoCodeReviewCommentEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `react_thumbs_up_on_duo_code_review_comment` event.
     */
    public codeReviewMetricsCgBuilder reactThumbsUpOnDuoCodeReviewCommentEventCount() {
        return $_field("reactThumbsUpOnDuoCodeReviewCommentEventCount");
    }

    /**
     * Total count of `react_thumbs_up_on_duo_code_review_comment` event.
     */
    public codeReviewMetricsCgBuilder reactThumbsUpOnDuoCodeReviewCommentEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reactThumbsUpOnDuoCodeReviewCommentEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `request_review_duo_code_review_on_mr_by_author` event.
     */
    public codeReviewMetricsCgBuilder requestReviewDuoCodeReviewOnMrByAuthorEventCount() {
        return $_field("requestReviewDuoCodeReviewOnMrByAuthorEventCount");
    }

    /**
     * Total count of `request_review_duo_code_review_on_mr_by_author` event.
     */
    public codeReviewMetricsCgBuilder requestReviewDuoCodeReviewOnMrByAuthorEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestReviewDuoCodeReviewOnMrByAuthorEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `request_review_duo_code_review_on_mr_by_non_author` event.
     */
    public codeReviewMetricsCgBuilder requestReviewDuoCodeReviewOnMrByNonAuthorEventCount() {
        return $_field("requestReviewDuoCodeReviewOnMrByNonAuthorEventCount");
    }

    /**
     * Total count of `request_review_duo_code_review_on_mr_by_non_author` event.
     */
    public codeReviewMetricsCgBuilder requestReviewDuoCodeReviewOnMrByNonAuthorEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestReviewDuoCodeReviewOnMrByNonAuthorEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

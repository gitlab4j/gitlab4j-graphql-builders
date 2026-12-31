package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Suggested Reviewers result set
 */
public class SuggestedReviewersTypeCgBuilder extends CgTypeBuilder<SuggestedReviewersTypeCgBuilder> {

    public SuggestedReviewersTypeCgBuilder() {
        super("SuggestedReviewersType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SuggestedReviewersTypeCgBuilder $_addAllFields() {
        $_field("accepted");
        $_field("createdAt");
        $_field("suggested");
        $_field("updatedAt");
        return this;
    }

    /**
     * List of accepted reviewer usernames.
     */
    public SuggestedReviewersTypeCgBuilder accepted() {
        return $_field("accepted");
    }

    /**
     * List of accepted reviewer usernames.
     */
    public SuggestedReviewersTypeCgBuilder accepted(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accepted", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the suggestions were created.
     */
    public SuggestedReviewersTypeCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the suggestions were created.
     */
    public SuggestedReviewersTypeCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of suggested reviewer usernames.
     */
    public SuggestedReviewersTypeCgBuilder suggested() {
        return $_field("suggested");
    }

    /**
     * List of suggested reviewer usernames.
     */
    public SuggestedReviewersTypeCgBuilder suggested(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("suggested", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the suggestions were updated.
     */
    public SuggestedReviewersTypeCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the suggestions were updated.
     */
    public SuggestedReviewersTypeCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}

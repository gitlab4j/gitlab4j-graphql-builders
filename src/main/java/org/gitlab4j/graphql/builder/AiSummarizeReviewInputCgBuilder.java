package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class AiSummarizeReviewInputCgBuilder extends CgInputBuilder<AiSummarizeReviewInputCgBuilder> {

    public AiSummarizeReviewInputCgBuilder() {
        super("AiSummarizeReviewInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiSummarizeReviewInputCgBuilder $_addAllFields() {
        $_field("resourceId");
        return this;
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiSummarizeReviewInputCgBuilder resourceId() {
        return $_field("resourceId");
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiSummarizeReviewInputCgBuilder resourceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("resourceId", options);
    }
}

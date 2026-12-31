package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiSuggestedReviewerEdgeCgBuilder extends CgTypeBuilder<AiSuggestedReviewerEdgeCgBuilder> {

    public AiSuggestedReviewerEdgeCgBuilder() {
        super("AiSuggestedReviewerEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiSuggestedReviewerEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiSuggestedReviewerEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiSuggestedReviewerEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiSuggestedReviewerEdgeCgBuilder node(Consumer<AiSuggestedReviewerCgBuilder> selection) {
        return $_field("node", new AiSuggestedReviewerCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiSuggestedReviewerEdgeCgBuilder node(AiSuggestedReviewerCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiSuggestedReviewerEdgeCgBuilder node(Consumer<AiSuggestedReviewerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiSuggestedReviewerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiSuggestedReviewerEdgeCgBuilder node(AiSuggestedReviewerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

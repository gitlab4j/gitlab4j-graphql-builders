package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiSuggestedReviewer.
 */
public class AiSuggestedReviewerConnectionCgBuilder extends CgTypeBuilder<AiSuggestedReviewerConnectionCgBuilder> {

    public AiSuggestedReviewerConnectionCgBuilder() {
        super("AiSuggestedReviewerConnection");
    }

    /**
     * A list of edges.
     */
    public AiSuggestedReviewerConnectionCgBuilder edges(Consumer<AiSuggestedReviewerEdgeCgBuilder> selection) {
        return $_field("edges", new AiSuggestedReviewerEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiSuggestedReviewerConnectionCgBuilder edges(AiSuggestedReviewerEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiSuggestedReviewerConnectionCgBuilder edges(Consumer<AiSuggestedReviewerEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiSuggestedReviewerEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiSuggestedReviewerConnectionCgBuilder edges(AiSuggestedReviewerEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiSuggestedReviewerConnectionCgBuilder nodes(Consumer<AiSuggestedReviewerCgBuilder> selection) {
        return $_field("nodes", new AiSuggestedReviewerCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiSuggestedReviewerConnectionCgBuilder nodes(AiSuggestedReviewerCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiSuggestedReviewerConnectionCgBuilder nodes(Consumer<AiSuggestedReviewerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiSuggestedReviewerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiSuggestedReviewerConnectionCgBuilder nodes(AiSuggestedReviewerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiSuggestedReviewerConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiSuggestedReviewerConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiSuggestedReviewerConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiSuggestedReviewerConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

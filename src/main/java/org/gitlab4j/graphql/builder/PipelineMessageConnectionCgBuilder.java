package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PipelineMessage.
 */
public class PipelineMessageConnectionCgBuilder extends CgTypeBuilder<PipelineMessageConnectionCgBuilder> {

    public PipelineMessageConnectionCgBuilder() {
        super("PipelineMessageConnection");
    }

    /**
     * A list of edges.
     */
    public PipelineMessageConnectionCgBuilder edges(Consumer<PipelineMessageEdgeCgBuilder> selection) {
        return $_field("edges", new PipelineMessageEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PipelineMessageConnectionCgBuilder edges(PipelineMessageEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PipelineMessageConnectionCgBuilder edges(Consumer<PipelineMessageEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PipelineMessageEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PipelineMessageConnectionCgBuilder edges(PipelineMessageEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelineMessageConnectionCgBuilder nodes(Consumer<PipelineMessageCgBuilder> selection) {
        return $_field("nodes", new PipelineMessageCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PipelineMessageConnectionCgBuilder nodes(PipelineMessageCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PipelineMessageConnectionCgBuilder nodes(Consumer<PipelineMessageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PipelineMessageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelineMessageConnectionCgBuilder nodes(PipelineMessageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineMessageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineMessageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineMessageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineMessageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiSelfHostedModel.
 */
public class AiSelfHostedModelConnectionCgBuilder extends CgTypeBuilder<AiSelfHostedModelConnectionCgBuilder> {

    public AiSelfHostedModelConnectionCgBuilder() {
        super("AiSelfHostedModelConnection");
    }

    /**
     * A list of edges.
     */
    public AiSelfHostedModelConnectionCgBuilder edges(Consumer<AiSelfHostedModelEdgeCgBuilder> selection) {
        return $_field("edges", new AiSelfHostedModelEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiSelfHostedModelConnectionCgBuilder edges(AiSelfHostedModelEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiSelfHostedModelConnectionCgBuilder edges(Consumer<AiSelfHostedModelEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiSelfHostedModelEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiSelfHostedModelConnectionCgBuilder edges(AiSelfHostedModelEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiSelfHostedModelConnectionCgBuilder nodes(Consumer<AiSelfHostedModelCgBuilder> selection) {
        return $_field("nodes", new AiSelfHostedModelCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiSelfHostedModelConnectionCgBuilder nodes(AiSelfHostedModelCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiSelfHostedModelConnectionCgBuilder nodes(Consumer<AiSelfHostedModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiSelfHostedModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiSelfHostedModelConnectionCgBuilder nodes(AiSelfHostedModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiSelfHostedModelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiSelfHostedModelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiSelfHostedModelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiSelfHostedModelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

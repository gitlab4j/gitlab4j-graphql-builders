package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiModelSelectionAllowListModel.
 */
public class AiModelSelectionAllowListModelConnectionCgBuilder extends CgTypeBuilder<AiModelSelectionAllowListModelConnectionCgBuilder> {

    public AiModelSelectionAllowListModelConnectionCgBuilder() {
        super("AiModelSelectionAllowListModelConnection");
    }

    /**
     * A list of edges.
     */
    public AiModelSelectionAllowListModelConnectionCgBuilder edges(Consumer<AiModelSelectionAllowListModelEdgeCgBuilder> selection) {
        return $_field("edges", new AiModelSelectionAllowListModelEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiModelSelectionAllowListModelConnectionCgBuilder edges(AiModelSelectionAllowListModelEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiModelSelectionAllowListModelConnectionCgBuilder edges(Consumer<AiModelSelectionAllowListModelEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiModelSelectionAllowListModelEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiModelSelectionAllowListModelConnectionCgBuilder edges(AiModelSelectionAllowListModelEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiModelSelectionAllowListModelConnectionCgBuilder nodes(Consumer<AiModelSelectionAllowListModelCgBuilder> selection) {
        return $_field("nodes", new AiModelSelectionAllowListModelCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiModelSelectionAllowListModelConnectionCgBuilder nodes(AiModelSelectionAllowListModelCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiModelSelectionAllowListModelConnectionCgBuilder nodes(Consumer<AiModelSelectionAllowListModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiModelSelectionAllowListModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiModelSelectionAllowListModelConnectionCgBuilder nodes(AiModelSelectionAllowListModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiModelSelectionAllowListModelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiModelSelectionAllowListModelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiModelSelectionAllowListModelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiModelSelectionAllowListModelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

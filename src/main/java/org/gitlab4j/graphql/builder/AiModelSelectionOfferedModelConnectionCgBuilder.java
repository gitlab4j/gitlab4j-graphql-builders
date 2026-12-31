package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiModelSelectionOfferedModel.
 */
public class AiModelSelectionOfferedModelConnectionCgBuilder extends CgTypeBuilder<AiModelSelectionOfferedModelConnectionCgBuilder> {

    public AiModelSelectionOfferedModelConnectionCgBuilder() {
        super("AiModelSelectionOfferedModelConnection");
    }

    /**
     * A list of edges.
     */
    public AiModelSelectionOfferedModelConnectionCgBuilder edges(Consumer<AiModelSelectionOfferedModelEdgeCgBuilder> selection) {
        return $_field("edges", new AiModelSelectionOfferedModelEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiModelSelectionOfferedModelConnectionCgBuilder edges(AiModelSelectionOfferedModelEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiModelSelectionOfferedModelConnectionCgBuilder edges(Consumer<AiModelSelectionOfferedModelEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiModelSelectionOfferedModelEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiModelSelectionOfferedModelConnectionCgBuilder edges(AiModelSelectionOfferedModelEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiModelSelectionOfferedModelConnectionCgBuilder nodes(Consumer<AiModelSelectionOfferedModelCgBuilder> selection) {
        return $_field("nodes", new AiModelSelectionOfferedModelCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiModelSelectionOfferedModelConnectionCgBuilder nodes(AiModelSelectionOfferedModelCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiModelSelectionOfferedModelConnectionCgBuilder nodes(Consumer<AiModelSelectionOfferedModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiModelSelectionOfferedModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiModelSelectionOfferedModelConnectionCgBuilder nodes(AiModelSelectionOfferedModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiModelSelectionOfferedModelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiModelSelectionOfferedModelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiModelSelectionOfferedModelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiModelSelectionOfferedModelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

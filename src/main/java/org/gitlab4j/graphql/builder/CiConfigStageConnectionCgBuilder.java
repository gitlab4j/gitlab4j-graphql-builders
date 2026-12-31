package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiConfigStage.
 */
public class CiConfigStageConnectionCgBuilder extends CgTypeBuilder<CiConfigStageConnectionCgBuilder> {

    public CiConfigStageConnectionCgBuilder() {
        super("CiConfigStageConnection");
    }

    /**
     * A list of edges.
     */
    public CiConfigStageConnectionCgBuilder edges(Consumer<CiConfigStageEdgeCgBuilder> selection) {
        return $_field("edges", new CiConfigStageEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiConfigStageConnectionCgBuilder edges(CiConfigStageEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiConfigStageConnectionCgBuilder edges(Consumer<CiConfigStageEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiConfigStageEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiConfigStageConnectionCgBuilder edges(CiConfigStageEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiConfigStageConnectionCgBuilder nodes(Consumer<CiConfigStageCgBuilder> selection) {
        return $_field("nodes", new CiConfigStageCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiConfigStageConnectionCgBuilder nodes(CiConfigStageCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiConfigStageConnectionCgBuilder nodes(Consumer<CiConfigStageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiConfigStageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiConfigStageConnectionCgBuilder nodes(CiConfigStageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigStageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigStageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigStageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigStageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

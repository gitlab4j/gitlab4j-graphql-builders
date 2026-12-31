package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiConfigNeed.
 */
public class CiConfigNeedConnectionCgBuilder extends CgTypeBuilder<CiConfigNeedConnectionCgBuilder> {

    public CiConfigNeedConnectionCgBuilder() {
        super("CiConfigNeedConnection");
    }

    /**
     * A list of edges.
     */
    public CiConfigNeedConnectionCgBuilder edges(Consumer<CiConfigNeedEdgeCgBuilder> selection) {
        return $_field("edges", new CiConfigNeedEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiConfigNeedConnectionCgBuilder edges(CiConfigNeedEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiConfigNeedConnectionCgBuilder edges(Consumer<CiConfigNeedEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiConfigNeedEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiConfigNeedConnectionCgBuilder edges(CiConfigNeedEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiConfigNeedConnectionCgBuilder nodes(Consumer<CiConfigNeedCgBuilder> selection) {
        return $_field("nodes", new CiConfigNeedCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiConfigNeedConnectionCgBuilder nodes(CiConfigNeedCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiConfigNeedConnectionCgBuilder nodes(Consumer<CiConfigNeedCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiConfigNeedCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiConfigNeedConnectionCgBuilder nodes(CiConfigNeedCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigNeedConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigNeedConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigNeedConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigNeedConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

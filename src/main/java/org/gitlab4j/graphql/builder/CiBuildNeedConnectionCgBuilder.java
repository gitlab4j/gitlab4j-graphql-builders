package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiBuildNeed.
 */
public class CiBuildNeedConnectionCgBuilder extends CgTypeBuilder<CiBuildNeedConnectionCgBuilder> {

    public CiBuildNeedConnectionCgBuilder() {
        super("CiBuildNeedConnection");
    }

    /**
     * A list of edges.
     */
    public CiBuildNeedConnectionCgBuilder edges(Consumer<CiBuildNeedEdgeCgBuilder> selection) {
        return $_field("edges", new CiBuildNeedEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiBuildNeedConnectionCgBuilder edges(CiBuildNeedEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiBuildNeedConnectionCgBuilder edges(Consumer<CiBuildNeedEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiBuildNeedEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiBuildNeedConnectionCgBuilder edges(CiBuildNeedEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiBuildNeedConnectionCgBuilder nodes(Consumer<CiBuildNeedCgBuilder> selection) {
        return $_field("nodes", new CiBuildNeedCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiBuildNeedConnectionCgBuilder nodes(CiBuildNeedCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiBuildNeedConnectionCgBuilder nodes(Consumer<CiBuildNeedCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiBuildNeedCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiBuildNeedConnectionCgBuilder nodes(CiBuildNeedCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiBuildNeedConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiBuildNeedConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiBuildNeedConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiBuildNeedConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

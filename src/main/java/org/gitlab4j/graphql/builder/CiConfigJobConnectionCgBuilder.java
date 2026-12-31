package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiConfigJob.
 */
public class CiConfigJobConnectionCgBuilder extends CgTypeBuilder<CiConfigJobConnectionCgBuilder> {

    public CiConfigJobConnectionCgBuilder() {
        super("CiConfigJobConnection");
    }

    /**
     * A list of edges.
     */
    public CiConfigJobConnectionCgBuilder edges(Consumer<CiConfigJobEdgeCgBuilder> selection) {
        return $_field("edges", new CiConfigJobEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiConfigJobConnectionCgBuilder edges(CiConfigJobEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiConfigJobConnectionCgBuilder edges(Consumer<CiConfigJobEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiConfigJobEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiConfigJobConnectionCgBuilder edges(CiConfigJobEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiConfigJobConnectionCgBuilder nodes(Consumer<CiConfigJobCgBuilder> selection) {
        return $_field("nodes", new CiConfigJobCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiConfigJobConnectionCgBuilder nodes(CiConfigJobCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiConfigJobConnectionCgBuilder nodes(Consumer<CiConfigJobCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiConfigJobCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiConfigJobConnectionCgBuilder nodes(CiConfigJobCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigJobConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigJobConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigJobConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigJobConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

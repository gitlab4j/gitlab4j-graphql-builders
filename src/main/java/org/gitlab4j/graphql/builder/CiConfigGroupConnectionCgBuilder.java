package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiConfigGroup.
 */
public class CiConfigGroupConnectionCgBuilder extends CgTypeBuilder<CiConfigGroupConnectionCgBuilder> {

    public CiConfigGroupConnectionCgBuilder() {
        super("CiConfigGroupConnection");
    }

    /**
     * A list of edges.
     */
    public CiConfigGroupConnectionCgBuilder edges(Consumer<CiConfigGroupEdgeCgBuilder> selection) {
        return $_field("edges", new CiConfigGroupEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiConfigGroupConnectionCgBuilder edges(CiConfigGroupEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiConfigGroupConnectionCgBuilder edges(Consumer<CiConfigGroupEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiConfigGroupEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiConfigGroupConnectionCgBuilder edges(CiConfigGroupEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiConfigGroupConnectionCgBuilder nodes(Consumer<CiConfigGroupCgBuilder> selection) {
        return $_field("nodes", new CiConfigGroupCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiConfigGroupConnectionCgBuilder nodes(CiConfigGroupCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiConfigGroupConnectionCgBuilder nodes(Consumer<CiConfigGroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiConfigGroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiConfigGroupConnectionCgBuilder nodes(CiConfigGroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigGroupConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigGroupConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigGroupConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiConfigGroupConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

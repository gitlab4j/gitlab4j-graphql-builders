package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiGroup.
 */
public class CiGroupConnectionCgBuilder extends CgTypeBuilder<CiGroupConnectionCgBuilder> {

    public CiGroupConnectionCgBuilder() {
        super("CiGroupConnection");
    }

    /**
     * A list of edges.
     */
    public CiGroupConnectionCgBuilder edges(Consumer<CiGroupEdgeCgBuilder> selection) {
        return $_field("edges", new CiGroupEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiGroupConnectionCgBuilder edges(CiGroupEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiGroupConnectionCgBuilder edges(Consumer<CiGroupEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiGroupEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiGroupConnectionCgBuilder edges(CiGroupEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiGroupConnectionCgBuilder nodes(Consumer<CiGroupCgBuilder> selection) {
        return $_field("nodes", new CiGroupCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiGroupConnectionCgBuilder nodes(CiGroupCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiGroupConnectionCgBuilder nodes(Consumer<CiGroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiGroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiGroupConnectionCgBuilder nodes(CiGroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiGroupConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiGroupConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiGroupConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiGroupConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

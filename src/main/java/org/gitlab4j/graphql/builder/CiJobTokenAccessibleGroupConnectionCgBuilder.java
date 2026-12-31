package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiJobTokenAccessibleGroup.
 */
public class CiJobTokenAccessibleGroupConnectionCgBuilder extends CgTypeBuilder<CiJobTokenAccessibleGroupConnectionCgBuilder> {

    public CiJobTokenAccessibleGroupConnectionCgBuilder() {
        super("CiJobTokenAccessibleGroupConnection");
    }

    /**
     * A list of edges.
     */
    public CiJobTokenAccessibleGroupConnectionCgBuilder edges(Consumer<CiJobTokenAccessibleGroupEdgeCgBuilder> selection) {
        return $_field("edges", new CiJobTokenAccessibleGroupEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiJobTokenAccessibleGroupConnectionCgBuilder edges(CiJobTokenAccessibleGroupEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiJobTokenAccessibleGroupConnectionCgBuilder edges(Consumer<CiJobTokenAccessibleGroupEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiJobTokenAccessibleGroupEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiJobTokenAccessibleGroupConnectionCgBuilder edges(CiJobTokenAccessibleGroupEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiJobTokenAccessibleGroupConnectionCgBuilder nodes(Consumer<CiJobTokenAccessibleGroupCgBuilder> selection) {
        return $_field("nodes", new CiJobTokenAccessibleGroupCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiJobTokenAccessibleGroupConnectionCgBuilder nodes(CiJobTokenAccessibleGroupCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiJobTokenAccessibleGroupConnectionCgBuilder nodes(Consumer<CiJobTokenAccessibleGroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiJobTokenAccessibleGroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiJobTokenAccessibleGroupConnectionCgBuilder nodes(CiJobTokenAccessibleGroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobTokenAccessibleGroupConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobTokenAccessibleGroupConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobTokenAccessibleGroupConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobTokenAccessibleGroupConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

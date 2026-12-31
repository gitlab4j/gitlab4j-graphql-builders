package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiJobTokenAccessibleProject.
 */
public class CiJobTokenAccessibleProjectConnectionCgBuilder extends CgTypeBuilder<CiJobTokenAccessibleProjectConnectionCgBuilder> {

    public CiJobTokenAccessibleProjectConnectionCgBuilder() {
        super("CiJobTokenAccessibleProjectConnection");
    }

    /**
     * A list of edges.
     */
    public CiJobTokenAccessibleProjectConnectionCgBuilder edges(Consumer<CiJobTokenAccessibleProjectEdgeCgBuilder> selection) {
        return $_field("edges", new CiJobTokenAccessibleProjectEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiJobTokenAccessibleProjectConnectionCgBuilder edges(CiJobTokenAccessibleProjectEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiJobTokenAccessibleProjectConnectionCgBuilder edges(Consumer<CiJobTokenAccessibleProjectEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiJobTokenAccessibleProjectEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiJobTokenAccessibleProjectConnectionCgBuilder edges(CiJobTokenAccessibleProjectEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiJobTokenAccessibleProjectConnectionCgBuilder nodes(Consumer<CiJobTokenAccessibleProjectCgBuilder> selection) {
        return $_field("nodes", new CiJobTokenAccessibleProjectCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiJobTokenAccessibleProjectConnectionCgBuilder nodes(CiJobTokenAccessibleProjectCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiJobTokenAccessibleProjectConnectionCgBuilder nodes(Consumer<CiJobTokenAccessibleProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiJobTokenAccessibleProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiJobTokenAccessibleProjectConnectionCgBuilder nodes(CiJobTokenAccessibleProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobTokenAccessibleProjectConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobTokenAccessibleProjectConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobTokenAccessibleProjectConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobTokenAccessibleProjectConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

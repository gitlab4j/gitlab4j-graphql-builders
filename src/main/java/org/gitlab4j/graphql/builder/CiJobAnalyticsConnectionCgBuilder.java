package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiJobAnalytics.
 */
public class CiJobAnalyticsConnectionCgBuilder extends CgTypeBuilder<CiJobAnalyticsConnectionCgBuilder> {

    public CiJobAnalyticsConnectionCgBuilder() {
        super("CiJobAnalyticsConnection");
    }

    /**
     * A list of edges.
     */
    public CiJobAnalyticsConnectionCgBuilder edges(Consumer<CiJobAnalyticsEdgeCgBuilder> selection) {
        return $_field("edges", new CiJobAnalyticsEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiJobAnalyticsConnectionCgBuilder edges(CiJobAnalyticsEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiJobAnalyticsConnectionCgBuilder edges(Consumer<CiJobAnalyticsEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiJobAnalyticsEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiJobAnalyticsConnectionCgBuilder edges(CiJobAnalyticsEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiJobAnalyticsConnectionCgBuilder nodes(Consumer<CiJobAnalyticsCgBuilder> selection) {
        return $_field("nodes", new CiJobAnalyticsCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiJobAnalyticsConnectionCgBuilder nodes(CiJobAnalyticsCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiJobAnalyticsConnectionCgBuilder nodes(Consumer<CiJobAnalyticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiJobAnalyticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiJobAnalyticsConnectionCgBuilder nodes(CiJobAnalyticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobAnalyticsConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobAnalyticsConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobAnalyticsConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobAnalyticsConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

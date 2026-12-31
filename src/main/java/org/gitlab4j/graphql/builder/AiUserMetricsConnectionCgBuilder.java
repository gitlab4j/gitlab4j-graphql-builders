package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiUserMetrics.
 */
public class AiUserMetricsConnectionCgBuilder extends CgTypeBuilder<AiUserMetricsConnectionCgBuilder> {

    public AiUserMetricsConnectionCgBuilder() {
        super("AiUserMetricsConnection");
    }

    /**
     * A list of edges.
     */
    public AiUserMetricsConnectionCgBuilder edges(Consumer<AiUserMetricsEdgeCgBuilder> selection) {
        return $_field("edges", new AiUserMetricsEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiUserMetricsConnectionCgBuilder edges(AiUserMetricsEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiUserMetricsConnectionCgBuilder edges(Consumer<AiUserMetricsEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiUserMetricsEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiUserMetricsConnectionCgBuilder edges(AiUserMetricsEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiUserMetricsConnectionCgBuilder nodes(Consumer<AiUserMetricsCgBuilder> selection) {
        return $_field("nodes", new AiUserMetricsCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiUserMetricsConnectionCgBuilder nodes(AiUserMetricsCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiUserMetricsConnectionCgBuilder nodes(Consumer<AiUserMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiUserMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiUserMetricsConnectionCgBuilder nodes(AiUserMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiUserMetricsConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiUserMetricsConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiUserMetricsConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiUserMetricsConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

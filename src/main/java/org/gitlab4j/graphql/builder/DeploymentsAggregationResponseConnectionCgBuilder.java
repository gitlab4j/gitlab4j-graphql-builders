package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DeploymentsAggregationResponse.
 */
public class DeploymentsAggregationResponseConnectionCgBuilder extends CgTypeBuilder<DeploymentsAggregationResponseConnectionCgBuilder> {

    public DeploymentsAggregationResponseConnectionCgBuilder() {
        super("DeploymentsAggregationResponseConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total number of aggregated rows.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total number of aggregated rows.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder edges(Consumer<DeploymentsAggregationResponseEdgeCgBuilder> selection) {
        return $_field("edges", new DeploymentsAggregationResponseEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder edges(DeploymentsAggregationResponseEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder edges(Consumer<DeploymentsAggregationResponseEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DeploymentsAggregationResponseEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder edges(DeploymentsAggregationResponseEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder nodes(Consumer<DeploymentsAggregationResponseCgBuilder> selection) {
        return $_field("nodes", new DeploymentsAggregationResponseCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder nodes(DeploymentsAggregationResponseCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder nodes(Consumer<DeploymentsAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DeploymentsAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder nodes(DeploymentsAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DeploymentsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

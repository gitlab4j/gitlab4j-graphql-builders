package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PipelinesAggregationResponse.
 */
public class PipelinesAggregationResponseConnectionCgBuilder extends CgTypeBuilder<PipelinesAggregationResponseConnectionCgBuilder> {

    public PipelinesAggregationResponseConnectionCgBuilder() {
        super("PipelinesAggregationResponseConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelinesAggregationResponseConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total number of aggregated rows.
     */
    public PipelinesAggregationResponseConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total number of aggregated rows.
     */
    public PipelinesAggregationResponseConnectionCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PipelinesAggregationResponseConnectionCgBuilder edges(Consumer<PipelinesAggregationResponseEdgeCgBuilder> selection) {
        return $_field("edges", new PipelinesAggregationResponseEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PipelinesAggregationResponseConnectionCgBuilder edges(PipelinesAggregationResponseEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PipelinesAggregationResponseConnectionCgBuilder edges(Consumer<PipelinesAggregationResponseEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PipelinesAggregationResponseEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PipelinesAggregationResponseConnectionCgBuilder edges(PipelinesAggregationResponseEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelinesAggregationResponseConnectionCgBuilder nodes(Consumer<PipelinesAggregationResponseCgBuilder> selection) {
        return $_field("nodes", new PipelinesAggregationResponseCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PipelinesAggregationResponseConnectionCgBuilder nodes(PipelinesAggregationResponseCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PipelinesAggregationResponseConnectionCgBuilder nodes(Consumer<PipelinesAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PipelinesAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelinesAggregationResponseConnectionCgBuilder nodes(PipelinesAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelinesAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelinesAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelinesAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelinesAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DuoUsageEventsAggregationResponse.
 */
public class DuoUsageEventsAggregationResponseConnectionCgBuilder extends CgTypeBuilder<DuoUsageEventsAggregationResponseConnectionCgBuilder> {

    public DuoUsageEventsAggregationResponseConnectionCgBuilder() {
        super("DuoUsageEventsAggregationResponseConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total number of aggregated rows.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total number of aggregated rows.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder edges(Consumer<DuoUsageEventsAggregationResponseEdgeCgBuilder> selection) {
        return $_field("edges", new DuoUsageEventsAggregationResponseEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder edges(DuoUsageEventsAggregationResponseEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder edges(Consumer<DuoUsageEventsAggregationResponseEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DuoUsageEventsAggregationResponseEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder edges(DuoUsageEventsAggregationResponseEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder nodes(Consumer<DuoUsageEventsAggregationResponseCgBuilder> selection) {
        return $_field("nodes", new DuoUsageEventsAggregationResponseCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder nodes(DuoUsageEventsAggregationResponseCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder nodes(Consumer<DuoUsageEventsAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DuoUsageEventsAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder nodes(DuoUsageEventsAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoUsageEventsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

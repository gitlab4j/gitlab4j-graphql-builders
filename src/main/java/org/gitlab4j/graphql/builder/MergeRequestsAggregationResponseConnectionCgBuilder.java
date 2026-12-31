package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for MergeRequestsAggregationResponse.
 */
public class MergeRequestsAggregationResponseConnectionCgBuilder extends CgTypeBuilder<MergeRequestsAggregationResponseConnectionCgBuilder> {

    public MergeRequestsAggregationResponseConnectionCgBuilder() {
        super("MergeRequestsAggregationResponseConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total number of aggregated rows.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total number of aggregated rows.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder edges(Consumer<MergeRequestsAggregationResponseEdgeCgBuilder> selection) {
        return $_field("edges", new MergeRequestsAggregationResponseEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder edges(MergeRequestsAggregationResponseEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder edges(Consumer<MergeRequestsAggregationResponseEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new MergeRequestsAggregationResponseEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder edges(MergeRequestsAggregationResponseEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder nodes(Consumer<MergeRequestsAggregationResponseCgBuilder> selection) {
        return $_field("nodes", new MergeRequestsAggregationResponseCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder nodes(MergeRequestsAggregationResponseCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder nodes(Consumer<MergeRequestsAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new MergeRequestsAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder nodes(MergeRequestsAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

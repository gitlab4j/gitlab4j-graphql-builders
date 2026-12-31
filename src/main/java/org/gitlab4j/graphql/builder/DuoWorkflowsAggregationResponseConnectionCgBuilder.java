package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DuoWorkflowsAggregationResponse.
 */
public class DuoWorkflowsAggregationResponseConnectionCgBuilder extends CgTypeBuilder<DuoWorkflowsAggregationResponseConnectionCgBuilder> {

    public DuoWorkflowsAggregationResponseConnectionCgBuilder() {
        super("DuoWorkflowsAggregationResponseConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total number of aggregated rows.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total number of aggregated rows.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder edges(Consumer<DuoWorkflowsAggregationResponseEdgeCgBuilder> selection) {
        return $_field("edges", new DuoWorkflowsAggregationResponseEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder edges(DuoWorkflowsAggregationResponseEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder edges(Consumer<DuoWorkflowsAggregationResponseEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DuoWorkflowsAggregationResponseEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder edges(DuoWorkflowsAggregationResponseEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder nodes(Consumer<DuoWorkflowsAggregationResponseCgBuilder> selection) {
        return $_field("nodes", new DuoWorkflowsAggregationResponseCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder nodes(DuoWorkflowsAggregationResponseCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder nodes(Consumer<DuoWorkflowsAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DuoWorkflowsAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder nodes(DuoWorkflowsAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

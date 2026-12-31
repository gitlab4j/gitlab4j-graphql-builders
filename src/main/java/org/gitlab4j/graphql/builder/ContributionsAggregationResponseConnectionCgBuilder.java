package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ContributionsAggregationResponse.
 */
public class ContributionsAggregationResponseConnectionCgBuilder extends CgTypeBuilder<ContributionsAggregationResponseConnectionCgBuilder> {

    public ContributionsAggregationResponseConnectionCgBuilder() {
        super("ContributionsAggregationResponseConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContributionsAggregationResponseConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total number of aggregated rows.
     */
    public ContributionsAggregationResponseConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total number of aggregated rows.
     */
    public ContributionsAggregationResponseConnectionCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ContributionsAggregationResponseConnectionCgBuilder edges(Consumer<ContributionsAggregationResponseEdgeCgBuilder> selection) {
        return $_field("edges", new ContributionsAggregationResponseEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ContributionsAggregationResponseConnectionCgBuilder edges(ContributionsAggregationResponseEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ContributionsAggregationResponseConnectionCgBuilder edges(Consumer<ContributionsAggregationResponseEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ContributionsAggregationResponseEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ContributionsAggregationResponseConnectionCgBuilder edges(ContributionsAggregationResponseEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ContributionsAggregationResponseConnectionCgBuilder nodes(Consumer<ContributionsAggregationResponseCgBuilder> selection) {
        return $_field("nodes", new ContributionsAggregationResponseCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ContributionsAggregationResponseConnectionCgBuilder nodes(ContributionsAggregationResponseCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ContributionsAggregationResponseConnectionCgBuilder nodes(Consumer<ContributionsAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ContributionsAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ContributionsAggregationResponseConnectionCgBuilder nodes(ContributionsAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ContributionsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ContributionsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ContributionsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ContributionsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

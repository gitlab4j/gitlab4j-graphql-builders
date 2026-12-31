package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DuoCodeSuggestionsAggregationResponse.
 */
public class DuoCodeSuggestionsAggregationResponseConnectionCgBuilder extends CgTypeBuilder<DuoCodeSuggestionsAggregationResponseConnectionCgBuilder> {

    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder() {
        super("DuoCodeSuggestionsAggregationResponseConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total number of aggregated rows.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total number of aggregated rows.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder edges(Consumer<DuoCodeSuggestionsAggregationResponseEdgeCgBuilder> selection) {
        return $_field("edges", new DuoCodeSuggestionsAggregationResponseEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder edges(DuoCodeSuggestionsAggregationResponseEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder edges(Consumer<DuoCodeSuggestionsAggregationResponseEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DuoCodeSuggestionsAggregationResponseEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder edges(DuoCodeSuggestionsAggregationResponseEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder nodes(Consumer<DuoCodeSuggestionsAggregationResponseCgBuilder> selection) {
        return $_field("nodes", new DuoCodeSuggestionsAggregationResponseCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder nodes(DuoCodeSuggestionsAggregationResponseCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder nodes(Consumer<DuoCodeSuggestionsAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DuoCodeSuggestionsAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder nodes(DuoCodeSuggestionsAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoCodeSuggestionsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

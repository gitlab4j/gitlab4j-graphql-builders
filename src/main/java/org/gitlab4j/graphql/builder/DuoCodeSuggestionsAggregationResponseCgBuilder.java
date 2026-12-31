package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response for `DuoCodeSuggestions` aggregation engine
 */
public class DuoCodeSuggestionsAggregationResponseCgBuilder extends CgTypeBuilder<DuoCodeSuggestionsAggregationResponseCgBuilder> {

    public DuoCodeSuggestionsAggregationResponseCgBuilder() {
        super("DuoCodeSuggestionsAggregationResponse");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder $_addAllFields() {
        $_field("acceptanceRate");
        $_field("acceptedCount");
        $_field("rejectedCount");
        $_field("shownCount");
        $_field("suggestionSizeSum");
        $_field("totalCount");
        $_field("usersCount");
        return this;
    }

    /**
     * Acceptance rate (accepted / shown)
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder acceptanceRate() {
        return $_field("acceptanceRate");
    }

    /**
     * Acceptance rate (accepted / shown)
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder acceptanceRate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("acceptanceRate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of accepted suggestions
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder acceptedCount() {
        return $_field("acceptedCount");
    }

    /**
     * Number of accepted suggestions
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder acceptedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("acceptedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder dimensions(Consumer<DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder> selection) {
        return $_field("dimensions", new DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder(), selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder dimensions(DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder selection) {
        return $_field("dimensions", selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder dimensions(Consumer<DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", new DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder dimensions(DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of rejected suggestions
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder rejectedCount() {
        return $_field("rejectedCount");
    }

    /**
     * Number of rejected suggestions
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder rejectedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rejectedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of shown suggestions
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder shownCount() {
        return $_field("shownCount");
    }

    /**
     * Number of shown suggestions
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder shownCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shownCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total suggestions volume
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder suggestionSizeSum() {
        return $_field("suggestionSizeSum");
    }

    /**
     * Total suggestions volume
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder suggestionSizeSum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("suggestionSizeSum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of suggestions
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder totalCount() {
        return $_field("totalCount");
    }

    /**
     * Total number of suggestions
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder totalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique users
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder usersCount() {
        return $_field("usersCount");
    }

    /**
     * Number of unique users
     */
    public DuoCodeSuggestionsAggregationResponseCgBuilder usersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

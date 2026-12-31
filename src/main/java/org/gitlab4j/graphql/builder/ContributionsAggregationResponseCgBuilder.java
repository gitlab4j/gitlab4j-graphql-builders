package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response for `Contributions` aggregation engine
 */
public class ContributionsAggregationResponseCgBuilder extends CgTypeBuilder<ContributionsAggregationResponseCgBuilder> {

    public ContributionsAggregationResponseCgBuilder() {
        super("ContributionsAggregationResponse");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContributionsAggregationResponseCgBuilder $_addAllFields() {
        $_field("totalCount");
        $_field("usersCount");
        return this;
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public ContributionsAggregationResponseCgBuilder dimensions(Consumer<ContributionsAggregationResponseDimensionsCgBuilder> selection) {
        return $_field("dimensions", new ContributionsAggregationResponseDimensionsCgBuilder(), selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public ContributionsAggregationResponseCgBuilder dimensions(ContributionsAggregationResponseDimensionsCgBuilder selection) {
        return $_field("dimensions", selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public ContributionsAggregationResponseCgBuilder dimensions(Consumer<ContributionsAggregationResponseDimensionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", new ContributionsAggregationResponseDimensionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public ContributionsAggregationResponseCgBuilder dimensions(ContributionsAggregationResponseDimensionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of contributions
     */
    public ContributionsAggregationResponseCgBuilder totalCount() {
        return $_field("totalCount");
    }

    /**
     * Total number of contributions
     */
    public ContributionsAggregationResponseCgBuilder totalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique contributors
     */
    public ContributionsAggregationResponseCgBuilder usersCount() {
        return $_field("usersCount");
    }

    /**
     * Number of unique contributors
     */
    public ContributionsAggregationResponseCgBuilder usersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

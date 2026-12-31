package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response for `MergeRequests` aggregation engine
 */
public class MergeRequestsAggregationResponseCgBuilder extends CgTypeBuilder<MergeRequestsAggregationResponseCgBuilder> {

    public MergeRequestsAggregationResponseCgBuilder() {
        super("MergeRequestsAggregationResponse");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestsAggregationResponseCgBuilder $_addAllFields() {
        $_field("acceptanceRate");
        $_field("throughputCount");
        $_field("timeToMergeQuantile");
        $_field("totalCount");
        return this;
    }

    /**
     * Share of merge requests that were merged
     */
    public MergeRequestsAggregationResponseCgBuilder acceptanceRate() {
        return $_field("acceptanceRate");
    }

    /**
     * Share of merge requests that were merged
     */
    public MergeRequestsAggregationResponseCgBuilder acceptanceRate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("acceptanceRate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public MergeRequestsAggregationResponseCgBuilder dimensions(Consumer<MergeRequestsAggregationResponseDimensionsCgBuilder> selection) {
        return $_field("dimensions", new MergeRequestsAggregationResponseDimensionsCgBuilder(), selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public MergeRequestsAggregationResponseCgBuilder dimensions(MergeRequestsAggregationResponseDimensionsCgBuilder selection) {
        return $_field("dimensions", selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public MergeRequestsAggregationResponseCgBuilder dimensions(Consumer<MergeRequestsAggregationResponseDimensionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", new MergeRequestsAggregationResponseDimensionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public MergeRequestsAggregationResponseCgBuilder dimensions(MergeRequestsAggregationResponseDimensionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of merged merge requests
     */
    public MergeRequestsAggregationResponseCgBuilder throughputCount() {
        return $_field("throughputCount");
    }

    /**
     * Number of merged merge requests
     */
    public MergeRequestsAggregationResponseCgBuilder throughputCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("throughputCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `time_to_merge` metrics.
     */
    public MergeRequestsAggregationResponseCgBuilder timeToMerge(Consumer<MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder> selection) {
        return $_field("timeToMerge", new MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder(), selection);
    }

    /**
     * Aggregated `time_to_merge` metrics.
     */
    public MergeRequestsAggregationResponseCgBuilder timeToMerge(MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder selection) {
        return $_field("timeToMerge", selection);
    }

    /**
     * Aggregated `time_to_merge` metrics.
     */
    public MergeRequestsAggregationResponseCgBuilder timeToMerge(Consumer<MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeToMerge", new MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `time_to_merge` metrics.
     */
    public MergeRequestsAggregationResponseCgBuilder timeToMerge(MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeToMerge", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time to merge quantile in milliseconds
     */
    public MergeRequestsAggregationResponseCgBuilder timeToMergeQuantile() {
        return $_field("timeToMergeQuantile");
    }

    /**
     * Time to merge quantile in milliseconds
     */
    public MergeRequestsAggregationResponseCgBuilder timeToMergeQuantile(Consumer<TimeToMergeQuantileArgs> options) {
        return $_field("timeToMergeQuantile", new TimeToMergeQuantileArgs(), options);
    }

    /**
     * Total number of merge requests
     */
    public MergeRequestsAggregationResponseCgBuilder totalCount() {
        return $_field("totalCount");
    }

    /**
     * Total number of merge requests
     */
    public MergeRequestsAggregationResponseCgBuilder totalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>timeToMergeQuantile</code>. The required ones are always parameters of the method.
     */
    public static class TimeToMergeQuantileArgs extends CgFieldBuilder<TimeToMergeQuantileArgs> {

        public TimeToMergeQuantileArgs $_addAllArgs() {
            $_arg("quantile");
            return this;
        }

        /**
         * Quantile level between 0.0 and 1.0 (e.g. 0.5 for median)
         */
        public TimeToMergeQuantileArgs quantile() {
            return $_arg("quantile");
        }

        /**
         * Quantile level between 0.0 and 1.0 (e.g. 0.5 for median)
         */
        public TimeToMergeQuantileArgs quantile(Consumer<CgArgBuilder> options) {
            return $_arg("quantile", options);
        }
    }
}

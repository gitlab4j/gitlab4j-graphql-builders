package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregated `time_to_merge` metrics for `MergeRequests` aggregation engine
 */
public class MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder extends CgTypeBuilder<MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder> {

    public MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder() {
        super("MergeRequestsAggregationResponseTimeToMergeMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder $_addAllFields() {
        $_field("max");
        $_field("mean");
        $_field("min");
        $_field("quantile");
        $_field("sum");
        return this;
    }

    /**
     * Maximum time to merge in seconds
     */
    public MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder max() {
        return $_field("max");
    }

    /**
     * Maximum time to merge in seconds
     */
    public MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder max(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("max", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Mean time to merge in seconds
     */
    public MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder mean() {
        return $_field("mean");
    }

    /**
     * Mean time to merge in seconds
     */
    public MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder mean(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mean", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum time to merge in seconds
     */
    public MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder min() {
        return $_field("min");
    }

    /**
     * Minimum time to merge in seconds
     */
    public MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder min(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("min", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quantile of time to merge in seconds
     */
    public MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder quantile() {
        return $_field("quantile");
    }

    /**
     * Quantile of time to merge in seconds
     */
    public MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder quantile(Consumer<QuantileArgs> options) {
        return $_field("quantile", new QuantileArgs(), options);
    }

    /**
     * Sum of time to merge in seconds
     */
    public MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder sum() {
        return $_field("sum");
    }

    /**
     * Sum of time to merge in seconds
     */
    public MergeRequestsAggregationResponseTimeToMergeMetricsCgBuilder sum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>quantile</code>. The required ones are always parameters of the method.
     */
    public static class QuantileArgs extends CgFieldBuilder<QuantileArgs> {

        public QuantileArgs $_addAllArgs() {
            $_arg("quantile");
            return this;
        }

        public QuantileArgs quantile() {
            return $_arg("quantile");
        }

        public QuantileArgs quantile(Consumer<CgArgBuilder> options) {
            return $_arg("quantile", options);
        }
    }
}

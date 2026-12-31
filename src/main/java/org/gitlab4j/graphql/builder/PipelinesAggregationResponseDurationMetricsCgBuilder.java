package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregated `duration` metrics for `Pipelines` aggregation engine
 */
public class PipelinesAggregationResponseDurationMetricsCgBuilder extends CgTypeBuilder<PipelinesAggregationResponseDurationMetricsCgBuilder> {

    public PipelinesAggregationResponseDurationMetricsCgBuilder() {
        super("PipelinesAggregationResponseDurationMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelinesAggregationResponseDurationMetricsCgBuilder $_addAllFields() {
        $_field("max");
        $_field("mean");
        $_field("min");
        $_field("quantile");
        $_field("sum");
        return this;
    }

    /**
     * Maximum pipeline duration in seconds
     */
    public PipelinesAggregationResponseDurationMetricsCgBuilder max() {
        return $_field("max");
    }

    /**
     * Maximum pipeline duration in seconds
     */
    public PipelinesAggregationResponseDurationMetricsCgBuilder max(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("max", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Mean pipeline duration in seconds
     */
    public PipelinesAggregationResponseDurationMetricsCgBuilder mean() {
        return $_field("mean");
    }

    /**
     * Mean pipeline duration in seconds
     */
    public PipelinesAggregationResponseDurationMetricsCgBuilder mean(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mean", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum pipeline duration in seconds
     */
    public PipelinesAggregationResponseDurationMetricsCgBuilder min() {
        return $_field("min");
    }

    /**
     * Minimum pipeline duration in seconds
     */
    public PipelinesAggregationResponseDurationMetricsCgBuilder min(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("min", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quantile of pipeline duration in seconds
     */
    public PipelinesAggregationResponseDurationMetricsCgBuilder quantile() {
        return $_field("quantile");
    }

    /**
     * Quantile of pipeline duration in seconds
     */
    public PipelinesAggregationResponseDurationMetricsCgBuilder quantile(Consumer<QuantileArgs> options) {
        return $_field("quantile", new QuantileArgs(), options);
    }

    /**
     * Sum of pipeline duration in seconds
     */
    public PipelinesAggregationResponseDurationMetricsCgBuilder sum() {
        return $_field("sum");
    }

    /**
     * Sum of pipeline duration in seconds
     */
    public PipelinesAggregationResponseDurationMetricsCgBuilder sum(Consumer<CgFieldBuilder.WithoutArgs> options) {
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

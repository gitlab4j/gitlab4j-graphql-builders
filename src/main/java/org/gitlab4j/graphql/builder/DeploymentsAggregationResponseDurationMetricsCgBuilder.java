package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregated `duration` metrics for `Deployments` aggregation engine
 */
public class DeploymentsAggregationResponseDurationMetricsCgBuilder extends CgTypeBuilder<DeploymentsAggregationResponseDurationMetricsCgBuilder> {

    public DeploymentsAggregationResponseDurationMetricsCgBuilder() {
        super("DeploymentsAggregationResponseDurationMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DeploymentsAggregationResponseDurationMetricsCgBuilder $_addAllFields() {
        $_field("max");
        $_field("mean");
        $_field("min");
        $_field("quantile");
        $_field("sum");
        return this;
    }

    /**
     * Maximum deployment duration in seconds
     */
    public DeploymentsAggregationResponseDurationMetricsCgBuilder max() {
        return $_field("max");
    }

    /**
     * Maximum deployment duration in seconds
     */
    public DeploymentsAggregationResponseDurationMetricsCgBuilder max(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("max", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Mean deployment duration in seconds
     */
    public DeploymentsAggregationResponseDurationMetricsCgBuilder mean() {
        return $_field("mean");
    }

    /**
     * Mean deployment duration in seconds
     */
    public DeploymentsAggregationResponseDurationMetricsCgBuilder mean(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mean", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum deployment duration in seconds
     */
    public DeploymentsAggregationResponseDurationMetricsCgBuilder min() {
        return $_field("min");
    }

    /**
     * Minimum deployment duration in seconds
     */
    public DeploymentsAggregationResponseDurationMetricsCgBuilder min(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("min", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quantile of deployment duration in seconds
     */
    public DeploymentsAggregationResponseDurationMetricsCgBuilder quantile() {
        return $_field("quantile");
    }

    /**
     * Quantile of deployment duration in seconds
     */
    public DeploymentsAggregationResponseDurationMetricsCgBuilder quantile(Consumer<QuantileArgs> options) {
        return $_field("quantile", new QuantileArgs(), options);
    }

    /**
     * Sum of deployment duration in seconds
     */
    public DeploymentsAggregationResponseDurationMetricsCgBuilder sum() {
        return $_field("sum");
    }

    /**
     * Sum of deployment duration in seconds
     */
    public DeploymentsAggregationResponseDurationMetricsCgBuilder sum(Consumer<CgFieldBuilder.WithoutArgs> options) {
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

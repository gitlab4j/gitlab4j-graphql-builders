package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregated `duration` metrics for `AgentPlatformSessions` aggregation engine
 */
public class AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder extends CgTypeBuilder<AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder> {

    public AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder() {
        super("AgentPlatformSessionsAggregationResponseDurationMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder $_addAllFields() {
        $_field("max");
        $_field("mean");
        $_field("min");
        $_field("quantile");
        $_field("sum");
        return this;
    }

    /**
     * Maximum session duration in seconds
     */
    public AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder max() {
        return $_field("max");
    }

    /**
     * Maximum session duration in seconds
     */
    public AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder max(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("max", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Mean session duration in seconds
     */
    public AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder mean() {
        return $_field("mean");
    }

    /**
     * Mean session duration in seconds
     */
    public AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder mean(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mean", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum session duration in seconds
     */
    public AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder min() {
        return $_field("min");
    }

    /**
     * Minimum session duration in seconds
     */
    public AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder min(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("min", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quantile of session duration in seconds
     */
    public AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder quantile() {
        return $_field("quantile");
    }

    /**
     * Quantile of session duration in seconds
     */
    public AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder quantile(Consumer<QuantileArgs> options) {
        return $_field("quantile", new QuantileArgs(), options);
    }

    /**
     * Sum of session duration in seconds
     */
    public AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder sum() {
        return $_field("sum");
    }

    /**
     * Sum of session duration in seconds
     */
    public AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder sum(Consumer<CgFieldBuilder.WithoutArgs> options) {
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

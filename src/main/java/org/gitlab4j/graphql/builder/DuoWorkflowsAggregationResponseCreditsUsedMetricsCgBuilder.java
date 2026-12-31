package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregated `credits_used` metrics for `DuoWorkflows` aggregation engine
 */
public class DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder extends CgTypeBuilder<DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder> {

    public DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder() {
        super("DuoWorkflowsAggregationResponseCreditsUsedMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder $_addAllFields() {
        $_field("max");
        $_field("mean");
        $_field("min");
        $_field("quantile");
        $_field("sum");
        return this;
    }

    /**
     * Maximum credits used by the flow
     */
    public DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder max() {
        return $_field("max");
    }

    /**
     * Maximum credits used by the flow
     */
    public DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder max(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("max", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Mean credits used by the flow
     */
    public DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder mean() {
        return $_field("mean");
    }

    /**
     * Mean credits used by the flow
     */
    public DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder mean(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mean", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum credits used by the flow
     */
    public DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder min() {
        return $_field("min");
    }

    /**
     * Minimum credits used by the flow
     */
    public DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder min(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("min", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quantile of credits used by the flow
     */
    public DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder quantile() {
        return $_field("quantile");
    }

    /**
     * Quantile of credits used by the flow
     */
    public DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder quantile(Consumer<QuantileArgs> options) {
        return $_field("quantile", new QuantileArgs(), options);
    }

    /**
     * Sum of credits used by the flow
     */
    public DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder sum() {
        return $_field("sum");
    }

    /**
     * Sum of credits used by the flow
     */
    public DuoWorkflowsAggregationResponseCreditsUsedMetricsCgBuilder sum(Consumer<CgFieldBuilder.WithoutArgs> options) {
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

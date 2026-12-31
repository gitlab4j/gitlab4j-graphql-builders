package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregated `closed_mr_count` metrics for `DuoWorkflows` aggregation engine
 */
public class DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder extends CgTypeBuilder<DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder> {

    public DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder() {
        super("DuoWorkflowsAggregationResponseClosedMrCountMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder $_addAllFields() {
        $_field("max");
        $_field("mean");
        $_field("min");
        $_field("quantile");
        $_field("sum");
        return this;
    }

    /**
     * Maximum number of merge requests created by the flow that were later closed without merging
     */
    public DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder max() {
        return $_field("max");
    }

    /**
     * Maximum number of merge requests created by the flow that were later closed without merging
     */
    public DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder max(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("max", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Mean number of merge requests created by the flow that were later closed without merging
     */
    public DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder mean() {
        return $_field("mean");
    }

    /**
     * Mean number of merge requests created by the flow that were later closed without merging
     */
    public DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder mean(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mean", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Minimum number of merge requests created by the flow that were later closed without merging
     */
    public DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder min() {
        return $_field("min");
    }

    /**
     * Minimum number of merge requests created by the flow that were later closed without merging
     */
    public DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder min(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("min", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quantile of number of merge requests created by the flow that were later closed without merging
     */
    public DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder quantile() {
        return $_field("quantile");
    }

    /**
     * Quantile of number of merge requests created by the flow that were later closed without merging
     */
    public DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder quantile(Consumer<QuantileArgs> options) {
        return $_field("quantile", new QuantileArgs(), options);
    }

    /**
     * Sum of number of merge requests created by the flow that were later closed without merging
     */
    public DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder sum() {
        return $_field("sum");
    }

    /**
     * Sum of number of merge requests created by the flow that were later closed without merging
     */
    public DuoWorkflowsAggregationResponseClosedMrCountMetricsCgBuilder sum(Consumer<CgFieldBuilder.WithoutArgs> options) {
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

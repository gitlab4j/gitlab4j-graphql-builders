package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response for `Pipelines` aggregation engine
 */
public class PipelinesAggregationResponseCgBuilder extends CgTypeBuilder<PipelinesAggregationResponseCgBuilder> {

    public PipelinesAggregationResponseCgBuilder() {
        super("PipelinesAggregationResponse");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelinesAggregationResponseCgBuilder $_addAllFields() {
        $_field("durationQuantile");
        $_field("outcomeRate");
        $_field("totalCount");
        return this;
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public PipelinesAggregationResponseCgBuilder dimensions(Consumer<PipelinesAggregationResponseDimensionsCgBuilder> selection) {
        return $_field("dimensions", new PipelinesAggregationResponseDimensionsCgBuilder(), selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public PipelinesAggregationResponseCgBuilder dimensions(PipelinesAggregationResponseDimensionsCgBuilder selection) {
        return $_field("dimensions", selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public PipelinesAggregationResponseCgBuilder dimensions(Consumer<PipelinesAggregationResponseDimensionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", new PipelinesAggregationResponseDimensionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public PipelinesAggregationResponseCgBuilder dimensions(PipelinesAggregationResponseDimensionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `duration` metrics.
     */
    public PipelinesAggregationResponseCgBuilder duration(Consumer<PipelinesAggregationResponseDurationMetricsCgBuilder> selection) {
        return $_field("duration", new PipelinesAggregationResponseDurationMetricsCgBuilder(), selection);
    }

    /**
     * Aggregated `duration` metrics.
     */
    public PipelinesAggregationResponseCgBuilder duration(PipelinesAggregationResponseDurationMetricsCgBuilder selection) {
        return $_field("duration", selection);
    }

    /**
     * Aggregated `duration` metrics.
     */
    public PipelinesAggregationResponseCgBuilder duration(Consumer<PipelinesAggregationResponseDurationMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duration", new PipelinesAggregationResponseDurationMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `duration` metrics.
     */
    public PipelinesAggregationResponseCgBuilder duration(PipelinesAggregationResponseDurationMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline duration quantile in seconds
     */
    public PipelinesAggregationResponseCgBuilder durationQuantile() {
        return $_field("durationQuantile");
    }

    /**
     * Pipeline duration quantile in seconds
     */
    public PipelinesAggregationResponseCgBuilder durationQuantile(Consumer<DurationQuantileArgs> options) {
        return $_field("durationQuantile", new DurationQuantileArgs(), options);
    }

    /**
     * Rate of pipelines with the given status among completed pipelines
     */
    public PipelinesAggregationResponseCgBuilder outcomeRate() {
        return $_field("outcomeRate");
    }

    /**
     * Rate of pipelines with the given status among completed pipelines
     */
    public PipelinesAggregationResponseCgBuilder outcomeRate(Consumer<OutcomeRateArgs> options) {
        return $_field("outcomeRate", new OutcomeRateArgs(), options);
    }

    /**
     * Total number of pipelines, optionally filtered by source or status
     */
    public PipelinesAggregationResponseCgBuilder totalCount() {
        return $_field("totalCount");
    }

    /**
     * Total number of pipelines, optionally filtered by source or status
     */
    public PipelinesAggregationResponseCgBuilder totalCount(Consumer<TotalCountArgs> options) {
        return $_field("totalCount", new TotalCountArgs(), options);
    }

    /**
     * Arguments of <code>durationQuantile</code>. The required ones are always parameters of the method.
     */
    public static class DurationQuantileArgs extends CgFieldBuilder<DurationQuantileArgs> {

        public DurationQuantileArgs $_addAllArgs() {
            $_arg("quantile");
            return this;
        }

        public DurationQuantileArgs quantile() {
            return $_arg("quantile");
        }

        public DurationQuantileArgs quantile(Consumer<CgArgBuilder> options) {
            return $_arg("quantile", options);
        }
    }

    /**
     * Arguments of <code>outcomeRate</code>. The required ones are always parameters of the method.
     */
    public static class OutcomeRateArgs extends CgFieldBuilder<OutcomeRateArgs> {

        public OutcomeRateArgs $_addAllArgs() {
            $_arg("status");
            return this;
        }

        public OutcomeRateArgs status() {
            return $_arg("status");
        }

        public OutcomeRateArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }
    }

    /**
     * Arguments of <code>totalCount</code>. The required ones are always parameters of the method.
     */
    public static class TotalCountArgs extends CgFieldBuilder<TotalCountArgs> {

        public TotalCountArgs $_addAllArgs() {
            $_arg("source");
            $_arg("status");
            return this;
        }

        /**
         * Only count pipelines with the given sources.
         */
        public TotalCountArgs source() {
            return $_arg("source");
        }

        /**
         * Only count pipelines with the given sources.
         */
        public TotalCountArgs source(Consumer<CgArgBuilder> options) {
            return $_arg("source", options);
        }

        /**
         * Only count pipelines with the given statuses.
         */
        public TotalCountArgs status() {
            return $_arg("status");
        }

        /**
         * Only count pipelines with the given statuses.
         */
        public TotalCountArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }
    }
}

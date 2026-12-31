package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response for `AgentPlatformSessions` aggregation engine
 */
public class AgentPlatformSessionsAggregationResponseCgBuilder extends CgTypeBuilder<AgentPlatformSessionsAggregationResponseCgBuilder> {

    public AgentPlatformSessionsAggregationResponseCgBuilder() {
        super("AgentPlatformSessionsAggregationResponse");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder $_addAllFields() {
        $_field("completionRate");
        $_field("durationQuantile");
        $_field("featuresCount");
        $_field("finishedCount");
        $_field("meanDuration");
        $_field("totalCount");
        $_field("usersCount");
        return this;
    }

    /**
     * Session completion rate
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder completionRate() {
        return $_field("completionRate");
    }

    /**
     * Session completion rate
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder completionRate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("completionRate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder dimensions(Consumer<AgentPlatformSessionsAggregationResponseDimensionsCgBuilder> selection) {
        return $_field("dimensions", new AgentPlatformSessionsAggregationResponseDimensionsCgBuilder(), selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder dimensions(AgentPlatformSessionsAggregationResponseDimensionsCgBuilder selection) {
        return $_field("dimensions", selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder dimensions(Consumer<AgentPlatformSessionsAggregationResponseDimensionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", new AgentPlatformSessionsAggregationResponseDimensionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder dimensions(AgentPlatformSessionsAggregationResponseDimensionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `duration` metrics.
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder duration(Consumer<AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder> selection) {
        return $_field("duration", new AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder(), selection);
    }

    /**
     * Aggregated `duration` metrics.
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder duration(AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder selection) {
        return $_field("duration", selection);
    }

    /**
     * Aggregated `duration` metrics.
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder duration(Consumer<AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duration", new AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `duration` metrics.
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder duration(AgentPlatformSessionsAggregationResponseDurationMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Session duration quantile in seconds
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder durationQuantile() {
        return $_field("durationQuantile");
    }

    /**
     * Session duration quantile in seconds
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder durationQuantile(Consumer<DurationQuantileArgs> options) {
        return $_field("durationQuantile", new DurationQuantileArgs(), options);
    }

    /**
     * Number of unique features (flow types)
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder featuresCount() {
        return $_field("featuresCount");
    }

    /**
     * Number of unique features (flow types)
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder featuresCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("featuresCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of finished sessions
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder finishedCount() {
        return $_field("finishedCount");
    }

    /**
     * Number of finished sessions
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder finishedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("finishedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Average session duration in seconds
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder meanDuration() {
        return $_field("meanDuration");
    }

    /**
     * Average session duration in seconds
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder meanDuration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("meanDuration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of sessions
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder totalCount() {
        return $_field("totalCount");
    }

    /**
     * Total number of sessions
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder totalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique users
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder usersCount() {
        return $_field("usersCount");
    }

    /**
     * Number of unique users
     */
    public AgentPlatformSessionsAggregationResponseCgBuilder usersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersCount", new CgFieldBuilder.WithoutArgs(), options);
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
}

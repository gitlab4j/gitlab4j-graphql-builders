package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The amount of time for a job to be picked up by a runner, in percentiles.
 */
public class QueueingHistoryTimeSeriesCgBuilder extends CgTypeBuilder<QueueingHistoryTimeSeriesCgBuilder> {

    public QueueingHistoryTimeSeriesCgBuilder() {
        super("QueueingHistoryTimeSeries");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public QueueingHistoryTimeSeriesCgBuilder $_addAllFields() {
        $_field("p50");
        $_field("p75");
        $_field("p90");
        $_field("p95");
        $_field("p99");
        $_field("time");
        return this;
    }

    /**
     * 50th percentile. 50% of the durations are lower than this value.
     */
    public QueueingHistoryTimeSeriesCgBuilder p50() {
        return $_field("p50");
    }

    /**
     * 50th percentile. 50% of the durations are lower than this value.
     */
    public QueueingHistoryTimeSeriesCgBuilder p50(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("p50", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * 75th percentile. 75% of the durations are lower than this value.
     */
    public QueueingHistoryTimeSeriesCgBuilder p75() {
        return $_field("p75");
    }

    /**
     * 75th percentile. 75% of the durations are lower than this value.
     */
    public QueueingHistoryTimeSeriesCgBuilder p75(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("p75", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * 90th percentile. 90% of the durations are lower than this value.
     */
    public QueueingHistoryTimeSeriesCgBuilder p90() {
        return $_field("p90");
    }

    /**
     * 90th percentile. 90% of the durations are lower than this value.
     */
    public QueueingHistoryTimeSeriesCgBuilder p90(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("p90", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * 95th percentile. 95% of the durations are lower than this value.
     */
    public QueueingHistoryTimeSeriesCgBuilder p95() {
        return $_field("p95");
    }

    /**
     * 95th percentile. 95% of the durations are lower than this value.
     */
    public QueueingHistoryTimeSeriesCgBuilder p95(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("p95", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * 99th percentile. 99% of the durations are lower than this value.
     */
    public QueueingHistoryTimeSeriesCgBuilder p99() {
        return $_field("p99");
    }

    /**
     * 99th percentile. 99% of the durations are lower than this value.
     */
    public QueueingHistoryTimeSeriesCgBuilder p99(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("p99", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start of the time interval.
     */
    public QueueingHistoryTimeSeriesCgBuilder time() {
        return $_field("time");
    }

    /**
     * Start of the time interval.
     */
    public QueueingHistoryTimeSeriesCgBuilder time(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("time", new CgFieldBuilder.WithoutArgs(), options);
    }
}

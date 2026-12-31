package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Histogram of durations for a group of CI/CD jobs or pipelines.
 */
public class CiDurationStatisticsCgBuilder extends CgTypeBuilder<CiDurationStatisticsCgBuilder> {

    public CiDurationStatisticsCgBuilder() {
        super("CiDurationStatistics");
    }

    /**
     * Mean (average) duration. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CiDurationStatisticsCgBuilder mean() {
        return $_field("mean");
    }

    /**
     * Mean (average) duration. Introduced in GitLab 18.7: Status: Experiment.
     */
    public CiDurationStatisticsCgBuilder mean(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mean", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * 50th percentile. 50% of the durations are lower than this value. Introduced in GitLab 15.8: Status: Experiment.
     */
    public CiDurationStatisticsCgBuilder p50() {
        return $_field("p50");
    }

    /**
     * 50th percentile. 50% of the durations are lower than this value. Introduced in GitLab 15.8: Status: Experiment.
     */
    public CiDurationStatisticsCgBuilder p50(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("p50", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * 75th percentile. 75% of the durations are lower than this value. Introduced in GitLab 15.8: Status: Experiment.
     */
    public CiDurationStatisticsCgBuilder p75() {
        return $_field("p75");
    }

    /**
     * 75th percentile. 75% of the durations are lower than this value. Introduced in GitLab 15.8: Status: Experiment.
     */
    public CiDurationStatisticsCgBuilder p75(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("p75", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * 90th percentile. 90% of the durations are lower than this value. Introduced in GitLab 15.8: Status: Experiment.
     */
    public CiDurationStatisticsCgBuilder p90() {
        return $_field("p90");
    }

    /**
     * 90th percentile. 90% of the durations are lower than this value. Introduced in GitLab 15.8: Status: Experiment.
     */
    public CiDurationStatisticsCgBuilder p90(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("p90", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * 95th percentile. 95% of the durations are lower than this value. Introduced in GitLab 15.8: Status: Experiment.
     */
    public CiDurationStatisticsCgBuilder p95() {
        return $_field("p95");
    }

    /**
     * 95th percentile. 95% of the durations are lower than this value. Introduced in GitLab 15.8: Status: Experiment.
     */
    public CiDurationStatisticsCgBuilder p95(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("p95", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * 99th percentile. 99% of the durations are lower than this value. Introduced in GitLab 15.8: Status: Experiment.
     */
    public CiDurationStatisticsCgBuilder p99() {
        return $_field("p99");
    }

    /**
     * 99th percentile. 99% of the durations are lower than this value. Introduced in GitLab 15.8: Status: Experiment.
     */
    public CiDurationStatisticsCgBuilder p99(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("p99", new CgFieldBuilder.WithoutArgs(), options);
    }
}

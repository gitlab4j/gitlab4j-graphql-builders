package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregated DORA score counts for projects for the last complete month.
 */
public class DoraPerformanceScoreCountCgBuilder extends CgTypeBuilder<DoraPerformanceScoreCountCgBuilder> {

    public DoraPerformanceScoreCountCgBuilder() {
        super("DoraPerformanceScoreCount");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DoraPerformanceScoreCountCgBuilder $_addAllFields() {
        $_field("highProjectsCount");
        $_field("lowProjectsCount");
        $_field("mediumProjectsCount");
        $_field("metricName");
        $_field("noDataProjectsCount");
        return this;
    }

    /**
     * Number of projects that score "high" on the metric.
     */
    public DoraPerformanceScoreCountCgBuilder highProjectsCount() {
        return $_field("highProjectsCount");
    }

    /**
     * Number of projects that score "high" on the metric.
     */
    public DoraPerformanceScoreCountCgBuilder highProjectsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("highProjectsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects that score "low" on the metric.
     */
    public DoraPerformanceScoreCountCgBuilder lowProjectsCount() {
        return $_field("lowProjectsCount");
    }

    /**
     * Number of projects that score "low" on the metric.
     */
    public DoraPerformanceScoreCountCgBuilder lowProjectsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lowProjectsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects that score "medium" on the metric.
     */
    public DoraPerformanceScoreCountCgBuilder mediumProjectsCount() {
        return $_field("mediumProjectsCount");
    }

    /**
     * Number of projects that score "medium" on the metric.
     */
    public DoraPerformanceScoreCountCgBuilder mediumProjectsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mediumProjectsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the DORA metric.
     */
    public DoraPerformanceScoreCountCgBuilder metricName() {
        return $_field("metricName");
    }

    /**
     * Name of the DORA metric.
     */
    public DoraPerformanceScoreCountCgBuilder metricName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metricName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects with no data for the metric.
     */
    public DoraPerformanceScoreCountCgBuilder noDataProjectsCount() {
        return $_field("noDataProjectsCount");
    }

    /**
     * Number of projects with no data for the metric.
     */
    public DoraPerformanceScoreCountCgBuilder noDataProjectsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("noDataProjectsCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

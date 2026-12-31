package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the time report stats for timeboxes
 */
public class TimeReportStatsCgBuilder extends CgTypeBuilder<TimeReportStatsCgBuilder> {

    public TimeReportStatsCgBuilder() {
        super("TimeReportStats");
    }

    /**
     * Completed issues metrics.
     */
    public TimeReportStatsCgBuilder complete(Consumer<TimeboxMetricsCgBuilder> selection) {
        return $_field("complete", new TimeboxMetricsCgBuilder(), selection);
    }

    /**
     * Completed issues metrics.
     */
    public TimeReportStatsCgBuilder complete(TimeboxMetricsCgBuilder selection) {
        return $_field("complete", selection);
    }

    /**
     * Completed issues metrics.
     */
    public TimeReportStatsCgBuilder complete(Consumer<TimeboxMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complete", new TimeboxMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Completed issues metrics.
     */
    public TimeReportStatsCgBuilder complete(TimeboxMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complete", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Incomplete issues metrics.
     */
    public TimeReportStatsCgBuilder incomplete(Consumer<TimeboxMetricsCgBuilder> selection) {
        return $_field("incomplete", new TimeboxMetricsCgBuilder(), selection);
    }

    /**
     * Incomplete issues metrics.
     */
    public TimeReportStatsCgBuilder incomplete(TimeboxMetricsCgBuilder selection) {
        return $_field("incomplete", selection);
    }

    /**
     * Incomplete issues metrics.
     */
    public TimeReportStatsCgBuilder incomplete(Consumer<TimeboxMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("incomplete", new TimeboxMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Incomplete issues metrics.
     */
    public TimeReportStatsCgBuilder incomplete(TimeboxMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("incomplete", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total issues metrics.
     */
    public TimeReportStatsCgBuilder total(Consumer<TimeboxMetricsCgBuilder> selection) {
        return $_field("total", new TimeboxMetricsCgBuilder(), selection);
    }

    /**
     * Total issues metrics.
     */
    public TimeReportStatsCgBuilder total(TimeboxMetricsCgBuilder selection) {
        return $_field("total", selection);
    }

    /**
     * Total issues metrics.
     */
    public TimeReportStatsCgBuilder total(Consumer<TimeboxMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("total", new TimeboxMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total issues metrics.
     */
    public TimeReportStatsCgBuilder total(TimeboxMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("total", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

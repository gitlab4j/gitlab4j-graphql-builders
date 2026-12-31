package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a historically accurate report about the timebox
 */
public class TimeboxReportCgBuilder extends CgTypeBuilder<TimeboxReportCgBuilder> {

    public TimeboxReportCgBuilder() {
        super("TimeboxReport");
    }

    /**
     * Daily scope and completed totals for burnup charts.
     */
    public TimeboxReportCgBuilder burnupTimeSeries(Consumer<BurnupChartDailyTotalsCgBuilder> selection) {
        return $_field("burnupTimeSeries", new BurnupChartDailyTotalsCgBuilder(), selection);
    }

    /**
     * Daily scope and completed totals for burnup charts.
     */
    public TimeboxReportCgBuilder burnupTimeSeries(BurnupChartDailyTotalsCgBuilder selection) {
        return $_field("burnupTimeSeries", selection);
    }

    /**
     * Daily scope and completed totals for burnup charts.
     */
    public TimeboxReportCgBuilder burnupTimeSeries(Consumer<BurnupChartDailyTotalsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("burnupTimeSeries", new BurnupChartDailyTotalsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Daily scope and completed totals for burnup charts.
     */
    public TimeboxReportCgBuilder burnupTimeSeries(BurnupChartDailyTotalsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("burnupTimeSeries", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If the report cannot be generated, information about why.
     */
    public TimeboxReportCgBuilder error(Consumer<TimeboxReportErrorCgBuilder> selection) {
        return $_field("error", new TimeboxReportErrorCgBuilder(), selection);
    }

    /**
     * If the report cannot be generated, information about why.
     */
    public TimeboxReportCgBuilder error(TimeboxReportErrorCgBuilder selection) {
        return $_field("error", selection);
    }

    /**
     * If the report cannot be generated, information about why.
     */
    public TimeboxReportCgBuilder error(Consumer<TimeboxReportErrorCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("error", new TimeboxReportErrorCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If the report cannot be generated, information about why.
     */
    public TimeboxReportCgBuilder error(TimeboxReportErrorCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("error", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the time report stats for the timebox.
     */
    public TimeboxReportCgBuilder stats(Consumer<TimeReportStatsCgBuilder> selection) {
        return $_field("stats", new TimeReportStatsCgBuilder(), selection);
    }

    /**
     * Represents the time report stats for the timebox.
     */
    public TimeboxReportCgBuilder stats(TimeReportStatsCgBuilder selection) {
        return $_field("stats", selection);
    }

    /**
     * Represents the time report stats for the timebox.
     */
    public TimeboxReportCgBuilder stats(Consumer<TimeReportStatsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stats", new TimeReportStatsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the time report stats for the timebox.
     */
    public TimeboxReportCgBuilder stats(TimeReportStatsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stats", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

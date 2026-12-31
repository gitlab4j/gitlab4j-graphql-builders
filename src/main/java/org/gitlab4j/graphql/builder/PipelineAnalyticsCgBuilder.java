package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PipelineAnalyticsCgBuilder extends CgTypeBuilder<PipelineAnalyticsCgBuilder> {

    public PipelineAnalyticsCgBuilder() {
        super("PipelineAnalytics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineAnalyticsCgBuilder $_addAllFields() {
        $_field("monthPipelinesLabels");
        $_field("monthPipelinesSuccessful");
        $_field("monthPipelinesTotals");
        $_field("pipelineTimesLabels");
        $_field("pipelineTimesValues");
        $_field("weekPipelinesLabels");
        $_field("weekPipelinesSuccessful");
        $_field("weekPipelinesTotals");
        $_field("yearPipelinesLabels");
        $_field("yearPipelinesSuccessful");
        $_field("yearPipelinesTotals");
        return this;
    }

    /**
     * Pipeline analytics for the specified filter. Introduced in GitLab 17.5: Status: Experiment.
     */
    public PipelineAnalyticsCgBuilder aggregate(Consumer<PipelineAnalyticsPeriodCgBuilder> selection) {
        return $_field("aggregate", new PipelineAnalyticsPeriodCgBuilder(), selection);
    }

    /**
     * Pipeline analytics for the specified filter. Introduced in GitLab 17.5: Status: Experiment.
     */
    public PipelineAnalyticsCgBuilder aggregate(PipelineAnalyticsPeriodCgBuilder selection) {
        return $_field("aggregate", selection);
    }

    /**
     * Pipeline analytics for the specified filter. Introduced in GitLab 17.5: Status: Experiment.
     */
    public PipelineAnalyticsCgBuilder aggregate(Consumer<PipelineAnalyticsPeriodCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aggregate", new PipelineAnalyticsPeriodCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline analytics for the specified filter. Introduced in GitLab 17.5: Status: Experiment.
     */
    public PipelineAnalyticsCgBuilder aggregate(PipelineAnalyticsPeriodCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aggregate", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Labels for the monthly pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder monthPipelinesLabels() {
        return $_field("monthPipelinesLabels");
    }

    /**
     * Labels for the monthly pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder monthPipelinesLabels(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("monthPipelinesLabels", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total monthly successful pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder monthPipelinesSuccessful() {
        return $_field("monthPipelinesSuccessful");
    }

    /**
     * Total monthly successful pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder monthPipelinesSuccessful(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("monthPipelinesSuccessful", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total monthly pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder monthPipelinesTotals() {
        return $_field("monthPipelinesTotals");
    }

    /**
     * Total monthly pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder monthPipelinesTotals(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("monthPipelinesTotals", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline times labels. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder pipelineTimesLabels() {
        return $_field("pipelineTimesLabels");
    }

    /**
     * Pipeline times labels. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder pipelineTimesLabels(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineTimesLabels", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline times. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder pipelineTimesValues() {
        return $_field("pipelineTimesValues");
    }

    /**
     * Pipeline times. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder pipelineTimesValues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineTimesValues", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline analytics shown over time based on the specified filter. Data is aggregated in UTC, with adaptive resolution: hourly for 7-day windows or less, daily for longer periods. Introduced in GitLab 17.9: Status: Experiment.
     */
    public PipelineAnalyticsCgBuilder timeSeries(Consumer<PipelineAnalyticsPeriodCgBuilder> selection) {
        return $_field("timeSeries", new PipelineAnalyticsPeriodCgBuilder(), selection);
    }

    /**
     * Pipeline analytics shown over time based on the specified filter. Data is aggregated in UTC, with adaptive resolution: hourly for 7-day windows or less, daily for longer periods. Introduced in GitLab 17.9: Status: Experiment.
     */
    public PipelineAnalyticsCgBuilder timeSeries(PipelineAnalyticsPeriodCgBuilder selection) {
        return $_field("timeSeries", selection);
    }

    /**
     * Pipeline analytics shown over time based on the specified filter. Data is aggregated in UTC, with adaptive resolution: hourly for 7-day windows or less, daily for longer periods. Introduced in GitLab 17.9: Status: Experiment.
     */
    public PipelineAnalyticsCgBuilder timeSeries(Consumer<PipelineAnalyticsPeriodCgBuilder> selection, Consumer<TimeSeriesArgs> options) {
        return $_field("timeSeries", new PipelineAnalyticsPeriodCgBuilder(), selection, new TimeSeriesArgs(), options);
    }

    /**
     * Pipeline analytics shown over time based on the specified filter. Data is aggregated in UTC, with adaptive resolution: hourly for 7-day windows or less, daily for longer periods. Introduced in GitLab 17.9: Status: Experiment.
     */
    public PipelineAnalyticsCgBuilder timeSeries(PipelineAnalyticsPeriodCgBuilder selection, Consumer<TimeSeriesArgs> options) {
        return $_field("timeSeries", selection, new TimeSeriesArgs(), options);
    }

    /**
     * Labels for the weekly pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder weekPipelinesLabels() {
        return $_field("weekPipelinesLabels");
    }

    /**
     * Labels for the weekly pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder weekPipelinesLabels(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("weekPipelinesLabels", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total weekly successful pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder weekPipelinesSuccessful() {
        return $_field("weekPipelinesSuccessful");
    }

    /**
     * Total weekly successful pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder weekPipelinesSuccessful(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("weekPipelinesSuccessful", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total weekly pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder weekPipelinesTotals() {
        return $_field("weekPipelinesTotals");
    }

    /**
     * Total weekly pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder weekPipelinesTotals(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("weekPipelinesTotals", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Labels for the yearly pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder yearPipelinesLabels() {
        return $_field("yearPipelinesLabels");
    }

    /**
     * Labels for the yearly pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder yearPipelinesLabels(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("yearPipelinesLabels", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total yearly successful pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder yearPipelinesSuccessful() {
        return $_field("yearPipelinesSuccessful");
    }

    /**
     * Total yearly successful pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder yearPipelinesSuccessful(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("yearPipelinesSuccessful", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total yearly pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder yearPipelinesTotals() {
        return $_field("yearPipelinesTotals");
    }

    /**
     * Total yearly pipeline count. Only available for projects.
     */
    public PipelineAnalyticsCgBuilder yearPipelinesTotals(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("yearPipelinesTotals", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>timeSeries</code>. The required ones are always parameters of the method.
     */
    public static class TimeSeriesArgs extends CgFieldBuilder<TimeSeriesArgs> {

        public TimeSeriesArgs $_addAllArgs() {
            $_arg("period");
            return this;
        }

        /**
         * Periodicity of aggregated data.
         */
        public TimeSeriesArgs period() {
            return $_arg("period");
        }

        /**
         * Periodicity of aggregated data.
         */
        public TimeSeriesArgs period(Consumer<CgArgBuilder> options) {
            return $_arg("period", options);
        }
    }
}

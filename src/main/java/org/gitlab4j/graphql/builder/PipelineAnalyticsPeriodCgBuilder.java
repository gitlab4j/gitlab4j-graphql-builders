package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PipelineAnalyticsPeriodCgBuilder extends CgTypeBuilder<PipelineAnalyticsPeriodCgBuilder> {

    public PipelineAnalyticsPeriodCgBuilder() {
        super("PipelineAnalyticsPeriod");
    }

    /**
     * Pipeline count, optionally filtered by status. Introduced in GitLab 17.5: Status: Experiment.
     */
    public PipelineAnalyticsPeriodCgBuilder count() {
        return $_field("count");
    }

    /**
     * Pipeline count, optionally filtered by status. Introduced in GitLab 17.5: Status: Experiment.
     */
    public PipelineAnalyticsPeriodCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * Pipeline duration statistics. Introduced in GitLab 17.5: Status: Experiment.
     */
    public PipelineAnalyticsPeriodCgBuilder durationStatistics(Consumer<CiDurationStatisticsCgBuilder> selection) {
        return $_field("durationStatistics", new CiDurationStatisticsCgBuilder(), selection);
    }

    /**
     * Pipeline duration statistics. Introduced in GitLab 17.5: Status: Experiment.
     */
    public PipelineAnalyticsPeriodCgBuilder durationStatistics(CiDurationStatisticsCgBuilder selection) {
        return $_field("durationStatistics", selection);
    }

    /**
     * Pipeline duration statistics. Introduced in GitLab 17.5: Status: Experiment.
     */
    public PipelineAnalyticsPeriodCgBuilder durationStatistics(Consumer<CiDurationStatisticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("durationStatistics", new CiDurationStatisticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline duration statistics. Introduced in GitLab 17.5: Status: Experiment.
     */
    public PipelineAnalyticsPeriodCgBuilder durationStatistics(CiDurationStatisticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("durationStatistics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Data point label (UTC time). Introduced in GitLab 17.5: Status: Experiment.
     */
    public PipelineAnalyticsPeriodCgBuilder label() {
        return $_field("label");
    }

    /**
     * Data point label (UTC time). Introduced in GitLab 17.5: Status: Experiment.
     */
    public PipelineAnalyticsPeriodCgBuilder label(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>count</code>. The required ones are always parameters of the method.
     */
    public static class CountArgs extends CgFieldBuilder<CountArgs> {

        public CountArgs $_addAllArgs() {
            $_arg("status");
            return this;
        }

        /**
         * Filter pipeline totals by status. If not specified, totals for all pipeline statuses are returned.
         */
        public CountArgs status() {
            return $_arg("status");
        }

        /**
         * Filter pipeline totals by status. If not specified, totals for all pipeline statuses are returned.
         */
        public CountArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }
    }
}

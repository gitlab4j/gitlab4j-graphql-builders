package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ValueStreamStageSeriesCgBuilder extends CgTypeBuilder<ValueStreamStageSeriesCgBuilder> {

    public ValueStreamStageSeriesCgBuilder() {
        super("ValueStreamStageSeries");
    }

    /**
     * Average duration for each day within the given date range.
     */
    public ValueStreamStageSeriesCgBuilder averageDurations(Consumer<ValueStreamAnalyticsDateMetricCgBuilder> selection) {
        return $_field("averageDurations", new ValueStreamAnalyticsDateMetricCgBuilder(), selection);
    }

    /**
     * Average duration for each day within the given date range.
     */
    public ValueStreamStageSeriesCgBuilder averageDurations(ValueStreamAnalyticsDateMetricCgBuilder selection) {
        return $_field("averageDurations", selection);
    }

    /**
     * Average duration for each day within the given date range.
     */
    public ValueStreamStageSeriesCgBuilder averageDurations(Consumer<ValueStreamAnalyticsDateMetricCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("averageDurations", new ValueStreamAnalyticsDateMetricCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Average duration for each day within the given date range.
     */
    public ValueStreamStageSeriesCgBuilder averageDurations(ValueStreamAnalyticsDateMetricCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("averageDurations", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

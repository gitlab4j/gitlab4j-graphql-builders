package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregated statistics about queueing times for CI jobs
 */
public class QueueingDelayHistoryCgBuilder extends CgTypeBuilder<QueueingDelayHistoryCgBuilder> {

    public QueueingDelayHistoryCgBuilder() {
        super("QueueingDelayHistory");
    }

    /**
     * Time series.
     */
    public QueueingDelayHistoryCgBuilder timeSeries(Consumer<QueueingHistoryTimeSeriesCgBuilder> selection) {
        return $_field("timeSeries", new QueueingHistoryTimeSeriesCgBuilder(), selection);
    }

    /**
     * Time series.
     */
    public QueueingDelayHistoryCgBuilder timeSeries(QueueingHistoryTimeSeriesCgBuilder selection) {
        return $_field("timeSeries", selection);
    }

    /**
     * Time series.
     */
    public QueueingDelayHistoryCgBuilder timeSeries(Consumer<QueueingHistoryTimeSeriesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeSeries", new QueueingHistoryTimeSeriesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time series.
     */
    public QueueingDelayHistoryCgBuilder timeSeries(QueueingHistoryTimeSeriesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeSeries", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

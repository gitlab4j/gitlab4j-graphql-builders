package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ValueStreamAnalyticsCgBuilder extends CgTypeBuilder<ValueStreamAnalyticsCgBuilder> {

    public ValueStreamAnalyticsCgBuilder() {
        super("ValueStreamAnalytics");
    }

    /**
     * Shows information about background data collection and aggregation.
     */
    public ValueStreamAnalyticsCgBuilder aggregationStatus(Consumer<AggregationStatusCgBuilder> selection) {
        return $_field("aggregationStatus", new AggregationStatusCgBuilder(), selection);
    }

    /**
     * Shows information about background data collection and aggregation.
     */
    public ValueStreamAnalyticsCgBuilder aggregationStatus(AggregationStatusCgBuilder selection) {
        return $_field("aggregationStatus", selection);
    }

    /**
     * Shows information about background data collection and aggregation.
     */
    public ValueStreamAnalyticsCgBuilder aggregationStatus(Consumer<AggregationStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aggregationStatus", new AggregationStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Shows information about background data collection and aggregation.
     */
    public ValueStreamAnalyticsCgBuilder aggregationStatus(AggregationStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aggregationStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

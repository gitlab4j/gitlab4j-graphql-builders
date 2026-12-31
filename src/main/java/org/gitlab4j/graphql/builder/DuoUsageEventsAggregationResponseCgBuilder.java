package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response for `DuoUsageEvents` aggregation engine
 */
public class DuoUsageEventsAggregationResponseCgBuilder extends CgTypeBuilder<DuoUsageEventsAggregationResponseCgBuilder> {

    public DuoUsageEventsAggregationResponseCgBuilder() {
        super("DuoUsageEventsAggregationResponse");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoUsageEventsAggregationResponseCgBuilder $_addAllFields() {
        $_field("featuresCount");
        $_field("previousPeriodUsersCount");
        $_field("returningUsersCount");
        $_field("totalCount");
        $_field("usersCount");
        return this;
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DuoUsageEventsAggregationResponseCgBuilder dimensions(Consumer<DuoUsageEventsAggregationResponseDimensionsCgBuilder> selection) {
        return $_field("dimensions", new DuoUsageEventsAggregationResponseDimensionsCgBuilder(), selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DuoUsageEventsAggregationResponseCgBuilder dimensions(DuoUsageEventsAggregationResponseDimensionsCgBuilder selection) {
        return $_field("dimensions", selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DuoUsageEventsAggregationResponseCgBuilder dimensions(Consumer<DuoUsageEventsAggregationResponseDimensionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", new DuoUsageEventsAggregationResponseDimensionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DuoUsageEventsAggregationResponseCgBuilder dimensions(DuoUsageEventsAggregationResponseDimensionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique features
     */
    public DuoUsageEventsAggregationResponseCgBuilder featuresCount() {
        return $_field("featuresCount");
    }

    /**
     * Number of unique features
     */
    public DuoUsageEventsAggregationResponseCgBuilder featuresCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("featuresCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique users in the previous period
     */
    public DuoUsageEventsAggregationResponseCgBuilder previousPeriodUsersCount() {
        return $_field("previousPeriodUsersCount");
    }

    /**
     * Number of unique users in the previous period
     */
    public DuoUsageEventsAggregationResponseCgBuilder previousPeriodUsersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("previousPeriodUsersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of users who also used this feature in the previous period
     */
    public DuoUsageEventsAggregationResponseCgBuilder returningUsersCount() {
        return $_field("returningUsersCount");
    }

    /**
     * Number of users who also used this feature in the previous period
     */
    public DuoUsageEventsAggregationResponseCgBuilder returningUsersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("returningUsersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of events, optionally filtered by event name
     */
    public DuoUsageEventsAggregationResponseCgBuilder totalCount() {
        return $_field("totalCount");
    }

    /**
     * Total number of events, optionally filtered by event name
     */
    public DuoUsageEventsAggregationResponseCgBuilder totalCount(Consumer<TotalCountArgs> options) {
        return $_field("totalCount", new TotalCountArgs(), options);
    }

    /**
     * Number of unique users
     */
    public DuoUsageEventsAggregationResponseCgBuilder usersCount() {
        return $_field("usersCount");
    }

    /**
     * Number of unique users
     */
    public DuoUsageEventsAggregationResponseCgBuilder usersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>totalCount</code>. The required ones are always parameters of the method.
     */
    public static class TotalCountArgs extends CgFieldBuilder<TotalCountArgs> {

        public TotalCountArgs $_addAllArgs() {
            $_arg("event");
            return this;
        }

        /**
         * Only count the given events.
         */
        public TotalCountArgs event() {
            return $_arg("event");
        }

        /**
         * Only count the given events.
         */
        public TotalCountArgs event(Consumer<CgArgBuilder> options) {
            return $_arg("event", options);
        }
    }
}

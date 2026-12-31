package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregation scope for `DuoUsageEvents`. Apply ordering and pagination on the aggregation.
 */
public class DuoUsageEventsAggregationScopeCgBuilder extends CgTypeBuilder<DuoUsageEventsAggregationScopeCgBuilder> {

    public DuoUsageEventsAggregationScopeCgBuilder() {
        super("DuoUsageEventsAggregationScope");
    }

    /**
     * Aggregated data.
     */
    public DuoUsageEventsAggregationScopeCgBuilder aggregated(Consumer<DuoUsageEventsAggregationResponseConnectionCgBuilder> selection) {
        return $_field("aggregated", new DuoUsageEventsAggregationResponseConnectionCgBuilder(), selection);
    }

    /**
     * Aggregated data.
     */
    public DuoUsageEventsAggregationScopeCgBuilder aggregated(DuoUsageEventsAggregationResponseConnectionCgBuilder selection) {
        return $_field("aggregated", selection);
    }

    /**
     * Aggregated data.
     */
    public DuoUsageEventsAggregationScopeCgBuilder aggregated(Consumer<DuoUsageEventsAggregationResponseConnectionCgBuilder> selection, Consumer<AggregatedArgs> options) {
        return $_field("aggregated", new DuoUsageEventsAggregationResponseConnectionCgBuilder(), selection, new AggregatedArgs(), options);
    }

    /**
     * Aggregated data.
     */
    public DuoUsageEventsAggregationScopeCgBuilder aggregated(DuoUsageEventsAggregationResponseConnectionCgBuilder selection, Consumer<AggregatedArgs> options) {
        return $_field("aggregated", selection, new AggregatedArgs(), options);
    }

    /**
     * Arguments of <code>aggregated</code>. The required ones are always parameters of the method.
     */
    public static class AggregatedArgs extends CgFieldBuilder<AggregatedArgs> {

        public AggregatedArgs $_addAllArgs() {
            $_arg("orderBy");
            $_arg("featuresCountFrom");
            $_arg("featuresCountTo");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Sorting order list for the aggregated data.
         */
        public AggregatedArgs orderBy() {
            return $_arg("orderBy");
        }

        /**
         * Sorting order list for the aggregated data.
         */
        public AggregatedArgs orderBy(Consumer<AggregationOrderCgBuilder> selection) {
            return $_arg("orderBy", new AggregationOrderCgBuilder(), selection);
        }

        /**
         * Sorting order list for the aggregated data.
         */
        public AggregatedArgs orderBy(Consumer<AggregationOrderCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("orderBy", new AggregationOrderCgBuilder(), selection, options);
        }

        /**
         * Filter by the number of unique features The `features_count` metric must also be requested when using this filter. Start of the range.
         */
        public AggregatedArgs featuresCountFrom() {
            return $_arg("featuresCountFrom");
        }

        /**
         * Filter by the number of unique features The `features_count` metric must also be requested when using this filter. Start of the range.
         */
        public AggregatedArgs featuresCountFrom(Consumer<CgArgBuilder> options) {
            return $_arg("featuresCountFrom", options);
        }

        /**
         * Filter by the number of unique features The `features_count` metric must also be requested when using this filter. End of the range.
         */
        public AggregatedArgs featuresCountTo() {
            return $_arg("featuresCountTo");
        }

        /**
         * Filter by the number of unique features The `features_count` metric must also be requested when using this filter. End of the range.
         */
        public AggregatedArgs featuresCountTo(Consumer<CgArgBuilder> options) {
            return $_arg("featuresCountTo", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AggregatedArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AggregatedArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AggregatedArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AggregatedArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AggregatedArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AggregatedArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AggregatedArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AggregatedArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

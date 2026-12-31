package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregation scope for `DuoCodeSuggestions`. Apply ordering and pagination on the aggregation.
 */
public class DuoCodeSuggestionsAggregationScopeCgBuilder extends CgTypeBuilder<DuoCodeSuggestionsAggregationScopeCgBuilder> {

    public DuoCodeSuggestionsAggregationScopeCgBuilder() {
        super("DuoCodeSuggestionsAggregationScope");
    }

    /**
     * Aggregated data.
     */
    public DuoCodeSuggestionsAggregationScopeCgBuilder aggregated(Consumer<DuoCodeSuggestionsAggregationResponseConnectionCgBuilder> selection) {
        return $_field("aggregated", new DuoCodeSuggestionsAggregationResponseConnectionCgBuilder(), selection);
    }

    /**
     * Aggregated data.
     */
    public DuoCodeSuggestionsAggregationScopeCgBuilder aggregated(DuoCodeSuggestionsAggregationResponseConnectionCgBuilder selection) {
        return $_field("aggregated", selection);
    }

    /**
     * Aggregated data.
     */
    public DuoCodeSuggestionsAggregationScopeCgBuilder aggregated(Consumer<DuoCodeSuggestionsAggregationResponseConnectionCgBuilder> selection, Consumer<AggregatedArgs> options) {
        return $_field("aggregated", new DuoCodeSuggestionsAggregationResponseConnectionCgBuilder(), selection, new AggregatedArgs(), options);
    }

    /**
     * Aggregated data.
     */
    public DuoCodeSuggestionsAggregationScopeCgBuilder aggregated(DuoCodeSuggestionsAggregationResponseConnectionCgBuilder selection, Consumer<AggregatedArgs> options) {
        return $_field("aggregated", selection, new AggregatedArgs(), options);
    }

    /**
     * Arguments of <code>aggregated</code>. The required ones are always parameters of the method.
     */
    public static class AggregatedArgs extends CgFieldBuilder<AggregatedArgs> {

        public AggregatedArgs $_addAllArgs() {
            $_arg("orderBy");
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

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response dimensions for `DuoCodeSuggestions` aggregation engine
 */
public class DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder extends CgTypeBuilder<DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder> {

    public DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder() {
        super("DuoCodeSuggestionsAggregationResponseDimensions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder $_addAllFields() {
        $_field("ideName");
        $_field("language");
        $_field("timestamp");
        return this;
    }

    /**
     * IDE name
     */
    public DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder ideName() {
        return $_field("ideName");
    }

    /**
     * IDE name
     */
    public DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder ideName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ideName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Programming language
     */
    public DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder language() {
        return $_field("language");
    }

    /**
     * Programming language
     */
    public DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder language(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("language", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Suggestion date
     */
    public DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder timestamp() {
        return $_field("timestamp");
    }

    /**
     * Suggestion date
     */
    public DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder timestamp(Consumer<TimestampArgs> options) {
        return $_field("timestamp", new TimestampArgs(), options);
    }

    /**
     * User
     */
    public DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User
     */
    public DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User
     */
    public DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User
     */
    public DuoCodeSuggestionsAggregationResponseDimensionsCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>timestamp</code>. The required ones are always parameters of the method.
     */
    public static class TimestampArgs extends CgFieldBuilder<TimestampArgs> {

        public TimestampArgs $_addAllArgs() {
            $_arg("granularity");
            $_arg("origin");
            return this;
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public TimestampArgs granularity() {
            return $_arg("granularity");
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public TimestampArgs granularity(Consumer<CgArgBuilder> options) {
            return $_arg("granularity", options);
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public TimestampArgs origin() {
            return $_arg("origin");
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public TimestampArgs origin(Consumer<CgArgBuilder> options) {
            return $_arg("origin", options);
        }
    }
}

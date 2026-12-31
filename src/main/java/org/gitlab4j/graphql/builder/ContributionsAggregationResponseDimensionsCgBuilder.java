package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response dimensions for `Contributions` aggregation engine
 */
public class ContributionsAggregationResponseDimensionsCgBuilder extends CgTypeBuilder<ContributionsAggregationResponseDimensionsCgBuilder> {

    public ContributionsAggregationResponseDimensionsCgBuilder() {
        super("ContributionsAggregationResponseDimensions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContributionsAggregationResponseDimensionsCgBuilder $_addAllFields() {
        $_field("createdAt");
        return this;
    }

    /**
     * Contribution author
     */
    public ContributionsAggregationResponseDimensionsCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Contribution author
     */
    public ContributionsAggregationResponseDimensionsCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Contribution author
     */
    public ContributionsAggregationResponseDimensionsCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Contribution author
     */
    public ContributionsAggregationResponseDimensionsCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Contribution date
     */
    public ContributionsAggregationResponseDimensionsCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Contribution date
     */
    public ContributionsAggregationResponseDimensionsCgBuilder createdAt(Consumer<CreatedAtArgs> options) {
        return $_field("createdAt", new CreatedAtArgs(), options);
    }

    /**
     * Arguments of <code>createdAt</code>. The required ones are always parameters of the method.
     */
    public static class CreatedAtArgs extends CgFieldBuilder<CreatedAtArgs> {

        public CreatedAtArgs $_addAllArgs() {
            $_arg("granularity");
            $_arg("origin");
            return this;
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public CreatedAtArgs granularity() {
            return $_arg("granularity");
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public CreatedAtArgs granularity(Consumer<CgArgBuilder> options) {
            return $_arg("granularity", options);
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public CreatedAtArgs origin() {
            return $_arg("origin");
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public CreatedAtArgs origin(Consumer<CgArgBuilder> options) {
            return $_arg("origin", options);
        }
    }
}

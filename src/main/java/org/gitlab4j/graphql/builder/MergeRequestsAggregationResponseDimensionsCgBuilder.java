package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response dimensions for `MergeRequests` aggregation engine
 */
public class MergeRequestsAggregationResponseDimensionsCgBuilder extends CgTypeBuilder<MergeRequestsAggregationResponseDimensionsCgBuilder> {

    public MergeRequestsAggregationResponseDimensionsCgBuilder() {
        super("MergeRequestsAggregationResponseDimensions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("createdByDuo");
        $_field("metricMergedAt");
        $_field("stateId");
        $_field("targetBranch");
        return this;
    }

    /**
     * Merge request author
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Merge request author
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Merge request author
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request author
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request creation date
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Merge request creation date
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder createdAt(Consumer<CreatedAtArgs> options) {
        return $_field("createdAt", new CreatedAtArgs(), options);
    }

    /**
     * Whether the merge request was created by a GitLab Duo session
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder createdByDuo() {
        return $_field("createdByDuo");
    }

    /**
     * Whether the merge request was created by a GitLab Duo session
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder createdByDuo(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdByDuo", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request merge date
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder metricMergedAt() {
        return $_field("metricMergedAt");
    }

    /**
     * Merge request merge date
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder metricMergedAt(Consumer<MetricMergedAtArgs> options) {
        return $_field("metricMergedAt", new MetricMergedAtArgs(), options);
    }

    /**
     * Merge request state
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder stateId() {
        return $_field("stateId");
    }

    /**
     * Merge request state
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder stateId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stateId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target branch of the merge request
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder targetBranch() {
        return $_field("targetBranch");
    }

    /**
     * Target branch of the merge request
     */
    public MergeRequestsAggregationResponseDimensionsCgBuilder targetBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetBranch", new CgFieldBuilder.WithoutArgs(), options);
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

    /**
     * Arguments of <code>metricMergedAt</code>. The required ones are always parameters of the method.
     */
    public static class MetricMergedAtArgs extends CgFieldBuilder<MetricMergedAtArgs> {

        public MetricMergedAtArgs $_addAllArgs() {
            $_arg("granularity");
            $_arg("origin");
            return this;
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public MetricMergedAtArgs granularity() {
            return $_arg("granularity");
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public MetricMergedAtArgs granularity(Consumer<CgArgBuilder> options) {
            return $_arg("granularity", options);
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public MetricMergedAtArgs origin() {
            return $_arg("origin");
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public MetricMergedAtArgs origin(Consumer<CgArgBuilder> options) {
            return $_arg("origin", options);
        }
    }
}

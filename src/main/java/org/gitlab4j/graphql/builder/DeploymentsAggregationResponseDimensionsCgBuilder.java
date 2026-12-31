package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response dimensions for `Deployments` aggregation engine
 */
public class DeploymentsAggregationResponseDimensionsCgBuilder extends CgTypeBuilder<DeploymentsAggregationResponseDimensionsCgBuilder> {

    public DeploymentsAggregationResponseDimensionsCgBuilder() {
        super("DeploymentsAggregationResponseDimensions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("finishedAt");
        $_field("ref");
        $_field("status");
        return this;
    }

    /**
     * Deployment creation date
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Deployment creation date
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder createdAt(Consumer<CreatedAtArgs> options) {
        return $_field("createdAt", new CreatedAtArgs(), options);
    }

    /**
     * Environment ID
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder environment(Consumer<EnvironmentCgBuilder> selection) {
        return $_field("environment", new EnvironmentCgBuilder(), selection);
    }

    /**
     * Environment ID
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder environment(EnvironmentCgBuilder selection) {
        return $_field("environment", selection);
    }

    /**
     * Environment ID
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder environment(Consumer<EnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new EnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment ID
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder environment(EnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deployment finish date
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder finishedAt() {
        return $_field("finishedAt");
    }

    /**
     * Deployment finish date
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder finishedAt(Consumer<FinishedAtArgs> options) {
        return $_field("finishedAt", new FinishedAtArgs(), options);
    }

    /**
     * Deployment ref
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder ref() {
        return $_field("ref");
    }

    /**
     * Deployment ref
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder ref(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ref", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deployment status
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder status() {
        return $_field("status");
    }

    /**
     * Deployment status
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the deployment. Returns `null` if there is no recorded creator, or if that user has been deleted
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who created the deployment. Returns `null` if there is no recorded creator, or if that user has been deleted
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User who created the deployment. Returns `null` if there is no recorded creator, or if that user has been deleted
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the deployment. Returns `null` if there is no recorded creator, or if that user has been deleted
     */
    public DeploymentsAggregationResponseDimensionsCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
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
     * Arguments of <code>finishedAt</code>. The required ones are always parameters of the method.
     */
    public static class FinishedAtArgs extends CgFieldBuilder<FinishedAtArgs> {

        public FinishedAtArgs $_addAllArgs() {
            $_arg("granularity");
            $_arg("origin");
            return this;
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public FinishedAtArgs granularity() {
            return $_arg("granularity");
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public FinishedAtArgs granularity(Consumer<CgArgBuilder> options) {
            return $_arg("granularity", options);
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public FinishedAtArgs origin() {
            return $_arg("origin");
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public FinishedAtArgs origin(Consumer<CgArgBuilder> options) {
            return $_arg("origin", options);
        }
    }
}

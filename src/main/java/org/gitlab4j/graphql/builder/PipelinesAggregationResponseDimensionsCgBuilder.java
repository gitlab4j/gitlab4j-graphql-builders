package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response dimensions for `Pipelines` aggregation engine
 */
public class PipelinesAggregationResponseDimensionsCgBuilder extends CgTypeBuilder<PipelinesAggregationResponseDimensionsCgBuilder> {

    public PipelinesAggregationResponseDimensionsCgBuilder() {
        super("PipelinesAggregationResponseDimensions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelinesAggregationResponseDimensionsCgBuilder $_addAllFields() {
        $_field("finishedAt");
        $_field("ref");
        $_field("source");
        $_field("startedAt");
        $_field("status");
        return this;
    }

    /**
     * Pipeline finish date
     */
    public PipelinesAggregationResponseDimensionsCgBuilder finishedAt() {
        return $_field("finishedAt");
    }

    /**
     * Pipeline finish date
     */
    public PipelinesAggregationResponseDimensionsCgBuilder finishedAt(Consumer<FinishedAtArgs> options) {
        return $_field("finishedAt", new FinishedAtArgs(), options);
    }

    /**
     * Project
     */
    public PipelinesAggregationResponseDimensionsCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project
     */
    public PipelinesAggregationResponseDimensionsCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project
     */
    public PipelinesAggregationResponseDimensionsCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project
     */
    public PipelinesAggregationResponseDimensionsCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline ref
     */
    public PipelinesAggregationResponseDimensionsCgBuilder ref() {
        return $_field("ref");
    }

    /**
     * Pipeline ref
     */
    public PipelinesAggregationResponseDimensionsCgBuilder ref(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ref", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline source
     */
    public PipelinesAggregationResponseDimensionsCgBuilder source() {
        return $_field("source");
    }

    /**
     * Pipeline source
     */
    public PipelinesAggregationResponseDimensionsCgBuilder source(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline start date
     */
    public PipelinesAggregationResponseDimensionsCgBuilder startedAt() {
        return $_field("startedAt");
    }

    /**
     * Pipeline start date
     */
    public PipelinesAggregationResponseDimensionsCgBuilder startedAt(Consumer<StartedAtArgs> options) {
        return $_field("startedAt", new StartedAtArgs(), options);
    }

    /**
     * Pipeline status
     */
    public PipelinesAggregationResponseDimensionsCgBuilder status() {
        return $_field("status");
    }

    /**
     * Pipeline status
     */
    public PipelinesAggregationResponseDimensionsCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who triggered the pipeline
     */
    public PipelinesAggregationResponseDimensionsCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who triggered the pipeline
     */
    public PipelinesAggregationResponseDimensionsCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User who triggered the pipeline
     */
    public PipelinesAggregationResponseDimensionsCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who triggered the pipeline
     */
    public PipelinesAggregationResponseDimensionsCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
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

    /**
     * Arguments of <code>startedAt</code>. The required ones are always parameters of the method.
     */
    public static class StartedAtArgs extends CgFieldBuilder<StartedAtArgs> {

        public StartedAtArgs $_addAllArgs() {
            $_arg("granularity");
            $_arg("origin");
            return this;
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public StartedAtArgs granularity() {
            return $_arg("granularity");
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public StartedAtArgs granularity(Consumer<CgArgBuilder> options) {
            return $_arg("granularity", options);
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public StartedAtArgs origin() {
            return $_arg("origin");
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public StartedAtArgs origin(Consumer<CgArgBuilder> options) {
            return $_arg("origin", options);
        }
    }
}

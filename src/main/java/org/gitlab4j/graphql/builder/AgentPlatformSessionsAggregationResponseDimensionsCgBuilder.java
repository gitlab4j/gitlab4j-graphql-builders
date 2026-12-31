package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response dimensions for `AgentPlatformSessions` aggregation engine
 */
public class AgentPlatformSessionsAggregationResponseDimensionsCgBuilder extends CgTypeBuilder<AgentPlatformSessionsAggregationResponseDimensionsCgBuilder> {

    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder() {
        super("AgentPlatformSessionsAggregationResponseDimensions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder $_addAllFields() {
        $_field("createdEventAt");
        $_field("flowType");
        return this;
    }

    /**
     * Session creation date
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder createdEventAt() {
        return $_field("createdEventAt");
    }

    /**
     * Session creation date
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder createdEventAt(Consumer<CreatedEventAtArgs> options) {
        return $_field("createdEventAt", new CreatedEventAtArgs(), options);
    }

    /**
     * Type of session
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder flowType() {
        return $_field("flowType");
    }

    /**
     * Type of session
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder flowType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the session ran in
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the session ran in
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the session ran in
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the session ran in
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Session owner
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * Session owner
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * Session owner
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Session owner
     */
    public AgentPlatformSessionsAggregationResponseDimensionsCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>createdEventAt</code>. The required ones are always parameters of the method.
     */
    public static class CreatedEventAtArgs extends CgFieldBuilder<CreatedEventAtArgs> {

        public CreatedEventAtArgs $_addAllArgs() {
            $_arg("granularity");
            $_arg("origin");
            return this;
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public CreatedEventAtArgs granularity() {
            return $_arg("granularity");
        }

        /**
         * Date granularity: daily, weekly, monthly, or a fixed number of days between 1d and 399d (for example 30d)
         */
        public CreatedEventAtArgs granularity(Consumer<CgArgBuilder> options) {
            return $_arg("granularity", options);
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public CreatedEventAtArgs origin() {
            return $_arg("origin");
        }

        /**
         * Anchor for fixed-day granularities: buckets start at this timestamp and repeat every N days. Only valid with a fixed-day granularity
         */
        public CreatedEventAtArgs origin(Consumer<CgArgBuilder> options) {
            return $_arg("origin", options);
        }
    }
}

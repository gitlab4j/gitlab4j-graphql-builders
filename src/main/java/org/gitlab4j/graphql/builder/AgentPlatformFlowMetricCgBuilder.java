package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Agent platform aggregated metrics by flow type
 */
public class AgentPlatformFlowMetricCgBuilder extends CgTypeBuilder<AgentPlatformFlowMetricCgBuilder> {

    public AgentPlatformFlowMetricCgBuilder() {
        super("AgentPlatformFlowMetric");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AgentPlatformFlowMetricCgBuilder $_addAllFields() {
        $_field("completionRate");
        $_field("flowType");
        $_field("medianExecutionTime");
        $_field("sessionsCount");
        $_field("usersCount");
        return this;
    }

    /**
     * Completion rate as a percentage.
     */
    public AgentPlatformFlowMetricCgBuilder completionRate() {
        return $_field("completionRate");
    }

    /**
     * Completion rate as a percentage.
     */
    public AgentPlatformFlowMetricCgBuilder completionRate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("completionRate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the flow.
     */
    public AgentPlatformFlowMetricCgBuilder flowType() {
        return $_field("flowType");
    }

    /**
     * Type of the flow.
     */
    public AgentPlatformFlowMetricCgBuilder flowType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Median flow execution time in seconds.
     */
    public AgentPlatformFlowMetricCgBuilder medianExecutionTime() {
        return $_field("medianExecutionTime");
    }

    /**
     * Median flow execution time in seconds.
     */
    public AgentPlatformFlowMetricCgBuilder medianExecutionTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("medianExecutionTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of sessions, equivalent to the count of the<br>
     *             `agent_platform_session_created` event.
     */
    public AgentPlatformFlowMetricCgBuilder sessionsCount() {
        return $_field("sessionsCount");
    }

    /**
     * Total number of sessions, equivalent to the count of the<br>
     *             `agent_platform_session_created` event.
     */
    public AgentPlatformFlowMetricCgBuilder sessionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of unique users.
     */
    public AgentPlatformFlowMetricCgBuilder usersCount() {
        return $_field("usersCount");
    }

    /**
     * Number of unique users.
     */
    public AgentPlatformFlowMetricCgBuilder usersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usersCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

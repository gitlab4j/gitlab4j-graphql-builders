package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Aggregated AI governance dashboard metrics.
 */
public class AiGovernanceMetricsCgBuilder extends CgTypeBuilder<AiGovernanceMetricsCgBuilder> {

    public AiGovernanceMetricsCgBuilder() {
        super("AiGovernanceMetrics");
    }

    /**
     * Distinct AI agent instances with sessions in the timeframe. Chat conversations are not counted.
     */
    public AiGovernanceMetricsCgBuilder agents(Consumer<AiGovernanceKpiCgBuilder> selection) {
        return $_field("agents", new AiGovernanceKpiCgBuilder(), selection);
    }

    /**
     * Distinct AI agent instances with sessions in the timeframe. Chat conversations are not counted.
     */
    public AiGovernanceMetricsCgBuilder agents(AiGovernanceKpiCgBuilder selection) {
        return $_field("agents", selection);
    }

    /**
     * Distinct AI agent instances with sessions in the timeframe. Chat conversations are not counted.
     */
    public AiGovernanceMetricsCgBuilder agents(Consumer<AiGovernanceKpiCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agents", new AiGovernanceKpiCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Distinct AI agent instances with sessions in the timeframe. Chat conversations are not counted.
     */
    public AiGovernanceMetricsCgBuilder agents(AiGovernanceKpiCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agents", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Registered external (Connected) agents by type, ordered by registered machines. Empty when `agentClass` is `INTERNAL_DAP`.
     */
    public AiGovernanceMetricsCgBuilder connectedAgents(Consumer<AiGovernanceConnectedAgentCgBuilder> selection) {
        return $_field("connectedAgents", new AiGovernanceConnectedAgentCgBuilder(), selection);
    }

    /**
     * Registered external (Connected) agents by type, ordered by registered machines. Empty when `agentClass` is `INTERNAL_DAP`.
     */
    public AiGovernanceMetricsCgBuilder connectedAgents(AiGovernanceConnectedAgentCgBuilder selection) {
        return $_field("connectedAgents", selection);
    }

    /**
     * Registered external (Connected) agents by type, ordered by registered machines. Empty when `agentClass` is `INTERNAL_DAP`.
     */
    public AiGovernanceMetricsCgBuilder connectedAgents(Consumer<AiGovernanceConnectedAgentCgBuilder> selection, Consumer<ConnectedAgentsArgs> options) {
        return $_field("connectedAgents", new AiGovernanceConnectedAgentCgBuilder(), selection, new ConnectedAgentsArgs(), options);
    }

    /**
     * Registered external (Connected) agents by type, ordered by registered machines. Empty when `agentClass` is `INTERNAL_DAP`.
     */
    public AiGovernanceMetricsCgBuilder connectedAgents(AiGovernanceConnectedAgentCgBuilder selection, Consumer<ConnectedAgentsArgs> options) {
        return $_field("connectedAgents", selection, new ConnectedAgentsArgs(), options);
    }

    /**
     * Sessions and distinct developers in the timeframe, split by agent or flow type. Empty when ClickHouse is not enabled for analytics. Returns null when the `ai_governance_dashboard_charts` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiGovernanceMetricsCgBuilder sessionDistribution(Consumer<AiGovernanceSessionDistributionCgBuilder> selection) {
        return $_field("sessionDistribution", new AiGovernanceSessionDistributionCgBuilder(), selection);
    }

    /**
     * Sessions and distinct developers in the timeframe, split by agent or flow type. Empty when ClickHouse is not enabled for analytics. Returns null when the `ai_governance_dashboard_charts` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiGovernanceMetricsCgBuilder sessionDistribution(AiGovernanceSessionDistributionCgBuilder selection) {
        return $_field("sessionDistribution", selection);
    }

    /**
     * Sessions and distinct developers in the timeframe, split by agent or flow type. Empty when ClickHouse is not enabled for analytics. Returns null when the `ai_governance_dashboard_charts` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiGovernanceMetricsCgBuilder sessionDistribution(Consumer<AiGovernanceSessionDistributionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessionDistribution", new AiGovernanceSessionDistributionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sessions and distinct developers in the timeframe, split by agent or flow type. Empty when ClickHouse is not enabled for analytics. Returns null when the `ai_governance_dashboard_charts` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiGovernanceMetricsCgBuilder sessionDistribution(AiGovernanceSessionDistributionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessionDistribution", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI sessions in the timeframe, including Duo Chat conversations.
     */
    public AiGovernanceMetricsCgBuilder sessions(Consumer<AiGovernanceKpiCgBuilder> selection) {
        return $_field("sessions", new AiGovernanceKpiCgBuilder(), selection);
    }

    /**
     * AI sessions in the timeframe, including Duo Chat conversations.
     */
    public AiGovernanceMetricsCgBuilder sessions(AiGovernanceKpiCgBuilder selection) {
        return $_field("sessions", selection);
    }

    /**
     * AI sessions in the timeframe, including Duo Chat conversations.
     */
    public AiGovernanceMetricsCgBuilder sessions(Consumer<AiGovernanceKpiCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessions", new AiGovernanceKpiCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI sessions in the timeframe, including Duo Chat conversations.
     */
    public AiGovernanceMetricsCgBuilder sessions(AiGovernanceKpiCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tools invoked by AI agents in the timeframe. Counts every invocation, not distinct tools. Returns null when the `ai_governance_tool_calls` feature flag is disabled or when ClickHouse is not enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiGovernanceMetricsCgBuilder toolCalls(Consumer<AiGovernanceKpiCgBuilder> selection) {
        return $_field("toolCalls", new AiGovernanceKpiCgBuilder(), selection);
    }

    /**
     * Tools invoked by AI agents in the timeframe. Counts every invocation, not distinct tools. Returns null when the `ai_governance_tool_calls` feature flag is disabled or when ClickHouse is not enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiGovernanceMetricsCgBuilder toolCalls(AiGovernanceKpiCgBuilder selection) {
        return $_field("toolCalls", selection);
    }

    /**
     * Tools invoked by AI agents in the timeframe. Counts every invocation, not distinct tools. Returns null when the `ai_governance_tool_calls` feature flag is disabled or when ClickHouse is not enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiGovernanceMetricsCgBuilder toolCalls(Consumer<AiGovernanceKpiCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolCalls", new AiGovernanceKpiCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tools invoked by AI agents in the timeframe. Counts every invocation, not distinct tools. Returns null when the `ai_governance_tool_calls` feature flag is disabled or when ClickHouse is not enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiGovernanceMetricsCgBuilder toolCalls(AiGovernanceKpiCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolCalls", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Projects with the most AI sessions in the timeframe, ordered by session count. Sessions attached to a namespace rather than a project are not counted.
     */
    public AiGovernanceMetricsCgBuilder topProjects(Consumer<AiGovernanceProjectActivityCgBuilder> selection) {
        return $_field("topProjects", new AiGovernanceProjectActivityCgBuilder(), selection);
    }

    /**
     * Projects with the most AI sessions in the timeframe, ordered by session count. Sessions attached to a namespace rather than a project are not counted.
     */
    public AiGovernanceMetricsCgBuilder topProjects(AiGovernanceProjectActivityCgBuilder selection) {
        return $_field("topProjects", selection);
    }

    /**
     * Projects with the most AI sessions in the timeframe, ordered by session count. Sessions attached to a namespace rather than a project are not counted.
     */
    public AiGovernanceMetricsCgBuilder topProjects(Consumer<AiGovernanceProjectActivityCgBuilder> selection, Consumer<TopProjectsArgs> options) {
        return $_field("topProjects", new AiGovernanceProjectActivityCgBuilder(), selection, new TopProjectsArgs(), options);
    }

    /**
     * Projects with the most AI sessions in the timeframe, ordered by session count. Sessions attached to a namespace rather than a project are not counted.
     */
    public AiGovernanceMetricsCgBuilder topProjects(AiGovernanceProjectActivityCgBuilder selection, Consumer<TopProjectsArgs> options) {
        return $_field("topProjects", selection, new TopProjectsArgs(), options);
    }

    /**
     * Users with the most AI sessions in the timeframe, ordered by session count.
     */
    public AiGovernanceMetricsCgBuilder topUsers(Consumer<AiGovernanceUserActivityCgBuilder> selection) {
        return $_field("topUsers", new AiGovernanceUserActivityCgBuilder(), selection);
    }

    /**
     * Users with the most AI sessions in the timeframe, ordered by session count.
     */
    public AiGovernanceMetricsCgBuilder topUsers(AiGovernanceUserActivityCgBuilder selection) {
        return $_field("topUsers", selection);
    }

    /**
     * Users with the most AI sessions in the timeframe, ordered by session count.
     */
    public AiGovernanceMetricsCgBuilder topUsers(Consumer<AiGovernanceUserActivityCgBuilder> selection, Consumer<TopUsersArgs> options) {
        return $_field("topUsers", new AiGovernanceUserActivityCgBuilder(), selection, new TopUsersArgs(), options);
    }

    /**
     * Users with the most AI sessions in the timeframe, ordered by session count.
     */
    public AiGovernanceMetricsCgBuilder topUsers(AiGovernanceUserActivityCgBuilder selection, Consumer<TopUsersArgs> options) {
        return $_field("topUsers", selection, new TopUsersArgs(), options);
    }

    /**
     * Arguments of <code>connectedAgents</code>. The required ones are always parameters of the method.
     */
    public static class ConnectedAgentsArgs extends CgFieldBuilder<ConnectedAgentsArgs> {

        public ConnectedAgentsArgs $_addAllArgs() {
            $_arg("limit");
            return this;
        }

        /**
         * Number of agent types to return. Defaults to 5, maximum 20.
         */
        public ConnectedAgentsArgs limit() {
            return $_arg("limit");
        }

        /**
         * Number of agent types to return. Defaults to 5, maximum 20.
         */
        public ConnectedAgentsArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }

    /**
     * Arguments of <code>topProjects</code>. The required ones are always parameters of the method.
     */
    public static class TopProjectsArgs extends CgFieldBuilder<TopProjectsArgs> {

        public TopProjectsArgs $_addAllArgs() {
            $_arg("limit");
            return this;
        }

        /**
         * Number of projects to return. Defaults to 5, maximum 20.
         */
        public TopProjectsArgs limit() {
            return $_arg("limit");
        }

        /**
         * Number of projects to return. Defaults to 5, maximum 20.
         */
        public TopProjectsArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }

    /**
     * Arguments of <code>topUsers</code>. The required ones are always parameters of the method.
     */
    public static class TopUsersArgs extends CgFieldBuilder<TopUsersArgs> {

        public TopUsersArgs $_addAllArgs() {
            $_arg("limit");
            return this;
        }

        /**
         * Number of users to return. Defaults to 5, maximum 20.
         */
        public TopUsersArgs limit() {
            return $_arg("limit");
        }

        /**
         * Number of users to return. Defaults to 5, maximum 20.
         */
        public TopUsersArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Requires ClickHouse. Premium and Ultimate only.
 */
public class agentPlatformMetricsCgBuilder extends CgTypeBuilder<agentPlatformMetricsCgBuilder> {

    public agentPlatformMetricsCgBuilder() {
        super("agentPlatformMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public agentPlatformMetricsCgBuilder $_addAllFields() {
        $_field("clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount");
        $_field("clickDuoAgenticSubscriptionExpiredUpgradeSessionEventCount");
        $_field("createdSessionEventCount");
        $_field("droppedSessionEventCount");
        $_field("finishedSessionEventCount");
        $_field("resumedSessionEventCount");
        $_field("startedSessionEventCount");
        $_field("stoppedSessionEventCount");
        $_field("viewDuoAgenticSubscriptionExpiredEmptyStateSessionEventCount");
        return this;
    }

    /**
     * Total count of `click_duo_agentic_subscription_expired_learn_more` event.
     */
    public agentPlatformMetricsCgBuilder clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount() {
        return $_field("clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount");
    }

    /**
     * Total count of `click_duo_agentic_subscription_expired_learn_more` event.
     */
    public agentPlatformMetricsCgBuilder clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `click_duo_agentic_subscription_expired_upgrade` event.
     */
    public agentPlatformMetricsCgBuilder clickDuoAgenticSubscriptionExpiredUpgradeSessionEventCount() {
        return $_field("clickDuoAgenticSubscriptionExpiredUpgradeSessionEventCount");
    }

    /**
     * Total count of `click_duo_agentic_subscription_expired_upgrade` event.
     */
    public agentPlatformMetricsCgBuilder clickDuoAgenticSubscriptionExpiredUpgradeSessionEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clickDuoAgenticSubscriptionExpiredUpgradeSessionEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `agent_platform_session_created` event.
     */
    public agentPlatformMetricsCgBuilder createdSessionEventCount() {
        return $_field("createdSessionEventCount");
    }

    /**
     * Total count of `agent_platform_session_created` event.
     */
    public agentPlatformMetricsCgBuilder createdSessionEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdSessionEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `agent_platform_session_dropped` event.
     */
    public agentPlatformMetricsCgBuilder droppedSessionEventCount() {
        return $_field("droppedSessionEventCount");
    }

    /**
     * Total count of `agent_platform_session_dropped` event.
     */
    public agentPlatformMetricsCgBuilder droppedSessionEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("droppedSessionEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `agent_platform_session_finished` event.
     */
    public agentPlatformMetricsCgBuilder finishedSessionEventCount() {
        return $_field("finishedSessionEventCount");
    }

    /**
     * Total count of `agent_platform_session_finished` event.
     */
    public agentPlatformMetricsCgBuilder finishedSessionEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("finishedSessionEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated flow metrics for Duo Agent Platform.
     */
    public agentPlatformMetricsCgBuilder flowMetrics(Consumer<AgentPlatformFlowMetricCgBuilder> selection) {
        return $_field("flowMetrics", new AgentPlatformFlowMetricCgBuilder(), selection);
    }

    /**
     * Aggregated flow metrics for Duo Agent Platform.
     */
    public agentPlatformMetricsCgBuilder flowMetrics(AgentPlatformFlowMetricCgBuilder selection) {
        return $_field("flowMetrics", selection);
    }

    /**
     * Aggregated flow metrics for Duo Agent Platform.
     */
    public agentPlatformMetricsCgBuilder flowMetrics(Consumer<AgentPlatformFlowMetricCgBuilder> selection, Consumer<FlowMetricsArgs> options) {
        return $_field("flowMetrics", new AgentPlatformFlowMetricCgBuilder(), selection, new FlowMetricsArgs(), options);
    }

    /**
     * Aggregated flow metrics for Duo Agent Platform.
     */
    public agentPlatformMetricsCgBuilder flowMetrics(AgentPlatformFlowMetricCgBuilder selection, Consumer<FlowMetricsArgs> options) {
        return $_field("flowMetrics", selection, new FlowMetricsArgs(), options);
    }

    /**
     * Total count of `agent_platform_session_resumed` event.
     */
    public agentPlatformMetricsCgBuilder resumedSessionEventCount() {
        return $_field("resumedSessionEventCount");
    }

    /**
     * Total count of `agent_platform_session_resumed` event.
     */
    public agentPlatformMetricsCgBuilder resumedSessionEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resumedSessionEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `agent_platform_session_started` event.
     */
    public agentPlatformMetricsCgBuilder startedSessionEventCount() {
        return $_field("startedSessionEventCount");
    }

    /**
     * Total count of `agent_platform_session_started` event.
     */
    public agentPlatformMetricsCgBuilder startedSessionEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startedSessionEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `agent_platform_session_stopped` event.
     */
    public agentPlatformMetricsCgBuilder stoppedSessionEventCount() {
        return $_field("stoppedSessionEventCount");
    }

    /**
     * Total count of `agent_platform_session_stopped` event.
     */
    public agentPlatformMetricsCgBuilder stoppedSessionEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stoppedSessionEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated count of flows per user.
     */
    public agentPlatformMetricsCgBuilder userFlowCounts(Consumer<AgentPlatformUserFlowCountConnectionCgBuilder> selection) {
        return $_field("userFlowCounts", new AgentPlatformUserFlowCountConnectionCgBuilder(), selection);
    }

    /**
     * Aggregated count of flows per user.
     */
    public agentPlatformMetricsCgBuilder userFlowCounts(AgentPlatformUserFlowCountConnectionCgBuilder selection) {
        return $_field("userFlowCounts", selection);
    }

    /**
     * Aggregated count of flows per user.
     */
    public agentPlatformMetricsCgBuilder userFlowCounts(Consumer<AgentPlatformUserFlowCountConnectionCgBuilder> selection, Consumer<UserFlowCountsArgs> options) {
        return $_field("userFlowCounts", new AgentPlatformUserFlowCountConnectionCgBuilder(), selection, new UserFlowCountsArgs(), options);
    }

    /**
     * Aggregated count of flows per user.
     */
    public agentPlatformMetricsCgBuilder userFlowCounts(AgentPlatformUserFlowCountConnectionCgBuilder selection, Consumer<UserFlowCountsArgs> options) {
        return $_field("userFlowCounts", selection, new UserFlowCountsArgs(), options);
    }

    /**
     * Total count of `view_duo_agentic_subscription_expired_empty_state` event.
     */
    public agentPlatformMetricsCgBuilder viewDuoAgenticSubscriptionExpiredEmptyStateSessionEventCount() {
        return $_field("viewDuoAgenticSubscriptionExpiredEmptyStateSessionEventCount");
    }

    /**
     * Total count of `view_duo_agentic_subscription_expired_empty_state` event.
     */
    public agentPlatformMetricsCgBuilder viewDuoAgenticSubscriptionExpiredEmptyStateSessionEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("viewDuoAgenticSubscriptionExpiredEmptyStateSessionEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>flowMetrics</code>. The required ones are always parameters of the method.
     */
    public static class FlowMetricsArgs extends CgFieldBuilder<FlowMetricsArgs> {

        public FlowMetricsArgs $_addAllArgs() {
            $_arg("sort");
            return this;
        }

        /**
         * Sort results by flow type.
         */
        public FlowMetricsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort results by flow type.
         */
        public FlowMetricsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }
    }

    /**
     * Arguments of <code>userFlowCounts</code>. The required ones are always parameters of the method.
     */
    public static class UserFlowCountsArgs extends CgFieldBuilder<UserFlowCountsArgs> {

        public UserFlowCountsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserFlowCountsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserFlowCountsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserFlowCountsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserFlowCountsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserFlowCountsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserFlowCountsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserFlowCountsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserFlowCountsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

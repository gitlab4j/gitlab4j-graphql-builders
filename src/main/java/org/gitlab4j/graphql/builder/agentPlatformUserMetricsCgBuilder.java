package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Agent Platform user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class agentPlatformUserMetricsCgBuilder extends CgTypeBuilder<agentPlatformUserMetricsCgBuilder> {

    public agentPlatformUserMetricsCgBuilder() {
        super("agentPlatformUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public agentPlatformUserMetricsCgBuilder $_addAllFields() {
        $_field("agentPlatformSessionCreatedEventCount");
        $_field("agentPlatformSessionDroppedEventCount");
        $_field("agentPlatformSessionFinishedEventCount");
        $_field("agentPlatformSessionResumedEventCount");
        $_field("agentPlatformSessionStartedEventCount");
        $_field("agentPlatformSessionStoppedEventCount");
        $_field("clickDuoAgenticSubscriptionExpiredLearnMoreEventCount");
        $_field("clickDuoAgenticSubscriptionExpiredUpgradeEventCount");
        $_field("lastDuoActivityOn");
        $_field("totalEventCount");
        $_field("viewDuoAgenticSubscriptionExpiredEmptyStateEventCount");
        return this;
    }

    /**
     * Total count of `agent_platform_session_created` event.
     */
    public agentPlatformUserMetricsCgBuilder agentPlatformSessionCreatedEventCount() {
        return $_field("agentPlatformSessionCreatedEventCount");
    }

    /**
     * Total count of `agent_platform_session_created` event.
     */
    public agentPlatformUserMetricsCgBuilder agentPlatformSessionCreatedEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPlatformSessionCreatedEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `agent_platform_session_dropped` event.
     */
    public agentPlatformUserMetricsCgBuilder agentPlatformSessionDroppedEventCount() {
        return $_field("agentPlatformSessionDroppedEventCount");
    }

    /**
     * Total count of `agent_platform_session_dropped` event.
     */
    public agentPlatformUserMetricsCgBuilder agentPlatformSessionDroppedEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPlatformSessionDroppedEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `agent_platform_session_finished` event.
     */
    public agentPlatformUserMetricsCgBuilder agentPlatformSessionFinishedEventCount() {
        return $_field("agentPlatformSessionFinishedEventCount");
    }

    /**
     * Total count of `agent_platform_session_finished` event.
     */
    public agentPlatformUserMetricsCgBuilder agentPlatformSessionFinishedEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPlatformSessionFinishedEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `agent_platform_session_resumed` event.
     */
    public agentPlatformUserMetricsCgBuilder agentPlatformSessionResumedEventCount() {
        return $_field("agentPlatformSessionResumedEventCount");
    }

    /**
     * Total count of `agent_platform_session_resumed` event.
     */
    public agentPlatformUserMetricsCgBuilder agentPlatformSessionResumedEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPlatformSessionResumedEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `agent_platform_session_started` event.
     */
    public agentPlatformUserMetricsCgBuilder agentPlatformSessionStartedEventCount() {
        return $_field("agentPlatformSessionStartedEventCount");
    }

    /**
     * Total count of `agent_platform_session_started` event.
     */
    public agentPlatformUserMetricsCgBuilder agentPlatformSessionStartedEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPlatformSessionStartedEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `agent_platform_session_stopped` event.
     */
    public agentPlatformUserMetricsCgBuilder agentPlatformSessionStoppedEventCount() {
        return $_field("agentPlatformSessionStoppedEventCount");
    }

    /**
     * Total count of `agent_platform_session_stopped` event.
     */
    public agentPlatformUserMetricsCgBuilder agentPlatformSessionStoppedEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPlatformSessionStoppedEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `click_duo_agentic_subscription_expired_learn_more` event.
     */
    public agentPlatformUserMetricsCgBuilder clickDuoAgenticSubscriptionExpiredLearnMoreEventCount() {
        return $_field("clickDuoAgenticSubscriptionExpiredLearnMoreEventCount");
    }

    /**
     * Total count of `click_duo_agentic_subscription_expired_learn_more` event.
     */
    public agentPlatformUserMetricsCgBuilder clickDuoAgenticSubscriptionExpiredLearnMoreEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clickDuoAgenticSubscriptionExpiredLearnMoreEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `click_duo_agentic_subscription_expired_upgrade` event.
     */
    public agentPlatformUserMetricsCgBuilder clickDuoAgenticSubscriptionExpiredUpgradeEventCount() {
        return $_field("clickDuoAgenticSubscriptionExpiredUpgradeEventCount");
    }

    /**
     * Total count of `click_duo_agentic_subscription_expired_upgrade` event.
     */
    public agentPlatformUserMetricsCgBuilder clickDuoAgenticSubscriptionExpiredUpgradeEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clickDuoAgenticSubscriptionExpiredUpgradeEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the last Agent Platform activity for the user.
     */
    public agentPlatformUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Agent Platform activity for the user.
     */
    public agentPlatformUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Agent Platform events for the user.
     */
    public agentPlatformUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Agent Platform events for the user.
     */
    public agentPlatformUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `view_duo_agentic_subscription_expired_empty_state` event.
     */
    public agentPlatformUserMetricsCgBuilder viewDuoAgenticSubscriptionExpiredEmptyStateEventCount() {
        return $_field("viewDuoAgenticSubscriptionExpiredEmptyStateEventCount");
    }

    /**
     * Total count of `view_duo_agentic_subscription_expired_empty_state` event.
     */
    public agentPlatformUserMetricsCgBuilder viewDuoAgenticSubscriptionExpiredEmptyStateEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("viewDuoAgenticSubscriptionExpiredEmptyStateEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

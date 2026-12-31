package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Chat user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class chatUserMetricsCgBuilder extends CgTypeBuilder<chatUserMetricsCgBuilder> {

    public chatUserMetricsCgBuilder() {
        super("chatUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public chatUserMetricsCgBuilder $_addAllFields() {
        $_field("completeDuoChatResponseEventCount");
        $_field("lastDuoActivityOn");
        $_field("reportDuoChatTokenUsageEventCount");
        $_field("requestDuoChatResponseEventCount");
        $_field("toolFailedDuoChatEventCount");
        $_field("toolSucceededDuoChatEventCount");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Total count of `complete_duo_chat_response` event.
     */
    public chatUserMetricsCgBuilder completeDuoChatResponseEventCount() {
        return $_field("completeDuoChatResponseEventCount");
    }

    /**
     * Total count of `complete_duo_chat_response` event.
     */
    public chatUserMetricsCgBuilder completeDuoChatResponseEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("completeDuoChatResponseEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the last Chat activity for the user.
     */
    public chatUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Chat activity for the user.
     */
    public chatUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `report_duo_chat_token_usage` event.
     */
    public chatUserMetricsCgBuilder reportDuoChatTokenUsageEventCount() {
        return $_field("reportDuoChatTokenUsageEventCount");
    }

    /**
     * Total count of `report_duo_chat_token_usage` event.
     */
    public chatUserMetricsCgBuilder reportDuoChatTokenUsageEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportDuoChatTokenUsageEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `request_duo_chat_response` event.
     */
    public chatUserMetricsCgBuilder requestDuoChatResponseEventCount() {
        return $_field("requestDuoChatResponseEventCount");
    }

    /**
     * Total count of `request_duo_chat_response` event.
     */
    public chatUserMetricsCgBuilder requestDuoChatResponseEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestDuoChatResponseEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `tool_failed_duo_chat` event.
     */
    public chatUserMetricsCgBuilder toolFailedDuoChatEventCount() {
        return $_field("toolFailedDuoChatEventCount");
    }

    /**
     * Total count of `tool_failed_duo_chat` event.
     */
    public chatUserMetricsCgBuilder toolFailedDuoChatEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolFailedDuoChatEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `tool_succeeded_duo_chat` event.
     */
    public chatUserMetricsCgBuilder toolSucceededDuoChatEventCount() {
        return $_field("toolSucceededDuoChatEventCount");
    }

    /**
     * Total count of `tool_succeeded_duo_chat` event.
     */
    public chatUserMetricsCgBuilder toolSucceededDuoChatEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolSucceededDuoChatEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Chat events for the user.
     */
    public chatUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Chat events for the user.
     */
    public chatUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

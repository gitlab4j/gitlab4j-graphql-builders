package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Requires ClickHouse. Premium and Ultimate only.
 */
public class duoChatMetricsCgBuilder extends CgTypeBuilder<duoChatMetricsCgBuilder> {

    public duoChatMetricsCgBuilder() {
        super("duoChatMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public duoChatMetricsCgBuilder $_addAllFields() {
        $_field("completeDuoChatResponseEventCount");
        $_field("reportDuoChatTokenUsageEventCount");
        $_field("requestDuoChatResponseEventCount");
        $_field("toolFailedDuoChatEventCount");
        $_field("toolSucceededDuoChatEventCount");
        return this;
    }

    /**
     * Total count of `complete_duo_chat_response` event.
     */
    public duoChatMetricsCgBuilder completeDuoChatResponseEventCount() {
        return $_field("completeDuoChatResponseEventCount");
    }

    /**
     * Total count of `complete_duo_chat_response` event.
     */
    public duoChatMetricsCgBuilder completeDuoChatResponseEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("completeDuoChatResponseEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `report_duo_chat_token_usage` event.
     */
    public duoChatMetricsCgBuilder reportDuoChatTokenUsageEventCount() {
        return $_field("reportDuoChatTokenUsageEventCount");
    }

    /**
     * Total count of `report_duo_chat_token_usage` event.
     */
    public duoChatMetricsCgBuilder reportDuoChatTokenUsageEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportDuoChatTokenUsageEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `request_duo_chat_response` event.
     */
    public duoChatMetricsCgBuilder requestDuoChatResponseEventCount() {
        return $_field("requestDuoChatResponseEventCount");
    }

    /**
     * Total count of `request_duo_chat_response` event.
     */
    public duoChatMetricsCgBuilder requestDuoChatResponseEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestDuoChatResponseEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `tool_failed_duo_chat` event.
     */
    public duoChatMetricsCgBuilder toolFailedDuoChatEventCount() {
        return $_field("toolFailedDuoChatEventCount");
    }

    /**
     * Total count of `tool_failed_duo_chat` event.
     */
    public duoChatMetricsCgBuilder toolFailedDuoChatEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolFailedDuoChatEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `tool_succeeded_duo_chat` event.
     */
    public duoChatMetricsCgBuilder toolSucceededDuoChatEventCount() {
        return $_field("toolSucceededDuoChatEventCount");
    }

    /**
     * Total count of `tool_succeeded_duo_chat` event.
     */
    public duoChatMetricsCgBuilder toolSucceededDuoChatEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolSucceededDuoChatEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

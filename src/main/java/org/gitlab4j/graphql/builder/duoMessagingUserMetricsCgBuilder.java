package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Duo Messaging user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class duoMessagingUserMetricsCgBuilder extends CgTypeBuilder<duoMessagingUserMetricsCgBuilder> {

    public duoMessagingUserMetricsCgBuilder() {
        super("duoMessagingUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public duoMessagingUserMetricsCgBuilder $_addAllFields() {
        $_field("aiDuoMessagingFeedbackSubmittedEventCount");
        $_field("lastDuoActivityOn");
        $_field("totalEventCount");
        $_field("triggerSlackDuoEventCount");
        return this;
    }

    /**
     * Total count of `ai_duo_messaging_feedback_submitted` event.
     */
    public duoMessagingUserMetricsCgBuilder aiDuoMessagingFeedbackSubmittedEventCount() {
        return $_field("aiDuoMessagingFeedbackSubmittedEventCount");
    }

    /**
     * Total count of `ai_duo_messaging_feedback_submitted` event.
     */
    public duoMessagingUserMetricsCgBuilder aiDuoMessagingFeedbackSubmittedEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiDuoMessagingFeedbackSubmittedEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the last Duo Messaging activity for the user.
     */
    public duoMessagingUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Duo Messaging activity for the user.
     */
    public duoMessagingUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Duo Messaging events for the user.
     */
    public duoMessagingUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Duo Messaging events for the user.
     */
    public duoMessagingUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `trigger_slack_duo` event.
     */
    public duoMessagingUserMetricsCgBuilder triggerSlackDuoEventCount() {
        return $_field("triggerSlackDuoEventCount");
    }

    /**
     * Total count of `trigger_slack_duo` event.
     */
    public duoMessagingUserMetricsCgBuilder triggerSlackDuoEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggerSlackDuoEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

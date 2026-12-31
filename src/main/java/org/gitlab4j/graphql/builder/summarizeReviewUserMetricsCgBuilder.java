package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Summarize Review user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class summarizeReviewUserMetricsCgBuilder extends CgTypeBuilder<summarizeReviewUserMetricsCgBuilder> {

    public summarizeReviewUserMetricsCgBuilder() {
        super("summarizeReviewUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public summarizeReviewUserMetricsCgBuilder $_addAllFields() {
        $_field("lastDuoActivityOn");
        $_field("summarizeReviewEventCount");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Date of the last Summarize Review activity for the user.
     */
    public summarizeReviewUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Summarize Review activity for the user.
     */
    public summarizeReviewUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `summarize_review` event.
     */
    public summarizeReviewUserMetricsCgBuilder summarizeReviewEventCount() {
        return $_field("summarizeReviewEventCount");
    }

    /**
     * Total count of `summarize_review` event.
     */
    public summarizeReviewUserMetricsCgBuilder summarizeReviewEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summarizeReviewEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Summarize Review events for the user.
     */
    public summarizeReviewUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Summarize Review events for the user.
     */
    public summarizeReviewUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

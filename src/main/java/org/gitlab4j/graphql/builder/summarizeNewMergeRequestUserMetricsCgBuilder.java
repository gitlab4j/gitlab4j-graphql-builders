package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Summarize New Merge Request user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class summarizeNewMergeRequestUserMetricsCgBuilder extends CgTypeBuilder<summarizeNewMergeRequestUserMetricsCgBuilder> {

    public summarizeNewMergeRequestUserMetricsCgBuilder() {
        super("summarizeNewMergeRequestUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public summarizeNewMergeRequestUserMetricsCgBuilder $_addAllFields() {
        $_field("lastDuoActivityOn");
        $_field("summarizeNewMergeRequestEventCount");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Date of the last Summarize New Merge Request activity for the user.
     */
    public summarizeNewMergeRequestUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Summarize New Merge Request activity for the user.
     */
    public summarizeNewMergeRequestUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `summarize_new_merge_request` event.
     */
    public summarizeNewMergeRequestUserMetricsCgBuilder summarizeNewMergeRequestEventCount() {
        return $_field("summarizeNewMergeRequestEventCount");
    }

    /**
     * Total count of `summarize_new_merge_request` event.
     */
    public summarizeNewMergeRequestUserMetricsCgBuilder summarizeNewMergeRequestEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("summarizeNewMergeRequestEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Summarize New Merge Request events for the user.
     */
    public summarizeNewMergeRequestUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Summarize New Merge Request events for the user.
     */
    public summarizeNewMergeRequestUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

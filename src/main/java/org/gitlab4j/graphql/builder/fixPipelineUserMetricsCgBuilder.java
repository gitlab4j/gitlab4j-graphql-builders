package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Fix Pipeline user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class fixPipelineUserMetricsCgBuilder extends CgTypeBuilder<fixPipelineUserMetricsCgBuilder> {

    public fixPipelineUserMetricsCgBuilder() {
        super("fixPipelineUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public fixPipelineUserMetricsCgBuilder $_addAllFields() {
        $_field("fixPipelineSuggestionAppliedEventCount");
        $_field("fixPipelineSuggestionPostedEventCount");
        $_field("lastDuoActivityOn");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Total count of `fix_pipeline_suggestion_applied` event.
     */
    public fixPipelineUserMetricsCgBuilder fixPipelineSuggestionAppliedEventCount() {
        return $_field("fixPipelineSuggestionAppliedEventCount");
    }

    /**
     * Total count of `fix_pipeline_suggestion_applied` event.
     */
    public fixPipelineUserMetricsCgBuilder fixPipelineSuggestionAppliedEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fixPipelineSuggestionAppliedEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `fix_pipeline_suggestion_posted` event.
     */
    public fixPipelineUserMetricsCgBuilder fixPipelineSuggestionPostedEventCount() {
        return $_field("fixPipelineSuggestionPostedEventCount");
    }

    /**
     * Total count of `fix_pipeline_suggestion_posted` event.
     */
    public fixPipelineUserMetricsCgBuilder fixPipelineSuggestionPostedEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fixPipelineSuggestionPostedEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the last Fix Pipeline activity for the user.
     */
    public fixPipelineUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Fix Pipeline activity for the user.
     */
    public fixPipelineUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Fix Pipeline events for the user.
     */
    public fixPipelineUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Fix Pipeline events for the user.
     */
    public fixPipelineUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Code Suggestions user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class codeSuggestionsUserMetricsCgBuilder extends CgTypeBuilder<codeSuggestionsUserMetricsCgBuilder> {

    public codeSuggestionsUserMetricsCgBuilder() {
        super("codeSuggestionsUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public codeSuggestionsUserMetricsCgBuilder $_addAllFields() {
        $_field("codeSuggestionAcceptedInIdeEventCount");
        $_field("codeSuggestionDirectAccessTokenRefreshEventCount");
        $_field("codeSuggestionRejectedInIdeEventCount");
        $_field("codeSuggestionShownInIdeEventCount");
        $_field("codeSuggestionsRequestedEventCount");
        $_field("lastDuoActivityOn");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Total count of `code_suggestion_accepted_in_ide` event.
     */
    public codeSuggestionsUserMetricsCgBuilder codeSuggestionAcceptedInIdeEventCount() {
        return $_field("codeSuggestionAcceptedInIdeEventCount");
    }

    /**
     * Total count of `code_suggestion_accepted_in_ide` event.
     */
    public codeSuggestionsUserMetricsCgBuilder codeSuggestionAcceptedInIdeEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestionAcceptedInIdeEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `code_suggestion_direct_access_token_refresh` event.
     */
    public codeSuggestionsUserMetricsCgBuilder codeSuggestionDirectAccessTokenRefreshEventCount() {
        return $_field("codeSuggestionDirectAccessTokenRefreshEventCount");
    }

    /**
     * Total count of `code_suggestion_direct_access_token_refresh` event.
     */
    public codeSuggestionsUserMetricsCgBuilder codeSuggestionDirectAccessTokenRefreshEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestionDirectAccessTokenRefreshEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `code_suggestion_rejected_in_ide` event.
     */
    public codeSuggestionsUserMetricsCgBuilder codeSuggestionRejectedInIdeEventCount() {
        return $_field("codeSuggestionRejectedInIdeEventCount");
    }

    /**
     * Total count of `code_suggestion_rejected_in_ide` event.
     */
    public codeSuggestionsUserMetricsCgBuilder codeSuggestionRejectedInIdeEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestionRejectedInIdeEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `code_suggestion_shown_in_ide` event.
     */
    public codeSuggestionsUserMetricsCgBuilder codeSuggestionShownInIdeEventCount() {
        return $_field("codeSuggestionShownInIdeEventCount");
    }

    /**
     * Total count of `code_suggestion_shown_in_ide` event.
     */
    public codeSuggestionsUserMetricsCgBuilder codeSuggestionShownInIdeEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestionShownInIdeEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `code_suggestions_requested` event.
     */
    public codeSuggestionsUserMetricsCgBuilder codeSuggestionsRequestedEventCount() {
        return $_field("codeSuggestionsRequestedEventCount");
    }

    /**
     * Total count of `code_suggestions_requested` event.
     */
    public codeSuggestionsUserMetricsCgBuilder codeSuggestionsRequestedEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestionsRequestedEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the last Code Suggestions activity for the user.
     */
    public codeSuggestionsUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Code Suggestions activity for the user.
     */
    public codeSuggestionsUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Code Suggestions events for the user.
     */
    public codeSuggestionsUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Code Suggestions events for the user.
     */
    public codeSuggestionsUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

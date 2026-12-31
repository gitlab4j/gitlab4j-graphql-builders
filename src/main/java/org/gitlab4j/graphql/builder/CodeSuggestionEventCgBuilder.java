package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CodeSuggestionEventCgBuilder extends CgTypeBuilder<CodeSuggestionEventCgBuilder> {

    public CodeSuggestionEventCgBuilder() {
        super("CodeSuggestionEvent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CodeSuggestionEventCgBuilder $_addAllFields() {
        $_field("event");
        $_field("language");
        $_field("suggestionSize");
        $_field("timestamp");
        $_field("uniqueTrackingId");
        return this;
    }

    /**
     * Type of the event.
     */
    public CodeSuggestionEventCgBuilder event() {
        return $_field("event");
    }

    /**
     * Type of the event.
     */
    public CodeSuggestionEventCgBuilder event(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("event", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Programming language in the context of the suggestion.
     */
    public CodeSuggestionEventCgBuilder language() {
        return $_field("language");
    }

    /**
     * Programming language in the context of the suggestion.
     */
    public CodeSuggestionEventCgBuilder language(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("language", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the code suggestion measured in lines of code.
     */
    public CodeSuggestionEventCgBuilder suggestionSize() {
        return $_field("suggestionSize");
    }

    /**
     * Size of the code suggestion measured in lines of code.
     */
    public CodeSuggestionEventCgBuilder suggestionSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("suggestionSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the event happened.
     */
    public CodeSuggestionEventCgBuilder timestamp() {
        return $_field("timestamp");
    }

    /**
     * When the event happened.
     */
    public CodeSuggestionEventCgBuilder timestamp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timestamp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unique tracking number of sequence of events for one suggestion.
     */
    public CodeSuggestionEventCgBuilder uniqueTrackingId() {
        return $_field("uniqueTrackingId");
    }

    /**
     * Unique tracking number of sequence of events for one suggestion.
     */
    public CodeSuggestionEventCgBuilder uniqueTrackingId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uniqueTrackingId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the event.
     */
    public CodeSuggestionEventCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User associated with the event.
     */
    public CodeSuggestionEventCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User associated with the event.
     */
    public CodeSuggestionEventCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the event.
     */
    public CodeSuggestionEventCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

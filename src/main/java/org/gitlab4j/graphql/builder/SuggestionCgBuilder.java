package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class SuggestionCgBuilder extends CgTypeBuilder<SuggestionCgBuilder> {

    public SuggestionCgBuilder() {
        super("Suggestion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SuggestionCgBuilder $_addAllFields() {
        $_field("applied");
        $_field("fromContent");
        $_field("fromLine");
        $_field("id");
        $_field("toContent");
        $_field("toLine");
        return this;
    }

    /**
     * Indicates whether the suggestion has been applied.
     */
    public SuggestionCgBuilder applied() {
        return $_field("applied");
    }

    /**
     * Indicates whether the suggestion has been applied.
     */
    public SuggestionCgBuilder applied(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("applied", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Original content being replaced by the suggestion.
     */
    public SuggestionCgBuilder fromContent() {
        return $_field("fromContent");
    }

    /**
     * Original content being replaced by the suggestion.
     */
    public SuggestionCgBuilder fromContent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fromContent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * First line number of the change being suggested.
     */
    public SuggestionCgBuilder fromLine() {
        return $_field("fromLine");
    }

    /**
     * First line number of the change being suggested.
     */
    public SuggestionCgBuilder fromLine(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fromLine", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the suggestion.
     */
    public SuggestionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the suggestion.
     */
    public SuggestionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content suggested as the replacement.
     */
    public SuggestionCgBuilder toContent() {
        return $_field("toContent");
    }

    /**
     * Content suggested as the replacement.
     */
    public SuggestionCgBuilder toContent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toContent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last line number of the change being suggested.
     */
    public SuggestionCgBuilder toLine() {
        return $_field("toLine");
    }

    /**
     * Last line number of the change being suggested.
     */
    public SuggestionCgBuilder toLine(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toLine", new CgFieldBuilder.WithoutArgs(), options);
    }
}

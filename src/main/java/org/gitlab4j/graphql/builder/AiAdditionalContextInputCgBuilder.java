package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class AiAdditionalContextInputCgBuilder extends CgInputBuilder<AiAdditionalContextInputCgBuilder> {

    public AiAdditionalContextInputCgBuilder() {
        super("AiAdditionalContextInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiAdditionalContextInputCgBuilder $_addAllFields() {
        $_field("id");
        $_field("category");
        $_field("content");
        $_field("metadata");
        return this;
    }

    /**
     * ID of the additional context.
     */
    public AiAdditionalContextInputCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the additional context.
     */
    public AiAdditionalContextInputCgBuilder id(Consumer<CgInputFieldBuilder> options) {
        return $_field("id", options);
    }

    /**
     * Category of the additional context.
     */
    public AiAdditionalContextInputCgBuilder category() {
        return $_field("category");
    }

    /**
     * Category of the additional context.
     */
    public AiAdditionalContextInputCgBuilder category(Consumer<CgInputFieldBuilder> options) {
        return $_field("category", options);
    }

    /**
     * Content of the additional context.
     */
    public AiAdditionalContextInputCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the additional context.
     */
    public AiAdditionalContextInputCgBuilder content(Consumer<CgInputFieldBuilder> options) {
        return $_field("content", options);
    }

    /**
     * Metadata of the additional context.
     */
    public AiAdditionalContextInputCgBuilder metadata() {
        return $_field("metadata");
    }

    /**
     * Metadata of the additional context.
     */
    public AiAdditionalContextInputCgBuilder metadata(Consumer<CgInputFieldBuilder> options) {
        return $_field("metadata", options);
    }
}

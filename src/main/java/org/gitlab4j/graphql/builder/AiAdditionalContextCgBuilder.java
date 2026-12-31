package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Additional context for AI message.
 */
public class AiAdditionalContextCgBuilder extends CgTypeBuilder<AiAdditionalContextCgBuilder> {

    public AiAdditionalContextCgBuilder() {
        super("AiAdditionalContext");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiAdditionalContextCgBuilder $_addAllFields() {
        $_field("category");
        $_field("content");
        $_field("id");
        $_field("metadata");
        return this;
    }

    /**
     * Category of the additional context.
     */
    public AiAdditionalContextCgBuilder category() {
        return $_field("category");
    }

    /**
     * Category of the additional context.
     */
    public AiAdditionalContextCgBuilder category(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("category", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content of the additional context.
     */
    public AiAdditionalContextCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the additional context.
     */
    public AiAdditionalContextCgBuilder content(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("content", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the additional context.
     */
    public AiAdditionalContextCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the additional context.
     */
    public AiAdditionalContextCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata of the additional context.
     */
    public AiAdditionalContextCgBuilder metadata() {
        return $_field("metadata");
    }

    /**
     * Metadata of the additional context.
     */
    public AiAdditionalContextCgBuilder metadata(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Extra metadata for AI message.
 */
public class AiMessageExtrasCgBuilder extends CgTypeBuilder<AiMessageExtrasCgBuilder> {

    public AiMessageExtrasCgBuilder() {
        super("AiMessageExtras");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiMessageExtrasCgBuilder $_addAllFields() {
        $_field("hasFeedback");
        $_field("sources");
        return this;
    }

    /**
     * Additional context for the message.
     */
    public AiMessageExtrasCgBuilder additionalContext(Consumer<AiAdditionalContextCgBuilder> selection) {
        return $_field("additionalContext", new AiAdditionalContextCgBuilder(), selection);
    }

    /**
     * Additional context for the message.
     */
    public AiMessageExtrasCgBuilder additionalContext(AiAdditionalContextCgBuilder selection) {
        return $_field("additionalContext", selection);
    }

    /**
     * Additional context for the message.
     */
    public AiMessageExtrasCgBuilder additionalContext(Consumer<AiAdditionalContextCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("additionalContext", new AiAdditionalContextCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Additional context for the message.
     */
    public AiMessageExtrasCgBuilder additionalContext(AiAdditionalContextCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("additionalContext", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the user has provided feedback for the message.
     */
    public AiMessageExtrasCgBuilder hasFeedback() {
        return $_field("hasFeedback");
    }

    /**
     * Whether the user has provided feedback for the message.
     */
    public AiMessageExtrasCgBuilder hasFeedback(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasFeedback", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sources used to form the message.
     */
    public AiMessageExtrasCgBuilder sources() {
        return $_field("sources");
    }

    /**
     * Sources used to form the message.
     */
    public AiMessageExtrasCgBuilder sources(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sources", new CgFieldBuilder.WithoutArgs(), options);
    }
}

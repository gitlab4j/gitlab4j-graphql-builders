package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * AI features communication message
 */
public class AiMessageCgBuilder extends CgTypeBuilder<AiMessageCgBuilder> {

    public AiMessageCgBuilder() {
        super("AiMessage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiMessageCgBuilder $_addAllFields() {
        $_field("chunkId");
        $_field("content");
        $_field("contentHtml");
        $_field("errors");
        $_field("id");
        $_field("requestId");
        $_field("role");
        $_field("threadId");
        $_field("timestamp");
        $_field("type");
        return this;
    }

    /**
     * Incremental ID for a chunk from a streamed message. Null when it is not a streamed message.
     */
    public AiMessageCgBuilder chunkId() {
        return $_field("chunkId");
    }

    /**
     * Incremental ID for a chunk from a streamed message. Null when it is not a streamed message.
     */
    public AiMessageCgBuilder chunkId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("chunkId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Raw response content.
     */
    public AiMessageCgBuilder content() {
        return $_field("content");
    }

    /**
     * Raw response content.
     */
    public AiMessageCgBuilder content(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("content", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Response content as HTML.
     */
    public AiMessageCgBuilder contentHtml() {
        return $_field("contentHtml");
    }

    /**
     * Response content as HTML.
     */
    public AiMessageCgBuilder contentHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contentHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Message errors.
     */
    public AiMessageCgBuilder errors() {
        return $_field("errors");
    }

    /**
     * Message errors.
     */
    public AiMessageCgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Extra message metadata.
     */
    public AiMessageCgBuilder extras(Consumer<AiMessageExtrasCgBuilder> selection) {
        return $_field("extras", new AiMessageExtrasCgBuilder(), selection);
    }

    /**
     * Extra message metadata.
     */
    public AiMessageCgBuilder extras(AiMessageExtrasCgBuilder selection) {
        return $_field("extras", selection);
    }

    /**
     * Extra message metadata.
     */
    public AiMessageCgBuilder extras(Consumer<AiMessageExtrasCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("extras", new AiMessageExtrasCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Extra message metadata.
     */
    public AiMessageCgBuilder extras(AiMessageExtrasCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("extras", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * UUID of the message.
     */
    public AiMessageCgBuilder id() {
        return $_field("id");
    }

    /**
     * UUID of the message.
     */
    public AiMessageCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * UUID of the original request. Shared between chat prompt and response.
     */
    public AiMessageCgBuilder requestId() {
        return $_field("requestId");
    }

    /**
     * UUID of the original request. Shared between chat prompt and response.
     */
    public AiMessageCgBuilder requestId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Message owner role.
     */
    public AiMessageCgBuilder role() {
        return $_field("role");
    }

    /**
     * Message owner role.
     */
    public AiMessageCgBuilder role(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("role", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the existing thread for the Chat conversation.
     */
    public AiMessageCgBuilder threadId() {
        return $_field("threadId");
    }

    /**
     * Global ID of the existing thread for the Chat conversation.
     */
    public AiMessageCgBuilder threadId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("threadId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Message creation timestamp.
     */
    public AiMessageCgBuilder timestamp() {
        return $_field("timestamp");
    }

    /**
     * Message creation timestamp.
     */
    public AiMessageCgBuilder timestamp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timestamp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Message type.
     */
    public AiMessageCgBuilder type() {
        return $_field("type");
    }

    /**
     * Message type.
     */
    public AiMessageCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}

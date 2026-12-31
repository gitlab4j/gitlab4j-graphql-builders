package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class AiChatInputCgBuilder extends CgInputBuilder<AiChatInputCgBuilder> {

    public AiChatInputCgBuilder() {
        super("AiChatInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiChatInputCgBuilder $_addAllFields() {
        $_field("resourceId");
        $_field("namespaceId");
        $_field("content");
        $_field("currentFile");
        $_field("additionalContext");
        return this;
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiChatInputCgBuilder resourceId() {
        return $_field("resourceId");
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiChatInputCgBuilder resourceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("resourceId", options);
    }

    /**
     * Global ID of the namespace the user is acting on.
     */
    public AiChatInputCgBuilder namespaceId() {
        return $_field("namespaceId");
    }

    /**
     * Global ID of the namespace the user is acting on.
     */
    public AiChatInputCgBuilder namespaceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("namespaceId", options);
    }

    /**
     * Content of the message.
     */
    public AiChatInputCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the message.
     */
    public AiChatInputCgBuilder content(Consumer<CgInputFieldBuilder> options) {
        return $_field("content", options);
    }

    /**
     * Information about currently selected text which can be passed for additional context.
     */
    public AiChatInputCgBuilder currentFile() {
        return $_field("currentFile");
    }

    /**
     * Information about currently selected text which can be passed for additional context.
     */
    public AiChatInputCgBuilder currentFile(Consumer<AiCurrentFileInputCgBuilder> selection) {
        return $_field("currentFile", new AiCurrentFileInputCgBuilder(), selection);
    }

    /**
     * Information about currently selected text which can be passed for additional context.
     */
    public AiChatInputCgBuilder currentFile(Consumer<AiCurrentFileInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("currentFile", new AiCurrentFileInputCgBuilder(), selection, options);
    }

    /**
     * Additional context to be passed for the chat.
     */
    public AiChatInputCgBuilder additionalContext() {
        return $_field("additionalContext");
    }

    /**
     * Additional context to be passed for the chat.
     */
    public AiChatInputCgBuilder additionalContext(Consumer<AiAdditionalContextInputCgBuilder> selection) {
        return $_field("additionalContext", new AiAdditionalContextInputCgBuilder(), selection);
    }

    /**
     * Additional context to be passed for the chat.
     */
    public AiChatInputCgBuilder additionalContext(Consumer<AiAdditionalContextInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("additionalContext", new AiAdditionalContextInputCgBuilder(), selection, options);
    }
}

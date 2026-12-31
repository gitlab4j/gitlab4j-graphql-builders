package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class AiAgenticChatInputCgBuilder extends CgInputBuilder<AiAgenticChatInputCgBuilder> {

    public AiAgenticChatInputCgBuilder() {
        super("AiAgenticChatInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiAgenticChatInputCgBuilder $_addAllFields() {
        $_field("resourceId");
        $_field("content");
        $_field("namespaceId");
        $_field("currentFile");
        $_field("additionalContext");
        return this;
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiAgenticChatInputCgBuilder resourceId() {
        return $_field("resourceId");
    }

    /**
     * Global ID of the resource to mutate.
     */
    public AiAgenticChatInputCgBuilder resourceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("resourceId", options);
    }

    /**
     * Content of the message.
     */
    public AiAgenticChatInputCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the message.
     */
    public AiAgenticChatInputCgBuilder content(Consumer<CgInputFieldBuilder> options) {
        return $_field("content", options);
    }

    /**
     * Global ID of the namespace the user is acting on.
     */
    public AiAgenticChatInputCgBuilder namespaceId() {
        return $_field("namespaceId");
    }

    /**
     * Global ID of the namespace the user is acting on.
     */
    public AiAgenticChatInputCgBuilder namespaceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("namespaceId", options);
    }

    /**
     * Information about currently selected text which can be passed for additional context.
     */
    public AiAgenticChatInputCgBuilder currentFile() {
        return $_field("currentFile");
    }

    /**
     * Information about currently selected text which can be passed for additional context.
     */
    public AiAgenticChatInputCgBuilder currentFile(Consumer<AiCurrentFileInputCgBuilder> selection) {
        return $_field("currentFile", new AiCurrentFileInputCgBuilder(), selection);
    }

    /**
     * Information about currently selected text which can be passed for additional context.
     */
    public AiAgenticChatInputCgBuilder currentFile(Consumer<AiCurrentFileInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("currentFile", new AiCurrentFileInputCgBuilder(), selection, options);
    }

    /**
     * Additional context to be passed for the chat.
     */
    public AiAgenticChatInputCgBuilder additionalContext() {
        return $_field("additionalContext");
    }

    /**
     * Additional context to be passed for the chat.
     */
    public AiAgenticChatInputCgBuilder additionalContext(Consumer<AiAdditionalContextInputCgBuilder> selection) {
        return $_field("additionalContext", new AiAdditionalContextInputCgBuilder(), selection);
    }

    /**
     * Additional context to be passed for the chat.
     */
    public AiAgenticChatInputCgBuilder additionalContext(Consumer<AiAdditionalContextInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("additionalContext", new AiAdditionalContextInputCgBuilder(), selection, options);
    }
}

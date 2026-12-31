package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class AiCurrentFileInputCgBuilder extends CgInputBuilder<AiCurrentFileInputCgBuilder> {

    public AiCurrentFileInputCgBuilder() {
        super("AiCurrentFileInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiCurrentFileInputCgBuilder $_addAllFields() {
        $_field("fileName");
        $_field("selectedText");
        $_field("contentAboveCursor");
        $_field("contentBelowCursor");
        return this;
    }

    /**
     * File name.
     */
    public AiCurrentFileInputCgBuilder fileName() {
        return $_field("fileName");
    }

    /**
     * File name.
     */
    public AiCurrentFileInputCgBuilder fileName(Consumer<CgInputFieldBuilder> options) {
        return $_field("fileName", options);
    }

    /**
     * Selected text.
     */
    public AiCurrentFileInputCgBuilder selectedText() {
        return $_field("selectedText");
    }

    /**
     * Selected text.
     */
    public AiCurrentFileInputCgBuilder selectedText(Consumer<CgInputFieldBuilder> options) {
        return $_field("selectedText", options);
    }

    /**
     * Content above cursor.
     */
    public AiCurrentFileInputCgBuilder contentAboveCursor() {
        return $_field("contentAboveCursor");
    }

    /**
     * Content above cursor.
     */
    public AiCurrentFileInputCgBuilder contentAboveCursor(Consumer<CgInputFieldBuilder> options) {
        return $_field("contentAboveCursor", options);
    }

    /**
     * Content below cursor.
     */
    public AiCurrentFileInputCgBuilder contentBelowCursor() {
        return $_field("contentBelowCursor");
    }

    /**
     * Content below cursor.
     */
    public AiCurrentFileInputCgBuilder contentBelowCursor(Consumer<CgInputFieldBuilder> options) {
        return $_field("contentBelowCursor", options);
    }
}

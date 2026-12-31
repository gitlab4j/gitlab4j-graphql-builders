package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Represents an action to perform over a snippet file
 */
public class SnippetBlobActionInputTypeCgBuilder extends CgInputBuilder<SnippetBlobActionInputTypeCgBuilder> {

    public SnippetBlobActionInputTypeCgBuilder() {
        super("SnippetBlobActionInputType");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SnippetBlobActionInputTypeCgBuilder $_addAllFields() {
        $_field("action");
        $_field("previousPath");
        $_field("filePath");
        $_field("content");
        return this;
    }

    /**
     * Type of input action.
     */
    public SnippetBlobActionInputTypeCgBuilder action() {
        return $_field("action");
    }

    /**
     * Type of input action.
     */
    public SnippetBlobActionInputTypeCgBuilder action(Consumer<CgInputFieldBuilder> options) {
        return $_field("action", options);
    }

    /**
     * Previous path of the snippet file.
     */
    public SnippetBlobActionInputTypeCgBuilder previousPath() {
        return $_field("previousPath");
    }

    /**
     * Previous path of the snippet file.
     */
    public SnippetBlobActionInputTypeCgBuilder previousPath(Consumer<CgInputFieldBuilder> options) {
        return $_field("previousPath", options);
    }

    /**
     * Path of the snippet file.
     */
    public SnippetBlobActionInputTypeCgBuilder filePath() {
        return $_field("filePath");
    }

    /**
     * Path of the snippet file.
     */
    public SnippetBlobActionInputTypeCgBuilder filePath(Consumer<CgInputFieldBuilder> options) {
        return $_field("filePath", options);
    }

    /**
     * Snippet file content.
     */
    public SnippetBlobActionInputTypeCgBuilder content() {
        return $_field("content");
    }

    /**
     * Snippet file content.
     */
    public SnippetBlobActionInputTypeCgBuilder content(Consumer<CgInputFieldBuilder> options) {
        return $_field("content", options);
    }
}

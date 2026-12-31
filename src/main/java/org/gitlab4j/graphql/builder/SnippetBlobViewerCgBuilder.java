package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents how the blob content should be displayed
 */
public class SnippetBlobViewerCgBuilder extends CgTypeBuilder<SnippetBlobViewerCgBuilder> {

    public SnippetBlobViewerCgBuilder() {
        super("SnippetBlobViewer");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SnippetBlobViewerCgBuilder $_addAllFields() {
        $_field("collapsed");
        $_field("fileType");
        $_field("loadAsync");
        $_field("loadingPartialName");
        $_field("renderError");
        $_field("tooLarge");
        $_field("type");
        return this;
    }

    /**
     * Shows whether the blob should be displayed collapsed.
     */
    public SnippetBlobViewerCgBuilder collapsed() {
        return $_field("collapsed");
    }

    /**
     * Shows whether the blob should be displayed collapsed.
     */
    public SnippetBlobViewerCgBuilder collapsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("collapsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content file type.
     */
    public SnippetBlobViewerCgBuilder fileType() {
        return $_field("fileType");
    }

    /**
     * Content file type.
     */
    public SnippetBlobViewerCgBuilder fileType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Shows whether the blob content is loaded asynchronously.
     */
    public SnippetBlobViewerCgBuilder loadAsync() {
        return $_field("loadAsync");
    }

    /**
     * Shows whether the blob content is loaded asynchronously.
     */
    public SnippetBlobViewerCgBuilder loadAsync(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("loadAsync", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Loading partial name.
     */
    public SnippetBlobViewerCgBuilder loadingPartialName() {
        return $_field("loadingPartialName");
    }

    /**
     * Loading partial name.
     */
    public SnippetBlobViewerCgBuilder loadingPartialName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("loadingPartialName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error rendering the blob content.
     */
    public SnippetBlobViewerCgBuilder renderError() {
        return $_field("renderError");
    }

    /**
     * Error rendering the blob content.
     */
    public SnippetBlobViewerCgBuilder renderError(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("renderError", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Shows whether the blob is too large to be displayed.
     */
    public SnippetBlobViewerCgBuilder tooLarge() {
        return $_field("tooLarge");
    }

    /**
     * Shows whether the blob is too large to be displayed.
     */
    public SnippetBlobViewerCgBuilder tooLarge(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tooLarge", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of blob viewer.
     */
    public SnippetBlobViewerCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of blob viewer.
     */
    public SnippetBlobViewerCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}

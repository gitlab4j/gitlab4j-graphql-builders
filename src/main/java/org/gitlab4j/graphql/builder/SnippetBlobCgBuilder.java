package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the snippet blob
 */
public class SnippetBlobCgBuilder extends CgTypeBuilder<SnippetBlobCgBuilder> {

    public SnippetBlobCgBuilder() {
        super("SnippetBlob");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SnippetBlobCgBuilder $_addAllFields() {
        $_field("binary");
        $_field("externalStorage");
        $_field("mode");
        $_field("name");
        $_field("path");
        $_field("plainData");
        $_field("rawPath");
        $_field("rawPlainData");
        $_field("renderedAsText");
        $_field("richData");
        $_field("size");
        return this;
    }

    /**
     * Shows whether the blob is binary.
     */
    public SnippetBlobCgBuilder binary() {
        return $_field("binary");
    }

    /**
     * Shows whether the blob is binary.
     */
    public SnippetBlobCgBuilder binary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("binary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob external storage.
     */
    public SnippetBlobCgBuilder externalStorage() {
        return $_field("externalStorage");
    }

    /**
     * Blob external storage.
     */
    public SnippetBlobCgBuilder externalStorage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalStorage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob mode.
     */
    public SnippetBlobCgBuilder mode() {
        return $_field("mode");
    }

    /**
     * Blob mode.
     */
    public SnippetBlobCgBuilder mode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob name.
     */
    public SnippetBlobCgBuilder name() {
        return $_field("name");
    }

    /**
     * Blob name.
     */
    public SnippetBlobCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob path.
     */
    public SnippetBlobCgBuilder path() {
        return $_field("path");
    }

    /**
     * Blob path.
     */
    public SnippetBlobCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob plain highlighted data.
     */
    public SnippetBlobCgBuilder plainData() {
        return $_field("plainData");
    }

    /**
     * Blob plain highlighted data.
     */
    public SnippetBlobCgBuilder plainData(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("plainData", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob raw content endpoint path.
     */
    public SnippetBlobCgBuilder rawPath() {
        return $_field("rawPath");
    }

    /**
     * Blob raw content endpoint path.
     */
    public SnippetBlobCgBuilder rawPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rawPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Raw content of the blob, if the blob is text data.
     */
    public SnippetBlobCgBuilder rawPlainData() {
        return $_field("rawPlainData");
    }

    /**
     * Raw content of the blob, if the blob is text data.
     */
    public SnippetBlobCgBuilder rawPlainData(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rawPlainData", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Shows whether the blob is rendered as text.
     */
    public SnippetBlobCgBuilder renderedAsText() {
        return $_field("renderedAsText");
    }

    /**
     * Shows whether the blob is rendered as text.
     */
    public SnippetBlobCgBuilder renderedAsText(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("renderedAsText", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob highlighted data.
     */
    public SnippetBlobCgBuilder richData() {
        return $_field("richData");
    }

    /**
     * Blob highlighted data.
     */
    public SnippetBlobCgBuilder richData(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("richData", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob content rich viewer.
     */
    public SnippetBlobCgBuilder richViewer(Consumer<SnippetBlobViewerCgBuilder> selection) {
        return $_field("richViewer", new SnippetBlobViewerCgBuilder(), selection);
    }

    /**
     * Blob content rich viewer.
     */
    public SnippetBlobCgBuilder richViewer(SnippetBlobViewerCgBuilder selection) {
        return $_field("richViewer", selection);
    }

    /**
     * Blob content rich viewer.
     */
    public SnippetBlobCgBuilder richViewer(Consumer<SnippetBlobViewerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("richViewer", new SnippetBlobViewerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob content rich viewer.
     */
    public SnippetBlobCgBuilder richViewer(SnippetBlobViewerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("richViewer", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob content simple viewer.
     */
    public SnippetBlobCgBuilder simpleViewer(Consumer<SnippetBlobViewerCgBuilder> selection) {
        return $_field("simpleViewer", new SnippetBlobViewerCgBuilder(), selection);
    }

    /**
     * Blob content simple viewer.
     */
    public SnippetBlobCgBuilder simpleViewer(SnippetBlobViewerCgBuilder selection) {
        return $_field("simpleViewer", selection);
    }

    /**
     * Blob content simple viewer.
     */
    public SnippetBlobCgBuilder simpleViewer(Consumer<SnippetBlobViewerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("simpleViewer", new SnippetBlobViewerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob content simple viewer.
     */
    public SnippetBlobCgBuilder simpleViewer(SnippetBlobViewerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("simpleViewer", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob size.
     */
    public SnippetBlobCgBuilder size() {
        return $_field("size");
    }

    /**
     * Blob size.
     */
    public SnippetBlobCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }
}

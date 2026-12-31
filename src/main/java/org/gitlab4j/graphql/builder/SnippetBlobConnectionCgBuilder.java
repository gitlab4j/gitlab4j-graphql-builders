package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for SnippetBlob.
 */
public class SnippetBlobConnectionCgBuilder extends CgTypeBuilder<SnippetBlobConnectionCgBuilder> {

    public SnippetBlobConnectionCgBuilder() {
        super("SnippetBlobConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SnippetBlobConnectionCgBuilder $_addAllFields() {
        $_field("hasUnretrievableBlobs");
        return this;
    }

    /**
     * A list of edges.
     */
    public SnippetBlobConnectionCgBuilder edges(Consumer<SnippetBlobEdgeCgBuilder> selection) {
        return $_field("edges", new SnippetBlobEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public SnippetBlobConnectionCgBuilder edges(SnippetBlobEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public SnippetBlobConnectionCgBuilder edges(Consumer<SnippetBlobEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new SnippetBlobEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public SnippetBlobConnectionCgBuilder edges(SnippetBlobEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the snippet has unretrievable blobs.
     */
    public SnippetBlobConnectionCgBuilder hasUnretrievableBlobs() {
        return $_field("hasUnretrievableBlobs");
    }

    /**
     * Indicates if the snippet has unretrievable blobs.
     */
    public SnippetBlobConnectionCgBuilder hasUnretrievableBlobs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasUnretrievableBlobs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SnippetBlobConnectionCgBuilder nodes(Consumer<SnippetBlobCgBuilder> selection) {
        return $_field("nodes", new SnippetBlobCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public SnippetBlobConnectionCgBuilder nodes(SnippetBlobCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public SnippetBlobConnectionCgBuilder nodes(Consumer<SnippetBlobCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new SnippetBlobCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SnippetBlobConnectionCgBuilder nodes(SnippetBlobCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SnippetBlobConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SnippetBlobConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SnippetBlobConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SnippetBlobConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

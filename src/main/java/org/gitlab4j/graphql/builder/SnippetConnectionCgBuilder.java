package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for Snippet.
 */
public class SnippetConnectionCgBuilder extends CgTypeBuilder<SnippetConnectionCgBuilder> {

    public SnippetConnectionCgBuilder() {
        super("SnippetConnection");
    }

    /**
     * A list of edges.
     */
    public SnippetConnectionCgBuilder edges(Consumer<SnippetEdgeCgBuilder> selection) {
        return $_field("edges", new SnippetEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public SnippetConnectionCgBuilder edges(SnippetEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public SnippetConnectionCgBuilder edges(Consumer<SnippetEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new SnippetEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public SnippetConnectionCgBuilder edges(SnippetEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SnippetConnectionCgBuilder nodes(Consumer<SnippetCgBuilder> selection) {
        return $_field("nodes", new SnippetCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public SnippetConnectionCgBuilder nodes(SnippetCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public SnippetConnectionCgBuilder nodes(Consumer<SnippetCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new SnippetCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SnippetConnectionCgBuilder nodes(SnippetCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SnippetConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SnippetConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SnippetConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SnippetConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

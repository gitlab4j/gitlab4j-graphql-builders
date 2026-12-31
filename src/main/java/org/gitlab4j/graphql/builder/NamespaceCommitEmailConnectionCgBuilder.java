package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for NamespaceCommitEmail.
 */
public class NamespaceCommitEmailConnectionCgBuilder extends CgTypeBuilder<NamespaceCommitEmailConnectionCgBuilder> {

    public NamespaceCommitEmailConnectionCgBuilder() {
        super("NamespaceCommitEmailConnection");
    }

    /**
     * A list of edges.
     */
    public NamespaceCommitEmailConnectionCgBuilder edges(Consumer<NamespaceCommitEmailEdgeCgBuilder> selection) {
        return $_field("edges", new NamespaceCommitEmailEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public NamespaceCommitEmailConnectionCgBuilder edges(NamespaceCommitEmailEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public NamespaceCommitEmailConnectionCgBuilder edges(Consumer<NamespaceCommitEmailEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new NamespaceCommitEmailEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public NamespaceCommitEmailConnectionCgBuilder edges(NamespaceCommitEmailEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public NamespaceCommitEmailConnectionCgBuilder nodes(Consumer<NamespaceCommitEmailCgBuilder> selection) {
        return $_field("nodes", new NamespaceCommitEmailCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public NamespaceCommitEmailConnectionCgBuilder nodes(NamespaceCommitEmailCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public NamespaceCommitEmailConnectionCgBuilder nodes(Consumer<NamespaceCommitEmailCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new NamespaceCommitEmailCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public NamespaceCommitEmailConnectionCgBuilder nodes(NamespaceCommitEmailCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public NamespaceCommitEmailConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public NamespaceCommitEmailConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public NamespaceCommitEmailConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public NamespaceCommitEmailConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

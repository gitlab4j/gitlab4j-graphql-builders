package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for Namespace.
 */
public class NamespaceConnectionCgBuilder extends CgTypeBuilder<NamespaceConnectionCgBuilder> {

    public NamespaceConnectionCgBuilder() {
        super("NamespaceConnection");
    }

    /**
     * A list of edges.
     */
    public NamespaceConnectionCgBuilder edges(Consumer<NamespaceEdgeCgBuilder> selection) {
        return $_field("edges", new NamespaceEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public NamespaceConnectionCgBuilder edges(NamespaceEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public NamespaceConnectionCgBuilder edges(Consumer<NamespaceEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new NamespaceEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public NamespaceConnectionCgBuilder edges(NamespaceEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public NamespaceConnectionCgBuilder nodes(Consumer<NamespaceCgBuilder> selection) {
        return $_field("nodes", new NamespaceCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public NamespaceConnectionCgBuilder nodes(NamespaceCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public NamespaceConnectionCgBuilder nodes(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public NamespaceConnectionCgBuilder nodes(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public NamespaceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public NamespaceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public NamespaceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public NamespaceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

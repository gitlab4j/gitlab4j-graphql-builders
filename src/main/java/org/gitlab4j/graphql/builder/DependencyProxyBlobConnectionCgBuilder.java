package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DependencyProxyBlob.
 */
public class DependencyProxyBlobConnectionCgBuilder extends CgTypeBuilder<DependencyProxyBlobConnectionCgBuilder> {

    public DependencyProxyBlobConnectionCgBuilder() {
        super("DependencyProxyBlobConnection");
    }

    /**
     * A list of edges.
     */
    public DependencyProxyBlobConnectionCgBuilder edges(Consumer<DependencyProxyBlobEdgeCgBuilder> selection) {
        return $_field("edges", new DependencyProxyBlobEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DependencyProxyBlobConnectionCgBuilder edges(DependencyProxyBlobEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DependencyProxyBlobConnectionCgBuilder edges(Consumer<DependencyProxyBlobEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DependencyProxyBlobEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DependencyProxyBlobConnectionCgBuilder edges(DependencyProxyBlobEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DependencyProxyBlobConnectionCgBuilder nodes(Consumer<DependencyProxyBlobCgBuilder> selection) {
        return $_field("nodes", new DependencyProxyBlobCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DependencyProxyBlobConnectionCgBuilder nodes(DependencyProxyBlobCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DependencyProxyBlobConnectionCgBuilder nodes(Consumer<DependencyProxyBlobCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DependencyProxyBlobCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DependencyProxyBlobConnectionCgBuilder nodes(DependencyProxyBlobCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyProxyBlobConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyProxyBlobConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyProxyBlobConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyProxyBlobConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

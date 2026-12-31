package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DependencyProxyManifest.
 */
public class DependencyProxyManifestConnectionCgBuilder extends CgTypeBuilder<DependencyProxyManifestConnectionCgBuilder> {

    public DependencyProxyManifestConnectionCgBuilder() {
        super("DependencyProxyManifestConnection");
    }

    /**
     * A list of edges.
     */
    public DependencyProxyManifestConnectionCgBuilder edges(Consumer<DependencyProxyManifestEdgeCgBuilder> selection) {
        return $_field("edges", new DependencyProxyManifestEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DependencyProxyManifestConnectionCgBuilder edges(DependencyProxyManifestEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DependencyProxyManifestConnectionCgBuilder edges(Consumer<DependencyProxyManifestEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DependencyProxyManifestEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DependencyProxyManifestConnectionCgBuilder edges(DependencyProxyManifestEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DependencyProxyManifestConnectionCgBuilder nodes(Consumer<DependencyProxyManifestCgBuilder> selection) {
        return $_field("nodes", new DependencyProxyManifestCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DependencyProxyManifestConnectionCgBuilder nodes(DependencyProxyManifestCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DependencyProxyManifestConnectionCgBuilder nodes(Consumer<DependencyProxyManifestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DependencyProxyManifestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DependencyProxyManifestConnectionCgBuilder nodes(DependencyProxyManifestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyProxyManifestConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyProxyManifestConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyProxyManifestConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyProxyManifestConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

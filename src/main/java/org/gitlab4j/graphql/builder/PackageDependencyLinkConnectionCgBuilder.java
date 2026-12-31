package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PackageDependencyLink.
 */
public class PackageDependencyLinkConnectionCgBuilder extends CgTypeBuilder<PackageDependencyLinkConnectionCgBuilder> {

    public PackageDependencyLinkConnectionCgBuilder() {
        super("PackageDependencyLinkConnection");
    }

    /**
     * A list of edges.
     */
    public PackageDependencyLinkConnectionCgBuilder edges(Consumer<PackageDependencyLinkEdgeCgBuilder> selection) {
        return $_field("edges", new PackageDependencyLinkEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PackageDependencyLinkConnectionCgBuilder edges(PackageDependencyLinkEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PackageDependencyLinkConnectionCgBuilder edges(Consumer<PackageDependencyLinkEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PackageDependencyLinkEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PackageDependencyLinkConnectionCgBuilder edges(PackageDependencyLinkEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PackageDependencyLinkConnectionCgBuilder nodes(Consumer<PackageDependencyLinkCgBuilder> selection) {
        return $_field("nodes", new PackageDependencyLinkCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PackageDependencyLinkConnectionCgBuilder nodes(PackageDependencyLinkCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PackageDependencyLinkConnectionCgBuilder nodes(Consumer<PackageDependencyLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PackageDependencyLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PackageDependencyLinkConnectionCgBuilder nodes(PackageDependencyLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageDependencyLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageDependencyLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageDependencyLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageDependencyLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

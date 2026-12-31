package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PackageFile.
 */
public class PackageFileConnectionCgBuilder extends CgTypeBuilder<PackageFileConnectionCgBuilder> {

    public PackageFileConnectionCgBuilder() {
        super("PackageFileConnection");
    }

    /**
     * A list of edges.
     */
    public PackageFileConnectionCgBuilder edges(Consumer<PackageFileEdgeCgBuilder> selection) {
        return $_field("edges", new PackageFileEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PackageFileConnectionCgBuilder edges(PackageFileEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PackageFileConnectionCgBuilder edges(Consumer<PackageFileEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PackageFileEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PackageFileConnectionCgBuilder edges(PackageFileEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PackageFileConnectionCgBuilder nodes(Consumer<PackageFileCgBuilder> selection) {
        return $_field("nodes", new PackageFileCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PackageFileConnectionCgBuilder nodes(PackageFileCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PackageFileConnectionCgBuilder nodes(Consumer<PackageFileCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PackageFileCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PackageFileConnectionCgBuilder nodes(PackageFileCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageFileConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageFileConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageFileConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageFileConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

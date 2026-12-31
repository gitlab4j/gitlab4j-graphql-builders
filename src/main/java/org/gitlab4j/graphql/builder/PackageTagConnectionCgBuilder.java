package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PackageTag.
 */
public class PackageTagConnectionCgBuilder extends CgTypeBuilder<PackageTagConnectionCgBuilder> {

    public PackageTagConnectionCgBuilder() {
        super("PackageTagConnection");
    }

    /**
     * A list of edges.
     */
    public PackageTagConnectionCgBuilder edges(Consumer<PackageTagEdgeCgBuilder> selection) {
        return $_field("edges", new PackageTagEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PackageTagConnectionCgBuilder edges(PackageTagEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PackageTagConnectionCgBuilder edges(Consumer<PackageTagEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PackageTagEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PackageTagConnectionCgBuilder edges(PackageTagEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PackageTagConnectionCgBuilder nodes(Consumer<PackageTagCgBuilder> selection) {
        return $_field("nodes", new PackageTagCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PackageTagConnectionCgBuilder nodes(PackageTagCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PackageTagConnectionCgBuilder nodes(Consumer<PackageTagCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PackageTagCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PackageTagConnectionCgBuilder nodes(PackageTagCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageTagConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageTagConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageTagConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PackageTagConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ReleaseAssetLink.
 */
public class ReleaseAssetLinkConnectionCgBuilder extends CgTypeBuilder<ReleaseAssetLinkConnectionCgBuilder> {

    public ReleaseAssetLinkConnectionCgBuilder() {
        super("ReleaseAssetLinkConnection");
    }

    /**
     * A list of edges.
     */
    public ReleaseAssetLinkConnectionCgBuilder edges(Consumer<ReleaseAssetLinkEdgeCgBuilder> selection) {
        return $_field("edges", new ReleaseAssetLinkEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ReleaseAssetLinkConnectionCgBuilder edges(ReleaseAssetLinkEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ReleaseAssetLinkConnectionCgBuilder edges(Consumer<ReleaseAssetLinkEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ReleaseAssetLinkEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ReleaseAssetLinkConnectionCgBuilder edges(ReleaseAssetLinkEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ReleaseAssetLinkConnectionCgBuilder nodes(Consumer<ReleaseAssetLinkCgBuilder> selection) {
        return $_field("nodes", new ReleaseAssetLinkCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ReleaseAssetLinkConnectionCgBuilder nodes(ReleaseAssetLinkCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ReleaseAssetLinkConnectionCgBuilder nodes(Consumer<ReleaseAssetLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ReleaseAssetLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ReleaseAssetLinkConnectionCgBuilder nodes(ReleaseAssetLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ReleaseAssetLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ReleaseAssetLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ReleaseAssetLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ReleaseAssetLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

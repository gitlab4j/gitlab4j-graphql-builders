package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for MergeAccessLevel.
 */
public class MergeAccessLevelConnectionCgBuilder extends CgTypeBuilder<MergeAccessLevelConnectionCgBuilder> {

    public MergeAccessLevelConnectionCgBuilder() {
        super("MergeAccessLevelConnection");
    }

    /**
     * A list of edges.
     */
    public MergeAccessLevelConnectionCgBuilder edges(Consumer<MergeAccessLevelEdgeCgBuilder> selection) {
        return $_field("edges", new MergeAccessLevelEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public MergeAccessLevelConnectionCgBuilder edges(MergeAccessLevelEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public MergeAccessLevelConnectionCgBuilder edges(Consumer<MergeAccessLevelEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new MergeAccessLevelEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public MergeAccessLevelConnectionCgBuilder edges(MergeAccessLevelEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MergeAccessLevelConnectionCgBuilder nodes(Consumer<MergeAccessLevelCgBuilder> selection) {
        return $_field("nodes", new MergeAccessLevelCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public MergeAccessLevelConnectionCgBuilder nodes(MergeAccessLevelCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public MergeAccessLevelConnectionCgBuilder nodes(Consumer<MergeAccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new MergeAccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MergeAccessLevelConnectionCgBuilder nodes(MergeAccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeAccessLevelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeAccessLevelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeAccessLevelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeAccessLevelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

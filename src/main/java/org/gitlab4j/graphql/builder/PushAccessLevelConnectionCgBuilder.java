package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PushAccessLevel.
 */
public class PushAccessLevelConnectionCgBuilder extends CgTypeBuilder<PushAccessLevelConnectionCgBuilder> {

    public PushAccessLevelConnectionCgBuilder() {
        super("PushAccessLevelConnection");
    }

    /**
     * A list of edges.
     */
    public PushAccessLevelConnectionCgBuilder edges(Consumer<PushAccessLevelEdgeCgBuilder> selection) {
        return $_field("edges", new PushAccessLevelEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PushAccessLevelConnectionCgBuilder edges(PushAccessLevelEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PushAccessLevelConnectionCgBuilder edges(Consumer<PushAccessLevelEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PushAccessLevelEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PushAccessLevelConnectionCgBuilder edges(PushAccessLevelEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PushAccessLevelConnectionCgBuilder nodes(Consumer<PushAccessLevelCgBuilder> selection) {
        return $_field("nodes", new PushAccessLevelCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PushAccessLevelConnectionCgBuilder nodes(PushAccessLevelCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PushAccessLevelConnectionCgBuilder nodes(Consumer<PushAccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PushAccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PushAccessLevelConnectionCgBuilder nodes(PushAccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PushAccessLevelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PushAccessLevelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PushAccessLevelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PushAccessLevelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

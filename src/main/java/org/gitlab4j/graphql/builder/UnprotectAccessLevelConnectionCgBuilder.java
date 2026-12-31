package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for UnprotectAccessLevel.
 */
public class UnprotectAccessLevelConnectionCgBuilder extends CgTypeBuilder<UnprotectAccessLevelConnectionCgBuilder> {

    public UnprotectAccessLevelConnectionCgBuilder() {
        super("UnprotectAccessLevelConnection");
    }

    /**
     * A list of edges.
     */
    public UnprotectAccessLevelConnectionCgBuilder edges(Consumer<UnprotectAccessLevelEdgeCgBuilder> selection) {
        return $_field("edges", new UnprotectAccessLevelEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public UnprotectAccessLevelConnectionCgBuilder edges(UnprotectAccessLevelEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public UnprotectAccessLevelConnectionCgBuilder edges(Consumer<UnprotectAccessLevelEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new UnprotectAccessLevelEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public UnprotectAccessLevelConnectionCgBuilder edges(UnprotectAccessLevelEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public UnprotectAccessLevelConnectionCgBuilder nodes(Consumer<UnprotectAccessLevelCgBuilder> selection) {
        return $_field("nodes", new UnprotectAccessLevelCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public UnprotectAccessLevelConnectionCgBuilder nodes(UnprotectAccessLevelCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public UnprotectAccessLevelConnectionCgBuilder nodes(Consumer<UnprotectAccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new UnprotectAccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public UnprotectAccessLevelConnectionCgBuilder nodes(UnprotectAccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public UnprotectAccessLevelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public UnprotectAccessLevelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public UnprotectAccessLevelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public UnprotectAccessLevelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DependencyLocation.
 */
public class DependencyLocationConnectionCgBuilder extends CgTypeBuilder<DependencyLocationConnectionCgBuilder> {

    public DependencyLocationConnectionCgBuilder() {
        super("DependencyLocationConnection");
    }

    /**
     * A list of edges.
     */
    public DependencyLocationConnectionCgBuilder edges(Consumer<DependencyLocationEdgeCgBuilder> selection) {
        return $_field("edges", new DependencyLocationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DependencyLocationConnectionCgBuilder edges(DependencyLocationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DependencyLocationConnectionCgBuilder edges(Consumer<DependencyLocationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DependencyLocationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DependencyLocationConnectionCgBuilder edges(DependencyLocationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DependencyLocationConnectionCgBuilder nodes(Consumer<DependencyLocationCgBuilder> selection) {
        return $_field("nodes", new DependencyLocationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DependencyLocationConnectionCgBuilder nodes(DependencyLocationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DependencyLocationConnectionCgBuilder nodes(Consumer<DependencyLocationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DependencyLocationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DependencyLocationConnectionCgBuilder nodes(DependencyLocationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyLocationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyLocationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyLocationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyLocationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

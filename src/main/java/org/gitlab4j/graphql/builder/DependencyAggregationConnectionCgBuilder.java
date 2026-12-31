package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DependencyAggregation.
 */
public class DependencyAggregationConnectionCgBuilder extends CgTypeBuilder<DependencyAggregationConnectionCgBuilder> {

    public DependencyAggregationConnectionCgBuilder() {
        super("DependencyAggregationConnection");
    }

    /**
     * A list of edges.
     */
    public DependencyAggregationConnectionCgBuilder edges(Consumer<DependencyAggregationEdgeCgBuilder> selection) {
        return $_field("edges", new DependencyAggregationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DependencyAggregationConnectionCgBuilder edges(DependencyAggregationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DependencyAggregationConnectionCgBuilder edges(Consumer<DependencyAggregationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DependencyAggregationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DependencyAggregationConnectionCgBuilder edges(DependencyAggregationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DependencyAggregationConnectionCgBuilder nodes(Consumer<DependencyAggregationCgBuilder> selection) {
        return $_field("nodes", new DependencyAggregationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DependencyAggregationConnectionCgBuilder nodes(DependencyAggregationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DependencyAggregationConnectionCgBuilder nodes(Consumer<DependencyAggregationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DependencyAggregationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DependencyAggregationConnectionCgBuilder nodes(DependencyAggregationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyAggregationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyAggregationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyAggregationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DependencyAggregationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

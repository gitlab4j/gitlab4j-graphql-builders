package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DoraPerformanceScoreCount.
 */
public class DoraPerformanceScoreCountConnectionCgBuilder extends CgTypeBuilder<DoraPerformanceScoreCountConnectionCgBuilder> {

    public DoraPerformanceScoreCountConnectionCgBuilder() {
        super("DoraPerformanceScoreCountConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder $_addAllFields() {
        $_field("noDoraDataProjectsCount");
        $_field("totalProjectsCount");
        return this;
    }

    /**
     * A list of edges.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder edges(Consumer<DoraPerformanceScoreCountEdgeCgBuilder> selection) {
        return $_field("edges", new DoraPerformanceScoreCountEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder edges(DoraPerformanceScoreCountEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder edges(Consumer<DoraPerformanceScoreCountEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DoraPerformanceScoreCountEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder edges(DoraPerformanceScoreCountEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of projects without any DORA scores within the scope.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder noDoraDataProjectsCount() {
        return $_field("noDoraDataProjectsCount");
    }

    /**
     * Count of projects without any DORA scores within the scope.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder noDoraDataProjectsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("noDoraDataProjectsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder nodes(Consumer<DoraPerformanceScoreCountCgBuilder> selection) {
        return $_field("nodes", new DoraPerformanceScoreCountCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder nodes(DoraPerformanceScoreCountCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder nodes(Consumer<DoraPerformanceScoreCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DoraPerformanceScoreCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder nodes(DoraPerformanceScoreCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of total projects.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder totalProjectsCount() {
        return $_field("totalProjectsCount");
    }

    /**
     * Count of total projects.
     */
    public DoraPerformanceScoreCountConnectionCgBuilder totalProjectsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalProjectsCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

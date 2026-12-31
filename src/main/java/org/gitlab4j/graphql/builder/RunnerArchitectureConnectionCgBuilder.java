package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for RunnerArchitecture.
 */
public class RunnerArchitectureConnectionCgBuilder extends CgTypeBuilder<RunnerArchitectureConnectionCgBuilder> {

    public RunnerArchitectureConnectionCgBuilder() {
        super("RunnerArchitectureConnection");
    }

    /**
     * A list of edges.
     */
    public RunnerArchitectureConnectionCgBuilder edges(Consumer<RunnerArchitectureEdgeCgBuilder> selection) {
        return $_field("edges", new RunnerArchitectureEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public RunnerArchitectureConnectionCgBuilder edges(RunnerArchitectureEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public RunnerArchitectureConnectionCgBuilder edges(Consumer<RunnerArchitectureEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new RunnerArchitectureEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public RunnerArchitectureConnectionCgBuilder edges(RunnerArchitectureEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public RunnerArchitectureConnectionCgBuilder nodes(Consumer<RunnerArchitectureCgBuilder> selection) {
        return $_field("nodes", new RunnerArchitectureCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public RunnerArchitectureConnectionCgBuilder nodes(RunnerArchitectureCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public RunnerArchitectureConnectionCgBuilder nodes(Consumer<RunnerArchitectureCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new RunnerArchitectureCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public RunnerArchitectureConnectionCgBuilder nodes(RunnerArchitectureCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public RunnerArchitectureConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public RunnerArchitectureConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public RunnerArchitectureConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public RunnerArchitectureConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

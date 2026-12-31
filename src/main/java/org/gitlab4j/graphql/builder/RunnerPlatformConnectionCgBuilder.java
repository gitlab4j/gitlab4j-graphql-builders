package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for RunnerPlatform.
 */
public class RunnerPlatformConnectionCgBuilder extends CgTypeBuilder<RunnerPlatformConnectionCgBuilder> {

    public RunnerPlatformConnectionCgBuilder() {
        super("RunnerPlatformConnection");
    }

    /**
     * A list of edges.
     */
    public RunnerPlatformConnectionCgBuilder edges(Consumer<RunnerPlatformEdgeCgBuilder> selection) {
        return $_field("edges", new RunnerPlatformEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public RunnerPlatformConnectionCgBuilder edges(RunnerPlatformEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public RunnerPlatformConnectionCgBuilder edges(Consumer<RunnerPlatformEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new RunnerPlatformEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public RunnerPlatformConnectionCgBuilder edges(RunnerPlatformEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public RunnerPlatformConnectionCgBuilder nodes(Consumer<RunnerPlatformCgBuilder> selection) {
        return $_field("nodes", new RunnerPlatformCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public RunnerPlatformConnectionCgBuilder nodes(RunnerPlatformCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public RunnerPlatformConnectionCgBuilder nodes(Consumer<RunnerPlatformCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new RunnerPlatformCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public RunnerPlatformConnectionCgBuilder nodes(RunnerPlatformCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public RunnerPlatformConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public RunnerPlatformConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public RunnerPlatformConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public RunnerPlatformConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

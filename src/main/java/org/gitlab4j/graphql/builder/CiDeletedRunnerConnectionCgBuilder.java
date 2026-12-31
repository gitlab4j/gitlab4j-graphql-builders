package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiDeletedRunner.
 */
public class CiDeletedRunnerConnectionCgBuilder extends CgTypeBuilder<CiDeletedRunnerConnectionCgBuilder> {

    public CiDeletedRunnerConnectionCgBuilder() {
        super("CiDeletedRunnerConnection");
    }

    /**
     * A list of edges.
     */
    public CiDeletedRunnerConnectionCgBuilder edges(Consumer<CiDeletedRunnerEdgeCgBuilder> selection) {
        return $_field("edges", new CiDeletedRunnerEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiDeletedRunnerConnectionCgBuilder edges(CiDeletedRunnerEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiDeletedRunnerConnectionCgBuilder edges(Consumer<CiDeletedRunnerEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiDeletedRunnerEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiDeletedRunnerConnectionCgBuilder edges(CiDeletedRunnerEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiDeletedRunnerConnectionCgBuilder nodes(Consumer<CiDeletedRunnerCgBuilder> selection) {
        return $_field("nodes", new CiDeletedRunnerCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiDeletedRunnerConnectionCgBuilder nodes(CiDeletedRunnerCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiDeletedRunnerConnectionCgBuilder nodes(Consumer<CiDeletedRunnerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiDeletedRunnerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiDeletedRunnerConnectionCgBuilder nodes(CiDeletedRunnerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiDeletedRunnerConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiDeletedRunnerConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiDeletedRunnerConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiDeletedRunnerConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

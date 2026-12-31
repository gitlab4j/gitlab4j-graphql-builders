package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DuoWorkflow.
 */
public class DuoWorkflowConnectionCgBuilder extends CgTypeBuilder<DuoWorkflowConnectionCgBuilder> {

    public DuoWorkflowConnectionCgBuilder() {
        super("DuoWorkflowConnection");
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowConnectionCgBuilder edges(Consumer<DuoWorkflowEdgeCgBuilder> selection) {
        return $_field("edges", new DuoWorkflowEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowConnectionCgBuilder edges(DuoWorkflowEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowConnectionCgBuilder edges(Consumer<DuoWorkflowEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DuoWorkflowEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowConnectionCgBuilder edges(DuoWorkflowEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowConnectionCgBuilder nodes(Consumer<DuoWorkflowCgBuilder> selection) {
        return $_field("nodes", new DuoWorkflowCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowConnectionCgBuilder nodes(DuoWorkflowCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowConnectionCgBuilder nodes(Consumer<DuoWorkflowCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DuoWorkflowCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowConnectionCgBuilder nodes(DuoWorkflowCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

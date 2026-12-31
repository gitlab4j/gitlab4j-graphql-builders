package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DuoWorkflowWorkItemLink.
 */
public class DuoWorkflowWorkItemLinkConnectionCgBuilder extends CgTypeBuilder<DuoWorkflowWorkItemLinkConnectionCgBuilder> {

    public DuoWorkflowWorkItemLinkConnectionCgBuilder() {
        super("DuoWorkflowWorkItemLinkConnection");
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowWorkItemLinkConnectionCgBuilder edges(Consumer<DuoWorkflowWorkItemLinkEdgeCgBuilder> selection) {
        return $_field("edges", new DuoWorkflowWorkItemLinkEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowWorkItemLinkConnectionCgBuilder edges(DuoWorkflowWorkItemLinkEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowWorkItemLinkConnectionCgBuilder edges(Consumer<DuoWorkflowWorkItemLinkEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DuoWorkflowWorkItemLinkEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowWorkItemLinkConnectionCgBuilder edges(DuoWorkflowWorkItemLinkEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowWorkItemLinkConnectionCgBuilder nodes(Consumer<DuoWorkflowWorkItemLinkCgBuilder> selection) {
        return $_field("nodes", new DuoWorkflowWorkItemLinkCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowWorkItemLinkConnectionCgBuilder nodes(DuoWorkflowWorkItemLinkCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowWorkItemLinkConnectionCgBuilder nodes(Consumer<DuoWorkflowWorkItemLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DuoWorkflowWorkItemLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowWorkItemLinkConnectionCgBuilder nodes(DuoWorkflowWorkItemLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowWorkItemLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowWorkItemLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowWorkItemLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowWorkItemLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for WorkItemRelatedBranch.
 */
public class WorkItemRelatedBranchConnectionCgBuilder extends CgTypeBuilder<WorkItemRelatedBranchConnectionCgBuilder> {

    public WorkItemRelatedBranchConnectionCgBuilder() {
        super("WorkItemRelatedBranchConnection");
    }

    /**
     * A list of edges.
     */
    public WorkItemRelatedBranchConnectionCgBuilder edges(Consumer<WorkItemRelatedBranchEdgeCgBuilder> selection) {
        return $_field("edges", new WorkItemRelatedBranchEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemRelatedBranchConnectionCgBuilder edges(WorkItemRelatedBranchEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemRelatedBranchConnectionCgBuilder edges(Consumer<WorkItemRelatedBranchEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new WorkItemRelatedBranchEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public WorkItemRelatedBranchConnectionCgBuilder edges(WorkItemRelatedBranchEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemRelatedBranchConnectionCgBuilder nodes(Consumer<WorkItemRelatedBranchCgBuilder> selection) {
        return $_field("nodes", new WorkItemRelatedBranchCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemRelatedBranchConnectionCgBuilder nodes(WorkItemRelatedBranchCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemRelatedBranchConnectionCgBuilder nodes(Consumer<WorkItemRelatedBranchCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new WorkItemRelatedBranchCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemRelatedBranchConnectionCgBuilder nodes(WorkItemRelatedBranchCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemRelatedBranchConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemRelatedBranchConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemRelatedBranchConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemRelatedBranchConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

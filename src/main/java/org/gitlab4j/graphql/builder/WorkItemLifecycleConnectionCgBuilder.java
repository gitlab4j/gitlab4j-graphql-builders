package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for WorkItemLifecycle.
 */
public class WorkItemLifecycleConnectionCgBuilder extends CgTypeBuilder<WorkItemLifecycleConnectionCgBuilder> {

    public WorkItemLifecycleConnectionCgBuilder() {
        super("WorkItemLifecycleConnection");
    }

    /**
     * A list of edges.
     */
    public WorkItemLifecycleConnectionCgBuilder edges(Consumer<WorkItemLifecycleEdgeCgBuilder> selection) {
        return $_field("edges", new WorkItemLifecycleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemLifecycleConnectionCgBuilder edges(WorkItemLifecycleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemLifecycleConnectionCgBuilder edges(Consumer<WorkItemLifecycleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new WorkItemLifecycleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public WorkItemLifecycleConnectionCgBuilder edges(WorkItemLifecycleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemLifecycleConnectionCgBuilder nodes(Consumer<WorkItemLifecycleCgBuilder> selection) {
        return $_field("nodes", new WorkItemLifecycleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemLifecycleConnectionCgBuilder nodes(WorkItemLifecycleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemLifecycleConnectionCgBuilder nodes(Consumer<WorkItemLifecycleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new WorkItemLifecycleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemLifecycleConnectionCgBuilder nodes(WorkItemLifecycleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemLifecycleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemLifecycleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemLifecycleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemLifecycleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for WorkItemLinkedResource.
 */
public class WorkItemLinkedResourceConnectionCgBuilder extends CgTypeBuilder<WorkItemLinkedResourceConnectionCgBuilder> {

    public WorkItemLinkedResourceConnectionCgBuilder() {
        super("WorkItemLinkedResourceConnection");
    }

    /**
     * A list of edges.
     */
    public WorkItemLinkedResourceConnectionCgBuilder edges(Consumer<WorkItemLinkedResourceEdgeCgBuilder> selection) {
        return $_field("edges", new WorkItemLinkedResourceEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemLinkedResourceConnectionCgBuilder edges(WorkItemLinkedResourceEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemLinkedResourceConnectionCgBuilder edges(Consumer<WorkItemLinkedResourceEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new WorkItemLinkedResourceEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public WorkItemLinkedResourceConnectionCgBuilder edges(WorkItemLinkedResourceEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemLinkedResourceConnectionCgBuilder nodes(Consumer<WorkItemLinkedResourceCgBuilder> selection) {
        return $_field("nodes", new WorkItemLinkedResourceCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemLinkedResourceConnectionCgBuilder nodes(WorkItemLinkedResourceCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemLinkedResourceConnectionCgBuilder nodes(Consumer<WorkItemLinkedResourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new WorkItemLinkedResourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemLinkedResourceConnectionCgBuilder nodes(WorkItemLinkedResourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemLinkedResourceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemLinkedResourceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemLinkedResourceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemLinkedResourceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for WorkItemSavedViewType.
 */
public class WorkItemSavedViewTypeConnectionCgBuilder extends CgTypeBuilder<WorkItemSavedViewTypeConnectionCgBuilder> {

    public WorkItemSavedViewTypeConnectionCgBuilder() {
        super("WorkItemSavedViewTypeConnection");
    }

    /**
     * A list of edges.
     */
    public WorkItemSavedViewTypeConnectionCgBuilder edges(Consumer<WorkItemSavedViewTypeEdgeCgBuilder> selection) {
        return $_field("edges", new WorkItemSavedViewTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemSavedViewTypeConnectionCgBuilder edges(WorkItemSavedViewTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemSavedViewTypeConnectionCgBuilder edges(Consumer<WorkItemSavedViewTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new WorkItemSavedViewTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public WorkItemSavedViewTypeConnectionCgBuilder edges(WorkItemSavedViewTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemSavedViewTypeConnectionCgBuilder nodes(Consumer<WorkItemSavedViewTypeCgBuilder> selection) {
        return $_field("nodes", new WorkItemSavedViewTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemSavedViewTypeConnectionCgBuilder nodes(WorkItemSavedViewTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemSavedViewTypeConnectionCgBuilder nodes(Consumer<WorkItemSavedViewTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new WorkItemSavedViewTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemSavedViewTypeConnectionCgBuilder nodes(WorkItemSavedViewTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemSavedViewTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemSavedViewTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemSavedViewTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemSavedViewTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

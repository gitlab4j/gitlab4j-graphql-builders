package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for WorkItemClosingMergeRequest.
 */
public class WorkItemClosingMergeRequestConnectionCgBuilder extends CgTypeBuilder<WorkItemClosingMergeRequestConnectionCgBuilder> {

    public WorkItemClosingMergeRequestConnectionCgBuilder() {
        super("WorkItemClosingMergeRequestConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Number of merge requests that close the work item on merge.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of merge requests that close the work item on merge.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder edges(Consumer<WorkItemClosingMergeRequestEdgeCgBuilder> selection) {
        return $_field("edges", new WorkItemClosingMergeRequestEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder edges(WorkItemClosingMergeRequestEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder edges(Consumer<WorkItemClosingMergeRequestEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new WorkItemClosingMergeRequestEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder edges(WorkItemClosingMergeRequestEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder nodes(Consumer<WorkItemClosingMergeRequestCgBuilder> selection) {
        return $_field("nodes", new WorkItemClosingMergeRequestCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder nodes(WorkItemClosingMergeRequestCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder nodes(Consumer<WorkItemClosingMergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new WorkItemClosingMergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder nodes(WorkItemClosingMergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemClosingMergeRequestConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

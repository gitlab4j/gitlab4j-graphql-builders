package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for WorkItemDecisionOption.
 */
public class WorkItemDecisionOptionConnectionCgBuilder extends CgTypeBuilder<WorkItemDecisionOptionConnectionCgBuilder> {

    public WorkItemDecisionOptionConnectionCgBuilder() {
        super("WorkItemDecisionOptionConnection");
    }

    /**
     * A list of edges.
     */
    public WorkItemDecisionOptionConnectionCgBuilder edges(Consumer<WorkItemDecisionOptionEdgeCgBuilder> selection) {
        return $_field("edges", new WorkItemDecisionOptionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemDecisionOptionConnectionCgBuilder edges(WorkItemDecisionOptionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public WorkItemDecisionOptionConnectionCgBuilder edges(Consumer<WorkItemDecisionOptionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new WorkItemDecisionOptionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public WorkItemDecisionOptionConnectionCgBuilder edges(WorkItemDecisionOptionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemDecisionOptionConnectionCgBuilder nodes(Consumer<WorkItemDecisionOptionCgBuilder> selection) {
        return $_field("nodes", new WorkItemDecisionOptionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemDecisionOptionConnectionCgBuilder nodes(WorkItemDecisionOptionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public WorkItemDecisionOptionConnectionCgBuilder nodes(Consumer<WorkItemDecisionOptionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new WorkItemDecisionOptionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkItemDecisionOptionConnectionCgBuilder nodes(WorkItemDecisionOptionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemDecisionOptionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemDecisionOptionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemDecisionOptionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkItemDecisionOptionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

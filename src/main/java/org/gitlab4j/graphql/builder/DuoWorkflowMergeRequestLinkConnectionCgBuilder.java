package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DuoWorkflowMergeRequestLink.
 */
public class DuoWorkflowMergeRequestLinkConnectionCgBuilder extends CgTypeBuilder<DuoWorkflowMergeRequestLinkConnectionCgBuilder> {

    public DuoWorkflowMergeRequestLinkConnectionCgBuilder() {
        super("DuoWorkflowMergeRequestLinkConnection");
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowMergeRequestLinkConnectionCgBuilder edges(Consumer<DuoWorkflowMergeRequestLinkEdgeCgBuilder> selection) {
        return $_field("edges", new DuoWorkflowMergeRequestLinkEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowMergeRequestLinkConnectionCgBuilder edges(DuoWorkflowMergeRequestLinkEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowMergeRequestLinkConnectionCgBuilder edges(Consumer<DuoWorkflowMergeRequestLinkEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DuoWorkflowMergeRequestLinkEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowMergeRequestLinkConnectionCgBuilder edges(DuoWorkflowMergeRequestLinkEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowMergeRequestLinkConnectionCgBuilder nodes(Consumer<DuoWorkflowMergeRequestLinkCgBuilder> selection) {
        return $_field("nodes", new DuoWorkflowMergeRequestLinkCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowMergeRequestLinkConnectionCgBuilder nodes(DuoWorkflowMergeRequestLinkCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowMergeRequestLinkConnectionCgBuilder nodes(Consumer<DuoWorkflowMergeRequestLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DuoWorkflowMergeRequestLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowMergeRequestLinkConnectionCgBuilder nodes(DuoWorkflowMergeRequestLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowMergeRequestLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowMergeRequestLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowMergeRequestLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowMergeRequestLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

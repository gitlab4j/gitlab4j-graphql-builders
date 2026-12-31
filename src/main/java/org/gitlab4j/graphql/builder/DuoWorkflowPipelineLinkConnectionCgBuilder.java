package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DuoWorkflowPipelineLink.
 */
public class DuoWorkflowPipelineLinkConnectionCgBuilder extends CgTypeBuilder<DuoWorkflowPipelineLinkConnectionCgBuilder> {

    public DuoWorkflowPipelineLinkConnectionCgBuilder() {
        super("DuoWorkflowPipelineLinkConnection");
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowPipelineLinkConnectionCgBuilder edges(Consumer<DuoWorkflowPipelineLinkEdgeCgBuilder> selection) {
        return $_field("edges", new DuoWorkflowPipelineLinkEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowPipelineLinkConnectionCgBuilder edges(DuoWorkflowPipelineLinkEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowPipelineLinkConnectionCgBuilder edges(Consumer<DuoWorkflowPipelineLinkEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DuoWorkflowPipelineLinkEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowPipelineLinkConnectionCgBuilder edges(DuoWorkflowPipelineLinkEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowPipelineLinkConnectionCgBuilder nodes(Consumer<DuoWorkflowPipelineLinkCgBuilder> selection) {
        return $_field("nodes", new DuoWorkflowPipelineLinkCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowPipelineLinkConnectionCgBuilder nodes(DuoWorkflowPipelineLinkCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowPipelineLinkConnectionCgBuilder nodes(Consumer<DuoWorkflowPipelineLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DuoWorkflowPipelineLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowPipelineLinkConnectionCgBuilder nodes(DuoWorkflowPipelineLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowPipelineLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowPipelineLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowPipelineLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowPipelineLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

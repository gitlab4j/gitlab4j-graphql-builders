package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DuoWorkflowWorkflowLink.
 */
public class DuoWorkflowWorkflowLinkConnectionCgBuilder extends CgTypeBuilder<DuoWorkflowWorkflowLinkConnectionCgBuilder> {

    public DuoWorkflowWorkflowLinkConnectionCgBuilder() {
        super("DuoWorkflowWorkflowLinkConnection");
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowWorkflowLinkConnectionCgBuilder edges(Consumer<DuoWorkflowWorkflowLinkEdgeCgBuilder> selection) {
        return $_field("edges", new DuoWorkflowWorkflowLinkEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowWorkflowLinkConnectionCgBuilder edges(DuoWorkflowWorkflowLinkEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowWorkflowLinkConnectionCgBuilder edges(Consumer<DuoWorkflowWorkflowLinkEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DuoWorkflowWorkflowLinkEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowWorkflowLinkConnectionCgBuilder edges(DuoWorkflowWorkflowLinkEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowWorkflowLinkConnectionCgBuilder nodes(Consumer<DuoWorkflowWorkflowLinkCgBuilder> selection) {
        return $_field("nodes", new DuoWorkflowWorkflowLinkCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowWorkflowLinkConnectionCgBuilder nodes(DuoWorkflowWorkflowLinkCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowWorkflowLinkConnectionCgBuilder nodes(Consumer<DuoWorkflowWorkflowLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DuoWorkflowWorkflowLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowWorkflowLinkConnectionCgBuilder nodes(DuoWorkflowWorkflowLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowWorkflowLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowWorkflowLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowWorkflowLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowWorkflowLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

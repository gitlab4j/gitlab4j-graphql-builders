package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DuoWorkflowNoteLink.
 */
public class DuoWorkflowNoteLinkConnectionCgBuilder extends CgTypeBuilder<DuoWorkflowNoteLinkConnectionCgBuilder> {

    public DuoWorkflowNoteLinkConnectionCgBuilder() {
        super("DuoWorkflowNoteLinkConnection");
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowNoteLinkConnectionCgBuilder edges(Consumer<DuoWorkflowNoteLinkEdgeCgBuilder> selection) {
        return $_field("edges", new DuoWorkflowNoteLinkEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowNoteLinkConnectionCgBuilder edges(DuoWorkflowNoteLinkEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowNoteLinkConnectionCgBuilder edges(Consumer<DuoWorkflowNoteLinkEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DuoWorkflowNoteLinkEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowNoteLinkConnectionCgBuilder edges(DuoWorkflowNoteLinkEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowNoteLinkConnectionCgBuilder nodes(Consumer<DuoWorkflowNoteLinkCgBuilder> selection) {
        return $_field("nodes", new DuoWorkflowNoteLinkCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowNoteLinkConnectionCgBuilder nodes(DuoWorkflowNoteLinkCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowNoteLinkConnectionCgBuilder nodes(Consumer<DuoWorkflowNoteLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DuoWorkflowNoteLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowNoteLinkConnectionCgBuilder nodes(DuoWorkflowNoteLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowNoteLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowNoteLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowNoteLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowNoteLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

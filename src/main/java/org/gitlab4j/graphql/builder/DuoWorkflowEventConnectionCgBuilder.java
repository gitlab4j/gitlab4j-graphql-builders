package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DuoWorkflowEvent.
 */
public class DuoWorkflowEventConnectionCgBuilder extends CgTypeBuilder<DuoWorkflowEventConnectionCgBuilder> {

    public DuoWorkflowEventConnectionCgBuilder() {
        super("DuoWorkflowEventConnection");
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowEventConnectionCgBuilder edges(Consumer<DuoWorkflowEventEdgeCgBuilder> selection) {
        return $_field("edges", new DuoWorkflowEventEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowEventConnectionCgBuilder edges(DuoWorkflowEventEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowEventConnectionCgBuilder edges(Consumer<DuoWorkflowEventEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DuoWorkflowEventEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DuoWorkflowEventConnectionCgBuilder edges(DuoWorkflowEventEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowEventConnectionCgBuilder nodes(Consumer<DuoWorkflowEventCgBuilder> selection) {
        return $_field("nodes", new DuoWorkflowEventCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowEventConnectionCgBuilder nodes(DuoWorkflowEventCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowEventConnectionCgBuilder nodes(Consumer<DuoWorkflowEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DuoWorkflowEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DuoWorkflowEventConnectionCgBuilder nodes(DuoWorkflowEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DuoWorkflowEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

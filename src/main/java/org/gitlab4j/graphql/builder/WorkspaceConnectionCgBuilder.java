package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for Workspace.
 */
public class WorkspaceConnectionCgBuilder extends CgTypeBuilder<WorkspaceConnectionCgBuilder> {

    public WorkspaceConnectionCgBuilder() {
        super("WorkspaceConnection");
    }

    /**
     * A list of edges.
     */
    public WorkspaceConnectionCgBuilder edges(Consumer<WorkspaceEdgeCgBuilder> selection) {
        return $_field("edges", new WorkspaceEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public WorkspaceConnectionCgBuilder edges(WorkspaceEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public WorkspaceConnectionCgBuilder edges(Consumer<WorkspaceEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new WorkspaceEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public WorkspaceConnectionCgBuilder edges(WorkspaceEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkspaceConnectionCgBuilder nodes(Consumer<WorkspaceCgBuilder> selection) {
        return $_field("nodes", new WorkspaceCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public WorkspaceConnectionCgBuilder nodes(WorkspaceCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public WorkspaceConnectionCgBuilder nodes(Consumer<WorkspaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new WorkspaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WorkspaceConnectionCgBuilder nodes(WorkspaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkspaceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkspaceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkspaceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WorkspaceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

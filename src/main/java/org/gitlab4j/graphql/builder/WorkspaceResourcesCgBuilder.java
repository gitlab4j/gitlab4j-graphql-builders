package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Resource specifications of the workspace container.
 */
public class WorkspaceResourcesCgBuilder extends CgTypeBuilder<WorkspaceResourcesCgBuilder> {

    public WorkspaceResourcesCgBuilder() {
        super("WorkspaceResources");
    }

    /**
     * Limits for the requested container resources of a workspace.
     */
    public WorkspaceResourcesCgBuilder limits(Consumer<ResourceQuotasCgBuilder> selection) {
        return $_field("limits", new ResourceQuotasCgBuilder(), selection);
    }

    /**
     * Limits for the requested container resources of a workspace.
     */
    public WorkspaceResourcesCgBuilder limits(ResourceQuotasCgBuilder selection) {
        return $_field("limits", selection);
    }

    /**
     * Limits for the requested container resources of a workspace.
     */
    public WorkspaceResourcesCgBuilder limits(Consumer<ResourceQuotasCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("limits", new ResourceQuotasCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Limits for the requested container resources of a workspace.
     */
    public WorkspaceResourcesCgBuilder limits(ResourceQuotasCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("limits", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Requested resources for the container of a workspace.
     */
    public WorkspaceResourcesCgBuilder requests(Consumer<ResourceQuotasCgBuilder> selection) {
        return $_field("requests", new ResourceQuotasCgBuilder(), selection);
    }

    /**
     * Requested resources for the container of a workspace.
     */
    public WorkspaceResourcesCgBuilder requests(ResourceQuotasCgBuilder selection) {
        return $_field("requests", selection);
    }

    /**
     * Requested resources for the container of a workspace.
     */
    public WorkspaceResourcesCgBuilder requests(Consumer<ResourceQuotasCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requests", new ResourceQuotasCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Requested resources for the container of a workspace.
     */
    public WorkspaceResourcesCgBuilder requests(ResourceQuotasCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requests", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ProjectSecretsPermission.
 */
public class ProjectSecretsPermissionConnectionCgBuilder extends CgTypeBuilder<ProjectSecretsPermissionConnectionCgBuilder> {

    public ProjectSecretsPermissionConnectionCgBuilder() {
        super("ProjectSecretsPermissionConnection");
    }

    /**
     * A list of edges.
     */
    public ProjectSecretsPermissionConnectionCgBuilder edges(Consumer<ProjectSecretsPermissionEdgeCgBuilder> selection) {
        return $_field("edges", new ProjectSecretsPermissionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ProjectSecretsPermissionConnectionCgBuilder edges(ProjectSecretsPermissionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ProjectSecretsPermissionConnectionCgBuilder edges(Consumer<ProjectSecretsPermissionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ProjectSecretsPermissionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ProjectSecretsPermissionConnectionCgBuilder edges(ProjectSecretsPermissionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectSecretsPermissionConnectionCgBuilder nodes(Consumer<ProjectSecretsPermissionCgBuilder> selection) {
        return $_field("nodes", new ProjectSecretsPermissionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectSecretsPermissionConnectionCgBuilder nodes(ProjectSecretsPermissionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectSecretsPermissionConnectionCgBuilder nodes(Consumer<ProjectSecretsPermissionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ProjectSecretsPermissionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectSecretsPermissionConnectionCgBuilder nodes(ProjectSecretsPermissionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectSecretsPermissionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectSecretsPermissionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectSecretsPermissionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectSecretsPermissionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

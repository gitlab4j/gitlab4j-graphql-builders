package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for GroupSecretsPermission.
 */
public class GroupSecretsPermissionConnectionCgBuilder extends CgTypeBuilder<GroupSecretsPermissionConnectionCgBuilder> {

    public GroupSecretsPermissionConnectionCgBuilder() {
        super("GroupSecretsPermissionConnection");
    }

    /**
     * A list of edges.
     */
    public GroupSecretsPermissionConnectionCgBuilder edges(Consumer<GroupSecretsPermissionEdgeCgBuilder> selection) {
        return $_field("edges", new GroupSecretsPermissionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public GroupSecretsPermissionConnectionCgBuilder edges(GroupSecretsPermissionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public GroupSecretsPermissionConnectionCgBuilder edges(Consumer<GroupSecretsPermissionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new GroupSecretsPermissionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GroupSecretsPermissionConnectionCgBuilder edges(GroupSecretsPermissionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GroupSecretsPermissionConnectionCgBuilder nodes(Consumer<GroupSecretsPermissionCgBuilder> selection) {
        return $_field("nodes", new GroupSecretsPermissionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public GroupSecretsPermissionConnectionCgBuilder nodes(GroupSecretsPermissionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public GroupSecretsPermissionConnectionCgBuilder nodes(Consumer<GroupSecretsPermissionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new GroupSecretsPermissionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GroupSecretsPermissionConnectionCgBuilder nodes(GroupSecretsPermissionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupSecretsPermissionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupSecretsPermissionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupSecretsPermissionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupSecretsPermissionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

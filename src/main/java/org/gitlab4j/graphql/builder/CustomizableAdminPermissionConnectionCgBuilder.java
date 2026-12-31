package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CustomizableAdminPermission.
 */
public class CustomizableAdminPermissionConnectionCgBuilder extends CgTypeBuilder<CustomizableAdminPermissionConnectionCgBuilder> {

    public CustomizableAdminPermissionConnectionCgBuilder() {
        super("CustomizableAdminPermissionConnection");
    }

    /**
     * A list of edges.
     */
    public CustomizableAdminPermissionConnectionCgBuilder edges(Consumer<CustomizableAdminPermissionEdgeCgBuilder> selection) {
        return $_field("edges", new CustomizableAdminPermissionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CustomizableAdminPermissionConnectionCgBuilder edges(CustomizableAdminPermissionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CustomizableAdminPermissionConnectionCgBuilder edges(Consumer<CustomizableAdminPermissionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CustomizableAdminPermissionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CustomizableAdminPermissionConnectionCgBuilder edges(CustomizableAdminPermissionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomizableAdminPermissionConnectionCgBuilder nodes(Consumer<CustomizableAdminPermissionCgBuilder> selection) {
        return $_field("nodes", new CustomizableAdminPermissionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CustomizableAdminPermissionConnectionCgBuilder nodes(CustomizableAdminPermissionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CustomizableAdminPermissionConnectionCgBuilder nodes(Consumer<CustomizableAdminPermissionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CustomizableAdminPermissionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomizableAdminPermissionConnectionCgBuilder nodes(CustomizableAdminPermissionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableAdminPermissionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableAdminPermissionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableAdminPermissionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableAdminPermissionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CustomizableStandardPermission.
 */
public class CustomizableStandardPermissionConnectionCgBuilder extends CgTypeBuilder<CustomizableStandardPermissionConnectionCgBuilder> {

    public CustomizableStandardPermissionConnectionCgBuilder() {
        super("CustomizableStandardPermissionConnection");
    }

    /**
     * A list of edges.
     */
    public CustomizableStandardPermissionConnectionCgBuilder edges(Consumer<CustomizableStandardPermissionEdgeCgBuilder> selection) {
        return $_field("edges", new CustomizableStandardPermissionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CustomizableStandardPermissionConnectionCgBuilder edges(CustomizableStandardPermissionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CustomizableStandardPermissionConnectionCgBuilder edges(Consumer<CustomizableStandardPermissionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CustomizableStandardPermissionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CustomizableStandardPermissionConnectionCgBuilder edges(CustomizableStandardPermissionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomizableStandardPermissionConnectionCgBuilder nodes(Consumer<CustomizableStandardPermissionCgBuilder> selection) {
        return $_field("nodes", new CustomizableStandardPermissionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CustomizableStandardPermissionConnectionCgBuilder nodes(CustomizableStandardPermissionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CustomizableStandardPermissionConnectionCgBuilder nodes(Consumer<CustomizableStandardPermissionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CustomizableStandardPermissionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CustomizableStandardPermissionConnectionCgBuilder nodes(CustomizableStandardPermissionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableStandardPermissionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableStandardPermissionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableStandardPermissionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CustomizableStandardPermissionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

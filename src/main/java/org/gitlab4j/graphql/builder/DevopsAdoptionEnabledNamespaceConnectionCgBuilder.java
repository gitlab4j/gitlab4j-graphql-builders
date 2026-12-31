package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DevopsAdoptionEnabledNamespace.
 */
public class DevopsAdoptionEnabledNamespaceConnectionCgBuilder extends CgTypeBuilder<DevopsAdoptionEnabledNamespaceConnectionCgBuilder> {

    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder() {
        super("DevopsAdoptionEnabledNamespaceConnection");
    }

    /**
     * A list of edges.
     */
    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder edges(Consumer<DevopsAdoptionEnabledNamespaceEdgeCgBuilder> selection) {
        return $_field("edges", new DevopsAdoptionEnabledNamespaceEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder edges(DevopsAdoptionEnabledNamespaceEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder edges(Consumer<DevopsAdoptionEnabledNamespaceEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DevopsAdoptionEnabledNamespaceEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder edges(DevopsAdoptionEnabledNamespaceEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder nodes(Consumer<DevopsAdoptionEnabledNamespaceCgBuilder> selection) {
        return $_field("nodes", new DevopsAdoptionEnabledNamespaceCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder nodes(DevopsAdoptionEnabledNamespaceCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder nodes(Consumer<DevopsAdoptionEnabledNamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DevopsAdoptionEnabledNamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder nodes(DevopsAdoptionEnabledNamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DevopsAdoptionEnabledNamespaceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DevopsAdoptionSnapshot.
 */
public class DevopsAdoptionSnapshotConnectionCgBuilder extends CgTypeBuilder<DevopsAdoptionSnapshotConnectionCgBuilder> {

    public DevopsAdoptionSnapshotConnectionCgBuilder() {
        super("DevopsAdoptionSnapshotConnection");
    }

    /**
     * A list of edges.
     */
    public DevopsAdoptionSnapshotConnectionCgBuilder edges(Consumer<DevopsAdoptionSnapshotEdgeCgBuilder> selection) {
        return $_field("edges", new DevopsAdoptionSnapshotEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DevopsAdoptionSnapshotConnectionCgBuilder edges(DevopsAdoptionSnapshotEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DevopsAdoptionSnapshotConnectionCgBuilder edges(Consumer<DevopsAdoptionSnapshotEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DevopsAdoptionSnapshotEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DevopsAdoptionSnapshotConnectionCgBuilder edges(DevopsAdoptionSnapshotEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DevopsAdoptionSnapshotConnectionCgBuilder nodes(Consumer<DevopsAdoptionSnapshotCgBuilder> selection) {
        return $_field("nodes", new DevopsAdoptionSnapshotCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DevopsAdoptionSnapshotConnectionCgBuilder nodes(DevopsAdoptionSnapshotCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DevopsAdoptionSnapshotConnectionCgBuilder nodes(Consumer<DevopsAdoptionSnapshotCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DevopsAdoptionSnapshotCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DevopsAdoptionSnapshotConnectionCgBuilder nodes(DevopsAdoptionSnapshotCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DevopsAdoptionSnapshotConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DevopsAdoptionSnapshotConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DevopsAdoptionSnapshotConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DevopsAdoptionSnapshotConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

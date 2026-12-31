package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DevopsAdoptionSnapshotEdgeCgBuilder extends CgTypeBuilder<DevopsAdoptionSnapshotEdgeCgBuilder> {

    public DevopsAdoptionSnapshotEdgeCgBuilder() {
        super("DevopsAdoptionSnapshotEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DevopsAdoptionSnapshotEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DevopsAdoptionSnapshotEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DevopsAdoptionSnapshotEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DevopsAdoptionSnapshotEdgeCgBuilder node(Consumer<DevopsAdoptionSnapshotCgBuilder> selection) {
        return $_field("node", new DevopsAdoptionSnapshotCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DevopsAdoptionSnapshotEdgeCgBuilder node(DevopsAdoptionSnapshotCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DevopsAdoptionSnapshotEdgeCgBuilder node(Consumer<DevopsAdoptionSnapshotCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DevopsAdoptionSnapshotCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DevopsAdoptionSnapshotEdgeCgBuilder node(DevopsAdoptionSnapshotCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

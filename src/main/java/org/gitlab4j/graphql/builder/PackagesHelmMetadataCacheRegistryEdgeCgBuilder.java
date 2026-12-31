package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PackagesHelmMetadataCacheRegistryEdgeCgBuilder extends CgTypeBuilder<PackagesHelmMetadataCacheRegistryEdgeCgBuilder> {

    public PackagesHelmMetadataCacheRegistryEdgeCgBuilder() {
        super("PackagesHelmMetadataCacheRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackagesHelmMetadataCacheRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PackagesHelmMetadataCacheRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PackagesHelmMetadataCacheRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesHelmMetadataCacheRegistryEdgeCgBuilder node(Consumer<PackagesHelmMetadataCacheRegistryCgBuilder> selection) {
        return $_field("node", new PackagesHelmMetadataCacheRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesHelmMetadataCacheRegistryEdgeCgBuilder node(PackagesHelmMetadataCacheRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesHelmMetadataCacheRegistryEdgeCgBuilder node(Consumer<PackagesHelmMetadataCacheRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PackagesHelmMetadataCacheRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PackagesHelmMetadataCacheRegistryEdgeCgBuilder node(PackagesHelmMetadataCacheRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

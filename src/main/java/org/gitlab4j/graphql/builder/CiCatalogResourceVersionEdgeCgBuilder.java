package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiCatalogResourceVersionEdgeCgBuilder extends CgTypeBuilder<CiCatalogResourceVersionEdgeCgBuilder> {

    public CiCatalogResourceVersionEdgeCgBuilder() {
        super("CiCatalogResourceVersionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiCatalogResourceVersionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiCatalogResourceVersionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiCatalogResourceVersionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceVersionEdgeCgBuilder node(Consumer<CiCatalogResourceVersionCgBuilder> selection) {
        return $_field("node", new CiCatalogResourceVersionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceVersionEdgeCgBuilder node(CiCatalogResourceVersionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceVersionEdgeCgBuilder node(Consumer<CiCatalogResourceVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiCatalogResourceVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceVersionEdgeCgBuilder node(CiCatalogResourceVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

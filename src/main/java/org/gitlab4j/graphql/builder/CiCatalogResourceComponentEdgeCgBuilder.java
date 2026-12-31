package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiCatalogResourceComponentEdgeCgBuilder extends CgTypeBuilder<CiCatalogResourceComponentEdgeCgBuilder> {

    public CiCatalogResourceComponentEdgeCgBuilder() {
        super("CiCatalogResourceComponentEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiCatalogResourceComponentEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiCatalogResourceComponentEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiCatalogResourceComponentEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceComponentEdgeCgBuilder node(Consumer<CiCatalogResourceComponentCgBuilder> selection) {
        return $_field("node", new CiCatalogResourceComponentCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceComponentEdgeCgBuilder node(CiCatalogResourceComponentCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceComponentEdgeCgBuilder node(Consumer<CiCatalogResourceComponentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiCatalogResourceComponentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceComponentEdgeCgBuilder node(CiCatalogResourceComponentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

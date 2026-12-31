package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiCatalogResourceEdgeCgBuilder extends CgTypeBuilder<CiCatalogResourceEdgeCgBuilder> {

    public CiCatalogResourceEdgeCgBuilder() {
        super("CiCatalogResourceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiCatalogResourceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiCatalogResourceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiCatalogResourceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceEdgeCgBuilder node(Consumer<CiCatalogResourceCgBuilder> selection) {
        return $_field("node", new CiCatalogResourceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceEdgeCgBuilder node(CiCatalogResourceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceEdgeCgBuilder node(Consumer<CiCatalogResourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiCatalogResourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceEdgeCgBuilder node(CiCatalogResourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

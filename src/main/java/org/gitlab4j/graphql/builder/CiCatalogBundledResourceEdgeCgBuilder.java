package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiCatalogBundledResourceEdgeCgBuilder extends CgTypeBuilder<CiCatalogBundledResourceEdgeCgBuilder> {

    public CiCatalogBundledResourceEdgeCgBuilder() {
        super("CiCatalogBundledResourceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiCatalogBundledResourceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiCatalogBundledResourceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiCatalogBundledResourceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogBundledResourceEdgeCgBuilder node(Consumer<CiCatalogBundledResourceCgBuilder> selection) {
        return $_field("node", new CiCatalogBundledResourceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogBundledResourceEdgeCgBuilder node(CiCatalogBundledResourceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogBundledResourceEdgeCgBuilder node(Consumer<CiCatalogBundledResourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiCatalogBundledResourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogBundledResourceEdgeCgBuilder node(CiCatalogBundledResourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

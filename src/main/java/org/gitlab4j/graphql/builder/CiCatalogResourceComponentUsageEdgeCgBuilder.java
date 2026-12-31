package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiCatalogResourceComponentUsageEdgeCgBuilder extends CgTypeBuilder<CiCatalogResourceComponentUsageEdgeCgBuilder> {

    public CiCatalogResourceComponentUsageEdgeCgBuilder() {
        super("CiCatalogResourceComponentUsageEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiCatalogResourceComponentUsageEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiCatalogResourceComponentUsageEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiCatalogResourceComponentUsageEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceComponentUsageEdgeCgBuilder node(Consumer<CiCatalogResourceComponentUsageCgBuilder> selection) {
        return $_field("node", new CiCatalogResourceComponentUsageCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceComponentUsageEdgeCgBuilder node(CiCatalogResourceComponentUsageCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceComponentUsageEdgeCgBuilder node(Consumer<CiCatalogResourceComponentUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiCatalogResourceComponentUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceComponentUsageEdgeCgBuilder node(CiCatalogResourceComponentUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

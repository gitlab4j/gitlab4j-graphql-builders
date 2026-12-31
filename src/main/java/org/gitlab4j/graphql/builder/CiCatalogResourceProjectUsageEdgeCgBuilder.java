package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiCatalogResourceProjectUsageEdgeCgBuilder extends CgTypeBuilder<CiCatalogResourceProjectUsageEdgeCgBuilder> {

    public CiCatalogResourceProjectUsageEdgeCgBuilder() {
        super("CiCatalogResourceProjectUsageEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiCatalogResourceProjectUsageEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiCatalogResourceProjectUsageEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiCatalogResourceProjectUsageEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceProjectUsageEdgeCgBuilder node(Consumer<CiCatalogResourceProjectUsageCgBuilder> selection) {
        return $_field("node", new CiCatalogResourceProjectUsageCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceProjectUsageEdgeCgBuilder node(CiCatalogResourceProjectUsageCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceProjectUsageEdgeCgBuilder node(Consumer<CiCatalogResourceProjectUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiCatalogResourceProjectUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiCatalogResourceProjectUsageEdgeCgBuilder node(CiCatalogResourceProjectUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

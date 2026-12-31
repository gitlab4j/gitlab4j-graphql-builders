package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiCatalogResourceComponentUsage.
 */
public class CiCatalogResourceComponentUsageConnectionCgBuilder extends CgTypeBuilder<CiCatalogResourceComponentUsageConnectionCgBuilder> {

    public CiCatalogResourceComponentUsageConnectionCgBuilder() {
        super("CiCatalogResourceComponentUsageConnection");
    }

    /**
     * A list of edges.
     */
    public CiCatalogResourceComponentUsageConnectionCgBuilder edges(Consumer<CiCatalogResourceComponentUsageEdgeCgBuilder> selection) {
        return $_field("edges", new CiCatalogResourceComponentUsageEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiCatalogResourceComponentUsageConnectionCgBuilder edges(CiCatalogResourceComponentUsageEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiCatalogResourceComponentUsageConnectionCgBuilder edges(Consumer<CiCatalogResourceComponentUsageEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiCatalogResourceComponentUsageEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiCatalogResourceComponentUsageConnectionCgBuilder edges(CiCatalogResourceComponentUsageEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiCatalogResourceComponentUsageConnectionCgBuilder nodes(Consumer<CiCatalogResourceComponentUsageCgBuilder> selection) {
        return $_field("nodes", new CiCatalogResourceComponentUsageCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiCatalogResourceComponentUsageConnectionCgBuilder nodes(CiCatalogResourceComponentUsageCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiCatalogResourceComponentUsageConnectionCgBuilder nodes(Consumer<CiCatalogResourceComponentUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiCatalogResourceComponentUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiCatalogResourceComponentUsageConnectionCgBuilder nodes(CiCatalogResourceComponentUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiCatalogResourceComponentUsageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiCatalogResourceComponentUsageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiCatalogResourceComponentUsageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiCatalogResourceComponentUsageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

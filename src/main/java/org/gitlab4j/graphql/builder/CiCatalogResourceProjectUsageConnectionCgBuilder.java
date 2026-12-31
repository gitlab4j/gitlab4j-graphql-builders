package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiCatalogResourceProjectUsage.
 */
public class CiCatalogResourceProjectUsageConnectionCgBuilder extends CgTypeBuilder<CiCatalogResourceProjectUsageConnectionCgBuilder> {

    public CiCatalogResourceProjectUsageConnectionCgBuilder() {
        super("CiCatalogResourceProjectUsageConnection");
    }

    /**
     * A list of edges.
     */
    public CiCatalogResourceProjectUsageConnectionCgBuilder edges(Consumer<CiCatalogResourceProjectUsageEdgeCgBuilder> selection) {
        return $_field("edges", new CiCatalogResourceProjectUsageEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiCatalogResourceProjectUsageConnectionCgBuilder edges(CiCatalogResourceProjectUsageEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiCatalogResourceProjectUsageConnectionCgBuilder edges(Consumer<CiCatalogResourceProjectUsageEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiCatalogResourceProjectUsageEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiCatalogResourceProjectUsageConnectionCgBuilder edges(CiCatalogResourceProjectUsageEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiCatalogResourceProjectUsageConnectionCgBuilder nodes(Consumer<CiCatalogResourceProjectUsageCgBuilder> selection) {
        return $_field("nodes", new CiCatalogResourceProjectUsageCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiCatalogResourceProjectUsageConnectionCgBuilder nodes(CiCatalogResourceProjectUsageCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiCatalogResourceProjectUsageConnectionCgBuilder nodes(Consumer<CiCatalogResourceProjectUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiCatalogResourceProjectUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiCatalogResourceProjectUsageConnectionCgBuilder nodes(CiCatalogResourceProjectUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiCatalogResourceProjectUsageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiCatalogResourceProjectUsageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiCatalogResourceProjectUsageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiCatalogResourceProjectUsageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

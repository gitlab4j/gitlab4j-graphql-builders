package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiCatalogResourceComponent.
 */
public class CiCatalogResourceComponentConnectionCgBuilder extends CgTypeBuilder<CiCatalogResourceComponentConnectionCgBuilder> {

    public CiCatalogResourceComponentConnectionCgBuilder() {
        super("CiCatalogResourceComponentConnection");
    }

    /**
     * A list of edges.
     */
    public CiCatalogResourceComponentConnectionCgBuilder edges(Consumer<CiCatalogResourceComponentEdgeCgBuilder> selection) {
        return $_field("edges", new CiCatalogResourceComponentEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiCatalogResourceComponentConnectionCgBuilder edges(CiCatalogResourceComponentEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiCatalogResourceComponentConnectionCgBuilder edges(Consumer<CiCatalogResourceComponentEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiCatalogResourceComponentEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiCatalogResourceComponentConnectionCgBuilder edges(CiCatalogResourceComponentEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiCatalogResourceComponentConnectionCgBuilder nodes(Consumer<CiCatalogResourceComponentCgBuilder> selection) {
        return $_field("nodes", new CiCatalogResourceComponentCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiCatalogResourceComponentConnectionCgBuilder nodes(CiCatalogResourceComponentCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiCatalogResourceComponentConnectionCgBuilder nodes(Consumer<CiCatalogResourceComponentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiCatalogResourceComponentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiCatalogResourceComponentConnectionCgBuilder nodes(CiCatalogResourceComponentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiCatalogResourceComponentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiCatalogResourceComponentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiCatalogResourceComponentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiCatalogResourceComponentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

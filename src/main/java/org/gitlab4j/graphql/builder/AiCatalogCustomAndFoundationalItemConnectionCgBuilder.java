package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiCatalogCustomAndFoundationalItem.
 */
public class AiCatalogCustomAndFoundationalItemConnectionCgBuilder extends CgTypeBuilder<AiCatalogCustomAndFoundationalItemConnectionCgBuilder> {

    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder() {
        super("AiCatalogCustomAndFoundationalItemConnection");
    }

    /**
     * A list of edges.
     */
    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder edges(Consumer<AiCatalogCustomAndFoundationalItemEdgeCgBuilder> selection) {
        return $_field("edges", new AiCatalogCustomAndFoundationalItemEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder edges(AiCatalogCustomAndFoundationalItemEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder edges(Consumer<AiCatalogCustomAndFoundationalItemEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiCatalogCustomAndFoundationalItemEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder edges(AiCatalogCustomAndFoundationalItemEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder nodes(Consumer<AiCatalogCustomAndFoundationalItemCgBuilder> selection) {
        return $_field("nodes", new AiCatalogCustomAndFoundationalItemCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder nodes(AiCatalogCustomAndFoundationalItemCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder nodes(Consumer<AiCatalogCustomAndFoundationalItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiCatalogCustomAndFoundationalItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder nodes(AiCatalogCustomAndFoundationalItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogCustomAndFoundationalItemConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

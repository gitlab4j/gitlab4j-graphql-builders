package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiCatalogMcpTool.
 */
public class AiCatalogMcpToolConnectionCgBuilder extends CgTypeBuilder<AiCatalogMcpToolConnectionCgBuilder> {

    public AiCatalogMcpToolConnectionCgBuilder() {
        super("AiCatalogMcpToolConnection");
    }

    /**
     * A list of edges.
     */
    public AiCatalogMcpToolConnectionCgBuilder edges(Consumer<AiCatalogMcpToolEdgeCgBuilder> selection) {
        return $_field("edges", new AiCatalogMcpToolEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiCatalogMcpToolConnectionCgBuilder edges(AiCatalogMcpToolEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiCatalogMcpToolConnectionCgBuilder edges(Consumer<AiCatalogMcpToolEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiCatalogMcpToolEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiCatalogMcpToolConnectionCgBuilder edges(AiCatalogMcpToolEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogMcpToolConnectionCgBuilder nodes(Consumer<AiCatalogMcpToolCgBuilder> selection) {
        return $_field("nodes", new AiCatalogMcpToolCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogMcpToolConnectionCgBuilder nodes(AiCatalogMcpToolCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogMcpToolConnectionCgBuilder nodes(Consumer<AiCatalogMcpToolCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiCatalogMcpToolCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogMcpToolConnectionCgBuilder nodes(AiCatalogMcpToolCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogMcpToolConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogMcpToolConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogMcpToolConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogMcpToolConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

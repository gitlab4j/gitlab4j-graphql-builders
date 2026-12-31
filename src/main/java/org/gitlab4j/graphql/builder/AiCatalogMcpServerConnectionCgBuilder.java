package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiCatalogMcpServer.
 */
public class AiCatalogMcpServerConnectionCgBuilder extends CgTypeBuilder<AiCatalogMcpServerConnectionCgBuilder> {

    public AiCatalogMcpServerConnectionCgBuilder() {
        super("AiCatalogMcpServerConnection");
    }

    /**
     * A list of edges.
     */
    public AiCatalogMcpServerConnectionCgBuilder edges(Consumer<AiCatalogMcpServerEdgeCgBuilder> selection) {
        return $_field("edges", new AiCatalogMcpServerEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiCatalogMcpServerConnectionCgBuilder edges(AiCatalogMcpServerEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiCatalogMcpServerConnectionCgBuilder edges(Consumer<AiCatalogMcpServerEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiCatalogMcpServerEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiCatalogMcpServerConnectionCgBuilder edges(AiCatalogMcpServerEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogMcpServerConnectionCgBuilder nodes(Consumer<AiCatalogMcpServerCgBuilder> selection) {
        return $_field("nodes", new AiCatalogMcpServerCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogMcpServerConnectionCgBuilder nodes(AiCatalogMcpServerCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogMcpServerConnectionCgBuilder nodes(Consumer<AiCatalogMcpServerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiCatalogMcpServerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogMcpServerConnectionCgBuilder nodes(AiCatalogMcpServerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogMcpServerConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogMcpServerConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogMcpServerConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogMcpServerConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

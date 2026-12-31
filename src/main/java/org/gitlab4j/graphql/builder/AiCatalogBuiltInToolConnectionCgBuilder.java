package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiCatalogBuiltInTool.
 */
public class AiCatalogBuiltInToolConnectionCgBuilder extends CgTypeBuilder<AiCatalogBuiltInToolConnectionCgBuilder> {

    public AiCatalogBuiltInToolConnectionCgBuilder() {
        super("AiCatalogBuiltInToolConnection");
    }

    /**
     * A list of edges.
     */
    public AiCatalogBuiltInToolConnectionCgBuilder edges(Consumer<AiCatalogBuiltInToolEdgeCgBuilder> selection) {
        return $_field("edges", new AiCatalogBuiltInToolEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiCatalogBuiltInToolConnectionCgBuilder edges(AiCatalogBuiltInToolEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiCatalogBuiltInToolConnectionCgBuilder edges(Consumer<AiCatalogBuiltInToolEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiCatalogBuiltInToolEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiCatalogBuiltInToolConnectionCgBuilder edges(AiCatalogBuiltInToolEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogBuiltInToolConnectionCgBuilder nodes(Consumer<AiCatalogBuiltInToolCgBuilder> selection) {
        return $_field("nodes", new AiCatalogBuiltInToolCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogBuiltInToolConnectionCgBuilder nodes(AiCatalogBuiltInToolCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogBuiltInToolConnectionCgBuilder nodes(Consumer<AiCatalogBuiltInToolCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiCatalogBuiltInToolCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiCatalogBuiltInToolConnectionCgBuilder nodes(AiCatalogBuiltInToolCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogBuiltInToolConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogBuiltInToolConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogBuiltInToolConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiCatalogBuiltInToolConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

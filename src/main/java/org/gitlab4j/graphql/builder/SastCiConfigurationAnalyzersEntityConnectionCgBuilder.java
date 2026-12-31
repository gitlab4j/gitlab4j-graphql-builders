package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for SastCiConfigurationAnalyzersEntity.
 */
public class SastCiConfigurationAnalyzersEntityConnectionCgBuilder extends CgTypeBuilder<SastCiConfigurationAnalyzersEntityConnectionCgBuilder> {

    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder() {
        super("SastCiConfigurationAnalyzersEntityConnection");
    }

    /**
     * A list of edges.
     */
    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder edges(Consumer<SastCiConfigurationAnalyzersEntityEdgeCgBuilder> selection) {
        return $_field("edges", new SastCiConfigurationAnalyzersEntityEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder edges(SastCiConfigurationAnalyzersEntityEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder edges(Consumer<SastCiConfigurationAnalyzersEntityEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new SastCiConfigurationAnalyzersEntityEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder edges(SastCiConfigurationAnalyzersEntityEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder nodes(Consumer<SastCiConfigurationAnalyzersEntityCgBuilder> selection) {
        return $_field("nodes", new SastCiConfigurationAnalyzersEntityCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder nodes(SastCiConfigurationAnalyzersEntityCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder nodes(Consumer<SastCiConfigurationAnalyzersEntityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new SastCiConfigurationAnalyzersEntityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder nodes(SastCiConfigurationAnalyzersEntityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SastCiConfigurationAnalyzersEntityConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

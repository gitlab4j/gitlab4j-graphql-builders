package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for IntegrationExclusion.
 */
public class IntegrationExclusionConnectionCgBuilder extends CgTypeBuilder<IntegrationExclusionConnectionCgBuilder> {

    public IntegrationExclusionConnectionCgBuilder() {
        super("IntegrationExclusionConnection");
    }

    /**
     * A list of edges.
     */
    public IntegrationExclusionConnectionCgBuilder edges(Consumer<IntegrationExclusionEdgeCgBuilder> selection) {
        return $_field("edges", new IntegrationExclusionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public IntegrationExclusionConnectionCgBuilder edges(IntegrationExclusionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public IntegrationExclusionConnectionCgBuilder edges(Consumer<IntegrationExclusionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new IntegrationExclusionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public IntegrationExclusionConnectionCgBuilder edges(IntegrationExclusionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public IntegrationExclusionConnectionCgBuilder nodes(Consumer<IntegrationExclusionCgBuilder> selection) {
        return $_field("nodes", new IntegrationExclusionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public IntegrationExclusionConnectionCgBuilder nodes(IntegrationExclusionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public IntegrationExclusionConnectionCgBuilder nodes(Consumer<IntegrationExclusionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new IntegrationExclusionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public IntegrationExclusionConnectionCgBuilder nodes(IntegrationExclusionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public IntegrationExclusionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public IntegrationExclusionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public IntegrationExclusionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public IntegrationExclusionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

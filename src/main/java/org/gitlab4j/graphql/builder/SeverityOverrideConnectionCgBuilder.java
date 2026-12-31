package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for SeverityOverride.
 */
public class SeverityOverrideConnectionCgBuilder extends CgTypeBuilder<SeverityOverrideConnectionCgBuilder> {

    public SeverityOverrideConnectionCgBuilder() {
        super("SeverityOverrideConnection");
    }

    /**
     * A list of edges.
     */
    public SeverityOverrideConnectionCgBuilder edges(Consumer<SeverityOverrideEdgeCgBuilder> selection) {
        return $_field("edges", new SeverityOverrideEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public SeverityOverrideConnectionCgBuilder edges(SeverityOverrideEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public SeverityOverrideConnectionCgBuilder edges(Consumer<SeverityOverrideEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new SeverityOverrideEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public SeverityOverrideConnectionCgBuilder edges(SeverityOverrideEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SeverityOverrideConnectionCgBuilder nodes(Consumer<SeverityOverrideCgBuilder> selection) {
        return $_field("nodes", new SeverityOverrideCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public SeverityOverrideConnectionCgBuilder nodes(SeverityOverrideCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public SeverityOverrideConnectionCgBuilder nodes(Consumer<SeverityOverrideCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new SeverityOverrideCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SeverityOverrideConnectionCgBuilder nodes(SeverityOverrideCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SeverityOverrideConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SeverityOverrideConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SeverityOverrideConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SeverityOverrideConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

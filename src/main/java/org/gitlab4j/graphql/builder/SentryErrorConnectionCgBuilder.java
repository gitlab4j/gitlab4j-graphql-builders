package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for SentryError.
 */
public class SentryErrorConnectionCgBuilder extends CgTypeBuilder<SentryErrorConnectionCgBuilder> {

    public SentryErrorConnectionCgBuilder() {
        super("SentryErrorConnection");
    }

    /**
     * A list of edges.
     */
    public SentryErrorConnectionCgBuilder edges(Consumer<SentryErrorEdgeCgBuilder> selection) {
        return $_field("edges", new SentryErrorEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public SentryErrorConnectionCgBuilder edges(SentryErrorEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public SentryErrorConnectionCgBuilder edges(Consumer<SentryErrorEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new SentryErrorEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public SentryErrorConnectionCgBuilder edges(SentryErrorEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SentryErrorConnectionCgBuilder nodes(Consumer<SentryErrorCgBuilder> selection) {
        return $_field("nodes", new SentryErrorCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public SentryErrorConnectionCgBuilder nodes(SentryErrorCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public SentryErrorConnectionCgBuilder nodes(Consumer<SentryErrorCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new SentryErrorCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SentryErrorConnectionCgBuilder nodes(SentryErrorCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SentryErrorConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SentryErrorConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SentryErrorConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SentryErrorConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

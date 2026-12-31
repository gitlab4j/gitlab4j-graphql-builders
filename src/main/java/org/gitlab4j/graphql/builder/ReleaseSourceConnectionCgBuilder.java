package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ReleaseSource.
 */
public class ReleaseSourceConnectionCgBuilder extends CgTypeBuilder<ReleaseSourceConnectionCgBuilder> {

    public ReleaseSourceConnectionCgBuilder() {
        super("ReleaseSourceConnection");
    }

    /**
     * A list of edges.
     */
    public ReleaseSourceConnectionCgBuilder edges(Consumer<ReleaseSourceEdgeCgBuilder> selection) {
        return $_field("edges", new ReleaseSourceEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ReleaseSourceConnectionCgBuilder edges(ReleaseSourceEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ReleaseSourceConnectionCgBuilder edges(Consumer<ReleaseSourceEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ReleaseSourceEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ReleaseSourceConnectionCgBuilder edges(ReleaseSourceEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ReleaseSourceConnectionCgBuilder nodes(Consumer<ReleaseSourceCgBuilder> selection) {
        return $_field("nodes", new ReleaseSourceCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ReleaseSourceConnectionCgBuilder nodes(ReleaseSourceCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ReleaseSourceConnectionCgBuilder nodes(Consumer<ReleaseSourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ReleaseSourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ReleaseSourceConnectionCgBuilder nodes(ReleaseSourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ReleaseSourceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ReleaseSourceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ReleaseSourceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ReleaseSourceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

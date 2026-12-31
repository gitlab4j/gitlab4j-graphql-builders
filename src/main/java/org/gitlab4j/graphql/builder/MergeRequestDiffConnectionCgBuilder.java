package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for MergeRequestDiff.
 */
public class MergeRequestDiffConnectionCgBuilder extends CgTypeBuilder<MergeRequestDiffConnectionCgBuilder> {

    public MergeRequestDiffConnectionCgBuilder() {
        super("MergeRequestDiffConnection");
    }

    /**
     * A list of edges.
     */
    public MergeRequestDiffConnectionCgBuilder edges(Consumer<MergeRequestDiffEdgeCgBuilder> selection) {
        return $_field("edges", new MergeRequestDiffEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public MergeRequestDiffConnectionCgBuilder edges(MergeRequestDiffEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public MergeRequestDiffConnectionCgBuilder edges(Consumer<MergeRequestDiffEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new MergeRequestDiffEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public MergeRequestDiffConnectionCgBuilder edges(MergeRequestDiffEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestDiffConnectionCgBuilder nodes(Consumer<MergeRequestDiffCgBuilder> selection) {
        return $_field("nodes", new MergeRequestDiffCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestDiffConnectionCgBuilder nodes(MergeRequestDiffCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestDiffConnectionCgBuilder nodes(Consumer<MergeRequestDiffCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new MergeRequestDiffCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestDiffConnectionCgBuilder nodes(MergeRequestDiffCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestDiffConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestDiffConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestDiffConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestDiffConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

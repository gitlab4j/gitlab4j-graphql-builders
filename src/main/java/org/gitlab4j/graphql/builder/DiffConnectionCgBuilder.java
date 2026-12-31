package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for Diff.
 */
public class DiffConnectionCgBuilder extends CgTypeBuilder<DiffConnectionCgBuilder> {

    public DiffConnectionCgBuilder() {
        super("DiffConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DiffConnectionCgBuilder $_addAllFields() {
        $_field("overflow");
        return this;
    }

    /**
     * A list of edges.
     */
    public DiffConnectionCgBuilder edges(Consumer<DiffEdgeCgBuilder> selection) {
        return $_field("edges", new DiffEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DiffConnectionCgBuilder edges(DiffEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DiffConnectionCgBuilder edges(Consumer<DiffEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DiffEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DiffConnectionCgBuilder edges(DiffEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DiffConnectionCgBuilder nodes(Consumer<DiffCgBuilder> selection) {
        return $_field("nodes", new DiffCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DiffConnectionCgBuilder nodes(DiffCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DiffConnectionCgBuilder nodes(Consumer<DiffCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DiffCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DiffConnectionCgBuilder nodes(DiffCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether files were omitted from the page because it exceeded the diff size limits. Omitted files are absent from `nodes` and are not flagged with `collapsed` or `too_large`.
     */
    public DiffConnectionCgBuilder overflow() {
        return $_field("overflow");
    }

    /**
     * Whether files were omitted from the page because it exceeded the diff size limits. Omitted files are absent from `nodes` and are not flagged with `collapsed` or `too_large`.
     */
    public DiffConnectionCgBuilder overflow(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("overflow", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DiffConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DiffConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DiffConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DiffConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CodeCoverageActivity.
 */
public class CodeCoverageActivityConnectionCgBuilder extends CgTypeBuilder<CodeCoverageActivityConnectionCgBuilder> {

    public CodeCoverageActivityConnectionCgBuilder() {
        super("CodeCoverageActivityConnection");
    }

    /**
     * A list of edges.
     */
    public CodeCoverageActivityConnectionCgBuilder edges(Consumer<CodeCoverageActivityEdgeCgBuilder> selection) {
        return $_field("edges", new CodeCoverageActivityEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CodeCoverageActivityConnectionCgBuilder edges(CodeCoverageActivityEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CodeCoverageActivityConnectionCgBuilder edges(Consumer<CodeCoverageActivityEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CodeCoverageActivityEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CodeCoverageActivityConnectionCgBuilder edges(CodeCoverageActivityEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CodeCoverageActivityConnectionCgBuilder nodes(Consumer<CodeCoverageActivityCgBuilder> selection) {
        return $_field("nodes", new CodeCoverageActivityCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CodeCoverageActivityConnectionCgBuilder nodes(CodeCoverageActivityCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CodeCoverageActivityConnectionCgBuilder nodes(Consumer<CodeCoverageActivityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CodeCoverageActivityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CodeCoverageActivityConnectionCgBuilder nodes(CodeCoverageActivityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CodeCoverageActivityConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CodeCoverageActivityConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CodeCoverageActivityConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CodeCoverageActivityConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

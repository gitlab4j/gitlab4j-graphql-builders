package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for Submodule.
 */
public class SubmoduleConnectionCgBuilder extends CgTypeBuilder<SubmoduleConnectionCgBuilder> {

    public SubmoduleConnectionCgBuilder() {
        super("SubmoduleConnection");
    }

    /**
     * A list of edges.
     */
    public SubmoduleConnectionCgBuilder edges(Consumer<SubmoduleEdgeCgBuilder> selection) {
        return $_field("edges", new SubmoduleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public SubmoduleConnectionCgBuilder edges(SubmoduleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public SubmoduleConnectionCgBuilder edges(Consumer<SubmoduleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new SubmoduleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public SubmoduleConnectionCgBuilder edges(SubmoduleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SubmoduleConnectionCgBuilder nodes(Consumer<SubmoduleCgBuilder> selection) {
        return $_field("nodes", new SubmoduleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public SubmoduleConnectionCgBuilder nodes(SubmoduleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public SubmoduleConnectionCgBuilder nodes(Consumer<SubmoduleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new SubmoduleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SubmoduleConnectionCgBuilder nodes(SubmoduleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SubmoduleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SubmoduleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SubmoduleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SubmoduleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

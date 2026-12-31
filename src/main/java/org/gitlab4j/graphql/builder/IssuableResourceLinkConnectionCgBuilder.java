package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for IssuableResourceLink.
 */
public class IssuableResourceLinkConnectionCgBuilder extends CgTypeBuilder<IssuableResourceLinkConnectionCgBuilder> {

    public IssuableResourceLinkConnectionCgBuilder() {
        super("IssuableResourceLinkConnection");
    }

    /**
     * A list of edges.
     */
    public IssuableResourceLinkConnectionCgBuilder edges(Consumer<IssuableResourceLinkEdgeCgBuilder> selection) {
        return $_field("edges", new IssuableResourceLinkEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public IssuableResourceLinkConnectionCgBuilder edges(IssuableResourceLinkEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public IssuableResourceLinkConnectionCgBuilder edges(Consumer<IssuableResourceLinkEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new IssuableResourceLinkEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public IssuableResourceLinkConnectionCgBuilder edges(IssuableResourceLinkEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public IssuableResourceLinkConnectionCgBuilder nodes(Consumer<IssuableResourceLinkCgBuilder> selection) {
        return $_field("nodes", new IssuableResourceLinkCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public IssuableResourceLinkConnectionCgBuilder nodes(IssuableResourceLinkCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public IssuableResourceLinkConnectionCgBuilder nodes(Consumer<IssuableResourceLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new IssuableResourceLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public IssuableResourceLinkConnectionCgBuilder nodes(IssuableResourceLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public IssuableResourceLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public IssuableResourceLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public IssuableResourceLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public IssuableResourceLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

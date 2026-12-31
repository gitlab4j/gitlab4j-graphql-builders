package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for Discussion.
 */
public class DiscussionConnectionCgBuilder extends CgTypeBuilder<DiscussionConnectionCgBuilder> {

    public DiscussionConnectionCgBuilder() {
        super("DiscussionConnection");
    }

    /**
     * A list of edges.
     */
    public DiscussionConnectionCgBuilder edges(Consumer<DiscussionEdgeCgBuilder> selection) {
        return $_field("edges", new DiscussionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DiscussionConnectionCgBuilder edges(DiscussionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DiscussionConnectionCgBuilder edges(Consumer<DiscussionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DiscussionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DiscussionConnectionCgBuilder edges(DiscussionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DiscussionConnectionCgBuilder nodes(Consumer<DiscussionCgBuilder> selection) {
        return $_field("nodes", new DiscussionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DiscussionConnectionCgBuilder nodes(DiscussionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DiscussionConnectionCgBuilder nodes(Consumer<DiscussionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DiscussionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DiscussionConnectionCgBuilder nodes(DiscussionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DiscussionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DiscussionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DiscussionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DiscussionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for MergeRequestSavedView.
 */
public class MergeRequestSavedViewConnectionCgBuilder extends CgTypeBuilder<MergeRequestSavedViewConnectionCgBuilder> {

    public MergeRequestSavedViewConnectionCgBuilder() {
        super("MergeRequestSavedViewConnection");
    }

    /**
     * A list of edges.
     */
    public MergeRequestSavedViewConnectionCgBuilder edges(Consumer<MergeRequestSavedViewEdgeCgBuilder> selection) {
        return $_field("edges", new MergeRequestSavedViewEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public MergeRequestSavedViewConnectionCgBuilder edges(MergeRequestSavedViewEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public MergeRequestSavedViewConnectionCgBuilder edges(Consumer<MergeRequestSavedViewEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new MergeRequestSavedViewEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public MergeRequestSavedViewConnectionCgBuilder edges(MergeRequestSavedViewEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestSavedViewConnectionCgBuilder nodes(Consumer<MergeRequestSavedViewCgBuilder> selection) {
        return $_field("nodes", new MergeRequestSavedViewCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestSavedViewConnectionCgBuilder nodes(MergeRequestSavedViewCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestSavedViewConnectionCgBuilder nodes(Consumer<MergeRequestSavedViewCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new MergeRequestSavedViewCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestSavedViewConnectionCgBuilder nodes(MergeRequestSavedViewCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestSavedViewConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestSavedViewConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestSavedViewConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestSavedViewConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for MergeRequestWorkItemRelation.
 */
public class MergeRequestWorkItemRelationConnectionCgBuilder extends CgTypeBuilder<MergeRequestWorkItemRelationConnectionCgBuilder> {

    public MergeRequestWorkItemRelationConnectionCgBuilder() {
        super("MergeRequestWorkItemRelationConnection");
    }

    /**
     * A list of edges.
     */
    public MergeRequestWorkItemRelationConnectionCgBuilder edges(Consumer<MergeRequestWorkItemRelationEdgeCgBuilder> selection) {
        return $_field("edges", new MergeRequestWorkItemRelationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public MergeRequestWorkItemRelationConnectionCgBuilder edges(MergeRequestWorkItemRelationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public MergeRequestWorkItemRelationConnectionCgBuilder edges(Consumer<MergeRequestWorkItemRelationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new MergeRequestWorkItemRelationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public MergeRequestWorkItemRelationConnectionCgBuilder edges(MergeRequestWorkItemRelationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestWorkItemRelationConnectionCgBuilder nodes(Consumer<MergeRequestWorkItemRelationCgBuilder> selection) {
        return $_field("nodes", new MergeRequestWorkItemRelationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestWorkItemRelationConnectionCgBuilder nodes(MergeRequestWorkItemRelationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestWorkItemRelationConnectionCgBuilder nodes(Consumer<MergeRequestWorkItemRelationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new MergeRequestWorkItemRelationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MergeRequestWorkItemRelationConnectionCgBuilder nodes(MergeRequestWorkItemRelationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestWorkItemRelationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestWorkItemRelationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestWorkItemRelationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MergeRequestWorkItemRelationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

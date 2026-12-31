package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CiJobArtifact.
 */
public class CiJobArtifactConnectionCgBuilder extends CgTypeBuilder<CiJobArtifactConnectionCgBuilder> {

    public CiJobArtifactConnectionCgBuilder() {
        super("CiJobArtifactConnection");
    }

    /**
     * A list of edges.
     */
    public CiJobArtifactConnectionCgBuilder edges(Consumer<CiJobArtifactEdgeCgBuilder> selection) {
        return $_field("edges", new CiJobArtifactEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CiJobArtifactConnectionCgBuilder edges(CiJobArtifactEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CiJobArtifactConnectionCgBuilder edges(Consumer<CiJobArtifactEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CiJobArtifactEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CiJobArtifactConnectionCgBuilder edges(CiJobArtifactEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiJobArtifactConnectionCgBuilder nodes(Consumer<CiJobArtifactCgBuilder> selection) {
        return $_field("nodes", new CiJobArtifactCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CiJobArtifactConnectionCgBuilder nodes(CiJobArtifactCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CiJobArtifactConnectionCgBuilder nodes(Consumer<CiJobArtifactCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CiJobArtifactCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CiJobArtifactConnectionCgBuilder nodes(CiJobArtifactCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobArtifactConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobArtifactConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobArtifactConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CiJobArtifactConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

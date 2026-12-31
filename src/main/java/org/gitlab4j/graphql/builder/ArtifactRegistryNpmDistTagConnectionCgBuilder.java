package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ArtifactRegistryNpmDistTag.
 */
public class ArtifactRegistryNpmDistTagConnectionCgBuilder extends CgTypeBuilder<ArtifactRegistryNpmDistTagConnectionCgBuilder> {

    public ArtifactRegistryNpmDistTagConnectionCgBuilder() {
        super("ArtifactRegistryNpmDistTagConnection");
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryNpmDistTagConnectionCgBuilder edges(Consumer<ArtifactRegistryNpmDistTagEdgeCgBuilder> selection) {
        return $_field("edges", new ArtifactRegistryNpmDistTagEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryNpmDistTagConnectionCgBuilder edges(ArtifactRegistryNpmDistTagEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryNpmDistTagConnectionCgBuilder edges(Consumer<ArtifactRegistryNpmDistTagEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ArtifactRegistryNpmDistTagEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryNpmDistTagConnectionCgBuilder edges(ArtifactRegistryNpmDistTagEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryNpmDistTagConnectionCgBuilder nodes(Consumer<ArtifactRegistryNpmDistTagCgBuilder> selection) {
        return $_field("nodes", new ArtifactRegistryNpmDistTagCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryNpmDistTagConnectionCgBuilder nodes(ArtifactRegistryNpmDistTagCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryNpmDistTagConnectionCgBuilder nodes(Consumer<ArtifactRegistryNpmDistTagCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ArtifactRegistryNpmDistTagCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryNpmDistTagConnectionCgBuilder nodes(ArtifactRegistryNpmDistTagCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryNpmDistTagConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryNpmDistTagConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryNpmDistTagConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryNpmDistTagConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

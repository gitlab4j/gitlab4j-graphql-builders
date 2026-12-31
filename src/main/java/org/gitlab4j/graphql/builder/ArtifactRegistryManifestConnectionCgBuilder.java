package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ArtifactRegistryManifest.
 */
public class ArtifactRegistryManifestConnectionCgBuilder extends CgTypeBuilder<ArtifactRegistryManifestConnectionCgBuilder> {

    public ArtifactRegistryManifestConnectionCgBuilder() {
        super("ArtifactRegistryManifestConnection");
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryManifestConnectionCgBuilder edges(Consumer<ArtifactRegistryManifestEdgeCgBuilder> selection) {
        return $_field("edges", new ArtifactRegistryManifestEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryManifestConnectionCgBuilder edges(ArtifactRegistryManifestEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryManifestConnectionCgBuilder edges(Consumer<ArtifactRegistryManifestEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ArtifactRegistryManifestEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryManifestConnectionCgBuilder edges(ArtifactRegistryManifestEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryManifestConnectionCgBuilder nodes(Consumer<ArtifactRegistryManifestCgBuilder> selection) {
        return $_field("nodes", new ArtifactRegistryManifestCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryManifestConnectionCgBuilder nodes(ArtifactRegistryManifestCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryManifestConnectionCgBuilder nodes(Consumer<ArtifactRegistryManifestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ArtifactRegistryManifestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryManifestConnectionCgBuilder nodes(ArtifactRegistryManifestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryManifestConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryManifestConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryManifestConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryManifestConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

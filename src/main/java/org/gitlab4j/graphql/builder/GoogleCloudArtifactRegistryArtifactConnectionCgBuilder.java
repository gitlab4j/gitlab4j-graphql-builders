package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for GoogleCloudArtifactRegistryArtifact.
 */
public class GoogleCloudArtifactRegistryArtifactConnectionCgBuilder extends CgTypeBuilder<GoogleCloudArtifactRegistryArtifactConnectionCgBuilder> {

    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder() {
        super("GoogleCloudArtifactRegistryArtifactConnection");
    }

    /**
     * A list of edges.
     */
    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder edges(Consumer<GoogleCloudArtifactRegistryArtifactEdgeCgBuilder> selection) {
        return $_field("edges", new GoogleCloudArtifactRegistryArtifactEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder edges(GoogleCloudArtifactRegistryArtifactEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder edges(Consumer<GoogleCloudArtifactRegistryArtifactEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new GoogleCloudArtifactRegistryArtifactEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder edges(GoogleCloudArtifactRegistryArtifactEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder nodes(Consumer<GoogleCloudArtifactRegistryArtifactCgBuilder> selection) {
        return $_field("nodes", new GoogleCloudArtifactRegistryArtifactCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder nodes(GoogleCloudArtifactRegistryArtifactCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder nodes(Consumer<GoogleCloudArtifactRegistryArtifactCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new GoogleCloudArtifactRegistryArtifactCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder nodes(GoogleCloudArtifactRegistryArtifactCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GoogleCloudArtifactRegistryArtifactConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

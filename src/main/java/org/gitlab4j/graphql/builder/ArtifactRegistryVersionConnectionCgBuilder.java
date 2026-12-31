package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ArtifactRegistryVersion.
 */
public class ArtifactRegistryVersionConnectionCgBuilder extends CgTypeBuilder<ArtifactRegistryVersionConnectionCgBuilder> {

    public ArtifactRegistryVersionConnectionCgBuilder() {
        super("ArtifactRegistryVersionConnection");
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryVersionConnectionCgBuilder edges(Consumer<ArtifactRegistryVersionEdgeCgBuilder> selection) {
        return $_field("edges", new ArtifactRegistryVersionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryVersionConnectionCgBuilder edges(ArtifactRegistryVersionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryVersionConnectionCgBuilder edges(Consumer<ArtifactRegistryVersionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ArtifactRegistryVersionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryVersionConnectionCgBuilder edges(ArtifactRegistryVersionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryVersionConnectionCgBuilder nodes(Consumer<ArtifactRegistryVersionCgBuilder> selection) {
        return $_field("nodes", new ArtifactRegistryVersionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryVersionConnectionCgBuilder nodes(ArtifactRegistryVersionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryVersionConnectionCgBuilder nodes(Consumer<ArtifactRegistryVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ArtifactRegistryVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryVersionConnectionCgBuilder nodes(ArtifactRegistryVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryVersionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryVersionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryVersionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryVersionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

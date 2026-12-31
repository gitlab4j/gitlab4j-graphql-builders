package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ArtifactRegistryPackage.
 */
public class ArtifactRegistryPackageConnectionCgBuilder extends CgTypeBuilder<ArtifactRegistryPackageConnectionCgBuilder> {

    public ArtifactRegistryPackageConnectionCgBuilder() {
        super("ArtifactRegistryPackageConnection");
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryPackageConnectionCgBuilder edges(Consumer<ArtifactRegistryPackageEdgeCgBuilder> selection) {
        return $_field("edges", new ArtifactRegistryPackageEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryPackageConnectionCgBuilder edges(ArtifactRegistryPackageEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryPackageConnectionCgBuilder edges(Consumer<ArtifactRegistryPackageEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ArtifactRegistryPackageEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ArtifactRegistryPackageConnectionCgBuilder edges(ArtifactRegistryPackageEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryPackageConnectionCgBuilder nodes(Consumer<ArtifactRegistryPackageCgBuilder> selection) {
        return $_field("nodes", new ArtifactRegistryPackageCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryPackageConnectionCgBuilder nodes(ArtifactRegistryPackageCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryPackageConnectionCgBuilder nodes(Consumer<ArtifactRegistryPackageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ArtifactRegistryPackageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ArtifactRegistryPackageConnectionCgBuilder nodes(ArtifactRegistryPackageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryPackageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryPackageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryPackageConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ArtifactRegistryPackageConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A manifest describing a reference to an image.
 */
public class ContainerRepositoryImageManifestCgBuilder extends CgTypeBuilder<ContainerRepositoryImageManifestCgBuilder> {

    public ContainerRepositoryImageManifestCgBuilder() {
        super("ContainerRepositoryImageManifest");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRepositoryImageManifestCgBuilder $_addAllFields() {
        $_field("digest");
        $_field("mediaType");
        $_field("size");
        return this;
    }

    /**
     * Digest of the manifest.
     */
    public ContainerRepositoryImageManifestCgBuilder digest() {
        return $_field("digest");
    }

    /**
     * Digest of the manifest.
     */
    public ContainerRepositoryImageManifestCgBuilder digest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("digest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Media type of the manifest.
     */
    public ContainerRepositoryImageManifestCgBuilder mediaType() {
        return $_field("mediaType");
    }

    /**
     * Media type of the manifest.
     */
    public ContainerRepositoryImageManifestCgBuilder mediaType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mediaType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Platform specifier for the image reference.
     */
    public ContainerRepositoryImageManifestCgBuilder platform(Consumer<ContainerRepositoryImagePlatformCgBuilder> selection) {
        return $_field("platform", new ContainerRepositoryImagePlatformCgBuilder(), selection);
    }

    /**
     * Platform specifier for the image reference.
     */
    public ContainerRepositoryImageManifestCgBuilder platform(ContainerRepositoryImagePlatformCgBuilder selection) {
        return $_field("platform", selection);
    }

    /**
     * Platform specifier for the image reference.
     */
    public ContainerRepositoryImageManifestCgBuilder platform(Consumer<ContainerRepositoryImagePlatformCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("platform", new ContainerRepositoryImagePlatformCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Platform specifier for the image reference.
     */
    public ContainerRepositoryImageManifestCgBuilder platform(ContainerRepositoryImagePlatformCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("platform", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the manifest in bytes.
     */
    public ContainerRepositoryImageManifestCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the manifest in bytes.
     */
    public ContainerRepositoryImageManifestCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }
}

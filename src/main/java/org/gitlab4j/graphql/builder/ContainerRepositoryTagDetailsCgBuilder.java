package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Details of a tag within a container repository
 */
public class ContainerRepositoryTagDetailsCgBuilder extends CgTypeBuilder<ContainerRepositoryTagDetailsCgBuilder> {

    public ContainerRepositoryTagDetailsCgBuilder() {
        super("ContainerRepositoryTagDetails");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRepositoryTagDetailsCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("digest");
        $_field("location");
        $_field("mediaType");
        $_field("name");
        $_field("path");
        $_field("publishedAt");
        $_field("totalSize");
        return this;
    }

    /**
     * Timestamp when the tag was created.
     */
    public ContainerRepositoryTagDetailsCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the tag was created.
     */
    public ContainerRepositoryTagDetailsCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Digest of the tag.
     */
    public ContainerRepositoryTagDetailsCgBuilder digest() {
        return $_field("digest");
    }

    /**
     * Digest of the tag.
     */
    public ContainerRepositoryTagDetailsCgBuilder digest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("digest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the tag.
     */
    public ContainerRepositoryTagDetailsCgBuilder location() {
        return $_field("location");
    }

    /**
     * URL of the tag.
     */
    public ContainerRepositoryTagDetailsCgBuilder location(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Manifests of the index tag. Null for non-index tags.
     */
    public ContainerRepositoryTagDetailsCgBuilder manifests(Consumer<ContainerRepositoryImageManifestCgBuilder> selection) {
        return $_field("manifests", new ContainerRepositoryImageManifestCgBuilder(), selection);
    }

    /**
     * Manifests of the index tag. Null for non-index tags.
     */
    public ContainerRepositoryTagDetailsCgBuilder manifests(ContainerRepositoryImageManifestCgBuilder selection) {
        return $_field("manifests", selection);
    }

    /**
     * Manifests of the index tag. Null for non-index tags.
     */
    public ContainerRepositoryTagDetailsCgBuilder manifests(Consumer<ContainerRepositoryImageManifestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("manifests", new ContainerRepositoryImageManifestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Manifests of the index tag. Null for non-index tags.
     */
    public ContainerRepositoryTagDetailsCgBuilder manifests(ContainerRepositoryImageManifestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("manifests", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Media type of the tag.
     */
    public ContainerRepositoryTagDetailsCgBuilder mediaType() {
        return $_field("mediaType");
    }

    /**
     * Media type of the tag.
     */
    public ContainerRepositoryTagDetailsCgBuilder mediaType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mediaType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the tag.
     */
    public ContainerRepositoryTagDetailsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the tag.
     */
    public ContainerRepositoryTagDetailsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the tag.
     */
    public ContainerRepositoryTagDetailsCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the tag.
     */
    public ContainerRepositoryTagDetailsCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Platform of the image tag. Null for index tags.
     */
    public ContainerRepositoryTagDetailsCgBuilder platform(Consumer<ContainerRepositoryImagePlatformCgBuilder> selection) {
        return $_field("platform", new ContainerRepositoryImagePlatformCgBuilder(), selection);
    }

    /**
     * Platform of the image tag. Null for index tags.
     */
    public ContainerRepositoryTagDetailsCgBuilder platform(ContainerRepositoryImagePlatformCgBuilder selection) {
        return $_field("platform", selection);
    }

    /**
     * Platform of the image tag. Null for index tags.
     */
    public ContainerRepositoryTagDetailsCgBuilder platform(Consumer<ContainerRepositoryImagePlatformCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("platform", new ContainerRepositoryImagePlatformCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Platform of the image tag. Null for index tags.
     */
    public ContainerRepositoryTagDetailsCgBuilder platform(ContainerRepositoryImagePlatformCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("platform", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the tag was published.
     */
    public ContainerRepositoryTagDetailsCgBuilder publishedAt() {
        return $_field("publishedAt");
    }

    /**
     * Timestamp when the tag was published.
     */
    public ContainerRepositoryTagDetailsCgBuilder publishedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("publishedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the tag.
     */
    public ContainerRepositoryTagDetailsCgBuilder totalSize() {
        return $_field("totalSize");
    }

    /**
     * Size of the tag.
     */
    public ContainerRepositoryTagDetailsCgBuilder totalSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalSize", new CgFieldBuilder.WithoutArgs(), options);
    }
}

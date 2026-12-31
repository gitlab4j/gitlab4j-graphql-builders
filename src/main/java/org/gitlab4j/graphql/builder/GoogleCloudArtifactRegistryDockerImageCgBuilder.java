package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a docker artifact of Google Artifact Registry
 */
public class GoogleCloudArtifactRegistryDockerImageCgBuilder extends CgTypeBuilder<GoogleCloudArtifactRegistryDockerImageCgBuilder> {

    public GoogleCloudArtifactRegistryDockerImageCgBuilder() {
        super("GoogleCloudArtifactRegistryDockerImage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder $_addAllFields() {
        $_field("digest");
        $_field("image");
        $_field("name");
        $_field("tags");
        $_field("updateTime");
        $_field("uploadTime");
        $_field("uri");
        return this;
    }

    /**
     * Image's digest.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder digest() {
        return $_field("digest");
    }

    /**
     * Image's digest.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder digest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("digest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Image's name.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder image() {
        return $_field("image");
    }

    /**
     * Image's name.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder image(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("image", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unique image name.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder name() {
        return $_field("name");
    }

    /**
     * Unique image name.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags attached to the image.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder tags() {
        return $_field("tags");
    }

    /**
     * Tags attached to the image.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder tags(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tags", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time when the image was last updated.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder updateTime() {
        return $_field("updateTime");
    }

    /**
     * Time when the image was last updated.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder updateTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time when the image was uploaded.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder uploadTime() {
        return $_field("uploadTime");
    }

    /**
     * Time when the image was uploaded.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder uploadTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uploadTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Google Cloud URI to access the image.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder uri() {
        return $_field("uri");
    }

    /**
     * Google Cloud URI to access the image.
     */
    public GoogleCloudArtifactRegistryDockerImageCgBuilder uri(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uri", new CgFieldBuilder.WithoutArgs(), options);
    }
}

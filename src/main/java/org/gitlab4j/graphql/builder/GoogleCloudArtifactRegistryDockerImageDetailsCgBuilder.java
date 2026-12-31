package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents details about docker artifact of Google Artifact Registry
 */
public class GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder extends CgTypeBuilder<GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder> {

    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder() {
        super("GoogleCloudArtifactRegistryDockerImageDetails");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder $_addAllFields() {
        $_field("artifactRegistryImageUrl");
        $_field("buildTime");
        $_field("digest");
        $_field("image");
        $_field("imageSizeBytes");
        $_field("location");
        $_field("mediaType");
        $_field("name");
        $_field("projectId");
        $_field("repository");
        $_field("tags");
        $_field("updateTime");
        $_field("uploadTime");
        $_field("uri");
        return this;
    }

    /**
     * Google Cloud URL to access the image.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder artifactRegistryImageUrl() {
        return $_field("artifactRegistryImageUrl");
    }

    /**
     * Google Cloud URL to access the image.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder artifactRegistryImageUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactRegistryImageUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time when the image was built.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder buildTime() {
        return $_field("buildTime");
    }

    /**
     * Time when the image was built.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder buildTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("buildTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Image's digest.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder digest() {
        return $_field("digest");
    }

    /**
     * Image's digest.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder digest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("digest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Image's name.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder image() {
        return $_field("image");
    }

    /**
     * Image's name.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder image(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("image", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Calculated size of the image.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder imageSizeBytes() {
        return $_field("imageSizeBytes");
    }

    /**
     * Calculated size of the image.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder imageSizeBytes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imageSizeBytes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Location of the Artifact Registry repository.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder location() {
        return $_field("location");
    }

    /**
     * Location of the Artifact Registry repository.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder location(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Media type of the image.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder mediaType() {
        return $_field("mediaType");
    }

    /**
     * Media type of the image.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder mediaType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mediaType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unique image name.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Unique image name.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Google Cloud project.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * ID of the Google Cloud project.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder projectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Repository on the Google Artifact Registry.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder repository() {
        return $_field("repository");
    }

    /**
     * Repository on the Google Artifact Registry.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder repository(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repository", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags attached to the image.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder tags() {
        return $_field("tags");
    }

    /**
     * Tags attached to the image.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder tags(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tags", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time when the image was last updated.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder updateTime() {
        return $_field("updateTime");
    }

    /**
     * Time when the image was last updated.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder updateTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time when the image was uploaded.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder uploadTime() {
        return $_field("uploadTime");
    }

    /**
     * Time when the image was uploaded.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder uploadTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uploadTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Google Cloud URI to access the image.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder uri() {
        return $_field("uri");
    }

    /**
     * Google Cloud URI to access the image.
     */
    public GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder uri(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uri", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Platform child of a container manifest index in an Artifact Registry repository.
 */
public class ArtifactRegistryManifestPlatformCgBuilder extends CgTypeBuilder<ArtifactRegistryManifestPlatformCgBuilder> {

    public ArtifactRegistryManifestPlatformCgBuilder() {
        super("ArtifactRegistryManifestPlatform");
    }

    /**
     * CPU architecture the child targets. Null when the manifest carries none. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestPlatformCgBuilder architecture() {
        return $_field("architecture");
    }

    /**
     * CPU architecture the child targets. Null when the manifest carries none. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestPlatformCgBuilder architecture(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("architecture", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content-addressable digest of the child manifest. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestPlatformCgBuilder digest() {
        return $_field("digest");
    }

    /**
     * Content-addressable digest of the child manifest. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestPlatformCgBuilder digest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("digest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Operating system the child targets. Null when the manifest carries none. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestPlatformCgBuilder os() {
        return $_field("os");
    }

    /**
     * Operating system the child targets. Null when the manifest carries none. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestPlatformCgBuilder os(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("os", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CPU variant the child targets. Null when the manifest carries none, which is most images. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestPlatformCgBuilder osVariant() {
        return $_field("osVariant");
    }

    /**
     * CPU variant the child targets. Null when the manifest carries none, which is most images. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestPlatformCgBuilder osVariant(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("osVariant", new CgFieldBuilder.WithoutArgs(), options);
    }
}

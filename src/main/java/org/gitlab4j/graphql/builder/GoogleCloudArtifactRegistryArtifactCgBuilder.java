package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A base type of Google Artifact Registry artifacts
 */
public class GoogleCloudArtifactRegistryArtifactCgBuilder extends CgTypeBuilder<GoogleCloudArtifactRegistryArtifactCgBuilder> {

    public GoogleCloudArtifactRegistryArtifactCgBuilder() {
        super("GoogleCloudArtifactRegistryArtifact");
    }

    public GoogleCloudArtifactRegistryArtifactCgBuilder $_onGoogleCloudArtifactRegistryDockerImage(Consumer<GoogleCloudArtifactRegistryDockerImageCgBuilder> selection) {
        return $_on(new GoogleCloudArtifactRegistryDockerImageCgBuilder(), selection);
    }

    public GoogleCloudArtifactRegistryArtifactCgBuilder $_onGoogleCloudArtifactRegistryDockerImage(GoogleCloudArtifactRegistryDockerImageCgBuilder selection) {
        return $_on(selection);
    }
}

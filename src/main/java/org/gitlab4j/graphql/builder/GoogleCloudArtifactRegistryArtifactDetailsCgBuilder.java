package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Details type of Google Artifact Registry artifacts
 */
public class GoogleCloudArtifactRegistryArtifactDetailsCgBuilder extends CgTypeBuilder<GoogleCloudArtifactRegistryArtifactDetailsCgBuilder> {

    public GoogleCloudArtifactRegistryArtifactDetailsCgBuilder() {
        super("GoogleCloudArtifactRegistryArtifactDetails");
    }

    public GoogleCloudArtifactRegistryArtifactDetailsCgBuilder $_onGoogleCloudArtifactRegistryDockerImageDetails(Consumer<GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder> selection) {
        return $_on(new GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder(), selection);
    }

    public GoogleCloudArtifactRegistryArtifactDetailsCgBuilder $_onGoogleCloudArtifactRegistryDockerImageDetails(GoogleCloudArtifactRegistryDockerImageDetailsCgBuilder selection) {
        return $_on(selection);
    }
}

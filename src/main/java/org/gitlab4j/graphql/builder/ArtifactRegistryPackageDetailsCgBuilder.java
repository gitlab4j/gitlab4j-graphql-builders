package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Single package in an Artifact Registry repository, by package format.
 */
public class ArtifactRegistryPackageDetailsCgBuilder extends CgTypeBuilder<ArtifactRegistryPackageDetailsCgBuilder> {

    public ArtifactRegistryPackageDetailsCgBuilder() {
        super("ArtifactRegistryPackageDetails");
    }

    public ArtifactRegistryPackageDetailsCgBuilder $_onArtifactRegistryMavenPackageDetails(Consumer<ArtifactRegistryMavenPackageDetailsCgBuilder> selection) {
        return $_on(new ArtifactRegistryMavenPackageDetailsCgBuilder(), selection);
    }

    public ArtifactRegistryPackageDetailsCgBuilder $_onArtifactRegistryMavenPackageDetails(ArtifactRegistryMavenPackageDetailsCgBuilder selection) {
        return $_on(selection);
    }

    public ArtifactRegistryPackageDetailsCgBuilder $_onArtifactRegistryNpmPackageDetails(Consumer<ArtifactRegistryNpmPackageDetailsCgBuilder> selection) {
        return $_on(new ArtifactRegistryNpmPackageDetailsCgBuilder(), selection);
    }

    public ArtifactRegistryPackageDetailsCgBuilder $_onArtifactRegistryNpmPackageDetails(ArtifactRegistryNpmPackageDetailsCgBuilder selection) {
        return $_on(selection);
    }
}

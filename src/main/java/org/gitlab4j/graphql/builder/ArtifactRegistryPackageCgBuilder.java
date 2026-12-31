package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Package in an Artifact Registry repository, by package format.
 */
public class ArtifactRegistryPackageCgBuilder extends CgTypeBuilder<ArtifactRegistryPackageCgBuilder> {

    public ArtifactRegistryPackageCgBuilder() {
        super("ArtifactRegistryPackage");
    }

    public ArtifactRegistryPackageCgBuilder $_onArtifactRegistryMavenPackage(Consumer<ArtifactRegistryMavenPackageCgBuilder> selection) {
        return $_on(new ArtifactRegistryMavenPackageCgBuilder(), selection);
    }

    public ArtifactRegistryPackageCgBuilder $_onArtifactRegistryMavenPackage(ArtifactRegistryMavenPackageCgBuilder selection) {
        return $_on(selection);
    }

    public ArtifactRegistryPackageCgBuilder $_onArtifactRegistryNpmPackage(Consumer<ArtifactRegistryNpmPackageCgBuilder> selection) {
        return $_on(new ArtifactRegistryNpmPackageCgBuilder(), selection);
    }

    public ArtifactRegistryPackageCgBuilder $_onArtifactRegistryNpmPackage(ArtifactRegistryNpmPackageCgBuilder selection) {
        return $_on(selection);
    }
}

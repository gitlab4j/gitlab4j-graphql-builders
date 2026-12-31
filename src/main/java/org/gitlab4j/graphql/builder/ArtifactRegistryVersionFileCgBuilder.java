package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * File of a version in an Artifact Registry repository, by package format.
 */
public class ArtifactRegistryVersionFileCgBuilder extends CgTypeBuilder<ArtifactRegistryVersionFileCgBuilder> {

    public ArtifactRegistryVersionFileCgBuilder() {
        super("ArtifactRegistryVersionFile");
    }

    public ArtifactRegistryVersionFileCgBuilder $_onArtifactRegistryMavenVersionFile(Consumer<ArtifactRegistryMavenVersionFileCgBuilder> selection) {
        return $_on(new ArtifactRegistryMavenVersionFileCgBuilder(), selection);
    }

    public ArtifactRegistryVersionFileCgBuilder $_onArtifactRegistryMavenVersionFile(ArtifactRegistryMavenVersionFileCgBuilder selection) {
        return $_on(selection);
    }

    public ArtifactRegistryVersionFileCgBuilder $_onArtifactRegistryNpmVersionFile(Consumer<ArtifactRegistryNpmVersionFileCgBuilder> selection) {
        return $_on(new ArtifactRegistryNpmVersionFileCgBuilder(), selection);
    }

    public ArtifactRegistryVersionFileCgBuilder $_onArtifactRegistryNpmVersionFile(ArtifactRegistryNpmVersionFileCgBuilder selection) {
        return $_on(selection);
    }
}

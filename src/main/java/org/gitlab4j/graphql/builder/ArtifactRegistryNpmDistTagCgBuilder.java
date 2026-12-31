package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * npm dist-tag of a package in an Artifact Registry repository.
 */
public class ArtifactRegistryNpmDistTagCgBuilder extends CgTypeBuilder<ArtifactRegistryNpmDistTagCgBuilder> {

    public ArtifactRegistryNpmDistTagCgBuilder() {
        super("ArtifactRegistryNpmDistTag");
    }

    /**
     * ID of the dist-tag in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmDistTagCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the dist-tag in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmDistTagCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the dist-tag. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmDistTagCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the dist-tag. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmDistTagCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version string the dist-tag points at. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmDistTagCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version string the dist-tag points at. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmDistTagCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Artifact Registry ID of the version the dist-tag points at. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmDistTagCgBuilder versionId() {
        return $_field("versionId");
    }

    /**
     * Artifact Registry ID of the version the dist-tag points at. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmDistTagCgBuilder versionId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionId", new CgFieldBuilder.WithoutArgs(), options);
    }
}

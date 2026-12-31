package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * File of an npm version in an Artifact Registry repository.
 */
public class ArtifactRegistryNpmVersionFileCgBuilder extends CgTypeBuilder<ArtifactRegistryNpmVersionFileCgBuilder> {

    public ArtifactRegistryNpmVersionFileCgBuilder() {
        super("ArtifactRegistryNpmVersionFile");
    }

    /**
     * Timestamp the file was stored. Null on a remote repository, whose cached row carries none. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmVersionFileCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the file was stored. Null on a remote repository, whose cached row carries none. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmVersionFileCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the file. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmVersionFileCgBuilder fileName() {
        return $_field("fileName");
    }

    /**
     * Name of the file. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmVersionFileCgBuilder fileName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the file in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmVersionFileCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the file in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmVersionFileCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA-256 checksum of the file. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmVersionFileCgBuilder sha256() {
        return $_field("sha256");
    }

    /**
     * SHA-256 checksum of the file. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmVersionFileCgBuilder sha256(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sha256", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stored size of the file in bytes. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmVersionFileCgBuilder sizeBytes() {
        return $_field("sizeBytes");
    }

    /**
     * Stored size of the file in bytes. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmVersionFileCgBuilder sizeBytes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sizeBytes", new CgFieldBuilder.WithoutArgs(), options);
    }
}

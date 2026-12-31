package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * File of a Maven version in an Artifact Registry repository.
 */
public class ArtifactRegistryMavenVersionFileCgBuilder extends CgTypeBuilder<ArtifactRegistryMavenVersionFileCgBuilder> {

    public ArtifactRegistryMavenVersionFileCgBuilder() {
        super("ArtifactRegistryMavenVersionFile");
    }

    /**
     * Timestamp the file was stored. Null until Artifact Registry serializes the Maven file timestamp. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the file was stored. Null until Artifact Registry serializes the Maven file timestamp. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the file. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder fileName() {
        return $_field("fileName");
    }

    /**
     * Name of the file. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder fileName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the file in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the file in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * MD5 checksum of the file. Null when the deploy stored none. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder md5() {
        return $_field("md5");
    }

    /**
     * MD5 checksum of the file. Null when the deploy stored none. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder md5(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("md5", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA-1 checksum of the file. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder sha1() {
        return $_field("sha1");
    }

    /**
     * SHA-1 checksum of the file. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder sha1(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sha1", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA-256 checksum of the file. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder sha256() {
        return $_field("sha256");
    }

    /**
     * SHA-256 checksum of the file. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder sha256(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sha256", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA-512 checksum of the file. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder sha512() {
        return $_field("sha512");
    }

    /**
     * SHA-512 checksum of the file. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder sha512(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sha512", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stored size of the file in bytes. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder sizeBytes() {
        return $_field("sizeBytes");
    }

    /**
     * Stored size of the file in bytes. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryMavenVersionFileCgBuilder sizeBytes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sizeBytes", new CgFieldBuilder.WithoutArgs(), options);
    }
}

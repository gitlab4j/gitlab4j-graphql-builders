package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Upstream configuration of a remote Artifact Registry repository.
 */
public class ArtifactRegistryRemoteSettingsCgBuilder extends CgTypeBuilder<ArtifactRegistryRemoteSettingsCgBuilder> {

    public ArtifactRegistryRemoteSettingsCgBuilder() {
        super("ArtifactRegistryRemoteSettings");
    }

    /**
     * Revalidation window for cached artifacts, in hours. Zero means cached artifacts never revalidate. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder cacheValidityHours() {
        return $_field("cacheValidityHours");
    }

    /**
     * Revalidation window for cached artifacts, in hours. Zero means cached artifacts never revalidate. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder cacheValidityHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cacheValidityHours", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the update that returned this repository cleared the stored upstream credentials. Null on any other response. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder credentialsCleared() {
        return $_field("credentialsCleared");
    }

    /**
     * Indicates the update that returned this repository cleared the stored upstream credentials. Null on any other response. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder credentialsCleared(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("credentialsCleared", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates upstream credentials are stored. Reported in place of the credentials themselves, which are write-only and exposed by no field. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder hasCredentials() {
        return $_field("hasCredentials");
    }

    /**
     * Indicates upstream credentials are stored. Reported in place of the credentials themselves, which are write-only and exposed by no field. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder hasCredentials(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasCredentials", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent health probe of the upstream. Null until the first probe. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder lastHealthCheckedAt() {
        return $_field("lastHealthCheckedAt");
    }

    /**
     * Timestamp of the most recent health probe of the upstream. Null until the first probe. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder lastHealthCheckedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastHealthCheckedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Health verdict the most recent probe of the upstream stored. `UNKNOWN` before the first probe, and for a status this schema does not recognize. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder lastHealthStatus() {
        return $_field("lastHealthStatus");
    }

    /**
     * Health verdict the most recent probe of the upstream stored. `UNKNOWN` before the first probe, and for a status this schema does not recognize. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder lastHealthStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastHealthStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Revalidation window for cached metadata, in hours. Null for a format that caches no metadata, such as Docker and OCI. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder metadataCacheValidityHours() {
        return $_field("metadataCacheValidityHours");
    }

    /**
     * Revalidation window for cached metadata, in hours. Null for a format that caches no metadata, such as Docker and OCI. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder metadataCacheValidityHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadataCacheValidityHours", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates snapshot metadata revalidates on every read instead of on the metadata window. Null for a format without snapshot metadata, so non-null only for Maven. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder snapshotMetadataAlwaysRevalidate() {
        return $_field("snapshotMetadataAlwaysRevalidate");
    }

    /**
     * Indicates snapshot metadata revalidates on every read instead of on the metadata window. Null for a format without snapshot metadata, so non-null only for Maven. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder snapshotMetadataAlwaysRevalidate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("snapshotMetadataAlwaysRevalidate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Base URL of the upstream registry, in the canonical form Artifact Registry stores. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder url() {
        return $_field("url");
    }

    /**
     * Base URL of the upstream registry, in the canonical form Artifact Registry stores. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}

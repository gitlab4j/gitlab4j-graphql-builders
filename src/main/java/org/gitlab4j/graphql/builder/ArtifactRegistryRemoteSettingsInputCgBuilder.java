package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Writable upstream configuration of a remote Artifact Registry repository.
 */
public class ArtifactRegistryRemoteSettingsInputCgBuilder extends CgInputBuilder<ArtifactRegistryRemoteSettingsInputCgBuilder> {

    public ArtifactRegistryRemoteSettingsInputCgBuilder() {
        super("ArtifactRegistryRemoteSettingsInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ArtifactRegistryRemoteSettingsInputCgBuilder $_addAllFields() {
        $_field("url");
        $_field("cacheValidityHours");
        $_field("metadataCacheValidityHours");
        $_field("snapshotMetadataAlwaysRevalidate");
        $_field("credentials");
        return this;
    }

    /**
     * Base URL of the upstream registry, at most 1024 characters. Changing it resets the health fields, evicts the cached artifacts, and clears the stored credentials unless the same request supplies new ones. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsInputCgBuilder url() {
        return $_field("url");
    }

    /**
     * Base URL of the upstream registry, at most 1024 characters. Changing it resets the health fields, evicts the cached artifacts, and clears the stored credentials unless the same request supplies new ones. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsInputCgBuilder url(Consumer<CgInputFieldBuilder> options) {
        return $_field("url", options);
    }

    /**
     * Revalidation window for cached artifacts, in hours. Between 0 and 32767, where 0 means cached artifacts never revalidate. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsInputCgBuilder cacheValidityHours() {
        return $_field("cacheValidityHours");
    }

    /**
     * Revalidation window for cached artifacts, in hours. Between 0 and 32767, where 0 means cached artifacts never revalidate. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsInputCgBuilder cacheValidityHours(Consumer<CgInputFieldBuilder> options) {
        return $_field("cacheValidityHours", options);
    }

    /**
     * Revalidation window for cached metadata, in hours. Between 1 and 32767, so metadata always revalidates on a schedule. Maven and npm only; other formats reject it. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsInputCgBuilder metadataCacheValidityHours() {
        return $_field("metadataCacheValidityHours");
    }

    /**
     * Revalidation window for cached metadata, in hours. Between 1 and 32767, so metadata always revalidates on a schedule. Maven and npm only; other formats reject it. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsInputCgBuilder metadataCacheValidityHours(Consumer<CgInputFieldBuilder> options) {
        return $_field("metadataCacheValidityHours", options);
    }

    /**
     * Whether snapshot metadata revalidates on every read instead of on the metadata window. Maven only; other formats reject it. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsInputCgBuilder snapshotMetadataAlwaysRevalidate() {
        return $_field("snapshotMetadataAlwaysRevalidate");
    }

    /**
     * Whether snapshot metadata revalidates on every read instead of on the metadata window. Maven only; other formats reject it. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsInputCgBuilder snapshotMetadataAlwaysRevalidate(Consumer<CgInputFieldBuilder> options) {
        return $_field("snapshotMetadataAlwaysRevalidate", options);
    }

    /**
     * Upstream credentials. Omit to leave the stored ones unchanged, supply an object to replace them, or, on an update, supply null to clear them. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsInputCgBuilder credentials() {
        return $_field("credentials");
    }

    /**
     * Upstream credentials. Omit to leave the stored ones unchanged, supply an object to replace them, or, on an update, supply null to clear them. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsInputCgBuilder credentials(Consumer<ArtifactRegistryRemoteCredentialsInputCgBuilder> selection) {
        return $_field("credentials", new ArtifactRegistryRemoteCredentialsInputCgBuilder(), selection);
    }

    /**
     * Upstream credentials. Omit to leave the stored ones unchanged, supply an object to replace them, or, on an update, supply null to clear them. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRemoteSettingsInputCgBuilder credentials(Consumer<ArtifactRegistryRemoteCredentialsInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("credentials", new ArtifactRegistryRemoteCredentialsInputCgBuilder(), selection, options);
    }
}

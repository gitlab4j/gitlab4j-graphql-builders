package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Summary of a repository that is an upstream of a virtual Artifact Registry repository.
 */
public class ArtifactRegistryUpstreamRepositorySummaryCgBuilder extends CgTypeBuilder<ArtifactRegistryUpstreamRepositorySummaryCgBuilder> {

    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder() {
        super("ArtifactRegistryUpstreamRepositorySummary");
    }

    /**
     * Package format the upstream repository holds. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder format() {
        return $_field("format");
    }

    /**
     * Package format the upstream repository holds. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder format(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("format", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the upstream repository in Artifact Registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the upstream repository in Artifact Registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How the upstream repository sources its artifacts. Artifact Registry returns `hosted` or `remote` by contract; a value outside those resolves `null` alongside a top-level error rather than a badge. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder kind() {
        return $_field("kind");
    }

    /**
     * How the upstream repository sources its artifacts. Artifact Registry returns `hosted` or `remote` by contract; a value outside those resolves `null` alongside a top-level error rather than a badge. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder kind(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("kind", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the upstream repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the upstream repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upstream configuration of a remote upstream repository. Null on a hosted upstream, and when the current user cannot read the upstream repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder settings(Consumer<ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder> selection) {
        return $_field("settings", new ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder(), selection);
    }

    /**
     * Upstream configuration of a remote upstream repository. Null on a hosted upstream, and when the current user cannot read the upstream repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder settings(ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder selection) {
        return $_field("settings", selection);
    }

    /**
     * Upstream configuration of a remote upstream repository. Null on a hosted upstream, and when the current user cannot read the upstream repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder settings(Consumer<ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("settings", new ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upstream configuration of a remote upstream repository. Null on a hosted upstream, and when the current user cannot read the upstream repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder settings(ArtifactRegistryUpstreamRepositorySummarySettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("settings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Storage the upstream repository occupies, in bytes. Buffered, so it can lag. Null when the current user cannot read the upstream repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder sizeBytes() {
        return $_field("sizeBytes");
    }

    /**
     * Storage the upstream repository occupies, in bytes. Buffered, so it can lag. Null when the current user cannot read the upstream repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder sizeBytes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sizeBytes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions Artifact Registry grants the current user on the upstream repository. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. `upstreamRepositories` returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder userPermissions(Consumer<ArtifactRegistryRepositoryPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ArtifactRegistryRepositoryPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions Artifact Registry grants the current user on the upstream repository. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. `upstreamRepositories` returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder userPermissions(ArtifactRegistryRepositoryPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions Artifact Registry grants the current user on the upstream repository. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. `upstreamRepositories` returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder userPermissions(Consumer<ArtifactRegistryRepositoryPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ArtifactRegistryRepositoryPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions Artifact Registry grants the current user on the upstream repository. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. `upstreamRepositories` returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder userPermissions(ArtifactRegistryRepositoryPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Who can read the upstream repository. Null when the current user cannot read the upstream repository. A value outside this enum resolves `null` alongside a top-level error. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder visibility() {
        return $_field("visibility");
    }

    /**
     * Who can read the upstream repository. Null when the current user cannot read the upstream repository. A value outside this enum resolves `null` alongside a top-level error. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryUpstreamRepositorySummaryCgBuilder visibility(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibility", new CgFieldBuilder.WithoutArgs(), options);
    }
}

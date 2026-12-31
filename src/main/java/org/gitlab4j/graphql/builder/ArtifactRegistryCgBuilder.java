package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Artifact Registry an organization is activated for.
 */
public class ArtifactRegistryCgBuilder extends CgTypeBuilder<ArtifactRegistryCgBuilder> {

    public ArtifactRegistryCgBuilder() {
        super("ArtifactRegistry");
    }

    /**
     * Timestamp the registry was provisioned, presented as the active-since date. `null` when the status is `unknown`. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the registry was provisioned, presented as the active-since date. `null` when the status is `unknown`. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Artifact Registry's UUID for the namespace mapped to the organization. Neither a GitLab namespace nor a GitLab global ID. Pass it as `resourceId` to the Artifact Registry role mutations. Present even when the status is `unknown`. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * Artifact Registry's UUID for the namespace mapped to the organization. Neither a GitLab namespace nor a GitLab global ID. Pass it as `resourceId` to the Artifact Registry role mutations. Present even when the status is `unknown`. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Registry slug, Artifact Registry's immutable identifier for the namespace. `null` when the status is `unknown`. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder slug() {
        return $_field("slug");
    }

    /**
     * Registry slug, Artifact Registry's immutable identifier for the namespace. `null` when the status is `unknown`. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder slug(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slug", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace-wide Artifact Registry statistics, read as the current user when this field is selected. `null` on any unresolved read, so an unavailable service or a drifted slug omits the figures rather than raising. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this field is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder statistics(Consumer<ArtifactRegistryNamespaceStatisticsCgBuilder> selection) {
        return $_field("statistics", new ArtifactRegistryNamespaceStatisticsCgBuilder(), selection);
    }

    /**
     * Namespace-wide Artifact Registry statistics, read as the current user when this field is selected. `null` on any unresolved read, so an unavailable service or a drifted slug omits the figures rather than raising. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this field is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder statistics(ArtifactRegistryNamespaceStatisticsCgBuilder selection) {
        return $_field("statistics", selection);
    }

    /**
     * Namespace-wide Artifact Registry statistics, read as the current user when this field is selected. `null` on any unresolved read, so an unavailable service or a drifted slug omits the figures rather than raising. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this field is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder statistics(Consumer<ArtifactRegistryNamespaceStatisticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statistics", new ArtifactRegistryNamespaceStatisticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace-wide Artifact Registry statistics, read as the current user when this field is selected. `null` on any unresolved read, so an unavailable service or a drifted slug omits the figures rather than raising. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this field is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder statistics(ArtifactRegistryNamespaceStatisticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statistics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status Artifact Registry returned, one of `active`, `suspended`, `disabled`, `blocked`, `deleted`, or `purged`, or `unknown` when the mapped namespace did not resolve. Deliberately a string rather than an enum so a status Artifact Registry adds within its API version reaches the response instead of raising. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status Artifact Registry returned, one of `active`, `suspended`, `disabled`, `blocked`, `deleted`, or `purged`, or `unknown` when the mapped namespace did not resolve. Deliberately a string rather than an enum so a status Artifact Registry adds within its API version reaches the response instead of raising. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions Artifact Registry grants the current user on the namespace, read from the namespace details as the user when this field is selected. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder userPermissions(Consumer<ArtifactRegistryNamespacePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ArtifactRegistryNamespacePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions Artifact Registry grants the current user on the namespace, read from the namespace details as the user when this field is selected. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder userPermissions(ArtifactRegistryNamespacePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions Artifact Registry grants the current user on the namespace, read from the namespace details as the user when this field is selected. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder userPermissions(Consumer<ArtifactRegistryNamespacePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ArtifactRegistryNamespacePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions Artifact Registry grants the current user on the namespace, read from the namespace details as the user when this field is selected. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryCgBuilder userPermissions(ArtifactRegistryNamespacePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

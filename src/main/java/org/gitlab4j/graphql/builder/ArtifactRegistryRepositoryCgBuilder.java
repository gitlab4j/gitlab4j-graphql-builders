package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Repository in Artifact Registry.
 */
public class ArtifactRegistryRepositoryCgBuilder extends CgTypeBuilder<ArtifactRegistryRepositoryCgBuilder> {

    public ArtifactRegistryRepositoryCgBuilder() {
        super("ArtifactRegistryRepository");
    }

    /**
     * Number of artifacts the repository holds. Buffered, so it can lag. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder artifactsCount() {
        return $_field("artifactsCount");
    }

    /**
     * Number of artifacts the repository holds. Buffered, so it can lag. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder artifactsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the repository was created. Null when the time is unknown. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the repository was created. Null when the time is unknown. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the repository. Null when the creator is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who created the repository. Null when the creator is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User who created the repository. Null when the creator is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the repository. Null when the creator is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable description of the repository. Null when unset. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder description() {
        return $_field("description");
    }

    /**
     * Human-readable description of the repository. Null when unset. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of artifact downloads from the repository. Buffered, so it can lag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder downloadsCount() {
        return $_field("downloadsCount");
    }

    /**
     * Number of artifact downloads from the repository. Buffered, so it can lag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder downloadsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downloadsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package format the repository holds. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder format() {
        return $_field("format");
    }

    /**
     * Package format the repository holds. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder format(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("format", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the repository in Artifact Registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the repository in Artifact Registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How the repository sources its artifacts. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder kind() {
        return $_field("kind");
    }

    /**
     * How the repository sources its artifacts. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder kind(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("kind", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the repository content last changed. Null when the content never changed. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder lastUpdatedAt() {
        return $_field("lastUpdatedAt");
    }

    /**
     * Time the repository content last changed. Null when the content never changed. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder lastUpdatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUpdatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the repository, unique within its namespace. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the repository, unique within its namespace. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upstream configuration Artifact Registry returned for the repository. Null when it returned none, so null on a hosted or virtual repository. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder settings(Consumer<ArtifactRegistryRemoteSettingsCgBuilder> selection) {
        return $_field("settings", new ArtifactRegistryRemoteSettingsCgBuilder(), selection);
    }

    /**
     * Upstream configuration Artifact Registry returned for the repository. Null when it returned none, so null on a hosted or virtual repository. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder settings(ArtifactRegistryRemoteSettingsCgBuilder selection) {
        return $_field("settings", selection);
    }

    /**
     * Upstream configuration Artifact Registry returned for the repository. Null when it returned none, so null on a hosted or virtual repository. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder settings(Consumer<ArtifactRegistryRemoteSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("settings", new ArtifactRegistryRemoteSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upstream configuration Artifact Registry returned for the repository. Null when it returned none, so null on a hosted or virtual repository. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder settings(ArtifactRegistryRemoteSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("settings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Storage the repository occupies, in bytes. Buffered, so it can lag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder sizeBytes() {
        return $_field("sizeBytes");
    }

    /**
     * Storage the repository occupies, in bytes. Buffered, so it can lag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder sizeBytes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sizeBytes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last changed the repository. Null when the editor is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder updatedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("updatedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who last changed the repository. Null when the editor is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder updatedBy(UserCoreCgBuilder selection) {
        return $_field("updatedBy", selection);
    }

    /**
     * User who last changed the repository. Null when the editor is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder updatedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last changed the repository. Null when the editor is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder updatedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions Artifact Registry grants the current user on the repository. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder userPermissions(Consumer<ArtifactRegistryRepositoryPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ArtifactRegistryRepositoryPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions Artifact Registry grants the current user on the repository. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder userPermissions(ArtifactRegistryRepositoryPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions Artifact Registry grants the current user on the repository. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder userPermissions(Consumer<ArtifactRegistryRepositoryPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ArtifactRegistryRepositoryPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions Artifact Registry grants the current user on the repository. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder userPermissions(ArtifactRegistryRepositoryPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Who can read the repository. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder visibility() {
        return $_field("visibility");
    }

    /**
     * Who can read the repository. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryCgBuilder visibility(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibility", new CgFieldBuilder.WithoutArgs(), options);
    }
}

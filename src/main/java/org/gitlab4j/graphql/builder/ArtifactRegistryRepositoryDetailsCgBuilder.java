package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Repository in Artifact Registry, with the packages or images it holds.
 */
public class ArtifactRegistryRepositoryDetailsCgBuilder extends CgTypeBuilder<ArtifactRegistryRepositoryDetailsCgBuilder> {

    public ArtifactRegistryRepositoryDetailsCgBuilder() {
        super("ArtifactRegistryRepositoryDetails");
    }

    /**
     * Number of artifacts the repository holds. Buffered, so it can lag. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder artifactsCount() {
        return $_field("artifactsCount");
    }

    /**
     * Number of artifacts the repository holds. Buffered, so it can lag. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder artifactsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the repository was created. Null when the time is unknown. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the repository was created. Null when the time is unknown. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the repository. Null when the creator is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who created the repository. Null when the creator is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User who created the repository. Null when the creator is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the repository. Null when the creator is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable description of the repository. Null when unset. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder description() {
        return $_field("description");
    }

    /**
     * Human-readable description of the repository. Null when unset. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of artifact downloads from the repository. Buffered, so it can lag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder downloadsCount() {
        return $_field("downloadsCount");
    }

    /**
     * Number of artifact downloads from the repository. Buffered, so it can lag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder downloadsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downloadsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package format the repository holds. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder format() {
        return $_field("format");
    }

    /**
     * Package format the repository holds. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder format(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("format", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the repository in Artifact Registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the repository in Artifact Registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Single container image the repository holds, by Artifact Registry ID. Can be selected once per operation. Returns `null` for a repository holding packages and for an image that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder image(Consumer<ArtifactRegistryImageCgBuilder> selection) {
        return $_field("image", new ArtifactRegistryImageCgBuilder(), selection);
    }

    /**
     * Single container image the repository holds, by Artifact Registry ID. Can be selected once per operation. Returns `null` for a repository holding packages and for an image that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder image(ArtifactRegistryImageCgBuilder selection) {
        return $_field("image", selection);
    }

    /**
     * Single container image the repository holds, by Artifact Registry ID. Can be selected once per operation. Returns `null` for a repository holding packages and for an image that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder image(Consumer<ArtifactRegistryImageCgBuilder> selection, Consumer<ImageArgs> options) {
        return $_field("image", new ArtifactRegistryImageCgBuilder(), selection, new ImageArgs(), options);
    }

    /**
     * Single container image the repository holds, by Artifact Registry ID. Can be selected once per operation. Returns `null` for a repository holding packages and for an image that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder image(ArtifactRegistryImageCgBuilder selection, Consumer<ImageArgs> options) {
        return $_field("image", selection, new ImageArgs(), options);
    }

    /**
     * Images the repository holds. Can be selected once per operation, so one operation reads images for one repository. Returns `null` for a virtual repository, for a repository holding packages, and for a repository that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder images(Consumer<ArtifactRegistryImageConnectionCgBuilder> selection) {
        return $_field("images", new ArtifactRegistryImageConnectionCgBuilder(), selection);
    }

    /**
     * Images the repository holds. Can be selected once per operation, so one operation reads images for one repository. Returns `null` for a virtual repository, for a repository holding packages, and for a repository that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder images(ArtifactRegistryImageConnectionCgBuilder selection) {
        return $_field("images", selection);
    }

    /**
     * Images the repository holds. Can be selected once per operation, so one operation reads images for one repository. Returns `null` for a virtual repository, for a repository holding packages, and for a repository that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder images(Consumer<ArtifactRegistryImageConnectionCgBuilder> selection, Consumer<ImagesArgs> options) {
        return $_field("images", new ArtifactRegistryImageConnectionCgBuilder(), selection, new ImagesArgs(), options);
    }

    /**
     * Images the repository holds. Can be selected once per operation, so one operation reads images for one repository. Returns `null` for a virtual repository, for a repository holding packages, and for a repository that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder images(ArtifactRegistryImageConnectionCgBuilder selection, Consumer<ImagesArgs> options) {
        return $_field("images", selection, new ImagesArgs(), options);
    }

    /**
     * How the repository sources its artifacts. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder kind() {
        return $_field("kind");
    }

    /**
     * How the repository sources its artifacts. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder kind(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("kind", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the repository content last changed. Null when the content never changed. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder lastUpdatedAt() {
        return $_field("lastUpdatedAt");
    }

    /**
     * Time the repository content last changed. Null when the content never changed. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder lastUpdatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUpdatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Single container manifest the repository holds, by digest and the ID of the image it belongs to. Can be selected once per operation, counting every selection of the field. `null` while the `artifact_registry_ui` feature flag is off, resolved without a read. Returns `null` for a repository holding packages, for a manifest that is gone, and for a blank or dot-segment image ID or digest, which resolves without a read. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder manifest(Consumer<ArtifactRegistryManifestDetailsCgBuilder> selection) {
        return $_field("manifest", new ArtifactRegistryManifestDetailsCgBuilder(), selection);
    }

    /**
     * Single container manifest the repository holds, by digest and the ID of the image it belongs to. Can be selected once per operation, counting every selection of the field. `null` while the `artifact_registry_ui` feature flag is off, resolved without a read. Returns `null` for a repository holding packages, for a manifest that is gone, and for a blank or dot-segment image ID or digest, which resolves without a read. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder manifest(ArtifactRegistryManifestDetailsCgBuilder selection) {
        return $_field("manifest", selection);
    }

    /**
     * Single container manifest the repository holds, by digest and the ID of the image it belongs to. Can be selected once per operation, counting every selection of the field. `null` while the `artifact_registry_ui` feature flag is off, resolved without a read. Returns `null` for a repository holding packages, for a manifest that is gone, and for a blank or dot-segment image ID or digest, which resolves without a read. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder manifest(Consumer<ArtifactRegistryManifestDetailsCgBuilder> selection, Consumer<ManifestArgs> options) {
        return $_field("manifest", new ArtifactRegistryManifestDetailsCgBuilder(), selection, new ManifestArgs(), options);
    }

    /**
     * Single container manifest the repository holds, by digest and the ID of the image it belongs to. Can be selected once per operation, counting every selection of the field. `null` while the `artifact_registry_ui` feature flag is off, resolved without a read. Returns `null` for a repository holding packages, for a manifest that is gone, and for a blank or dot-segment image ID or digest, which resolves without a read. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder manifest(ArtifactRegistryManifestDetailsCgBuilder selection, Consumer<ManifestArgs> options) {
        return $_field("manifest", selection, new ManifestArgs(), options);
    }

    /**
     * Name of the repository, unique within its namespace. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the repository, unique within its namespace. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Single package the repository holds, by Artifact Registry ID. Can be selected once per operation. Returns `null` for a repository holding images and for a package that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder package_(Consumer<ArtifactRegistryPackageDetailsCgBuilder> selection) {
        return $_field("package", new ArtifactRegistryPackageDetailsCgBuilder(), selection);
    }

    /**
     * Single package the repository holds, by Artifact Registry ID. Can be selected once per operation. Returns `null` for a repository holding images and for a package that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder package_(ArtifactRegistryPackageDetailsCgBuilder selection) {
        return $_field("package", selection);
    }

    /**
     * Single package the repository holds, by Artifact Registry ID. Can be selected once per operation. Returns `null` for a repository holding images and for a package that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder package_(Consumer<ArtifactRegistryPackageDetailsCgBuilder> selection, Consumer<PackageArgs> options) {
        return $_field("package", new ArtifactRegistryPackageDetailsCgBuilder(), selection, new PackageArgs(), options);
    }

    /**
     * Single package the repository holds, by Artifact Registry ID. Can be selected once per operation. Returns `null` for a repository holding images and for a package that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder package_(ArtifactRegistryPackageDetailsCgBuilder selection, Consumer<PackageArgs> options) {
        return $_field("package", selection, new PackageArgs(), options);
    }

    /**
     * Packages the repository holds, ordered by name. Can be selected once per operation, so one operation reads packages for one repository. Returns `null` for a virtual repository, for a repository holding images, for a repository that is gone, and when Artifact Registry rejects the read. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder packages(Consumer<ArtifactRegistryPackageConnectionCgBuilder> selection) {
        return $_field("packages", new ArtifactRegistryPackageConnectionCgBuilder(), selection);
    }

    /**
     * Packages the repository holds, ordered by name. Can be selected once per operation, so one operation reads packages for one repository. Returns `null` for a virtual repository, for a repository holding images, for a repository that is gone, and when Artifact Registry rejects the read. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder packages(ArtifactRegistryPackageConnectionCgBuilder selection) {
        return $_field("packages", selection);
    }

    /**
     * Packages the repository holds, ordered by name. Can be selected once per operation, so one operation reads packages for one repository. Returns `null` for a virtual repository, for a repository holding images, for a repository that is gone, and when Artifact Registry rejects the read. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder packages(Consumer<ArtifactRegistryPackageConnectionCgBuilder> selection, Consumer<PackagesArgs> options) {
        return $_field("packages", new ArtifactRegistryPackageConnectionCgBuilder(), selection, new PackagesArgs(), options);
    }

    /**
     * Packages the repository holds, ordered by name. Can be selected once per operation, so one operation reads packages for one repository. Returns `null` for a virtual repository, for a repository holding images, for a repository that is gone, and when Artifact Registry rejects the read. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder packages(ArtifactRegistryPackageConnectionCgBuilder selection, Consumer<PackagesArgs> options) {
        return $_field("packages", selection, new PackagesArgs(), options);
    }

    /**
     * Upstream configuration Artifact Registry returned for the repository. Null when it returned none, so null on a hosted or virtual repository. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder settings(Consumer<ArtifactRegistryRemoteSettingsCgBuilder> selection) {
        return $_field("settings", new ArtifactRegistryRemoteSettingsCgBuilder(), selection);
    }

    /**
     * Upstream configuration Artifact Registry returned for the repository. Null when it returned none, so null on a hosted or virtual repository. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder settings(ArtifactRegistryRemoteSettingsCgBuilder selection) {
        return $_field("settings", selection);
    }

    /**
     * Upstream configuration Artifact Registry returned for the repository. Null when it returned none, so null on a hosted or virtual repository. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder settings(Consumer<ArtifactRegistryRemoteSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("settings", new ArtifactRegistryRemoteSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upstream configuration Artifact Registry returned for the repository. Null when it returned none, so null on a hosted or virtual repository. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder settings(ArtifactRegistryRemoteSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("settings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Storage the repository occupies, in bytes. Buffered, so it can lag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder sizeBytes() {
        return $_field("sizeBytes");
    }

    /**
     * Storage the repository occupies, in bytes. Buffered, so it can lag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder sizeBytes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sizeBytes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Read-time package or image count of a hosted repository. Can be selected once per operation. Returns `null` without a read for a remote or virtual repository, and `null` for a repository that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder statistics(Consumer<ArtifactRegistryRepositoryStatisticsCgBuilder> selection) {
        return $_field("statistics", new ArtifactRegistryRepositoryStatisticsCgBuilder(), selection);
    }

    /**
     * Read-time package or image count of a hosted repository. Can be selected once per operation. Returns `null` without a read for a remote or virtual repository, and `null` for a repository that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder statistics(ArtifactRegistryRepositoryStatisticsCgBuilder selection) {
        return $_field("statistics", selection);
    }

    /**
     * Read-time package or image count of a hosted repository. Can be selected once per operation. Returns `null` without a read for a remote or virtual repository, and `null` for a repository that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder statistics(Consumer<ArtifactRegistryRepositoryStatisticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statistics", new ArtifactRegistryRepositoryStatisticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Read-time package or image count of a hosted repository. Can be selected once per operation. Returns `null` without a read for a remote or virtual repository, and `null` for a repository that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder statistics(ArtifactRegistryRepositoryStatisticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statistics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last changed the repository. Null when the editor is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder updatedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("updatedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who last changed the repository. Null when the editor is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder updatedBy(UserCoreCgBuilder selection) {
        return $_field("updatedBy", selection);
    }

    /**
     * User who last changed the repository. Null when the editor is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder updatedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last changed the repository. Null when the editor is unknown or no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder updatedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upstream repositories a virtual repository resolves through, in resolution order. Can be selected once per operation. Returns `null` for a hosted or remote repository, for a repository that is gone, and when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder upstreamRepositories(Consumer<ArtifactRegistryUpstreamRepositoryAssociationCgBuilder> selection) {
        return $_field("upstreamRepositories", new ArtifactRegistryUpstreamRepositoryAssociationCgBuilder(), selection);
    }

    /**
     * Upstream repositories a virtual repository resolves through, in resolution order. Can be selected once per operation. Returns `null` for a hosted or remote repository, for a repository that is gone, and when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder upstreamRepositories(ArtifactRegistryUpstreamRepositoryAssociationCgBuilder selection) {
        return $_field("upstreamRepositories", selection);
    }

    /**
     * Upstream repositories a virtual repository resolves through, in resolution order. Can be selected once per operation. Returns `null` for a hosted or remote repository, for a repository that is gone, and when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder upstreamRepositories(Consumer<ArtifactRegistryUpstreamRepositoryAssociationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstreamRepositories", new ArtifactRegistryUpstreamRepositoryAssociationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upstream repositories a virtual repository resolves through, in resolution order. Can be selected once per operation. Returns `null` for a hosted or remote repository, for a repository that is gone, and when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder upstreamRepositories(ArtifactRegistryUpstreamRepositoryAssociationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstreamRepositories", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions Artifact Registry grants the current user on the repository. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder userPermissions(Consumer<ArtifactRegistryRepositoryPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ArtifactRegistryRepositoryPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions Artifact Registry grants the current user on the repository. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder userPermissions(ArtifactRegistryRepositoryPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions Artifact Registry grants the current user on the repository. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder userPermissions(Consumer<ArtifactRegistryRepositoryPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ArtifactRegistryRepositoryPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions Artifact Registry grants the current user on the repository. Advisory, because Artifact Registry authorizes every request on its own. Every permission is `false` when Artifact Registry returned no verdicts. The parent field returns `null` when the `artifact_registry_ui` feature flag is disabled, so this block is not reached. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder userPermissions(ArtifactRegistryRepositoryPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Single version the repository holds, by Artifact Registry ID and the ID of the package it is displayed under. Can be selected once per operation. Returns `null` for a repository holding images, for a version that is gone, and for a version that belongs to a different package. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder version(Consumer<ArtifactRegistryVersionDetailsCgBuilder> selection) {
        return $_field("version", new ArtifactRegistryVersionDetailsCgBuilder(), selection);
    }

    /**
     * Single version the repository holds, by Artifact Registry ID and the ID of the package it is displayed under. Can be selected once per operation. Returns `null` for a repository holding images, for a version that is gone, and for a version that belongs to a different package. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder version(ArtifactRegistryVersionDetailsCgBuilder selection) {
        return $_field("version", selection);
    }

    /**
     * Single version the repository holds, by Artifact Registry ID and the ID of the package it is displayed under. Can be selected once per operation. Returns `null` for a repository holding images, for a version that is gone, and for a version that belongs to a different package. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder version(Consumer<ArtifactRegistryVersionDetailsCgBuilder> selection, Consumer<VersionArgs> options) {
        return $_field("version", new ArtifactRegistryVersionDetailsCgBuilder(), selection, new VersionArgs(), options);
    }

    /**
     * Single version the repository holds, by Artifact Registry ID and the ID of the package it is displayed under. Can be selected once per operation. Returns `null` for a repository holding images, for a version that is gone, and for a version that belongs to a different package. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder version(ArtifactRegistryVersionDetailsCgBuilder selection, Consumer<VersionArgs> options) {
        return $_field("version", selection, new VersionArgs(), options);
    }

    /**
     * Who can read the repository. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder visibility() {
        return $_field("visibility");
    }

    /**
     * Who can read the repository. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryRepositoryDetailsCgBuilder visibility(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibility", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>image</code>. The required ones are always parameters of the method.
     */
    public static class ImageArgs extends CgFieldBuilder<ImageArgs> {

        public ImageArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the image in Artifact Registry.
         */
        public ImageArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the image in Artifact Registry.
         */
        public ImageArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>images</code>. The required ones are always parameters of the method.
     */
    public static class ImagesArgs extends CgFieldBuilder<ImagesArgs> {

        public ImagesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ImagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ImagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ImagesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ImagesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ImagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ImagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ImagesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ImagesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>manifest</code>. The required ones are always parameters of the method.
     */
    public static class ManifestArgs extends CgFieldBuilder<ManifestArgs> {

        public ManifestArgs $_addAllArgs() {
            $_arg("artifactId");
            $_arg("digest");
            return this;
        }

        /**
         * ID of the image the manifest belongs to, in Artifact Registry.
         */
        public ManifestArgs artifactId() {
            return $_arg("artifactId");
        }

        /**
         * ID of the image the manifest belongs to, in Artifact Registry.
         */
        public ManifestArgs artifactId(Consumer<CgArgBuilder> options) {
            return $_arg("artifactId", options);
        }

        /**
         * Digest of the manifest in Artifact Registry.
         */
        public ManifestArgs digest() {
            return $_arg("digest");
        }

        /**
         * Digest of the manifest in Artifact Registry.
         */
        public ManifestArgs digest(Consumer<CgArgBuilder> options) {
            return $_arg("digest", options);
        }
    }

    /**
     * Arguments of <code>package</code>. The required ones are always parameters of the method.
     */
    public static class PackageArgs extends CgFieldBuilder<PackageArgs> {

        public PackageArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the package in Artifact Registry.
         */
        public PackageArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the package in Artifact Registry.
         */
        public PackageArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>packages</code>. The required ones are always parameters of the method.
     */
    public static class PackagesArgs extends CgFieldBuilder<PackagesArgs> {

        public PackagesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackagesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackagesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackagesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackagesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>version</code>. The required ones are always parameters of the method.
     */
    public static class VersionArgs extends CgFieldBuilder<VersionArgs> {

        public VersionArgs $_addAllArgs() {
            $_arg("id");
            $_arg("artifactId");
            return this;
        }

        /**
         * ID of the version in Artifact Registry.
         */
        public VersionArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the version in Artifact Registry.
         */
        public VersionArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * ID of the package the version is displayed under, in Artifact Registry. The version resolves `null` when it belongs to a different package.
         */
        public VersionArgs artifactId() {
            return $_arg("artifactId");
        }

        /**
         * ID of the package the version is displayed under, in Artifact Registry. The version resolves `null` when it belongs to a different package.
         */
        public VersionArgs artifactId(Consumer<CgArgBuilder> options) {
            return $_arg("artifactId", options);
        }
    }
}

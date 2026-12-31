package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Single version of a package in an Artifact Registry repository, reached by ID and the package it is displayed under.
 */
public class ArtifactRegistryVersionDetailsCgBuilder extends CgTypeBuilder<ArtifactRegistryVersionDetailsCgBuilder> {

    public ArtifactRegistryVersionDetailsCgBuilder() {
        super("ArtifactRegistryVersionDetails");
    }

    /**
     * Web path to the publishing commit within the resolved project. Null when there is no SHA or project, or the viewer cannot read the project code. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder commitPath() {
        return $_field("commitPath");
    }

    /**
     * Web path to the publishing commit within the resolved project. Null when there is no SHA or project, or the viewer cannot read the project code. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder commitPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit SHA the version was published from, within the resolved project. Null when there is no SHA or project, or the viewer cannot read the project code. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder commitSha() {
        return $_field("commitSha");
    }

    /**
     * Commit SHA the version was published from, within the resolved project. Null when there is no SHA or project, or the viewer cannot read the project code. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder commitSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the version was published. Null when Artifact Registry stored none. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the version was published. Null when Artifact Registry stored none. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who published the version, resolved from the reference Artifact Registry stores. Null when it stored none or the user no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who published the version, resolved from the reference Artifact Registry stores. Null when it stored none or the user no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User who published the version, resolved from the reference Artifact Registry stores. Null when it stored none or the user no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who published the version, resolved from the reference Artifact Registry stores. Null when it stored none or the user no longer exists. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Names of the npm dist-tags bound to the version, in ascending name order. Empty for Maven versions. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder distTags() {
        return $_field("distTags");
    }

    /**
     * Names of the npm dist-tags bound to the version, in ascending name order. Empty for Maven versions. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder distTags(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("distTags", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Files the version holds, ordered by file name. Reads at most 20 rows per page and can be selected once per operation. Returns `null` for a version that is gone, and when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder files(Consumer<ArtifactRegistryVersionFileConnectionCgBuilder> selection) {
        return $_field("files", new ArtifactRegistryVersionFileConnectionCgBuilder(), selection);
    }

    /**
     * Files the version holds, ordered by file name. Reads at most 20 rows per page and can be selected once per operation. Returns `null` for a version that is gone, and when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder files(ArtifactRegistryVersionFileConnectionCgBuilder selection) {
        return $_field("files", selection);
    }

    /**
     * Files the version holds, ordered by file name. Reads at most 20 rows per page and can be selected once per operation. Returns `null` for a version that is gone, and when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder files(Consumer<ArtifactRegistryVersionFileConnectionCgBuilder> selection, Consumer<FilesArgs> options) {
        return $_field("files", new ArtifactRegistryVersionFileConnectionCgBuilder(), selection, new FilesArgs(), options);
    }

    /**
     * Files the version holds, ordered by file name. Reads at most 20 rows per page and can be selected once per operation. Returns `null` for a version that is gone, and when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder files(ArtifactRegistryVersionFileConnectionCgBuilder selection, Consumer<FilesArgs> options) {
        return $_field("files", selection, new FilesArgs(), options);
    }

    /**
     * ID of the version in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the version in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the version was published from, resolved from the reference Artifact Registry stores. Null when it stored none, the project no longer exists, or the viewer cannot see the project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the version was published from, resolved from the reference Artifact Registry stores. Null when it stored none, the project no longer exists, or the viewer cannot see the project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the version was published from, resolved from the reference Artifact Registry stores. Null when it stored none, the project no longer exists, or the viewer cannot see the project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the version was published from, resolved from the reference Artifact Registry stores. Null when it stored none, the project no longer exists, or the viewer cannot see the project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stored size of the version in bytes. Null for a Maven version until Artifact Registry serializes the column, and on a remote repository. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder sizeBytes() {
        return $_field("sizeBytes");
    }

    /**
     * Stored size of the version in bytes. Null for a Maven version until Artifact Registry serializes the column, and on a remote repository. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder sizeBytes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sizeBytes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Read-time statistics for the version. Hosted repositories only, so `null` without a read on a virtual or remote repository and on a container repository. Can be selected once per operation. `null` when Artifact Registry does not serve the statistics route, and when it rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, any other 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder statistics(Consumer<ArtifactRegistryVersionStatisticsCgBuilder> selection) {
        return $_field("statistics", new ArtifactRegistryVersionStatisticsCgBuilder(), selection);
    }

    /**
     * Read-time statistics for the version. Hosted repositories only, so `null` without a read on a virtual or remote repository and on a container repository. Can be selected once per operation. `null` when Artifact Registry does not serve the statistics route, and when it rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, any other 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder statistics(ArtifactRegistryVersionStatisticsCgBuilder selection) {
        return $_field("statistics", selection);
    }

    /**
     * Read-time statistics for the version. Hosted repositories only, so `null` without a read on a virtual or remote repository and on a container repository. Can be selected once per operation. `null` when Artifact Registry does not serve the statistics route, and when it rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, any other 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder statistics(Consumer<ArtifactRegistryVersionStatisticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statistics", new ArtifactRegistryVersionStatisticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Read-time statistics for the version. Hosted repositories only, so `null` without a read on a virtual or remote repository and on a container repository. Can be selected once per operation. `null` when Artifact Registry does not serve the statistics route, and when it rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, any other 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder statistics(ArtifactRegistryVersionStatisticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statistics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version string of the package. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version string of the package. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryVersionDetailsCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>files</code>. The required ones are always parameters of the method.
     */
    public static class FilesArgs extends CgFieldBuilder<FilesArgs> {

        public FilesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public FilesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public FilesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public FilesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public FilesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public FilesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public FilesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public FilesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public FilesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

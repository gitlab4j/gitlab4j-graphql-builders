package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * npm package in an Artifact Registry repository.
 */
public class ArtifactRegistryNpmPackageCgBuilder extends CgTypeBuilder<ArtifactRegistryNpmPackageCgBuilder> {

    public ArtifactRegistryNpmPackageCgBuilder() {
        super("ArtifactRegistryNpmPackage");
    }

    /**
     * ID of the package in Artifact Registry. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the package in Artifact Registry. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the package was last pulled. Null when it was never pulled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder lastDownloadedAt() {
        return $_field("lastDownloadedAt");
    }

    /**
     * Timestamp the package was last pulled. Null when it was never pulled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder lastDownloadedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDownloadedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the package, including its scope when it has one. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the package, including its scope when it has one. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * npm scope of the package. Null for an unscoped package. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder scope() {
        return $_field("scope");
    }

    /**
     * npm scope of the package. Null for an unscoped package. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder scope(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scope", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Versions of the package, ordered by publication date descending by default. Resolves at most once per package in a page, so one operation reads versions for up to 20 packages. Returns `null` for a package that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder versions(Consumer<ArtifactRegistryVersionConnectionCgBuilder> selection) {
        return $_field("versions", new ArtifactRegistryVersionConnectionCgBuilder(), selection);
    }

    /**
     * Versions of the package, ordered by publication date descending by default. Resolves at most once per package in a page, so one operation reads versions for up to 20 packages. Returns `null` for a package that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder versions(ArtifactRegistryVersionConnectionCgBuilder selection) {
        return $_field("versions", selection);
    }

    /**
     * Versions of the package, ordered by publication date descending by default. Resolves at most once per package in a page, so one operation reads versions for up to 20 packages. Returns `null` for a package that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder versions(Consumer<ArtifactRegistryVersionConnectionCgBuilder> selection, Consumer<VersionsArgs> options) {
        return $_field("versions", new ArtifactRegistryVersionConnectionCgBuilder(), selection, new VersionsArgs(), options);
    }

    /**
     * Versions of the package, ordered by publication date descending by default. Resolves at most once per package in a page, so one operation reads versions for up to 20 packages. Returns `null` for a package that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder versions(ArtifactRegistryVersionConnectionCgBuilder selection, Consumer<VersionsArgs> options) {
        return $_field("versions", selection, new VersionsArgs(), options);
    }

    /**
     * Number of versions of the package. Buffered, so it can lag the version list. Null for a package of a remote repository, which Artifact Registry supplies no count for. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder versionsCount() {
        return $_field("versionsCount");
    }

    /**
     * Number of versions of the package. Buffered, so it can lag the version list. Null for a package of a remote repository, which Artifact Registry supplies no count for. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageCgBuilder versionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>versions</code>. The required ones are always parameters of the method.
     */
    public static class VersionsArgs extends CgFieldBuilder<VersionsArgs> {

        public VersionsArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Sort versions by the criteria. Defaults to publication date descending. Introduced in GitLab 19.4: Status: Experiment.
         */
        public VersionsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort versions by the criteria. Defaults to publication date descending. Introduced in GitLab 19.4: Status: Experiment.
         */
        public VersionsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A single npm package in an Artifact Registry repository, returned by the by-ID package read; carries the npm dist-tags.
 */
public class ArtifactRegistryNpmPackageDetailsCgBuilder extends CgTypeBuilder<ArtifactRegistryNpmPackageDetailsCgBuilder> {

    public ArtifactRegistryNpmPackageDetailsCgBuilder() {
        super("ArtifactRegistryNpmPackageDetails");
    }

    /**
     * npm dist-tags of the package, ordered by name. Truncates above 100 dist-tags. Can be selected once per operation. `null` without a read on a remote repository, which Artifact Registry serves no dist-tag rows for. Also `null` for a package that is gone, and when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder distTags(Consumer<ArtifactRegistryNpmDistTagConnectionCgBuilder> selection) {
        return $_field("distTags", new ArtifactRegistryNpmDistTagConnectionCgBuilder(), selection);
    }

    /**
     * npm dist-tags of the package, ordered by name. Truncates above 100 dist-tags. Can be selected once per operation. `null` without a read on a remote repository, which Artifact Registry serves no dist-tag rows for. Also `null` for a package that is gone, and when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder distTags(ArtifactRegistryNpmDistTagConnectionCgBuilder selection) {
        return $_field("distTags", selection);
    }

    /**
     * npm dist-tags of the package, ordered by name. Truncates above 100 dist-tags. Can be selected once per operation. `null` without a read on a remote repository, which Artifact Registry serves no dist-tag rows for. Also `null` for a package that is gone, and when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder distTags(Consumer<ArtifactRegistryNpmDistTagConnectionCgBuilder> selection, Consumer<DistTagsArgs> options) {
        return $_field("distTags", new ArtifactRegistryNpmDistTagConnectionCgBuilder(), selection, new DistTagsArgs(), options);
    }

    /**
     * npm dist-tags of the package, ordered by name. Truncates above 100 dist-tags. Can be selected once per operation. `null` without a read on a remote repository, which Artifact Registry serves no dist-tag rows for. Also `null` for a package that is gone, and when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder distTags(ArtifactRegistryNpmDistTagConnectionCgBuilder selection, Consumer<DistTagsArgs> options) {
        return $_field("distTags", selection, new DistTagsArgs(), options);
    }

    /**
     * ID of the package in Artifact Registry. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the package in Artifact Registry. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the package was last pulled. Null when it was never pulled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder lastDownloadedAt() {
        return $_field("lastDownloadedAt");
    }

    /**
     * Timestamp the package was last pulled. Null when it was never pulled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder lastDownloadedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDownloadedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the package, including its scope when it has one. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the package, including its scope when it has one. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * npm scope of the package. Null for an unscoped package. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder scope() {
        return $_field("scope");
    }

    /**
     * npm scope of the package. Null for an unscoped package. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder scope(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scope", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Versions of the package, ordered by publication date descending by default. Resolves at most once per package in a page, so one operation reads versions for up to 20 packages. Returns `null` for a package that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder versions(Consumer<ArtifactRegistryVersionConnectionCgBuilder> selection) {
        return $_field("versions", new ArtifactRegistryVersionConnectionCgBuilder(), selection);
    }

    /**
     * Versions of the package, ordered by publication date descending by default. Resolves at most once per package in a page, so one operation reads versions for up to 20 packages. Returns `null` for a package that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder versions(ArtifactRegistryVersionConnectionCgBuilder selection) {
        return $_field("versions", selection);
    }

    /**
     * Versions of the package, ordered by publication date descending by default. Resolves at most once per package in a page, so one operation reads versions for up to 20 packages. Returns `null` for a package that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder versions(Consumer<ArtifactRegistryVersionConnectionCgBuilder> selection, Consumer<VersionsArgs> options) {
        return $_field("versions", new ArtifactRegistryVersionConnectionCgBuilder(), selection, new VersionsArgs(), options);
    }

    /**
     * Versions of the package, ordered by publication date descending by default. Resolves at most once per package in a page, so one operation reads versions for up to 20 packages. Returns `null` for a package that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder versions(ArtifactRegistryVersionConnectionCgBuilder selection, Consumer<VersionsArgs> options) {
        return $_field("versions", selection, new VersionsArgs(), options);
    }

    /**
     * Number of versions of the package. Buffered, so it can lag the version list. Null for a package of a remote repository, which Artifact Registry supplies no count for. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder versionsCount() {
        return $_field("versionsCount");
    }

    /**
     * Number of versions of the package. Buffered, so it can lag the version list. Null for a package of a remote repository, which Artifact Registry supplies no count for. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ArtifactRegistryNpmPackageDetailsCgBuilder versionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>distTags</code>. The required ones are always parameters of the method.
     */
    public static class DistTagsArgs extends CgFieldBuilder<DistTagsArgs> {

        public DistTagsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DistTagsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DistTagsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DistTagsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DistTagsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DistTagsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DistTagsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DistTagsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DistTagsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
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

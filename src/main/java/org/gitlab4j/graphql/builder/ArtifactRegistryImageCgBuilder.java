package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Image in an Artifact Registry repository.
 */
public class ArtifactRegistryImageCgBuilder extends CgTypeBuilder<ArtifactRegistryImageCgBuilder> {

    public ArtifactRegistryImageCgBuilder() {
        super("ArtifactRegistryImage");
    }

    /**
     * ID of the image in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryImageCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the image in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryImageCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the image was last pulled. Null when it was never pulled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryImageCgBuilder lastDownloadedAt() {
        return $_field("lastDownloadedAt");
    }

    /**
     * Timestamp the image was last pulled. Null when it was never pulled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryImageCgBuilder lastDownloadedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDownloadedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Manifests of the image, ordered by publication date descending by default. Reads at most 20 rows per page and can be selected for up to 20 images per operation, matching the images page size. Returns `null` for an image that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryImageCgBuilder manifests(Consumer<ArtifactRegistryManifestConnectionCgBuilder> selection) {
        return $_field("manifests", new ArtifactRegistryManifestConnectionCgBuilder(), selection);
    }

    /**
     * Manifests of the image, ordered by publication date descending by default. Reads at most 20 rows per page and can be selected for up to 20 images per operation, matching the images page size. Returns `null` for an image that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryImageCgBuilder manifests(ArtifactRegistryManifestConnectionCgBuilder selection) {
        return $_field("manifests", selection);
    }

    /**
     * Manifests of the image, ordered by publication date descending by default. Reads at most 20 rows per page and can be selected for up to 20 images per operation, matching the images page size. Returns `null` for an image that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryImageCgBuilder manifests(Consumer<ArtifactRegistryManifestConnectionCgBuilder> selection, Consumer<ManifestsArgs> options) {
        return $_field("manifests", new ArtifactRegistryManifestConnectionCgBuilder(), selection, new ManifestsArgs(), options);
    }

    /**
     * Manifests of the image, ordered by publication date descending by default. Reads at most 20 rows per page and can be selected for up to 20 images per operation, matching the images page size. Returns `null` for an image that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryImageCgBuilder manifests(ArtifactRegistryManifestConnectionCgBuilder selection, Consumer<ManifestsArgs> options) {
        return $_field("manifests", selection, new ManifestsArgs(), options);
    }

    /**
     * Name of the image. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryImageCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the image. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryImageCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>manifests</code>. The required ones are always parameters of the method.
     */
    public static class ManifestsArgs extends CgFieldBuilder<ManifestsArgs> {

        public ManifestsArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("includeReferrers");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Sort manifests by the criteria. Defaults to publication date descending. Introduced in GitLab 19.4: Status: Experiment.
         */
        public ManifestsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort manifests by the criteria. Defaults to publication date descending. Introduced in GitLab 19.4: Status: Experiment.
         */
        public ManifestsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Include referrer manifests in the list. Defaults to false, matching the endpoint. Introduced in GitLab 19.4: Status: Experiment.
         */
        public ManifestsArgs includeReferrers() {
            return $_arg("includeReferrers");
        }

        /**
         * Include referrer manifests in the list. Defaults to false, matching the endpoint. Introduced in GitLab 19.4: Status: Experiment.
         */
        public ManifestsArgs includeReferrers(Consumer<CgArgBuilder> options) {
            return $_arg("includeReferrers", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ManifestsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ManifestsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ManifestsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ManifestsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ManifestsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ManifestsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ManifestsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ManifestsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

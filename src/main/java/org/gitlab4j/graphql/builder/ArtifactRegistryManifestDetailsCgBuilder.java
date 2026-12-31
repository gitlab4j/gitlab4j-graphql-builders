package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Single container manifest in an Artifact Registry repository, reached by digest under the image it belongs to (Docker and OCI).
 */
public class ArtifactRegistryManifestDetailsCgBuilder extends CgTypeBuilder<ArtifactRegistryManifestDetailsCgBuilder> {

    public ArtifactRegistryManifestDetailsCgBuilder() {
        super("ArtifactRegistryManifestDetails");
    }

    /**
     * OCI annotations of the manifest, as key/value pairs. Empty when the manifest carried an empty annotations map, and null when it carried none: the two are kept apart. Always null on a remote repository, where the field is not served. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder annotations(Consumer<ArtifactRegistryManifestAnnotationCgBuilder> selection) {
        return $_field("annotations", new ArtifactRegistryManifestAnnotationCgBuilder(), selection);
    }

    /**
     * OCI annotations of the manifest, as key/value pairs. Empty when the manifest carried an empty annotations map, and null when it carried none: the two are kept apart. Always null on a remote repository, where the field is not served. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder annotations(ArtifactRegistryManifestAnnotationCgBuilder selection) {
        return $_field("annotations", selection);
    }

    /**
     * OCI annotations of the manifest, as key/value pairs. Empty when the manifest carried an empty annotations map, and null when it carried none: the two are kept apart. Always null on a remote repository, where the field is not served. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder annotations(Consumer<ArtifactRegistryManifestAnnotationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("annotations", new ArtifactRegistryManifestAnnotationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * OCI annotations of the manifest, as key/value pairs. Empty when the manifest carried an empty annotations map, and null when it carried none: the two are kept apart. Always null on a remote repository, where the field is not served. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder annotations(ArtifactRegistryManifestAnnotationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("annotations", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CPU architecture an image manifest targets. Null on an index, per value on an image whose config did not carry it, and always null on a remote repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder architecture() {
        return $_field("architecture");
    }

    /**
     * CPU architecture an image manifest targets. Null on an index, per value on an image whose config did not carry it, and always null on a remote repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder architecture(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("architecture", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Artifact type of the manifest. Null when the manifest declares none. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder artifactType() {
        return $_field("artifactType");
    }

    /**
     * Artifact type of the manifest. Null when the manifest declares none. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder artifactType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Platform children of a manifest index, child digest ascending, each with its digest and platform triple. Empty on an image manifest and on a remote repository. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder children(Consumer<ArtifactRegistryManifestPlatformCgBuilder> selection) {
        return $_field("children", new ArtifactRegistryManifestPlatformCgBuilder(), selection);
    }

    /**
     * Platform children of a manifest index, child digest ascending, each with its digest and platform triple. Empty on an image manifest and on a remote repository. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder children(ArtifactRegistryManifestPlatformCgBuilder selection) {
        return $_field("children", selection);
    }

    /**
     * Platform children of a manifest index, child digest ascending, each with its digest and platform triple. Empty on an image manifest and on a remote repository. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder children(Consumer<ArtifactRegistryManifestPlatformCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("children", new ArtifactRegistryManifestPlatformCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Platform children of a manifest index, child digest ascending, each with its digest and platform triple. Empty on an image manifest and on a remote repository. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder children(ArtifactRegistryManifestPlatformCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("children", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of platform children of a manifest index. Zero on an image manifest, and always zero on a remote repository. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder childrenCount() {
        return $_field("childrenCount");
    }

    /**
     * Number of platform children of a manifest index. Zero on an image manifest, and always zero on a remote repository. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder childrenCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("childrenCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the manifest was pushed. Null if the timestamp is absent or unparseable. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Time the manifest was pushed. Null if the timestamp is absent or unparseable. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content-addressable digest of the manifest. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder digest() {
        return $_field("digest");
    }

    /**
     * Content-addressable digest of the manifest. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder digest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("digest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the manifest in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the manifest in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Media type of the manifest. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder mediaType() {
        return $_field("mediaType");
    }

    /**
     * Media type of the manifest. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder mediaType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mediaType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Operating system an image manifest targets. Null on an index, per value on an image whose config did not carry it, and always null on a remote repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder os() {
        return $_field("os");
    }

    /**
     * Operating system an image manifest targets. Null on an index, per value on an image whose config did not carry it, and always null on a remote repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder os(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("os", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CPU variant an image manifest targets. Null on an index, on most images, and always null on a remote repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder osVariant() {
        return $_field("osVariant");
    }

    /**
     * CPU variant an image manifest targets. Null on an index, on most images, and always null on a remote repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder osVariant(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("osVariant", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Digests of the indexes that reference this manifest, parent id ascending. Empty when no index references it. Null until Artifact Registry serves the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder parentDigests() {
        return $_field("parentDigests");
    }

    /**
     * Digests of the indexes that reference this manifest, parent id ascending. Empty when no index references it. Null until Artifact Registry serves the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder parentDigests(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parentDigests", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of indexes that reference this manifest. Zero when none do. Null until Artifact Registry serves the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder parentsCount() {
        return $_field("parentsCount");
    }

    /**
     * Number of indexes that reference this manifest. Zero when none do. Null until Artifact Registry serves the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder parentsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parentsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Manifests in the image that name this manifest as their subject, ordered by digest ascending. Reads at most 20 rows per page and can be selected once per operation, counting every selection of the field. Empty on a remote repository. Returns `null` for a manifest that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder referrers(Consumer<ArtifactRegistryManifestConnectionCgBuilder> selection) {
        return $_field("referrers", new ArtifactRegistryManifestConnectionCgBuilder(), selection);
    }

    /**
     * Manifests in the image that name this manifest as their subject, ordered by digest ascending. Reads at most 20 rows per page and can be selected once per operation, counting every selection of the field. Empty on a remote repository. Returns `null` for a manifest that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder referrers(ArtifactRegistryManifestConnectionCgBuilder selection) {
        return $_field("referrers", selection);
    }

    /**
     * Manifests in the image that name this manifest as their subject, ordered by digest ascending. Reads at most 20 rows per page and can be selected once per operation, counting every selection of the field. Empty on a remote repository. Returns `null` for a manifest that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder referrers(Consumer<ArtifactRegistryManifestConnectionCgBuilder> selection, Consumer<ReferrersArgs> options) {
        return $_field("referrers", new ArtifactRegistryManifestConnectionCgBuilder(), selection, new ReferrersArgs(), options);
    }

    /**
     * Manifests in the image that name this manifest as their subject, ordered by digest ascending. Reads at most 20 rows per page and can be selected once per operation, counting every selection of the field. Empty on a remote repository. Returns `null` for a manifest that is gone. Also `null` when Artifact Registry rejects the read: silently for a 401, 403, or 404, and alongside a top-level error for a 429, a 5xx, or any other 4xx. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder referrers(ArtifactRegistryManifestConnectionCgBuilder selection, Consumer<ReferrersArgs> options) {
        return $_field("referrers", selection, new ReferrersArgs(), options);
    }

    /**
     * Number of manifests in the image that name this digest as their subject. Zero when none do, and always zero on a remote repository. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder referrersCount() {
        return $_field("referrersCount");
    }

    /**
     * Number of manifests in the image that name this digest as their subject. Zero when none do, and always zero on a remote repository. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder referrersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("referrersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the manifest, in bytes. For a hosted repository, the push-time tree total, where an index total already contains its platform children and so does not sum across sibling rows. For a remote repository, the cached manifest's own payload bytes. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the manifest, in bytes. For a hosted repository, the push-time tree total, where an index total already contains its platform children and so does not sum across sibling rows. For a remote repository, the cached manifest's own payload bytes. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Digest of the subject manifest this manifest refers to. Null for a manifest that is not a referrer. Populated here even for a referrer, unlike the manifests list, because the detail route serves a referrer row like any other manifest. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder subjectDigest() {
        return $_field("subjectDigest");
    }

    /**
     * Digest of the subject manifest this manifest refers to. Null for a manifest that is not a referrer. Populated here even for a referrer, unlike the manifests list, because the detail route serves a referrer row like any other manifest. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder subjectDigest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subjectDigest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags pointing at the manifest, name ascending. Empty when untagged. A window bounded by container.manifest_max_tags (1,000 by default), so it can stop short of tagsCount. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder tags() {
        return $_field("tags");
    }

    /**
     * Tags pointing at the manifest, name ascending. Empty when untagged. A window bounded by container.manifest_max_tags (1,000 by default), so it can stop short of tagsCount. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder tags(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tags", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of tags pointing at the manifest. Zero when untagged. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder tagsCount() {
        return $_field("tagsCount");
    }

    /**
     * Number of tags pointing at the manifest. Zero when untagged. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestDetailsCgBuilder tagsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>referrers</code>. The required ones are always parameters of the method.
     */
    public static class ReferrersArgs extends CgFieldBuilder<ReferrersArgs> {

        public ReferrersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ReferrersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ReferrersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ReferrersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ReferrersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ReferrersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ReferrersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ReferrersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ReferrersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Manifest of a container image in an Artifact Registry repository (Docker and OCI).
 */
public class ArtifactRegistryManifestCgBuilder extends CgTypeBuilder<ArtifactRegistryManifestCgBuilder> {

    public ArtifactRegistryManifestCgBuilder() {
        super("ArtifactRegistryManifest");
    }

    /**
     * CPU architecture an image manifest targets. Null on an index, per value on an image whose config did not carry it, and always null on a remote repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder architecture() {
        return $_field("architecture");
    }

    /**
     * CPU architecture an image manifest targets. Null on an index, per value on an image whose config did not carry it, and always null on a remote repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder architecture(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("architecture", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Artifact type of the manifest. Null when the manifest declares none. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder artifactType() {
        return $_field("artifactType");
    }

    /**
     * Artifact type of the manifest. Null when the manifest declares none. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder artifactType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of platform children of a manifest index. Zero on an image manifest, and always zero on a remote repository. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder childrenCount() {
        return $_field("childrenCount");
    }

    /**
     * Number of platform children of a manifest index. Zero on an image manifest, and always zero on a remote repository. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder childrenCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("childrenCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * First ten platform children of a manifest index, child digest ascending, each with its digest and platform triple. Empty on an image manifest and on a remote repository. childrenCount on this type already carries the true total; read the complete children list on the detail type. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder childrenPreview(Consumer<ArtifactRegistryManifestPlatformCgBuilder> selection) {
        return $_field("childrenPreview", new ArtifactRegistryManifestPlatformCgBuilder(), selection);
    }

    /**
     * First ten platform children of a manifest index, child digest ascending, each with its digest and platform triple. Empty on an image manifest and on a remote repository. childrenCount on this type already carries the true total; read the complete children list on the detail type. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder childrenPreview(ArtifactRegistryManifestPlatformCgBuilder selection) {
        return $_field("childrenPreview", selection);
    }

    /**
     * First ten platform children of a manifest index, child digest ascending, each with its digest and platform triple. Empty on an image manifest and on a remote repository. childrenCount on this type already carries the true total; read the complete children list on the detail type. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder childrenPreview(Consumer<ArtifactRegistryManifestPlatformCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("childrenPreview", new ArtifactRegistryManifestPlatformCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * First ten platform children of a manifest index, child digest ascending, each with its digest and platform triple. Empty on an image manifest and on a remote repository. childrenCount on this type already carries the true total; read the complete children list on the detail type. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder childrenPreview(ArtifactRegistryManifestPlatformCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("childrenPreview", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the manifest was pushed. Null if the timestamp is absent or unparseable. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Time the manifest was pushed. Null if the timestamp is absent or unparseable. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content-addressable digest of the manifest. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder digest() {
        return $_field("digest");
    }

    /**
     * Content-addressable digest of the manifest. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder digest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("digest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the manifest in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the manifest in Artifact Registry. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Media type of the manifest. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder mediaType() {
        return $_field("mediaType");
    }

    /**
     * Media type of the manifest. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder mediaType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mediaType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Operating system an image manifest targets. Null on an index, per value on an image whose config did not carry it, and always null on a remote repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder os() {
        return $_field("os");
    }

    /**
     * Operating system an image manifest targets. Null on an index, per value on an image whose config did not carry it, and always null on a remote repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder os(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("os", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CPU variant an image manifest targets. Null on an index, on most images, and always null on a remote repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder osVariant() {
        return $_field("osVariant");
    }

    /**
     * CPU variant an image manifest targets. Null on an index, on most images, and always null on a remote repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder osVariant(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("osVariant", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * First ten digests of the indexes that reference this manifest, in the order Artifact Registry returns them. Empty when no index references it. The list carries no parent count; read the complete list, and the total in parentsCount, on the detail type. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder parentsPreview() {
        return $_field("parentsPreview");
    }

    /**
     * First ten digests of the indexes that reference this manifest, in the order Artifact Registry returns them. Empty when no index references it. The list carries no parent count; read the complete list, and the total in parentsCount, on the detail type. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder parentsPreview(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parentsPreview", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of manifests in the image that name this digest as their subject. Zero when none do, and always zero on a remote repository. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder referrersCount() {
        return $_field("referrersCount");
    }

    /**
     * Number of manifests in the image that name this digest as their subject. Zero when none do, and always zero on a remote repository. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder referrersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("referrersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the manifest, in bytes. For a hosted repository, the push-time tree total, where an index total already contains its platform children and so does not sum across sibling rows. For a remote repository, the cached manifest's own payload bytes. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the manifest, in bytes. For a hosted repository, the push-time tree total, where an index total already contains its platform children and so does not sum across sibling rows. For a remote repository, the cached manifest's own payload bytes. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Digest of the subject manifest a referrer refers to. Null for a manifest that is not a referrer. Populated on the referrers connection, where every row is a referrer of the manifest it hangs off. On the manifests connection it is null unless the caller passes includeReferrers, which the default omits. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder subjectDigest() {
        return $_field("subjectDigest");
    }

    /**
     * Digest of the subject manifest a referrer refers to. Null for a manifest that is not a referrer. Populated on the referrers connection, where every row is a referrer of the manifest it hangs off. On the manifests connection it is null unless the caller passes includeReferrers, which the default omits. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder subjectDigest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subjectDigest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of tags pointing at the manifest. Zero when untagged. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder tagsCount() {
        return $_field("tagsCount");
    }

    /**
     * Number of tags pointing at the manifest. Zero when untagged. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder tagsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * First ten tags pointing at the manifest, name ascending. Empty when untagged. tagsCount on this type already carries the true total; read the complete tags list on the detail type. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder tagsPreview() {
        return $_field("tagsPreview");
    }

    /**
     * First ten tags pointing at the manifest, name ascending. Empty when untagged. tagsCount on this type already carries the true total; read the complete tags list on the detail type. Null on a deployment predating the field. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestCgBuilder tagsPreview(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagsPreview", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a cache entry for an upstream container registry.
 */
public class ContainerUpstreamCacheEntryCgBuilder extends CgTypeBuilder<ContainerUpstreamCacheEntryCgBuilder> {

    public ContainerUpstreamCacheEntryCgBuilder() {
        super("ContainerUpstreamCacheEntry");
    }

    /**
     * Content type of the cached file. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder contentType() {
        return $_field("contentType");
    }

    /**
     * Content type of the cached file. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder contentType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contentType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the cache entry was created. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the cache entry was created. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the cache entry was last downloaded. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder downloadedAt() {
        return $_field("downloadedAt");
    }

    /**
     * Timestamp when the cache entry was last downloaded. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder downloadedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downloadedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of times the entry has been downloaded. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder downloadsCount() {
        return $_field("downloadsCount");
    }

    /**
     * Number of times the entry has been downloaded. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder downloadsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downloadsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * MD5 hash of the cached file. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder fileMd5() {
        return $_field("fileMd5");
    }

    /**
     * MD5 hash of the cached file. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder fileMd5(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileMd5", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA1 hash of the cached file. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder fileSha1() {
        return $_field("fileSha1");
    }

    /**
     * SHA1 hash of the cached file. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder fileSha1(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileSha1", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the cache entry. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the cache entry. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative path of the cached entry. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder relativePath() {
        return $_field("relativePath");
    }

    /**
     * Relative path of the cached entry. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder relativePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("relativePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the cached file in bytes. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the cached file in bytes. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the cache entry was last updated. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the cache entry was last updated. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the upstream was last checked. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder upstreamCheckedAt() {
        return $_field("upstreamCheckedAt");
    }

    /**
     * Timestamp when the upstream was last checked. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder upstreamCheckedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstreamCheckedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ETag from the upstream source. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder upstreamEtag() {
        return $_field("upstreamEtag");
    }

    /**
     * ETag from the upstream source. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamCacheEntryCgBuilder upstreamEtag(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstreamEtag", new CgFieldBuilder.WithoutArgs(), options);
    }
}

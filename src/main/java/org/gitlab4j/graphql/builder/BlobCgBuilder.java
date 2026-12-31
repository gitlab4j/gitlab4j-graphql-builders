package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class BlobCgBuilder extends CgTypeBuilder<BlobCgBuilder> {

    public BlobCgBuilder() {
        super("Blob");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BlobCgBuilder $_addAllFields() {
        $_field("flatPath");
        $_field("id");
        $_field("lfsOid");
        $_field("mode");
        $_field("name");
        $_field("path");
        $_field("sha");
        $_field("type");
        $_field("webPath");
        $_field("webUrl");
        return this;
    }

    /**
     * Flat path of the entry.
     */
    public BlobCgBuilder flatPath() {
        return $_field("flatPath");
    }

    /**
     * Flat path of the entry.
     */
    public BlobCgBuilder flatPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flatPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the entry.
     */
    public BlobCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the entry.
     */
    public BlobCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LFS ID of the blob.
     */
    public BlobCgBuilder lfsOid() {
        return $_field("lfsOid");
    }

    /**
     * LFS ID of the blob.
     */
    public BlobCgBuilder lfsOid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lfsOid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Blob mode in numeric format.
     */
    public BlobCgBuilder mode() {
        return $_field("mode");
    }

    /**
     * Blob mode in numeric format.
     */
    public BlobCgBuilder mode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the entry.
     */
    public BlobCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the entry.
     */
    public BlobCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the entry.
     */
    public BlobCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the entry.
     */
    public BlobCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA of the entry.
     */
    public BlobCgBuilder sha() {
        return $_field("sha");
    }

    /**
     * SHA of the entry.
     */
    public BlobCgBuilder sha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of tree entry.
     */
    public BlobCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of tree entry.
     */
    public BlobCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the blob.
     */
    public BlobCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the blob.
     */
    public BlobCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the blob.
     */
    public BlobCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the blob.
     */
    public BlobCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}

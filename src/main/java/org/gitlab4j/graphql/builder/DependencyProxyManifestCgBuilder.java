package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Dependency proxy manifest
 */
public class DependencyProxyManifestCgBuilder extends CgTypeBuilder<DependencyProxyManifestCgBuilder> {

    public DependencyProxyManifestCgBuilder() {
        super("DependencyProxyManifest");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyProxyManifestCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("digest");
        $_field("fileName");
        $_field("id");
        $_field("imageName");
        $_field("size");
        $_field("status");
        $_field("updatedAt");
        return this;
    }

    /**
     * Date of creation.
     */
    public DependencyProxyManifestCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public DependencyProxyManifestCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Digest of the manifest.
     */
    public DependencyProxyManifestCgBuilder digest() {
        return $_field("digest");
    }

    /**
     * Digest of the manifest.
     */
    public DependencyProxyManifestCgBuilder digest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("digest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the manifest.
     */
    public DependencyProxyManifestCgBuilder fileName() {
        return $_field("fileName");
    }

    /**
     * Name of the manifest.
     */
    public DependencyProxyManifestCgBuilder fileName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the manifest.
     */
    public DependencyProxyManifestCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the manifest.
     */
    public DependencyProxyManifestCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the image.
     */
    public DependencyProxyManifestCgBuilder imageName() {
        return $_field("imageName");
    }

    /**
     * Name of the image.
     */
    public DependencyProxyManifestCgBuilder imageName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imageName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the manifest file.
     */
    public DependencyProxyManifestCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the manifest file.
     */
    public DependencyProxyManifestCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the manifest (default, pending_destruction, processing, error)
     */
    public DependencyProxyManifestCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the manifest (default, pending_destruction, processing, error)
     */
    public DependencyProxyManifestCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of most recent update.
     */
    public DependencyProxyManifestCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date of most recent update.
     */
    public DependencyProxyManifestCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}

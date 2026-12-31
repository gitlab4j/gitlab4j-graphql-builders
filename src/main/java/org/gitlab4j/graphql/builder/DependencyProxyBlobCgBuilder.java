package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Dependency proxy blob
 */
public class DependencyProxyBlobCgBuilder extends CgTypeBuilder<DependencyProxyBlobCgBuilder> {

    public DependencyProxyBlobCgBuilder() {
        super("DependencyProxyBlob");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyProxyBlobCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("fileName");
        $_field("size");
        $_field("updatedAt");
        return this;
    }

    /**
     * Date of creation.
     */
    public DependencyProxyBlobCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public DependencyProxyBlobCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the blob.
     */
    public DependencyProxyBlobCgBuilder fileName() {
        return $_field("fileName");
    }

    /**
     * Name of the blob.
     */
    public DependencyProxyBlobCgBuilder fileName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the blob file.
     */
    public DependencyProxyBlobCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the blob file.
     */
    public DependencyProxyBlobCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of most recent update.
     */
    public DependencyProxyBlobCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Date of most recent update.
     */
    public DependencyProxyBlobCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}

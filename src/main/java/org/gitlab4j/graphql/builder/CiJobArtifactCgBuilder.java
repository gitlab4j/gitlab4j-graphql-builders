package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiJobArtifactCgBuilder extends CgTypeBuilder<CiJobArtifactCgBuilder> {

    public CiJobArtifactCgBuilder() {
        super("CiJobArtifact");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobArtifactCgBuilder $_addAllFields() {
        $_field("downloadPath");
        $_field("expireAt");
        $_field("expired");
        $_field("fileType");
        $_field("id");
        $_field("name");
        $_field("size");
        return this;
    }

    /**
     * URL for downloading the artifact's file.
     */
    public CiJobArtifactCgBuilder downloadPath() {
        return $_field("downloadPath");
    }

    /**
     * URL for downloading the artifact's file.
     */
    public CiJobArtifactCgBuilder downloadPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downloadPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Expiry date of the artifact.
     */
    public CiJobArtifactCgBuilder expireAt() {
        return $_field("expireAt");
    }

    /**
     * Expiry date of the artifact.
     */
    public CiJobArtifactCgBuilder expireAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expireAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Expired state of the artifact.
     */
    public CiJobArtifactCgBuilder expired() {
        return $_field("expired");
    }

    /**
     * Expired state of the artifact.
     */
    public CiJobArtifactCgBuilder expired(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expired", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * File type of the artifact.
     */
    public CiJobArtifactCgBuilder fileType() {
        return $_field("fileType");
    }

    /**
     * File type of the artifact.
     */
    public CiJobArtifactCgBuilder fileType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the artifact.
     */
    public CiJobArtifactCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the artifact.
     */
    public CiJobArtifactCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * File name of the artifact.
     */
    public CiJobArtifactCgBuilder name() {
        return $_field("name");
    }

    /**
     * File name of the artifact.
     */
    public CiJobArtifactCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the artifact in bytes.
     */
    public CiJobArtifactCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the artifact in bytes.
     */
    public CiJobArtifactCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }
}

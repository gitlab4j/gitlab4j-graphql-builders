package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class FileUploadCgBuilder extends CgTypeBuilder<FileUploadCgBuilder> {

    public FileUploadCgBuilder() {
        super("FileUpload");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public FileUploadCgBuilder $_addAllFields() {
        $_field("id");
        $_field("path");
        $_field("size");
        return this;
    }

    /**
     * Global ID of the upload.
     */
    public FileUploadCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the upload.
     */
    public FileUploadCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the upload.
     */
    public FileUploadCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the upload.
     */
    public FileUploadCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the upload in bytes.
     */
    public FileUploadCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the upload in bytes.
     */
    public FileUploadCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }
}

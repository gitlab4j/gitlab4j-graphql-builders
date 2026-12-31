package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a package file
 */
public class PackageFileCgBuilder extends CgTypeBuilder<PackageFileCgBuilder> {

    public PackageFileCgBuilder() {
        super("PackageFile");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageFileCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("downloadPath");
        $_field("fileMd5");
        $_field("fileName");
        $_field("fileSha1");
        $_field("fileSha256");
        $_field("id");
        $_field("size");
        $_field("updatedAt");
        return this;
    }

    /**
     * Created date.
     */
    public PackageFileCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Created date.
     */
    public PackageFileCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Download path of the package file.
     */
    public PackageFileCgBuilder downloadPath() {
        return $_field("downloadPath");
    }

    /**
     * Download path of the package file.
     */
    public PackageFileCgBuilder downloadPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downloadPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Md5 of the package file.
     */
    public PackageFileCgBuilder fileMd5() {
        return $_field("fileMd5");
    }

    /**
     * Md5 of the package file.
     */
    public PackageFileCgBuilder fileMd5(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileMd5", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * File metadata.
     */
    public PackageFileCgBuilder fileMetadata(Consumer<PackageFileMetadataCgBuilder> selection) {
        return $_field("fileMetadata", new PackageFileMetadataCgBuilder(), selection);
    }

    /**
     * File metadata.
     */
    public PackageFileCgBuilder fileMetadata(PackageFileMetadataCgBuilder selection) {
        return $_field("fileMetadata", selection);
    }

    /**
     * File metadata.
     */
    public PackageFileCgBuilder fileMetadata(Consumer<PackageFileMetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileMetadata", new PackageFileMetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * File metadata.
     */
    public PackageFileCgBuilder fileMetadata(PackageFileMetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileMetadata", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the package file.
     */
    public PackageFileCgBuilder fileName() {
        return $_field("fileName");
    }

    /**
     * Name of the package file.
     */
    public PackageFileCgBuilder fileName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sha1 of the package file.
     */
    public PackageFileCgBuilder fileSha1() {
        return $_field("fileSha1");
    }

    /**
     * Sha1 of the package file.
     */
    public PackageFileCgBuilder fileSha1(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileSha1", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sha256 of the package file.
     */
    public PackageFileCgBuilder fileSha256() {
        return $_field("fileSha256");
    }

    /**
     * Sha256 of the package file.
     */
    public PackageFileCgBuilder fileSha256(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileSha256", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the file.
     */
    public PackageFileCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the file.
     */
    public PackageFileCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the package file.
     */
    public PackageFileCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the package file.
     */
    public PackageFileCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Updated date.
     */
    public PackageFileCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Updated date.
     */
    public PackageFileCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DiffCgBuilder extends CgTypeBuilder<DiffCgBuilder> {

    public DiffCgBuilder() {
        super("Diff");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DiffCgBuilder $_addAllFields() {
        $_field("aMode");
        $_field("bMode");
        $_field("collapsed");
        $_field("deletedFile");
        $_field("diff");
        $_field("newFile");
        $_field("newPath");
        $_field("oldPath");
        $_field("renamedFile");
        $_field("tooLarge");
        return this;
    }

    /**
     * Old file mode of the file.
     */
    public DiffCgBuilder aMode() {
        return $_field("aMode");
    }

    /**
     * Old file mode of the file.
     */
    public DiffCgBuilder aMode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aMode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * New file mode of the file.
     */
    public DiffCgBuilder bMode() {
        return $_field("bMode");
    }

    /**
     * New file mode of the file.
     */
    public DiffCgBuilder bMode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bMode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * File diffs are excluded but can be fetched on request.
     */
    public DiffCgBuilder collapsed() {
        return $_field("collapsed");
    }

    /**
     * File diffs are excluded but can be fetched on request.
     */
    public DiffCgBuilder collapsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("collapsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the file has been removed.
     */
    public DiffCgBuilder deletedFile() {
        return $_field("deletedFile");
    }

    /**
     * Indicates if the file has been removed.
     */
    public DiffCgBuilder deletedFile(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deletedFile", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Diff representation of the changes made to the file.
     */
    public DiffCgBuilder diff() {
        return $_field("diff");
    }

    /**
     * Diff representation of the changes made to the file.
     */
    public DiffCgBuilder diff(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diff", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the file has just been added.
     */
    public DiffCgBuilder newFile() {
        return $_field("newFile");
    }

    /**
     * Indicates if the file has just been added.
     */
    public DiffCgBuilder newFile(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newFile", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * New path of the file.
     */
    public DiffCgBuilder newPath() {
        return $_field("newPath");
    }

    /**
     * New path of the file.
     */
    public DiffCgBuilder newPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Old path of the file.
     */
    public DiffCgBuilder oldPath() {
        return $_field("oldPath");
    }

    /**
     * Old path of the file.
     */
    public DiffCgBuilder oldPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oldPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the file has been renamed.
     */
    public DiffCgBuilder renamedFile() {
        return $_field("renamedFile");
    }

    /**
     * Indicates if the file has been renamed.
     */
    public DiffCgBuilder renamedFile(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("renamedFile", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * File diffs are excluded and cannot be retrieved.
     */
    public DiffCgBuilder tooLarge() {
        return $_field("tooLarge");
    }

    /**
     * File diffs are excluded and cannot be retrieved.
     */
    public DiffCgBuilder tooLarge(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tooLarge", new CgFieldBuilder.WithoutArgs(), options);
    }
}

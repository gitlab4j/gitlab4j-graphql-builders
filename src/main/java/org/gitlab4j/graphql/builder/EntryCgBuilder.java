package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class EntryCgBuilder extends CgTypeBuilder<EntryCgBuilder> {

    public EntryCgBuilder() {
        super("Entry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EntryCgBuilder $_addAllFields() {
        $_field("flatPath");
        $_field("id");
        $_field("name");
        $_field("path");
        $_field("sha");
        $_field("type");
        return this;
    }

    /**
     * Flat path of the entry.
     */
    public EntryCgBuilder flatPath() {
        return $_field("flatPath");
    }

    /**
     * Flat path of the entry.
     */
    public EntryCgBuilder flatPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flatPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the entry.
     */
    public EntryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the entry.
     */
    public EntryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the entry.
     */
    public EntryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the entry.
     */
    public EntryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the entry.
     */
    public EntryCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the entry.
     */
    public EntryCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA of the entry.
     */
    public EntryCgBuilder sha() {
        return $_field("sha");
    }

    /**
     * SHA of the entry.
     */
    public EntryCgBuilder sha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of tree entry.
     */
    public EntryCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of tree entry.
     */
    public EntryCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    public EntryCgBuilder $_onBlob(Consumer<BlobCgBuilder> selection) {
        return $_on(new BlobCgBuilder(), selection);
    }

    public EntryCgBuilder $_onBlob(BlobCgBuilder selection) {
        return $_on(selection);
    }

    public EntryCgBuilder $_onSubmodule(Consumer<SubmoduleCgBuilder> selection) {
        return $_on(new SubmoduleCgBuilder(), selection);
    }

    public EntryCgBuilder $_onSubmodule(SubmoduleCgBuilder selection) {
        return $_on(selection);
    }

    public EntryCgBuilder $_onTreeEntry(Consumer<TreeEntryCgBuilder> selection) {
        return $_on(new TreeEntryCgBuilder(), selection);
    }

    public EntryCgBuilder $_onTreeEntry(TreeEntryCgBuilder selection) {
        return $_on(selection);
    }
}

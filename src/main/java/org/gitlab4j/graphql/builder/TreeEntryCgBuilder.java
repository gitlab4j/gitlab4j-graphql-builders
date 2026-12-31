package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a directory
 */
public class TreeEntryCgBuilder extends CgTypeBuilder<TreeEntryCgBuilder> {

    public TreeEntryCgBuilder() {
        super("TreeEntry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TreeEntryCgBuilder $_addAllFields() {
        $_field("flatPath");
        $_field("id");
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
    public TreeEntryCgBuilder flatPath() {
        return $_field("flatPath");
    }

    /**
     * Flat path of the entry.
     */
    public TreeEntryCgBuilder flatPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flatPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the entry.
     */
    public TreeEntryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the entry.
     */
    public TreeEntryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the entry.
     */
    public TreeEntryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the entry.
     */
    public TreeEntryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the entry.
     */
    public TreeEntryCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the entry.
     */
    public TreeEntryCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA of the entry.
     */
    public TreeEntryCgBuilder sha() {
        return $_field("sha");
    }

    /**
     * SHA of the entry.
     */
    public TreeEntryCgBuilder sha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of tree entry.
     */
    public TreeEntryCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of tree entry.
     */
    public TreeEntryCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path for the tree entry (directory).
     */
    public TreeEntryCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path for the tree entry (directory).
     */
    public TreeEntryCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL for the tree entry (directory).
     */
    public TreeEntryCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL for the tree entry (directory).
     */
    public TreeEntryCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}

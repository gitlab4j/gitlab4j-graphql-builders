package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class SubmoduleCgBuilder extends CgTypeBuilder<SubmoduleCgBuilder> {

    public SubmoduleCgBuilder() {
        super("Submodule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SubmoduleCgBuilder $_addAllFields() {
        $_field("flatPath");
        $_field("id");
        $_field("name");
        $_field("path");
        $_field("sha");
        $_field("treeUrl");
        $_field("type");
        $_field("webUrl");
        return this;
    }

    /**
     * Flat path of the entry.
     */
    public SubmoduleCgBuilder flatPath() {
        return $_field("flatPath");
    }

    /**
     * Flat path of the entry.
     */
    public SubmoduleCgBuilder flatPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flatPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the entry.
     */
    public SubmoduleCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the entry.
     */
    public SubmoduleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the entry.
     */
    public SubmoduleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the entry.
     */
    public SubmoduleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the entry.
     */
    public SubmoduleCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the entry.
     */
    public SubmoduleCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA of the entry.
     */
    public SubmoduleCgBuilder sha() {
        return $_field("sha");
    }

    /**
     * SHA of the entry.
     */
    public SubmoduleCgBuilder sha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tree URL for the sub-module.
     */
    public SubmoduleCgBuilder treeUrl() {
        return $_field("treeUrl");
    }

    /**
     * Tree URL for the sub-module.
     */
    public SubmoduleCgBuilder treeUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("treeUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of tree entry.
     */
    public SubmoduleCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of tree entry.
     */
    public SubmoduleCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL for the sub-module.
     */
    public SubmoduleCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL for the sub-module.
     */
    public SubmoduleCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}

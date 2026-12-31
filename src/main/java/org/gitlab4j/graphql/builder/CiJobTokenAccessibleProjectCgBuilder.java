package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Project that can access the current project by authenticating with a CI/CD job token.
 */
public class CiJobTokenAccessibleProjectCgBuilder extends CgTypeBuilder<CiJobTokenAccessibleProjectCgBuilder> {

    public CiJobTokenAccessibleProjectCgBuilder() {
        super("CiJobTokenAccessibleProject");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobTokenAccessibleProjectCgBuilder $_addAllFields() {
        $_field("avatarUrl");
        $_field("fullPath");
        $_field("id");
        $_field("name");
        $_field("path");
        $_field("webUrl");
        return this;
    }

    /**
     * URL to avatar image file of the project.
     */
    public CiJobTokenAccessibleProjectCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * URL to avatar image file of the project.
     */
    public CiJobTokenAccessibleProjectCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the project.
     */
    public CiJobTokenAccessibleProjectCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the project.
     */
    public CiJobTokenAccessibleProjectCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the project.
     */
    public CiJobTokenAccessibleProjectCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the project.
     */
    public CiJobTokenAccessibleProjectCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the project (without namespace).
     */
    public CiJobTokenAccessibleProjectCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the project (without namespace).
     */
    public CiJobTokenAccessibleProjectCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the project.
     */
    public CiJobTokenAccessibleProjectCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the project.
     */
    public CiJobTokenAccessibleProjectCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the project.
     */
    public CiJobTokenAccessibleProjectCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the project.
     */
    public CiJobTokenAccessibleProjectCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}

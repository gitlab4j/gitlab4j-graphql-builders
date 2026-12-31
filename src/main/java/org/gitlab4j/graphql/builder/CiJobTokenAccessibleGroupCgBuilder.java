package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Group that can access the current project by authenticating with a CI/CD job token.
 */
public class CiJobTokenAccessibleGroupCgBuilder extends CgTypeBuilder<CiJobTokenAccessibleGroupCgBuilder> {

    public CiJobTokenAccessibleGroupCgBuilder() {
        super("CiJobTokenAccessibleGroup");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobTokenAccessibleGroupCgBuilder $_addAllFields() {
        $_field("avatarUrl");
        $_field("fullPath");
        $_field("id");
        $_field("name");
        $_field("path");
        $_field("webUrl");
        return this;
    }

    /**
     * Avatar URL of the group.
     */
    public CiJobTokenAccessibleGroupCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * Avatar URL of the group.
     */
    public CiJobTokenAccessibleGroupCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the group.
     */
    public CiJobTokenAccessibleGroupCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the group.
     */
    public CiJobTokenAccessibleGroupCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the group.
     */
    public CiJobTokenAccessibleGroupCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the group.
     */
    public CiJobTokenAccessibleGroupCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the group.
     */
    public CiJobTokenAccessibleGroupCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the group.
     */
    public CiJobTokenAccessibleGroupCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the group.
     */
    public CiJobTokenAccessibleGroupCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the group.
     */
    public CiJobTokenAccessibleGroupCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the group.
     */
    public CiJobTokenAccessibleGroupCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the group.
     */
    public CiJobTokenAccessibleGroupCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}

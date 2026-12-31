package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of a GitLab user.
 */
public class AccessLevelUserCgBuilder extends CgTypeBuilder<AccessLevelUserCgBuilder> {

    public AccessLevelUserCgBuilder() {
        super("AccessLevelUser");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AccessLevelUserCgBuilder $_addAllFields() {
        $_field("avatarUrl");
        $_field("id");
        $_field("name");
        $_field("publicEmail");
        $_field("username");
        $_field("webPath");
        $_field("webUrl");
        return this;
    }

    /**
     * URL of the user's avatar.
     */
    public AccessLevelUserCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * URL of the user's avatar.
     */
    public AccessLevelUserCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the user.
     */
    public AccessLevelUserCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the user.
     */
    public AccessLevelUserCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable name of the user.<br>
     * Returns `****` if the user is a project bot and the requester does not have permission to view the project.
     */
    public AccessLevelUserCgBuilder name() {
        return $_field("name");
    }

    /**
     * Human-readable name of the user.<br>
     * Returns `****` if the user is a project bot and the requester does not have permission to view the project.
     */
    public AccessLevelUserCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User's public email.
     */
    public AccessLevelUserCgBuilder publicEmail() {
        return $_field("publicEmail");
    }

    /**
     * User's public email.
     */
    public AccessLevelUserCgBuilder publicEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("publicEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username of the user.
     */
    public AccessLevelUserCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username of the user.
     */
    public AccessLevelUserCgBuilder username(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("username", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the user.
     */
    public AccessLevelUserCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the user.
     */
    public AccessLevelUserCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the user.
     */
    public AccessLevelUserCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the user.
     */
    public AccessLevelUserCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}

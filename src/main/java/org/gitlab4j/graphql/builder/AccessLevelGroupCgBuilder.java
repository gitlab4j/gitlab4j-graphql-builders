package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of a GitLab group.
 */
public class AccessLevelGroupCgBuilder extends CgTypeBuilder<AccessLevelGroupCgBuilder> {

    public AccessLevelGroupCgBuilder() {
        super("AccessLevelGroup");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AccessLevelGroupCgBuilder $_addAllFields() {
        $_field("avatarUrl");
        $_field("id");
        $_field("name");
        $_field("webUrl");
        return this;
    }

    /**
     * Avatar URL of the group.
     */
    public AccessLevelGroupCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * Avatar URL of the group.
     */
    public AccessLevelGroupCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the group.
     */
    public AccessLevelGroupCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the group.
     */
    public AccessLevelGroupCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the group.
     */
    public AccessLevelGroupCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the group.
     */
    public AccessLevelGroupCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Parent group.
     */
    public AccessLevelGroupCgBuilder parent(Consumer<AccessLevelGroupCgBuilder> selection) {
        return $_field("parent", new AccessLevelGroupCgBuilder(), selection);
    }

    /**
     * Parent group.
     */
    public AccessLevelGroupCgBuilder parent(AccessLevelGroupCgBuilder selection) {
        return $_field("parent", selection);
    }

    /**
     * Parent group.
     */
    public AccessLevelGroupCgBuilder parent(Consumer<AccessLevelGroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parent", new AccessLevelGroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Parent group.
     */
    public AccessLevelGroupCgBuilder parent(AccessLevelGroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the group.
     */
    public AccessLevelGroupCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the group.
     */
    public AccessLevelGroupCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}

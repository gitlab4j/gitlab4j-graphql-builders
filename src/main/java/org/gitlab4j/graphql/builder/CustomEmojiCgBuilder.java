package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A custom emoji uploaded by user
 */
public class CustomEmojiCgBuilder extends CgTypeBuilder<CustomEmojiCgBuilder> {

    public CustomEmojiCgBuilder() {
        super("CustomEmoji");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomEmojiCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("external");
        $_field("id");
        $_field("name");
        $_field("url");
        return this;
    }

    /**
     * Timestamp of when the custom emoji was created.
     */
    public CustomEmojiCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the custom emoji was created.
     */
    public CustomEmojiCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the emoji is an external link.
     */
    public CustomEmojiCgBuilder external() {
        return $_field("external");
    }

    /**
     * Whether the emoji is an external link.
     */
    public CustomEmojiCgBuilder external(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("external", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the emoji.
     */
    public CustomEmojiCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the emoji.
     */
    public CustomEmojiCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the emoji.
     */
    public CustomEmojiCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the emoji.
     */
    public CustomEmojiCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Link to file of the emoji.
     */
    public CustomEmojiCgBuilder url() {
        return $_field("url");
    }

    /**
     * Link to file of the emoji.
     */
    public CustomEmojiCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public CustomEmojiCgBuilder userPermissions(Consumer<CustomEmojiPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new CustomEmojiPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public CustomEmojiCgBuilder userPermissions(CustomEmojiPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public CustomEmojiCgBuilder userPermissions(Consumer<CustomEmojiPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new CustomEmojiPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public CustomEmojiCgBuilder userPermissions(CustomEmojiPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CustomEmojiPermissionsCgBuilder extends CgTypeBuilder<CustomEmojiPermissionsCgBuilder> {

    public CustomEmojiPermissionsCgBuilder() {
        super("CustomEmojiPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomEmojiPermissionsCgBuilder $_addAllFields() {
        $_field("createCustomEmoji");
        $_field("deleteCustomEmoji");
        $_field("readCustomEmoji");
        return this;
    }

    /**
     * If `true`, the user can perform `create_custom_emoji` on this resource
     */
    public CustomEmojiPermissionsCgBuilder createCustomEmoji() {
        return $_field("createCustomEmoji");
    }

    /**
     * If `true`, the user can perform `create_custom_emoji` on this resource
     */
    public CustomEmojiPermissionsCgBuilder createCustomEmoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createCustomEmoji", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `delete_custom_emoji` on this resource
     */
    public CustomEmojiPermissionsCgBuilder deleteCustomEmoji() {
        return $_field("deleteCustomEmoji");
    }

    /**
     * If `true`, the user can perform `delete_custom_emoji` on this resource
     */
    public CustomEmojiPermissionsCgBuilder deleteCustomEmoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteCustomEmoji", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_custom_emoji` on this resource
     */
    public CustomEmojiPermissionsCgBuilder readCustomEmoji() {
        return $_field("readCustomEmoji");
    }

    /**
     * If `true`, the user can perform `read_custom_emoji` on this resource
     */
    public CustomEmojiPermissionsCgBuilder readCustomEmoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readCustomEmoji", new CgFieldBuilder.WithoutArgs(), options);
    }
}

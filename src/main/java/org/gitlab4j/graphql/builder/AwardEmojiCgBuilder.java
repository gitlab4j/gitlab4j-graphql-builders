package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An emoji awarded by a user
 */
public class AwardEmojiCgBuilder extends CgTypeBuilder<AwardEmojiCgBuilder> {

    public AwardEmojiCgBuilder() {
        super("AwardEmoji");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AwardEmojiCgBuilder $_addAllFields() {
        $_field("description");
        $_field("emoji");
        $_field("name");
        $_field("unicode");
        $_field("unicodeVersion");
        return this;
    }

    /**
     * Emoji description.
     */
    public AwardEmojiCgBuilder description() {
        return $_field("description");
    }

    /**
     * Emoji description.
     */
    public AwardEmojiCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Emoji as an icon.
     */
    public AwardEmojiCgBuilder emoji() {
        return $_field("emoji");
    }

    /**
     * Emoji as an icon.
     */
    public AwardEmojiCgBuilder emoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emoji", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Emoji name.
     */
    public AwardEmojiCgBuilder name() {
        return $_field("name");
    }

    /**
     * Emoji name.
     */
    public AwardEmojiCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Emoji in Unicode.
     */
    public AwardEmojiCgBuilder unicode() {
        return $_field("unicode");
    }

    /**
     * Emoji in Unicode.
     */
    public AwardEmojiCgBuilder unicode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("unicode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unicode version for the emoji.
     */
    public AwardEmojiCgBuilder unicodeVersion() {
        return $_field("unicodeVersion");
    }

    /**
     * Unicode version for the emoji.
     */
    public AwardEmojiCgBuilder unicodeVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("unicodeVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who awarded the emoji.
     */
    public AwardEmojiCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who awarded the emoji.
     */
    public AwardEmojiCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User who awarded the emoji.
     */
    public AwardEmojiCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who awarded the emoji.
     */
    public AwardEmojiCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

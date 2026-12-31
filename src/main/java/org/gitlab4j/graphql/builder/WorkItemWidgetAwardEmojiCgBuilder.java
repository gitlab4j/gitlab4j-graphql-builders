package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the emoji reactions widget
 */
public class WorkItemWidgetAwardEmojiCgBuilder extends CgTypeBuilder<WorkItemWidgetAwardEmojiCgBuilder> {

    public WorkItemWidgetAwardEmojiCgBuilder() {
        super("WorkItemWidgetAwardEmoji");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetAwardEmojiCgBuilder $_addAllFields() {
        $_field("downvotes");
        $_field("newCustomEmojiPath");
        $_field("type");
        $_field("upvotes");
        return this;
    }

    /**
     * Emoji reactions on the work item.
     */
    public WorkItemWidgetAwardEmojiCgBuilder awardEmoji(Consumer<AwardEmojiConnectionCgBuilder> selection) {
        return $_field("awardEmoji", new AwardEmojiConnectionCgBuilder(), selection);
    }

    /**
     * Emoji reactions on the work item.
     */
    public WorkItemWidgetAwardEmojiCgBuilder awardEmoji(AwardEmojiConnectionCgBuilder selection) {
        return $_field("awardEmoji", selection);
    }

    /**
     * Emoji reactions on the work item.
     */
    public WorkItemWidgetAwardEmojiCgBuilder awardEmoji(Consumer<AwardEmojiConnectionCgBuilder> selection, Consumer<AwardEmojiArgs> options) {
        return $_field("awardEmoji", new AwardEmojiConnectionCgBuilder(), selection, new AwardEmojiArgs(), options);
    }

    /**
     * Emoji reactions on the work item.
     */
    public WorkItemWidgetAwardEmojiCgBuilder awardEmoji(AwardEmojiConnectionCgBuilder selection, Consumer<AwardEmojiArgs> options) {
        return $_field("awardEmoji", selection, new AwardEmojiArgs(), options);
    }

    /**
     * Number of downvotes the work item has received.
     */
    public WorkItemWidgetAwardEmojiCgBuilder downvotes() {
        return $_field("downvotes");
    }

    /**
     * Number of downvotes the work item has received.
     */
    public WorkItemWidgetAwardEmojiCgBuilder downvotes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downvotes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to create a new custom emoji.
     */
    public WorkItemWidgetAwardEmojiCgBuilder newCustomEmojiPath() {
        return $_field("newCustomEmojiPath");
    }

    /**
     * Path to create a new custom emoji.
     */
    public WorkItemWidgetAwardEmojiCgBuilder newCustomEmojiPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newCustomEmojiPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetAwardEmojiCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetAwardEmojiCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of upvotes the work item has received.
     */
    public WorkItemWidgetAwardEmojiCgBuilder upvotes() {
        return $_field("upvotes");
    }

    /**
     * Number of upvotes the work item has received.
     */
    public WorkItemWidgetAwardEmojiCgBuilder upvotes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upvotes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>awardEmoji</code>. The required ones are always parameters of the method.
     */
    public static class AwardEmojiArgs extends CgFieldBuilder<AwardEmojiArgs> {

        public AwardEmojiArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AwardEmojiArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AwardEmojiArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AwardEmojiArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AwardEmojiArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AwardEmojiArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AwardEmojiArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AwardEmojiArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AwardEmojiArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

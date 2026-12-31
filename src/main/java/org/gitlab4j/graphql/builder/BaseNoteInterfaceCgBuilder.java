package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class BaseNoteInterfaceCgBuilder extends CgTypeBuilder<BaseNoteInterfaceCgBuilder> {

    public BaseNoteInterfaceCgBuilder() {
        super("BaseNoteInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BaseNoteInterfaceCgBuilder $_addAllFields() {
        $_field("body");
        $_field("bodyFirstLineHtml");
        $_field("bodyHtml");
        $_field("createdAt");
        $_field("lastEditedAt");
        $_field("resolvable");
        $_field("resolved");
        $_field("resolvedAt");
        $_field("updatedAt");
        $_field("url");
        return this;
    }

    /**
     * User who wrote the note.
     */
    public BaseNoteInterfaceCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who wrote the note.
     */
    public BaseNoteInterfaceCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User who wrote the note.
     */
    public BaseNoteInterfaceCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who wrote the note.
     */
    public BaseNoteInterfaceCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of emoji reactions associated with the note.
     */
    public BaseNoteInterfaceCgBuilder awardEmoji(Consumer<AwardEmojiConnectionCgBuilder> selection) {
        return $_field("awardEmoji", new AwardEmojiConnectionCgBuilder(), selection);
    }

    /**
     * List of emoji reactions associated with the note.
     */
    public BaseNoteInterfaceCgBuilder awardEmoji(AwardEmojiConnectionCgBuilder selection) {
        return $_field("awardEmoji", selection);
    }

    /**
     * List of emoji reactions associated with the note.
     */
    public BaseNoteInterfaceCgBuilder awardEmoji(Consumer<AwardEmojiConnectionCgBuilder> selection, Consumer<AwardEmojiArgs> options) {
        return $_field("awardEmoji", new AwardEmojiConnectionCgBuilder(), selection, new AwardEmojiArgs(), options);
    }

    /**
     * List of emoji reactions associated with the note.
     */
    public BaseNoteInterfaceCgBuilder awardEmoji(AwardEmojiConnectionCgBuilder selection, Consumer<AwardEmojiArgs> options) {
        return $_field("awardEmoji", selection, new AwardEmojiArgs(), options);
    }

    /**
     * Content of the note.
     */
    public BaseNoteInterfaceCgBuilder body() {
        return $_field("body");
    }

    /**
     * Content of the note.
     */
    public BaseNoteInterfaceCgBuilder body(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("body", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * First line of the note content.
     */
    public BaseNoteInterfaceCgBuilder bodyFirstLineHtml() {
        return $_field("bodyFirstLineHtml");
    }

    /**
     * First line of the note content.
     */
    public BaseNoteInterfaceCgBuilder bodyFirstLineHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bodyFirstLineHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of the content of the note.
     */
    public BaseNoteInterfaceCgBuilder bodyHtml() {
        return $_field("bodyHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of the content of the note.
     */
    public BaseNoteInterfaceCgBuilder bodyHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bodyHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the note creation.
     */
    public BaseNoteInterfaceCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of the note creation.
     */
    public BaseNoteInterfaceCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when note was last edited.
     */
    public BaseNoteInterfaceCgBuilder lastEditedAt() {
        return $_field("lastEditedAt");
    }

    /**
     * Timestamp when note was last edited.
     */
    public BaseNoteInterfaceCgBuilder lastEditedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastEditedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last edited the note.
     */
    public BaseNoteInterfaceCgBuilder lastEditedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("lastEditedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who last edited the note.
     */
    public BaseNoteInterfaceCgBuilder lastEditedBy(UserCoreCgBuilder selection) {
        return $_field("lastEditedBy", selection);
    }

    /**
     * User who last edited the note.
     */
    public BaseNoteInterfaceCgBuilder lastEditedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastEditedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last edited the note.
     */
    public BaseNoteInterfaceCgBuilder lastEditedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastEditedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the object can be resolved.
     */
    public BaseNoteInterfaceCgBuilder resolvable() {
        return $_field("resolvable");
    }

    /**
     * Indicates if the object can be resolved.
     */
    public BaseNoteInterfaceCgBuilder resolvable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the object is resolved.
     */
    public BaseNoteInterfaceCgBuilder resolved() {
        return $_field("resolved");
    }

    /**
     * Indicates if the object is resolved.
     */
    public BaseNoteInterfaceCgBuilder resolved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the object was resolved.
     */
    public BaseNoteInterfaceCgBuilder resolvedAt() {
        return $_field("resolvedAt");
    }

    /**
     * Timestamp of when the object was resolved.
     */
    public BaseNoteInterfaceCgBuilder resolvedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who resolved the object.
     */
    public BaseNoteInterfaceCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who resolved the object.
     */
    public BaseNoteInterfaceCgBuilder resolvedBy(UserCoreCgBuilder selection) {
        return $_field("resolvedBy", selection);
    }

    /**
     * User who resolved the object.
     */
    public BaseNoteInterfaceCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who resolved the object.
     */
    public BaseNoteInterfaceCgBuilder resolvedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the note's last activity.
     */
    public BaseNoteInterfaceCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of the note's last activity.
     */
    public BaseNoteInterfaceCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to view the note in the Web UI.
     */
    public BaseNoteInterfaceCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL to view the note in the Web UI.
     */
    public BaseNoteInterfaceCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    public BaseNoteInterfaceCgBuilder $_onNote(Consumer<NoteCgBuilder> selection) {
        return $_on(new NoteCgBuilder(), selection);
    }

    public BaseNoteInterfaceCgBuilder $_onNote(NoteCgBuilder selection) {
        return $_on(selection);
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

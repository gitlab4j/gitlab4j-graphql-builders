package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DiscussionCgBuilder extends CgTypeBuilder<DiscussionCgBuilder> {

    public DiscussionCgBuilder() {
        super("Discussion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DiscussionCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("replyId");
        $_field("resolvable");
        $_field("resolved");
        $_field("resolvedAt");
        return this;
    }

    /**
     * Timestamp of the discussion's creation.
     */
    public DiscussionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of the discussion's creation.
     */
    public DiscussionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the discussion.
     */
    public DiscussionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the discussion.
     */
    public DiscussionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Object which the discussion belongs to.
     */
    public DiscussionCgBuilder noteable(Consumer<NoteableTypeCgBuilder> selection) {
        return $_field("noteable", new NoteableTypeCgBuilder(), selection);
    }

    /**
     * Object which the discussion belongs to.
     */
    public DiscussionCgBuilder noteable(NoteableTypeCgBuilder selection) {
        return $_field("noteable", selection);
    }

    /**
     * Object which the discussion belongs to.
     */
    public DiscussionCgBuilder noteable(Consumer<NoteableTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("noteable", new NoteableTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Object which the discussion belongs to.
     */
    public DiscussionCgBuilder noteable(NoteableTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("noteable", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All notes in the discussion.
     */
    public DiscussionCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection);
    }

    /**
     * All notes in the discussion.
     */
    public DiscussionCgBuilder notes(NoteConnectionCgBuilder selection) {
        return $_field("notes", selection);
    }

    /**
     * All notes in the discussion.
     */
    public DiscussionCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection, Consumer<NotesArgs> options) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection, new NotesArgs(), options);
    }

    /**
     * All notes in the discussion.
     */
    public DiscussionCgBuilder notes(NoteConnectionCgBuilder selection, Consumer<NotesArgs> options) {
        return $_field("notes", selection, new NotesArgs(), options);
    }

    /**
     * ID used to reply to the discussion.
     */
    public DiscussionCgBuilder replyId() {
        return $_field("replyId");
    }

    /**
     * ID used to reply to the discussion.
     */
    public DiscussionCgBuilder replyId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("replyId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the object can be resolved.
     */
    public DiscussionCgBuilder resolvable() {
        return $_field("resolvable");
    }

    /**
     * Indicates if the object can be resolved.
     */
    public DiscussionCgBuilder resolvable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the object is resolved.
     */
    public DiscussionCgBuilder resolved() {
        return $_field("resolved");
    }

    /**
     * Indicates if the object is resolved.
     */
    public DiscussionCgBuilder resolved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the object was resolved.
     */
    public DiscussionCgBuilder resolvedAt() {
        return $_field("resolvedAt");
    }

    /**
     * Timestamp of when the object was resolved.
     */
    public DiscussionCgBuilder resolvedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who resolved the object.
     */
    public DiscussionCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who resolved the object.
     */
    public DiscussionCgBuilder resolvedBy(UserCoreCgBuilder selection) {
        return $_field("resolvedBy", selection);
    }

    /**
     * User who resolved the object.
     */
    public DiscussionCgBuilder resolvedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who resolved the object.
     */
    public DiscussionCgBuilder resolvedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * At most 16 highlighted diff lines above the diff note, up to and including the commented line. Null for non-diff discussions.
     */
    public DiscussionCgBuilder truncatedDiffLines(Consumer<DiffLineCgBuilder> selection) {
        return $_field("truncatedDiffLines", new DiffLineCgBuilder(), selection);
    }

    /**
     * At most 16 highlighted diff lines above the diff note, up to and including the commented line. Null for non-diff discussions.
     */
    public DiscussionCgBuilder truncatedDiffLines(DiffLineCgBuilder selection) {
        return $_field("truncatedDiffLines", selection);
    }

    /**
     * At most 16 highlighted diff lines above the diff note, up to and including the commented line. Null for non-diff discussions.
     */
    public DiscussionCgBuilder truncatedDiffLines(Consumer<DiffLineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("truncatedDiffLines", new DiffLineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * At most 16 highlighted diff lines above the diff note, up to and including the commented line. Null for non-diff discussions.
     */
    public DiscussionCgBuilder truncatedDiffLines(DiffLineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("truncatedDiffLines", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public DiscussionCgBuilder userPermissions(Consumer<DiscussionPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new DiscussionPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public DiscussionCgBuilder userPermissions(DiscussionPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public DiscussionCgBuilder userPermissions(Consumer<DiscussionPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new DiscussionPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public DiscussionCgBuilder userPermissions(DiscussionPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>notes</code>. The required ones are always parameters of the method.
     */
    public static class NotesArgs extends CgFieldBuilder<NotesArgs> {

        public NotesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NotesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NotesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NotesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NotesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NotesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NotesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NotesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NotesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

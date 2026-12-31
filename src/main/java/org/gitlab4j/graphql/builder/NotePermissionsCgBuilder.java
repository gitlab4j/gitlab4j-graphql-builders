package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NotePermissionsCgBuilder extends CgTypeBuilder<NotePermissionsCgBuilder> {

    public NotePermissionsCgBuilder() {
        super("NotePermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NotePermissionsCgBuilder $_addAllFields() {
        $_field("adminNote");
        $_field("awardEmoji");
        $_field("createNote");
        $_field("readNote");
        $_field("repositionNote");
        $_field("resolveNote");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_note` on this resource
     */
    public NotePermissionsCgBuilder adminNote() {
        return $_field("adminNote");
    }

    /**
     * If `true`, the user can perform `admin_note` on this resource
     */
    public NotePermissionsCgBuilder adminNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminNote", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `award_emoji` on this resource
     */
    public NotePermissionsCgBuilder awardEmoji() {
        return $_field("awardEmoji");
    }

    /**
     * If `true`, the user can perform `award_emoji` on this resource
     */
    public NotePermissionsCgBuilder awardEmoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awardEmoji", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public NotePermissionsCgBuilder createNote() {
        return $_field("createNote");
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public NotePermissionsCgBuilder createNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createNote", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_note` on this resource
     */
    public NotePermissionsCgBuilder readNote() {
        return $_field("readNote");
    }

    /**
     * If `true`, the user can perform `read_note` on this resource
     */
    public NotePermissionsCgBuilder readNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readNote", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `reposition_note` on this resource
     */
    public NotePermissionsCgBuilder repositionNote() {
        return $_field("repositionNote");
    }

    /**
     * If `true`, the user can perform `reposition_note` on this resource
     */
    public NotePermissionsCgBuilder repositionNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repositionNote", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `resolve_note` on this resource
     */
    public NotePermissionsCgBuilder resolveNote() {
        return $_field("resolveNote");
    }

    /**
     * If `true`, the user can perform `resolve_note` on this resource
     */
    public NotePermissionsCgBuilder resolveNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolveNote", new CgFieldBuilder.WithoutArgs(), options);
    }
}

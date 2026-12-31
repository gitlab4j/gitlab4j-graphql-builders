package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WikiPagePermissionsCgBuilder extends CgTypeBuilder<WikiPagePermissionsCgBuilder> {

    public WikiPagePermissionsCgBuilder() {
        super("WikiPagePermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WikiPagePermissionsCgBuilder $_addAllFields() {
        $_field("awardEmoji");
        $_field("createNote");
        $_field("markNoteAsInternal");
        $_field("readWikiPage");
        return this;
    }

    /**
     * If `true`, the user can perform `award_emoji` on this resource
     */
    public WikiPagePermissionsCgBuilder awardEmoji() {
        return $_field("awardEmoji");
    }

    /**
     * If `true`, the user can perform `award_emoji` on this resource
     */
    public WikiPagePermissionsCgBuilder awardEmoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awardEmoji", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public WikiPagePermissionsCgBuilder createNote() {
        return $_field("createNote");
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public WikiPagePermissionsCgBuilder createNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createNote", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `mark_note_as_internal` on this resource
     */
    public WikiPagePermissionsCgBuilder markNoteAsInternal() {
        return $_field("markNoteAsInternal");
    }

    /**
     * If `true`, the user can perform `mark_note_as_internal` on this resource
     */
    public WikiPagePermissionsCgBuilder markNoteAsInternal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("markNoteAsInternal", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_wiki_page` on this resource
     */
    public WikiPagePermissionsCgBuilder readWikiPage() {
        return $_field("readWikiPage");
    }

    /**
     * If `true`, the user can perform `read_wiki_page` on this resource
     */
    public WikiPagePermissionsCgBuilder readWikiPage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readWikiPage", new CgFieldBuilder.WithoutArgs(), options);
    }
}

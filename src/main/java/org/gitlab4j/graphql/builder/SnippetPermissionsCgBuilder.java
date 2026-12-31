package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class SnippetPermissionsCgBuilder extends CgTypeBuilder<SnippetPermissionsCgBuilder> {

    public SnippetPermissionsCgBuilder() {
        super("SnippetPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SnippetPermissionsCgBuilder $_addAllFields() {
        $_field("adminSnippet");
        $_field("awardEmoji");
        $_field("createNote");
        $_field("readSnippet");
        $_field("reportSnippet");
        $_field("updateSnippet");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_snippet` on this resource
     */
    public SnippetPermissionsCgBuilder adminSnippet() {
        return $_field("adminSnippet");
    }

    /**
     * If `true`, the user can perform `admin_snippet` on this resource
     */
    public SnippetPermissionsCgBuilder adminSnippet(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminSnippet", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `award_emoji` on this resource
     */
    public SnippetPermissionsCgBuilder awardEmoji() {
        return $_field("awardEmoji");
    }

    /**
     * If `true`, the user can perform `award_emoji` on this resource
     */
    public SnippetPermissionsCgBuilder awardEmoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awardEmoji", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public SnippetPermissionsCgBuilder createNote() {
        return $_field("createNote");
    }

    /**
     * If `true`, the user can perform `create_note` on this resource
     */
    public SnippetPermissionsCgBuilder createNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createNote", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_snippet` on this resource
     */
    public SnippetPermissionsCgBuilder readSnippet() {
        return $_field("readSnippet");
    }

    /**
     * If `true`, the user can perform `read_snippet` on this resource
     */
    public SnippetPermissionsCgBuilder readSnippet(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readSnippet", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `report_snippet` on this resource
     */
    public SnippetPermissionsCgBuilder reportSnippet() {
        return $_field("reportSnippet");
    }

    /**
     * If `true`, the user can perform `report_snippet` on this resource
     */
    public SnippetPermissionsCgBuilder reportSnippet(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportSnippet", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_snippet` on this resource
     */
    public SnippetPermissionsCgBuilder updateSnippet() {
        return $_field("updateSnippet");
    }

    /**
     * If `true`, the user can perform `update_snippet` on this resource
     */
    public SnippetPermissionsCgBuilder updateSnippet(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateSnippet", new CgFieldBuilder.WithoutArgs(), options);
    }
}

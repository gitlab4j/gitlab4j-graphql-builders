package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class CommitActionCgBuilder extends CgInputBuilder<CommitActionCgBuilder> {

    public CommitActionCgBuilder() {
        super("CommitAction");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CommitActionCgBuilder $_addAllFields() {
        $_field("action");
        $_field("content");
        $_field("encoding");
        $_field("executeFilemode");
        $_field("filePath");
        $_field("lastCommitId");
        $_field("previousPath");
        return this;
    }

    /**
     * Action to perform: create, delete, move, update, or chmod.
     */
    public CommitActionCgBuilder action() {
        return $_field("action");
    }

    /**
     * Action to perform: create, delete, move, update, or chmod.
     */
    public CommitActionCgBuilder action(Consumer<CgInputFieldBuilder> options) {
        return $_field("action", options);
    }

    /**
     * Content of the file.
     */
    public CommitActionCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the file.
     */
    public CommitActionCgBuilder content(Consumer<CgInputFieldBuilder> options) {
        return $_field("content", options);
    }

    /**
     * Encoding of the file. Default is text.
     */
    public CommitActionCgBuilder encoding() {
        return $_field("encoding");
    }

    /**
     * Encoding of the file. Default is text.
     */
    public CommitActionCgBuilder encoding(Consumer<CgInputFieldBuilder> options) {
        return $_field("encoding", options);
    }

    /**
     * Enables/disables the execute flag on the file.
     */
    public CommitActionCgBuilder executeFilemode() {
        return $_field("executeFilemode");
    }

    /**
     * Enables/disables the execute flag on the file.
     */
    public CommitActionCgBuilder executeFilemode(Consumer<CgInputFieldBuilder> options) {
        return $_field("executeFilemode", options);
    }

    /**
     * Full path to the file.
     */
    public CommitActionCgBuilder filePath() {
        return $_field("filePath");
    }

    /**
     * Full path to the file.
     */
    public CommitActionCgBuilder filePath(Consumer<CgInputFieldBuilder> options) {
        return $_field("filePath", options);
    }

    /**
     * Last known file commit ID.
     */
    public CommitActionCgBuilder lastCommitId() {
        return $_field("lastCommitId");
    }

    /**
     * Last known file commit ID.
     */
    public CommitActionCgBuilder lastCommitId(Consumer<CgInputFieldBuilder> options) {
        return $_field("lastCommitId", options);
    }

    /**
     * Original full path to the file being moved.
     */
    public CommitActionCgBuilder previousPath() {
        return $_field("previousPath");
    }

    /**
     * Original full path to the file being moved.
     */
    public CommitActionCgBuilder previousPath(Consumer<CgInputFieldBuilder> options) {
        return $_field("previousPath", options);
    }
}

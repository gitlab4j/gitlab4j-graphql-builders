package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class DiffImagePositionInputCgBuilder extends CgInputBuilder<DiffImagePositionInputCgBuilder> {

    public DiffImagePositionInputCgBuilder() {
        super("DiffImagePositionInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public DiffImagePositionInputCgBuilder $_addAllFields() {
        $_field("baseSha");
        $_field("headSha");
        $_field("startSha");
        $_field("paths");
        $_field("height");
        $_field("width");
        $_field("x");
        $_field("y");
        return this;
    }

    /**
     * Merge base of the branch the comment was made on.
     */
    public DiffImagePositionInputCgBuilder baseSha() {
        return $_field("baseSha");
    }

    /**
     * Merge base of the branch the comment was made on.
     */
    public DiffImagePositionInputCgBuilder baseSha(Consumer<CgInputFieldBuilder> options) {
        return $_field("baseSha", options);
    }

    /**
     * SHA of the HEAD at the time the comment was made.
     */
    public DiffImagePositionInputCgBuilder headSha() {
        return $_field("headSha");
    }

    /**
     * SHA of the HEAD at the time the comment was made.
     */
    public DiffImagePositionInputCgBuilder headSha(Consumer<CgInputFieldBuilder> options) {
        return $_field("headSha", options);
    }

    /**
     * SHA of the branch being compared against.
     */
    public DiffImagePositionInputCgBuilder startSha() {
        return $_field("startSha");
    }

    /**
     * SHA of the branch being compared against.
     */
    public DiffImagePositionInputCgBuilder startSha(Consumer<CgInputFieldBuilder> options) {
        return $_field("startSha", options);
    }

    /**
     * The paths of the file that was changed. Both of the properties of this input are optional, but at least one of them is required
     */
    public DiffImagePositionInputCgBuilder paths() {
        return $_field("paths");
    }

    /**
     * The paths of the file that was changed. Both of the properties of this input are optional, but at least one of them is required
     */
    public DiffImagePositionInputCgBuilder paths(Consumer<DiffPathsInputCgBuilder> selection) {
        return $_field("paths", new DiffPathsInputCgBuilder(), selection);
    }

    /**
     * The paths of the file that was changed. Both of the properties of this input are optional, but at least one of them is required
     */
    public DiffImagePositionInputCgBuilder paths(Consumer<DiffPathsInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("paths", new DiffPathsInputCgBuilder(), selection, options);
    }

    /**
     * Total height of the image.
     */
    public DiffImagePositionInputCgBuilder height() {
        return $_field("height");
    }

    /**
     * Total height of the image.
     */
    public DiffImagePositionInputCgBuilder height(Consumer<CgInputFieldBuilder> options) {
        return $_field("height", options);
    }

    /**
     * Total width of the image.
     */
    public DiffImagePositionInputCgBuilder width() {
        return $_field("width");
    }

    /**
     * Total width of the image.
     */
    public DiffImagePositionInputCgBuilder width(Consumer<CgInputFieldBuilder> options) {
        return $_field("width", options);
    }

    /**
     * X position of the note.
     */
    public DiffImagePositionInputCgBuilder x() {
        return $_field("x");
    }

    /**
     * X position of the note.
     */
    public DiffImagePositionInputCgBuilder x(Consumer<CgInputFieldBuilder> options) {
        return $_field("x", options);
    }

    /**
     * Y position of the note.
     */
    public DiffImagePositionInputCgBuilder y() {
        return $_field("y");
    }

    /**
     * Y position of the note.
     */
    public DiffImagePositionInputCgBuilder y(Consumer<CgInputFieldBuilder> options) {
        return $_field("y", options);
    }
}

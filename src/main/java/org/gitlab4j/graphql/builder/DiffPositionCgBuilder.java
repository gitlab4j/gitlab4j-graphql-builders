package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DiffPositionCgBuilder extends CgTypeBuilder<DiffPositionCgBuilder> {

    public DiffPositionCgBuilder() {
        super("DiffPosition");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DiffPositionCgBuilder $_addAllFields() {
        $_field("filePath");
        $_field("height");
        $_field("newLine");
        $_field("newPath");
        $_field("oldLine");
        $_field("oldPath");
        $_field("positionType");
        $_field("width");
        $_field("x");
        $_field("y");
        return this;
    }

    /**
     * Information about the branch, HEAD, and base at the time of commenting.
     */
    public DiffPositionCgBuilder diffRefs(Consumer<DiffRefsCgBuilder> selection) {
        return $_field("diffRefs", new DiffRefsCgBuilder(), selection);
    }

    /**
     * Information about the branch, HEAD, and base at the time of commenting.
     */
    public DiffPositionCgBuilder diffRefs(DiffRefsCgBuilder selection) {
        return $_field("diffRefs", selection);
    }

    /**
     * Information about the branch, HEAD, and base at the time of commenting.
     */
    public DiffPositionCgBuilder diffRefs(Consumer<DiffRefsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffRefs", new DiffRefsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about the branch, HEAD, and base at the time of commenting.
     */
    public DiffPositionCgBuilder diffRefs(DiffRefsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffRefs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the file that was changed.
     */
    public DiffPositionCgBuilder filePath() {
        return $_field("filePath");
    }

    /**
     * Path of the file that was changed.
     */
    public DiffPositionCgBuilder filePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total height of the image.
     */
    public DiffPositionCgBuilder height() {
        return $_field("height");
    }

    /**
     * Total height of the image.
     */
    public DiffPositionCgBuilder height(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("height", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Line on HEAD SHA that was changed.
     */
    public DiffPositionCgBuilder newLine() {
        return $_field("newLine");
    }

    /**
     * Line on HEAD SHA that was changed.
     */
    public DiffPositionCgBuilder newLine(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newLine", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the file on the HEAD SHA.
     */
    public DiffPositionCgBuilder newPath() {
        return $_field("newPath");
    }

    /**
     * Path of the file on the HEAD SHA.
     */
    public DiffPositionCgBuilder newPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Line on start SHA that was changed.
     */
    public DiffPositionCgBuilder oldLine() {
        return $_field("oldLine");
    }

    /**
     * Line on start SHA that was changed.
     */
    public DiffPositionCgBuilder oldLine(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oldLine", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the file on the start SHA.
     */
    public DiffPositionCgBuilder oldPath() {
        return $_field("oldPath");
    }

    /**
     * Path of the file on the start SHA.
     */
    public DiffPositionCgBuilder oldPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oldPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of file the position refers to.
     */
    public DiffPositionCgBuilder positionType() {
        return $_field("positionType");
    }

    /**
     * Type of file the position refers to.
     */
    public DiffPositionCgBuilder positionType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("positionType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total width of the image.
     */
    public DiffPositionCgBuilder width() {
        return $_field("width");
    }

    /**
     * Total width of the image.
     */
    public DiffPositionCgBuilder width(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("width", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * X position of the note.
     */
    public DiffPositionCgBuilder x() {
        return $_field("x");
    }

    /**
     * X position of the note.
     */
    public DiffPositionCgBuilder x(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("x", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Y position of the note.
     */
    public DiffPositionCgBuilder y() {
        return $_field("y");
    }

    /**
     * Y position of the note.
     */
    public DiffPositionCgBuilder y(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("y", new CgFieldBuilder.WithoutArgs(), options);
    }
}

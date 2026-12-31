package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class UpdateDiffImagePositionInputCgBuilder extends CgInputBuilder<UpdateDiffImagePositionInputCgBuilder> {

    public UpdateDiffImagePositionInputCgBuilder() {
        super("UpdateDiffImagePositionInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public UpdateDiffImagePositionInputCgBuilder $_addAllFields() {
        $_field("x");
        $_field("y");
        $_field("width");
        $_field("height");
        return this;
    }

    /**
     * X position of the note.
     */
    public UpdateDiffImagePositionInputCgBuilder x() {
        return $_field("x");
    }

    /**
     * X position of the note.
     */
    public UpdateDiffImagePositionInputCgBuilder x(Consumer<CgInputFieldBuilder> options) {
        return $_field("x", options);
    }

    /**
     * Y position of the note.
     */
    public UpdateDiffImagePositionInputCgBuilder y() {
        return $_field("y");
    }

    /**
     * Y position of the note.
     */
    public UpdateDiffImagePositionInputCgBuilder y(Consumer<CgInputFieldBuilder> options) {
        return $_field("y", options);
    }

    /**
     * Total width of the image.
     */
    public UpdateDiffImagePositionInputCgBuilder width() {
        return $_field("width");
    }

    /**
     * Total width of the image.
     */
    public UpdateDiffImagePositionInputCgBuilder width(Consumer<CgInputFieldBuilder> options) {
        return $_field("width", options);
    }

    /**
     * Total height of the image.
     */
    public UpdateDiffImagePositionInputCgBuilder height() {
        return $_field("height");
    }

    /**
     * Total height of the image.
     */
    public UpdateDiffImagePositionInputCgBuilder height(Consumer<CgInputFieldBuilder> options) {
        return $_field("height", options);
    }
}

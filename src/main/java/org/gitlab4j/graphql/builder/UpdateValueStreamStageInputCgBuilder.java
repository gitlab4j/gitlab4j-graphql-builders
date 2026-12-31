package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes to update value stream stage.
 */
public class UpdateValueStreamStageInputCgBuilder extends CgInputBuilder<UpdateValueStreamStageInputCgBuilder> {

    public UpdateValueStreamStageInputCgBuilder() {
        super("UpdateValueStreamStageInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public UpdateValueStreamStageInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("custom");
        $_field("endEventIdentifier");
        $_field("endEventLabelId");
        $_field("hidden");
        $_field("startEventIdentifier");
        $_field("startEventLabelId");
        $_field("id");
        return this;
    }

    /**
     * Name of the stage.
     */
    public UpdateValueStreamStageInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the stage.
     */
    public UpdateValueStreamStageInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * Whether the stage is customized. If false, it assigns a built-in default stage by name.
     */
    public UpdateValueStreamStageInputCgBuilder custom() {
        return $_field("custom");
    }

    /**
     * Whether the stage is customized. If false, it assigns a built-in default stage by name.
     */
    public UpdateValueStreamStageInputCgBuilder custom(Consumer<CgInputFieldBuilder> options) {
        return $_field("custom", options);
    }

    /**
     * End event identifier.
     */
    public UpdateValueStreamStageInputCgBuilder endEventIdentifier() {
        return $_field("endEventIdentifier");
    }

    /**
     * End event identifier.
     */
    public UpdateValueStreamStageInputCgBuilder endEventIdentifier(Consumer<CgInputFieldBuilder> options) {
        return $_field("endEventIdentifier", options);
    }

    /**
     * Label ID associated with the end event identifier.
     */
    public UpdateValueStreamStageInputCgBuilder endEventLabelId() {
        return $_field("endEventLabelId");
    }

    /**
     * Label ID associated with the end event identifier.
     */
    public UpdateValueStreamStageInputCgBuilder endEventLabelId(Consumer<CgInputFieldBuilder> options) {
        return $_field("endEventLabelId", options);
    }

    /**
     * Whether the stage is hidden.
     */
    public UpdateValueStreamStageInputCgBuilder hidden() {
        return $_field("hidden");
    }

    /**
     * Whether the stage is hidden.
     */
    public UpdateValueStreamStageInputCgBuilder hidden(Consumer<CgInputFieldBuilder> options) {
        return $_field("hidden", options);
    }

    /**
     * Start event identifier.
     */
    public UpdateValueStreamStageInputCgBuilder startEventIdentifier() {
        return $_field("startEventIdentifier");
    }

    /**
     * Start event identifier.
     */
    public UpdateValueStreamStageInputCgBuilder startEventIdentifier(Consumer<CgInputFieldBuilder> options) {
        return $_field("startEventIdentifier", options);
    }

    /**
     * Label ID associated with the start event identifier.
     */
    public UpdateValueStreamStageInputCgBuilder startEventLabelId() {
        return $_field("startEventLabelId");
    }

    /**
     * Label ID associated with the start event identifier.
     */
    public UpdateValueStreamStageInputCgBuilder startEventLabelId(Consumer<CgInputFieldBuilder> options) {
        return $_field("startEventLabelId", options);
    }

    /**
     * ID of the stage to be updated.
     */
    public UpdateValueStreamStageInputCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the stage to be updated.
     */
    public UpdateValueStreamStageInputCgBuilder id(Consumer<CgInputFieldBuilder> options) {
        return $_field("id", options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes to create value stream stage.
 */
public class CreateValueStreamStageInputCgBuilder extends CgInputBuilder<CreateValueStreamStageInputCgBuilder> {

    public CreateValueStreamStageInputCgBuilder() {
        super("CreateValueStreamStageInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CreateValueStreamStageInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("custom");
        $_field("endEventIdentifier");
        $_field("endEventLabelId");
        $_field("hidden");
        $_field("startEventIdentifier");
        $_field("startEventLabelId");
        return this;
    }

    /**
     * Name of the stage.
     */
    public CreateValueStreamStageInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the stage.
     */
    public CreateValueStreamStageInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * Whether the stage is customized. If false, it assigns a built-in default stage by name.
     */
    public CreateValueStreamStageInputCgBuilder custom() {
        return $_field("custom");
    }

    /**
     * Whether the stage is customized. If false, it assigns a built-in default stage by name.
     */
    public CreateValueStreamStageInputCgBuilder custom(Consumer<CgInputFieldBuilder> options) {
        return $_field("custom", options);
    }

    /**
     * End event identifier.
     */
    public CreateValueStreamStageInputCgBuilder endEventIdentifier() {
        return $_field("endEventIdentifier");
    }

    /**
     * End event identifier.
     */
    public CreateValueStreamStageInputCgBuilder endEventIdentifier(Consumer<CgInputFieldBuilder> options) {
        return $_field("endEventIdentifier", options);
    }

    /**
     * Label ID associated with the end event identifier.
     */
    public CreateValueStreamStageInputCgBuilder endEventLabelId() {
        return $_field("endEventLabelId");
    }

    /**
     * Label ID associated with the end event identifier.
     */
    public CreateValueStreamStageInputCgBuilder endEventLabelId(Consumer<CgInputFieldBuilder> options) {
        return $_field("endEventLabelId", options);
    }

    /**
     * Whether the stage is hidden.
     */
    public CreateValueStreamStageInputCgBuilder hidden() {
        return $_field("hidden");
    }

    /**
     * Whether the stage is hidden.
     */
    public CreateValueStreamStageInputCgBuilder hidden(Consumer<CgInputFieldBuilder> options) {
        return $_field("hidden", options);
    }

    /**
     * Start event identifier.
     */
    public CreateValueStreamStageInputCgBuilder startEventIdentifier() {
        return $_field("startEventIdentifier");
    }

    /**
     * Start event identifier.
     */
    public CreateValueStreamStageInputCgBuilder startEventIdentifier(Consumer<CgInputFieldBuilder> options) {
        return $_field("startEventIdentifier", options);
    }

    /**
     * Label ID associated with the start event identifier.
     */
    public CreateValueStreamStageInputCgBuilder startEventLabelId() {
        return $_field("startEventLabelId");
    }

    /**
     * Label ID associated with the start event identifier.
     */
    public CreateValueStreamStageInputCgBuilder startEventLabelId(Consumer<CgInputFieldBuilder> options) {
        return $_field("startEventLabelId", options);
    }
}

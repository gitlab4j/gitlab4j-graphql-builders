package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for the pipeline schedule variable.
 */
public class PipelineScheduleVariableInputCgBuilder extends CgInputBuilder<PipelineScheduleVariableInputCgBuilder> {

    public PipelineScheduleVariableInputCgBuilder() {
        super("PipelineScheduleVariableInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public PipelineScheduleVariableInputCgBuilder $_addAllFields() {
        $_field("id");
        $_field("key");
        $_field("value");
        $_field("variableType");
        $_field("destroy");
        return this;
    }

    /**
     * ID of the variable to mutate.
     */
    public PipelineScheduleVariableInputCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the variable to mutate.
     */
    public PipelineScheduleVariableInputCgBuilder id(Consumer<CgInputFieldBuilder> options) {
        return $_field("id", options);
    }

    /**
     * Name of the variable.
     */
    public PipelineScheduleVariableInputCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the variable.
     */
    public PipelineScheduleVariableInputCgBuilder key(Consumer<CgInputFieldBuilder> options) {
        return $_field("key", options);
    }

    /**
     * Value of the variable.
     */
    public PipelineScheduleVariableInputCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the variable.
     */
    public PipelineScheduleVariableInputCgBuilder value(Consumer<CgInputFieldBuilder> options) {
        return $_field("value", options);
    }

    /**
     * Type of the variable.
     */
    public PipelineScheduleVariableInputCgBuilder variableType() {
        return $_field("variableType");
    }

    /**
     * Type of the variable.
     */
    public PipelineScheduleVariableInputCgBuilder variableType(Consumer<CgInputFieldBuilder> options) {
        return $_field("variableType", options);
    }

    /**
     * Boolean option to destroy the variable.
     */
    public PipelineScheduleVariableInputCgBuilder destroy() {
        return $_field("destroy");
    }

    /**
     * Boolean option to destroy the variable.
     */
    public PipelineScheduleVariableInputCgBuilder destroy(Consumer<CgInputFieldBuilder> options) {
        return $_field("destroy", options);
    }
}

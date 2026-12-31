package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for defining an input.
 */
public class CiInputsInputCgBuilder extends CgInputBuilder<CiInputsInputCgBuilder> {

    public CiInputsInputCgBuilder() {
        super("CiInputsInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CiInputsInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("value");
        $_field("destroy");
        return this;
    }

    /**
     * Name of the input.
     */
    public CiInputsInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the input.
     */
    public CiInputsInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * Value of the input.
     */
    public CiInputsInputCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the input.
     */
    public CiInputsInputCgBuilder value(Consumer<CgInputFieldBuilder> options) {
        return $_field("value", options);
    }

    /**
     * Set to `true` to delete the input.
     */
    public CiInputsInputCgBuilder destroy() {
        return $_field("destroy");
    }

    /**
     * Set to `true` to delete the input.
     */
    public CiInputsInputCgBuilder destroy(Consumer<CgInputFieldBuilder> options) {
        return $_field("destroy", options);
    }
}

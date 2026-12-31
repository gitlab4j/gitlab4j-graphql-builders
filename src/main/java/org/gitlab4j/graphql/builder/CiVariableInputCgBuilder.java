package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for defining a CI/CD variable.
 */
public class CiVariableInputCgBuilder extends CgInputBuilder<CiVariableInputCgBuilder> {

    public CiVariableInputCgBuilder() {
        super("CiVariableInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CiVariableInputCgBuilder $_addAllFields() {
        $_field("key");
        $_field("value");
        $_field("variableType");
        return this;
    }

    /**
     * Name of the variable.
     */
    public CiVariableInputCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the variable.
     */
    public CiVariableInputCgBuilder key(Consumer<CgInputFieldBuilder> options) {
        return $_field("key", options);
    }

    /**
     * Value of the variable.
     */
    public CiVariableInputCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the variable.
     */
    public CiVariableInputCgBuilder value(Consumer<CgInputFieldBuilder> options) {
        return $_field("value", options);
    }

    /**
     * Type of variable.
     */
    public CiVariableInputCgBuilder variableType() {
        return $_field("variableType");
    }

    /**
     * Type of variable.
     */
    public CiVariableInputCgBuilder variableType(Consumer<CgInputFieldBuilder> options) {
        return $_field("variableType", options);
    }
}

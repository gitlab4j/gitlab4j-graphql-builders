package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for defining a variable to be injected in a workspace.
 */
public class WorkspaceVariableInputCgBuilder extends CgInputBuilder<WorkspaceVariableInputCgBuilder> {

    public WorkspaceVariableInputCgBuilder() {
        super("WorkspaceVariableInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkspaceVariableInputCgBuilder $_addAllFields() {
        $_field("key");
        $_field("type");
        $_field("value");
        $_field("variableType");
        return this;
    }

    /**
     * Name of the workspace variable.
     */
    public WorkspaceVariableInputCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the workspace variable.
     */
    public WorkspaceVariableInputCgBuilder key(Consumer<CgInputFieldBuilder> options) {
        return $_field("key", options);
    }

    /**
     * Type of the variable to be injected in a workspace. Deprecated in GitLab 17.9: Use `variableType` instead.
     *
     * @deprecated Use `variableType` instead. Deprecated in GitLab 17.9.
     */
    @Deprecated
    public WorkspaceVariableInputCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the variable to be injected in a workspace. Deprecated in GitLab 17.9: Use `variableType` instead.
     *
     * @deprecated Use `variableType` instead. Deprecated in GitLab 17.9.
     */
    @Deprecated
    public WorkspaceVariableInputCgBuilder type(Consumer<CgInputFieldBuilder> options) {
        return $_field("type", options);
    }

    /**
     * Value of the variable.
     */
    public WorkspaceVariableInputCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the variable.
     */
    public WorkspaceVariableInputCgBuilder value(Consumer<CgInputFieldBuilder> options) {
        return $_field("value", options);
    }

    /**
     * Type of the variable to be injected in a workspace.
     */
    public WorkspaceVariableInputCgBuilder variableType() {
        return $_field("variableType");
    }

    /**
     * Type of the variable to be injected in a workspace.
     */
    public WorkspaceVariableInputCgBuilder variableType(Consumer<CgInputFieldBuilder> options) {
        return $_field("variableType", options);
    }
}

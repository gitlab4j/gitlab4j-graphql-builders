package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a remote development workspace variable
 */
public class WorkspaceVariableCgBuilder extends CgTypeBuilder<WorkspaceVariableCgBuilder> {

    public WorkspaceVariableCgBuilder() {
        super("WorkspaceVariable");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkspaceVariableCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("key");
        $_field("updatedAt");
        $_field("value");
        $_field("variableType");
        return this;
    }

    /**
     * Timestamp of when the workspace variable was created.
     */
    public WorkspaceVariableCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the workspace variable was created.
     */
    public WorkspaceVariableCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the workspace variable.
     */
    public WorkspaceVariableCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the workspace variable.
     */
    public WorkspaceVariableCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the workspace variable.
     */
    public WorkspaceVariableCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the workspace variable.
     */
    public WorkspaceVariableCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the workspace variable was updated.
     */
    public WorkspaceVariableCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the workspace variable was updated.
     */
    public WorkspaceVariableCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the workspace variable.
     */
    public WorkspaceVariableCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the workspace variable.
     */
    public WorkspaceVariableCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the workspace variable.
     */
    public WorkspaceVariableCgBuilder variableType() {
        return $_field("variableType");
    }

    /**
     * Type of the workspace variable.
     */
    public WorkspaceVariableCgBuilder variableType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("variableType", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Negated filter arguments for Duo Agent Platform session artifacts.
 */
public class DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder extends CgInputBuilder<DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder> {

    public DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder() {
        super("DuoWorkflowSessionArtifactNegatedFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder $_addAllFields() {
        $_field("workflowDefinition");
        $_field("projectPath");
        $_field("triggeredByUserId");
        return this;
    }

    /**
     * Exclude session artifacts with the workflow definition.
     */
    public DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder workflowDefinition() {
        return $_field("workflowDefinition");
    }

    /**
     * Exclude session artifacts with the workflow definition.
     */
    public DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder workflowDefinition(Consumer<CgInputFieldBuilder> options) {
        return $_field("workflowDefinition", options);
    }

    /**
     * Exclude session artifacts belonging to the project full path.
     */
    public DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder projectPath() {
        return $_field("projectPath");
    }

    /**
     * Exclude session artifacts belonging to the project full path.
     */
    public DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder projectPath(Consumer<CgInputFieldBuilder> options) {
        return $_field("projectPath", options);
    }

    /**
     * Exclude session artifacts triggered by the user with the given global ID.
     */
    public DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder triggeredByUserId() {
        return $_field("triggeredByUserId");
    }

    /**
     * Exclude session artifacts triggered by the user with the given global ID.
     */
    public DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder triggeredByUserId(Consumer<CgInputFieldBuilder> options) {
        return $_field("triggeredByUserId", options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for recording a work item decision as resolved at creation.
 */
public class WorkItemDecisionResolutionInputCgBuilder extends CgInputBuilder<WorkItemDecisionResolutionInputCgBuilder> {

    public WorkItemDecisionResolutionInputCgBuilder() {
        super("WorkItemDecisionResolutionInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemDecisionResolutionInputCgBuilder $_addAllFields() {
        $_field("decision");
        $_field("rationale");
        $_field("resolvedById");
        return this;
    }

    /**
     * Decision that was made, recorded as the selected option of the work item decision.
     */
    public WorkItemDecisionResolutionInputCgBuilder decision() {
        return $_field("decision");
    }

    /**
     * Decision that was made, recorded as the selected option of the work item decision.
     */
    public WorkItemDecisionResolutionInputCgBuilder decision(Consumer<CgInputFieldBuilder> options) {
        return $_field("decision", options);
    }

    /**
     * Reasoning behind the decision.
     */
    public WorkItemDecisionResolutionInputCgBuilder rationale() {
        return $_field("rationale");
    }

    /**
     * Reasoning behind the decision.
     */
    public WorkItemDecisionResolutionInputCgBuilder rationale(Consumer<CgInputFieldBuilder> options) {
        return $_field("rationale", options);
    }

    /**
     * Global ID of the user who resolved the decision. Defaults to the current user.
     */
    public WorkItemDecisionResolutionInputCgBuilder resolvedById() {
        return $_field("resolvedById");
    }

    /**
     * Global ID of the user who resolved the decision. Defaults to the current user.
     */
    public WorkItemDecisionResolutionInputCgBuilder resolvedById(Consumer<CgInputFieldBuilder> options) {
        return $_field("resolvedById", options);
    }
}

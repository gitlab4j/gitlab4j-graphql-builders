package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Negated filter arguments for AI governance sessions.
 */
public class AiGovernanceSessionNegatedFilterInputCgBuilder extends CgInputBuilder<AiGovernanceSessionNegatedFilterInputCgBuilder> {

    public AiGovernanceSessionNegatedFilterInputCgBuilder() {
        super("AiGovernanceSessionNegatedFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiGovernanceSessionNegatedFilterInputCgBuilder $_addAllFields() {
        $_field("flowType");
        $_field("projectPath");
        $_field("triggeredByUserId");
        return this;
    }

    /**
     * Exclude sessions with the flow type.
     */
    public AiGovernanceSessionNegatedFilterInputCgBuilder flowType() {
        return $_field("flowType");
    }

    /**
     * Exclude sessions with the flow type.
     */
    public AiGovernanceSessionNegatedFilterInputCgBuilder flowType(Consumer<CgInputFieldBuilder> options) {
        return $_field("flowType", options);
    }

    /**
     * Exclude sessions belonging to the project full path.
     */
    public AiGovernanceSessionNegatedFilterInputCgBuilder projectPath() {
        return $_field("projectPath");
    }

    /**
     * Exclude sessions belonging to the project full path.
     */
    public AiGovernanceSessionNegatedFilterInputCgBuilder projectPath(Consumer<CgInputFieldBuilder> options) {
        return $_field("projectPath", options);
    }

    /**
     * Exclude sessions triggered by the user with the given global ID.
     */
    public AiGovernanceSessionNegatedFilterInputCgBuilder triggeredByUserId() {
        return $_field("triggeredByUserId");
    }

    /**
     * Exclude sessions triggered by the user with the given global ID.
     */
    public AiGovernanceSessionNegatedFilterInputCgBuilder triggeredByUserId(Consumer<CgInputFieldBuilder> options) {
        return $_field("triggeredByUserId", options);
    }
}

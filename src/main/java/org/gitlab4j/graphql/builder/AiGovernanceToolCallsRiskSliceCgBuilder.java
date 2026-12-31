package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Number of AI agent tool calls at one risk level.
 */
public class AiGovernanceToolCallsRiskSliceCgBuilder extends CgTypeBuilder<AiGovernanceToolCallsRiskSliceCgBuilder> {

    public AiGovernanceToolCallsRiskSliceCgBuilder() {
        super("AiGovernanceToolCallsRiskSlice");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiGovernanceToolCallsRiskSliceCgBuilder $_addAllFields() {
        $_field("count");
        $_field("risk");
        return this;
    }

    /**
     * Number of tool invocations at the risk level in the selected timeframe.
     */
    public AiGovernanceToolCallsRiskSliceCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of tool invocations at the risk level in the selected timeframe.
     */
    public AiGovernanceToolCallsRiskSliceCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Risk level of the tools.
     */
    public AiGovernanceToolCallsRiskSliceCgBuilder risk() {
        return $_field("risk");
    }

    /**
     * Risk level of the tools.
     */
    public AiGovernanceToolCallsRiskSliceCgBuilder risk(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("risk", new CgFieldBuilder.WithoutArgs(), options);
    }
}

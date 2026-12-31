package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * AI agent tool calls grouped by risk level.
 */
public class AiGovernanceToolCallsByRiskCgBuilder extends CgTypeBuilder<AiGovernanceToolCallsByRiskCgBuilder> {

    public AiGovernanceToolCallsByRiskCgBuilder() {
        super("AiGovernanceToolCallsByRisk");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiGovernanceToolCallsByRiskCgBuilder $_addAllFields() {
        $_field("approximate");
        $_field("total");
        return this;
    }

    /**
     * Whether the counts leave out some tools because the namespace used more distinct tools than are read.
     */
    public AiGovernanceToolCallsByRiskCgBuilder approximate() {
        return $_field("approximate");
    }

    /**
     * Whether the counts leave out some tools because the namespace used more distinct tools than are read.
     */
    public AiGovernanceToolCallsByRiskCgBuilder approximate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approximate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tool calls per risk level, in the order READ, WRITE, DESTROY, UNCLASSIFIED. Risk levels with no calls have a count of zero.
     */
    public AiGovernanceToolCallsByRiskCgBuilder slices(Consumer<AiGovernanceToolCallsRiskSliceCgBuilder> selection) {
        return $_field("slices", new AiGovernanceToolCallsRiskSliceCgBuilder(), selection);
    }

    /**
     * Tool calls per risk level, in the order READ, WRITE, DESTROY, UNCLASSIFIED. Risk levels with no calls have a count of zero.
     */
    public AiGovernanceToolCallsByRiskCgBuilder slices(AiGovernanceToolCallsRiskSliceCgBuilder selection) {
        return $_field("slices", selection);
    }

    /**
     * Tool calls per risk level, in the order READ, WRITE, DESTROY, UNCLASSIFIED. Risk levels with no calls have a count of zero.
     */
    public AiGovernanceToolCallsByRiskCgBuilder slices(Consumer<AiGovernanceToolCallsRiskSliceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slices", new AiGovernanceToolCallsRiskSliceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tool calls per risk level, in the order READ, WRITE, DESTROY, UNCLASSIFIED. Risk levels with no calls have a count of zero.
     */
    public AiGovernanceToolCallsByRiskCgBuilder slices(AiGovernanceToolCallsRiskSliceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slices", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of tool invocations in the selected timeframe.
     */
    public AiGovernanceToolCallsByRiskCgBuilder total() {
        return $_field("total");
    }

    /**
     * Total number of tool invocations in the selected timeframe.
     */
    public AiGovernanceToolCallsByRiskCgBuilder total(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("total", new CgFieldBuilder.WithoutArgs(), options);
    }
}

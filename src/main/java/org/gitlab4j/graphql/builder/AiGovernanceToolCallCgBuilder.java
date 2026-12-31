package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * AI agent tool usage aggregated for the AI governance dashboard.
 */
public class AiGovernanceToolCallCgBuilder extends CgTypeBuilder<AiGovernanceToolCallCgBuilder> {

    public AiGovernanceToolCallCgBuilder() {
        super("AiGovernanceToolCall");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiGovernanceToolCallCgBuilder $_addAllFields() {
        $_field("actionType");
        $_field("count");
        $_field("title");
        $_field("toolName");
        return this;
    }

    /**
     * Action type of the tool. Null when it is not known.
     */
    public AiGovernanceToolCallCgBuilder actionType() {
        return $_field("actionType");
    }

    /**
     * Action type of the tool. Null when it is not known.
     */
    public AiGovernanceToolCallCgBuilder actionType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actionType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of tool invocations in the selected timeframe.
     */
    public AiGovernanceToolCallCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of tool invocations in the selected timeframe.
     */
    public AiGovernanceToolCallCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name of the tool, as shown on the Tool management tab. Same as `toolName` when no rule governs the tool.
     */
    public AiGovernanceToolCallCgBuilder title() {
        return $_field("title");
    }

    /**
     * Display name of the tool, as shown on the Tool management tab. Same as `toolName` when no rule governs the tool.
     */
    public AiGovernanceToolCallCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the tool rule that governs the tool, or the name recorded in the audit event when no rule governs it.
     */
    public AiGovernanceToolCallCgBuilder toolName() {
        return $_field("toolName");
    }

    /**
     * Name of the tool rule that governs the tool, or the name recorded in the audit event when no rule governs it.
     */
    public AiGovernanceToolCallCgBuilder toolName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolName", new CgFieldBuilder.WithoutArgs(), options);
    }
}

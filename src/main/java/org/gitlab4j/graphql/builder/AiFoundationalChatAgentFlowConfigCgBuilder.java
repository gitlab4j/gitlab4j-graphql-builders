package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Flow versioning parameters for a foundational chat agent.
 */
public class AiFoundationalChatAgentFlowConfigCgBuilder extends CgTypeBuilder<AiFoundationalChatAgentFlowConfigCgBuilder> {

    public AiFoundationalChatAgentFlowConfigCgBuilder() {
        super("AiFoundationalChatAgentFlowConfig");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiFoundationalChatAgentFlowConfigCgBuilder $_addAllFields() {
        $_field("flowConfigId");
        $_field("flowConfigSchemaVersion");
        $_field("flowVersion");
        return this;
    }

    /**
     * Flow config ID sent to the Duo Workflow Service.
     */
    public AiFoundationalChatAgentFlowConfigCgBuilder flowConfigId() {
        return $_field("flowConfigId");
    }

    /**
     * Flow config ID sent to the Duo Workflow Service.
     */
    public AiFoundationalChatAgentFlowConfigCgBuilder flowConfigId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowConfigId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow config schema version sent to the Duo Workflow Service.
     */
    public AiFoundationalChatAgentFlowConfigCgBuilder flowConfigSchemaVersion() {
        return $_field("flowConfigSchemaVersion");
    }

    /**
     * Flow config schema version sent to the Duo Workflow Service.
     */
    public AiFoundationalChatAgentFlowConfigCgBuilder flowConfigSchemaVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowConfigSchemaVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow version sent to the Duo Workflow Service.
     */
    public AiFoundationalChatAgentFlowConfigCgBuilder flowVersion() {
        return $_field("flowVersion");
    }

    /**
     * Flow version sent to the Duo Workflow Service.
     */
    public AiFoundationalChatAgentFlowConfigCgBuilder flowVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowVersion", new CgFieldBuilder.WithoutArgs(), options);
    }
}

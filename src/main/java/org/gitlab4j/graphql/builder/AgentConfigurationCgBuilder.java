package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Configuration details for an Agent
 */
public class AgentConfigurationCgBuilder extends CgTypeBuilder<AgentConfigurationCgBuilder> {

    public AgentConfigurationCgBuilder() {
        super("AgentConfiguration");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AgentConfigurationCgBuilder $_addAllFields() {
        $_field("agentName");
        return this;
    }

    /**
     * Name of the agent.
     */
    public AgentConfigurationCgBuilder agentName() {
        return $_field("agentName");
    }

    /**
     * Name of the agent.
     */
    public AgentConfigurationCgBuilder agentName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentName", new CgFieldBuilder.WithoutArgs(), options);
    }
}

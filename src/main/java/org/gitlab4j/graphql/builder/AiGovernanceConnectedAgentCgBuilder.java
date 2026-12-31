package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Registered external agents of one type, with their session activity.
 */
public class AiGovernanceConnectedAgentCgBuilder extends CgTypeBuilder<AiGovernanceConnectedAgentCgBuilder> {

    public AiGovernanceConnectedAgentCgBuilder() {
        super("AiGovernanceConnectedAgent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiGovernanceConnectedAgentCgBuilder $_addAllFields() {
        $_field("activeCount");
        $_field("agentType");
        $_field("identityCount");
        $_field("lastSessionAt");
        $_field("revokedCount");
        $_field("sessionCount");
        $_field("userCount");
        return this;
    }

    /**
     * Registered machines whose identity has not been revoked.
     */
    public AiGovernanceConnectedAgentCgBuilder activeCount() {
        return $_field("activeCount");
    }

    /**
     * Registered machines whose identity has not been revoked.
     */
    public AiGovernanceConnectedAgentCgBuilder activeCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("activeCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * External agent type, for example `claude-code`.
     */
    public AiGovernanceConnectedAgentCgBuilder agentType() {
        return $_field("agentType");
    }

    /**
     * External agent type, for example `claude-code`.
     */
    public AiGovernanceConnectedAgentCgBuilder agentType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Registered machines of the agent type, revoked ones included.
     */
    public AiGovernanceConnectedAgentCgBuilder identityCount() {
        return $_field("identityCount");
    }

    /**
     * Registered machines of the agent type, revoked ones included.
     */
    public AiGovernanceConnectedAgentCgBuilder identityCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identityCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When a machine of the agent type last opened a session, across all time.
     */
    public AiGovernanceConnectedAgentCgBuilder lastSessionAt() {
        return $_field("lastSessionAt");
    }

    /**
     * When a machine of the agent type last opened a session, across all time.
     */
    public AiGovernanceConnectedAgentCgBuilder lastSessionAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastSessionAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Registered machines whose identity was revoked.
     */
    public AiGovernanceConnectedAgentCgBuilder revokedCount() {
        return $_field("revokedCount");
    }

    /**
     * Registered machines whose identity was revoked.
     */
    public AiGovernanceConnectedAgentCgBuilder revokedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("revokedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sessions opened by these machines in the selected timeframe.
     */
    public AiGovernanceConnectedAgentCgBuilder sessionCount() {
        return $_field("sessionCount");
    }

    /**
     * Sessions opened by these machines in the selected timeframe.
     */
    public AiGovernanceConnectedAgentCgBuilder sessionCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessionCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Distinct users with a registered machine of the agent type.
     */
    public AiGovernanceConnectedAgentCgBuilder userCount() {
        return $_field("userCount");
    }

    /**
     * Distinct users with a registered machine of the agent type.
     */
    public AiGovernanceConnectedAgentCgBuilder userCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

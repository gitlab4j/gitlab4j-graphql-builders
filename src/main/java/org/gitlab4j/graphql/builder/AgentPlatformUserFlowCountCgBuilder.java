package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Agent platform flow counts aggergated per user
 */
public class AgentPlatformUserFlowCountCgBuilder extends CgTypeBuilder<AgentPlatformUserFlowCountCgBuilder> {

    public AgentPlatformUserFlowCountCgBuilder() {
        super("AgentPlatformUserFlowCount");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AgentPlatformUserFlowCountCgBuilder $_addAllFields() {
        $_field("flowType");
        $_field("sessionsCount");
        return this;
    }

    /**
     * Type of the flow.
     */
    public AgentPlatformUserFlowCountCgBuilder flowType() {
        return $_field("flowType");
    }

    /**
     * Type of the flow.
     */
    public AgentPlatformUserFlowCountCgBuilder flowType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of flow sessions.
     */
    public AgentPlatformUserFlowCountCgBuilder sessionsCount() {
        return $_field("sessionsCount");
    }

    /**
     * Total number of flow sessions.
     */
    public AgentPlatformUserFlowCountCgBuilder sessionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sessionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who triggered the flow.
     */
    public AgentPlatformUserFlowCountCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who triggered the flow.
     */
    public AgentPlatformUserFlowCountCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User who triggered the flow.
     */
    public AgentPlatformUserFlowCountCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who triggered the flow.
     */
    public AgentPlatformUserFlowCountCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

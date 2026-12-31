package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AgentPlatformUserFlowCountEdgeCgBuilder extends CgTypeBuilder<AgentPlatformUserFlowCountEdgeCgBuilder> {

    public AgentPlatformUserFlowCountEdgeCgBuilder() {
        super("AgentPlatformUserFlowCountEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AgentPlatformUserFlowCountEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AgentPlatformUserFlowCountEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AgentPlatformUserFlowCountEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AgentPlatformUserFlowCountEdgeCgBuilder node(Consumer<AgentPlatformUserFlowCountCgBuilder> selection) {
        return $_field("node", new AgentPlatformUserFlowCountCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AgentPlatformUserFlowCountEdgeCgBuilder node(AgentPlatformUserFlowCountCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AgentPlatformUserFlowCountEdgeCgBuilder node(Consumer<AgentPlatformUserFlowCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AgentPlatformUserFlowCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AgentPlatformUserFlowCountEdgeCgBuilder node(AgentPlatformUserFlowCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

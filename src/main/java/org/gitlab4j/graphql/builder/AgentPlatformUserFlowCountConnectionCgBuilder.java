package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AgentPlatformUserFlowCount.
 */
public class AgentPlatformUserFlowCountConnectionCgBuilder extends CgTypeBuilder<AgentPlatformUserFlowCountConnectionCgBuilder> {

    public AgentPlatformUserFlowCountConnectionCgBuilder() {
        super("AgentPlatformUserFlowCountConnection");
    }

    /**
     * A list of edges.
     */
    public AgentPlatformUserFlowCountConnectionCgBuilder edges(Consumer<AgentPlatformUserFlowCountEdgeCgBuilder> selection) {
        return $_field("edges", new AgentPlatformUserFlowCountEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AgentPlatformUserFlowCountConnectionCgBuilder edges(AgentPlatformUserFlowCountEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AgentPlatformUserFlowCountConnectionCgBuilder edges(Consumer<AgentPlatformUserFlowCountEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AgentPlatformUserFlowCountEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AgentPlatformUserFlowCountConnectionCgBuilder edges(AgentPlatformUserFlowCountEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AgentPlatformUserFlowCountConnectionCgBuilder nodes(Consumer<AgentPlatformUserFlowCountCgBuilder> selection) {
        return $_field("nodes", new AgentPlatformUserFlowCountCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AgentPlatformUserFlowCountConnectionCgBuilder nodes(AgentPlatformUserFlowCountCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AgentPlatformUserFlowCountConnectionCgBuilder nodes(Consumer<AgentPlatformUserFlowCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AgentPlatformUserFlowCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AgentPlatformUserFlowCountConnectionCgBuilder nodes(AgentPlatformUserFlowCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AgentPlatformUserFlowCountConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AgentPlatformUserFlowCountConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AgentPlatformUserFlowCountConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AgentPlatformUserFlowCountConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

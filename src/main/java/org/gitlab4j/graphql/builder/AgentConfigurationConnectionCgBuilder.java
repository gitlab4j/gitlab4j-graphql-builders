package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AgentConfiguration.
 */
public class AgentConfigurationConnectionCgBuilder extends CgTypeBuilder<AgentConfigurationConnectionCgBuilder> {

    public AgentConfigurationConnectionCgBuilder() {
        super("AgentConfigurationConnection");
    }

    /**
     * A list of edges.
     */
    public AgentConfigurationConnectionCgBuilder edges(Consumer<AgentConfigurationEdgeCgBuilder> selection) {
        return $_field("edges", new AgentConfigurationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AgentConfigurationConnectionCgBuilder edges(AgentConfigurationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AgentConfigurationConnectionCgBuilder edges(Consumer<AgentConfigurationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AgentConfigurationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AgentConfigurationConnectionCgBuilder edges(AgentConfigurationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AgentConfigurationConnectionCgBuilder nodes(Consumer<AgentConfigurationCgBuilder> selection) {
        return $_field("nodes", new AgentConfigurationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AgentConfigurationConnectionCgBuilder nodes(AgentConfigurationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AgentConfigurationConnectionCgBuilder nodes(Consumer<AgentConfigurationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AgentConfigurationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AgentConfigurationConnectionCgBuilder nodes(AgentConfigurationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AgentConfigurationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AgentConfigurationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AgentConfigurationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AgentConfigurationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

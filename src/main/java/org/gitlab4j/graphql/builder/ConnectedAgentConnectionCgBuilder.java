package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ConnectedAgent.
 */
public class ConnectedAgentConnectionCgBuilder extends CgTypeBuilder<ConnectedAgentConnectionCgBuilder> {

    public ConnectedAgentConnectionCgBuilder() {
        super("ConnectedAgentConnection");
    }

    /**
     * A list of edges.
     */
    public ConnectedAgentConnectionCgBuilder edges(Consumer<ConnectedAgentEdgeCgBuilder> selection) {
        return $_field("edges", new ConnectedAgentEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ConnectedAgentConnectionCgBuilder edges(ConnectedAgentEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ConnectedAgentConnectionCgBuilder edges(Consumer<ConnectedAgentEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ConnectedAgentEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ConnectedAgentConnectionCgBuilder edges(ConnectedAgentEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ConnectedAgentConnectionCgBuilder nodes(Consumer<ConnectedAgentCgBuilder> selection) {
        return $_field("nodes", new ConnectedAgentCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ConnectedAgentConnectionCgBuilder nodes(ConnectedAgentCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ConnectedAgentConnectionCgBuilder nodes(Consumer<ConnectedAgentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ConnectedAgentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ConnectedAgentConnectionCgBuilder nodes(ConnectedAgentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ConnectedAgentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ConnectedAgentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ConnectedAgentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ConnectedAgentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

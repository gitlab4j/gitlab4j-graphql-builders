package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ClusterAgentAuthorizationCiAccess.
 */
public class ClusterAgentAuthorizationCiAccessConnectionCgBuilder extends CgTypeBuilder<ClusterAgentAuthorizationCiAccessConnectionCgBuilder> {

    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder() {
        super("ClusterAgentAuthorizationCiAccessConnection");
    }

    /**
     * A list of edges.
     */
    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder edges(Consumer<ClusterAgentAuthorizationCiAccessEdgeCgBuilder> selection) {
        return $_field("edges", new ClusterAgentAuthorizationCiAccessEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder edges(ClusterAgentAuthorizationCiAccessEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder edges(Consumer<ClusterAgentAuthorizationCiAccessEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ClusterAgentAuthorizationCiAccessEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder edges(ClusterAgentAuthorizationCiAccessEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder nodes(Consumer<ClusterAgentAuthorizationCiAccessCgBuilder> selection) {
        return $_field("nodes", new ClusterAgentAuthorizationCiAccessCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder nodes(ClusterAgentAuthorizationCiAccessCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder nodes(Consumer<ClusterAgentAuthorizationCiAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ClusterAgentAuthorizationCiAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder nodes(ClusterAgentAuthorizationCiAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentAuthorizationCiAccessConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

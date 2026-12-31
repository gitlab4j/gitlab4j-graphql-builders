package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ClusterAgentAuthorizationUserAccess.
 */
public class ClusterAgentAuthorizationUserAccessConnectionCgBuilder extends CgTypeBuilder<ClusterAgentAuthorizationUserAccessConnectionCgBuilder> {

    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder() {
        super("ClusterAgentAuthorizationUserAccessConnection");
    }

    /**
     * A list of edges.
     */
    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder edges(Consumer<ClusterAgentAuthorizationUserAccessEdgeCgBuilder> selection) {
        return $_field("edges", new ClusterAgentAuthorizationUserAccessEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder edges(ClusterAgentAuthorizationUserAccessEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder edges(Consumer<ClusterAgentAuthorizationUserAccessEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ClusterAgentAuthorizationUserAccessEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder edges(ClusterAgentAuthorizationUserAccessEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder nodes(Consumer<ClusterAgentAuthorizationUserAccessCgBuilder> selection) {
        return $_field("nodes", new ClusterAgentAuthorizationUserAccessCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder nodes(ClusterAgentAuthorizationUserAccessCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder nodes(Consumer<ClusterAgentAuthorizationUserAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ClusterAgentAuthorizationUserAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder nodes(ClusterAgentAuthorizationUserAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentAuthorizationUserAccessConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

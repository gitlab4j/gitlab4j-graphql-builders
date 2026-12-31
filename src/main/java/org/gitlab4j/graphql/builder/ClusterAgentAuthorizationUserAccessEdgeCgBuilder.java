package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ClusterAgentAuthorizationUserAccessEdgeCgBuilder extends CgTypeBuilder<ClusterAgentAuthorizationUserAccessEdgeCgBuilder> {

    public ClusterAgentAuthorizationUserAccessEdgeCgBuilder() {
        super("ClusterAgentAuthorizationUserAccessEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ClusterAgentAuthorizationUserAccessEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ClusterAgentAuthorizationUserAccessEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ClusterAgentAuthorizationUserAccessEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentAuthorizationUserAccessEdgeCgBuilder node(Consumer<ClusterAgentAuthorizationUserAccessCgBuilder> selection) {
        return $_field("node", new ClusterAgentAuthorizationUserAccessCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentAuthorizationUserAccessEdgeCgBuilder node(ClusterAgentAuthorizationUserAccessCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentAuthorizationUserAccessEdgeCgBuilder node(Consumer<ClusterAgentAuthorizationUserAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ClusterAgentAuthorizationUserAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentAuthorizationUserAccessEdgeCgBuilder node(ClusterAgentAuthorizationUserAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

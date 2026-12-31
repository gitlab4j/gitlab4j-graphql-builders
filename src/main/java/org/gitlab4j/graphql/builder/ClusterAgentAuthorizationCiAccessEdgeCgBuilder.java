package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ClusterAgentAuthorizationCiAccessEdgeCgBuilder extends CgTypeBuilder<ClusterAgentAuthorizationCiAccessEdgeCgBuilder> {

    public ClusterAgentAuthorizationCiAccessEdgeCgBuilder() {
        super("ClusterAgentAuthorizationCiAccessEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ClusterAgentAuthorizationCiAccessEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ClusterAgentAuthorizationCiAccessEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ClusterAgentAuthorizationCiAccessEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentAuthorizationCiAccessEdgeCgBuilder node(Consumer<ClusterAgentAuthorizationCiAccessCgBuilder> selection) {
        return $_field("node", new ClusterAgentAuthorizationCiAccessCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentAuthorizationCiAccessEdgeCgBuilder node(ClusterAgentAuthorizationCiAccessCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentAuthorizationCiAccessEdgeCgBuilder node(Consumer<ClusterAgentAuthorizationCiAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ClusterAgentAuthorizationCiAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentAuthorizationCiAccessEdgeCgBuilder node(ClusterAgentAuthorizationCiAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

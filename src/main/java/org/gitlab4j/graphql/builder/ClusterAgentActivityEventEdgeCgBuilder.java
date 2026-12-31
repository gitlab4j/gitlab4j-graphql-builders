package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ClusterAgentActivityEventEdgeCgBuilder extends CgTypeBuilder<ClusterAgentActivityEventEdgeCgBuilder> {

    public ClusterAgentActivityEventEdgeCgBuilder() {
        super("ClusterAgentActivityEventEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ClusterAgentActivityEventEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ClusterAgentActivityEventEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ClusterAgentActivityEventEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentActivityEventEdgeCgBuilder node(Consumer<ClusterAgentActivityEventCgBuilder> selection) {
        return $_field("node", new ClusterAgentActivityEventCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentActivityEventEdgeCgBuilder node(ClusterAgentActivityEventCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentActivityEventEdgeCgBuilder node(Consumer<ClusterAgentActivityEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ClusterAgentActivityEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentActivityEventEdgeCgBuilder node(ClusterAgentActivityEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

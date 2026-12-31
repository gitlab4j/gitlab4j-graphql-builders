package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ClusterAgentUrlConfigurationEdgeCgBuilder extends CgTypeBuilder<ClusterAgentUrlConfigurationEdgeCgBuilder> {

    public ClusterAgentUrlConfigurationEdgeCgBuilder() {
        super("ClusterAgentUrlConfigurationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ClusterAgentUrlConfigurationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ClusterAgentUrlConfigurationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ClusterAgentUrlConfigurationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentUrlConfigurationEdgeCgBuilder node(Consumer<ClusterAgentUrlConfigurationCgBuilder> selection) {
        return $_field("node", new ClusterAgentUrlConfigurationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentUrlConfigurationEdgeCgBuilder node(ClusterAgentUrlConfigurationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentUrlConfigurationEdgeCgBuilder node(Consumer<ClusterAgentUrlConfigurationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ClusterAgentUrlConfigurationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ClusterAgentUrlConfigurationEdgeCgBuilder node(ClusterAgentUrlConfigurationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

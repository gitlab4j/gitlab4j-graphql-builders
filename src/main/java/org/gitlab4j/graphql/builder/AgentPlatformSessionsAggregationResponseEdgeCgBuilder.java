package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AgentPlatformSessionsAggregationResponseEdgeCgBuilder extends CgTypeBuilder<AgentPlatformSessionsAggregationResponseEdgeCgBuilder> {

    public AgentPlatformSessionsAggregationResponseEdgeCgBuilder() {
        super("AgentPlatformSessionsAggregationResponseEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AgentPlatformSessionsAggregationResponseEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AgentPlatformSessionsAggregationResponseEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AgentPlatformSessionsAggregationResponseEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AgentPlatformSessionsAggregationResponseEdgeCgBuilder node(Consumer<AgentPlatformSessionsAggregationResponseCgBuilder> selection) {
        return $_field("node", new AgentPlatformSessionsAggregationResponseCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AgentPlatformSessionsAggregationResponseEdgeCgBuilder node(AgentPlatformSessionsAggregationResponseCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AgentPlatformSessionsAggregationResponseEdgeCgBuilder node(Consumer<AgentPlatformSessionsAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AgentPlatformSessionsAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AgentPlatformSessionsAggregationResponseEdgeCgBuilder node(AgentPlatformSessionsAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

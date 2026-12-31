package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AgentPlatformSessionsAggregationResponse.
 */
public class AgentPlatformSessionsAggregationResponseConnectionCgBuilder extends CgTypeBuilder<AgentPlatformSessionsAggregationResponseConnectionCgBuilder> {

    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder() {
        super("AgentPlatformSessionsAggregationResponseConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total number of aggregated rows.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total number of aggregated rows.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder edges(Consumer<AgentPlatformSessionsAggregationResponseEdgeCgBuilder> selection) {
        return $_field("edges", new AgentPlatformSessionsAggregationResponseEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder edges(AgentPlatformSessionsAggregationResponseEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder edges(Consumer<AgentPlatformSessionsAggregationResponseEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AgentPlatformSessionsAggregationResponseEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder edges(AgentPlatformSessionsAggregationResponseEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder nodes(Consumer<AgentPlatformSessionsAggregationResponseCgBuilder> selection) {
        return $_field("nodes", new AgentPlatformSessionsAggregationResponseCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder nodes(AgentPlatformSessionsAggregationResponseCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder nodes(Consumer<AgentPlatformSessionsAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AgentPlatformSessionsAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder nodes(AgentPlatformSessionsAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AgentPlatformSessionsAggregationResponseConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

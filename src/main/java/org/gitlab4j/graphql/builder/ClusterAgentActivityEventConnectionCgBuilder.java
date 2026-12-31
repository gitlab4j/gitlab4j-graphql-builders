package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ClusterAgentActivityEvent.
 */
public class ClusterAgentActivityEventConnectionCgBuilder extends CgTypeBuilder<ClusterAgentActivityEventConnectionCgBuilder> {

    public ClusterAgentActivityEventConnectionCgBuilder() {
        super("ClusterAgentActivityEventConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ClusterAgentActivityEventConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public ClusterAgentActivityEventConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public ClusterAgentActivityEventConnectionCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentActivityEventConnectionCgBuilder edges(Consumer<ClusterAgentActivityEventEdgeCgBuilder> selection) {
        return $_field("edges", new ClusterAgentActivityEventEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentActivityEventConnectionCgBuilder edges(ClusterAgentActivityEventEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentActivityEventConnectionCgBuilder edges(Consumer<ClusterAgentActivityEventEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ClusterAgentActivityEventEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentActivityEventConnectionCgBuilder edges(ClusterAgentActivityEventEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentActivityEventConnectionCgBuilder nodes(Consumer<ClusterAgentActivityEventCgBuilder> selection) {
        return $_field("nodes", new ClusterAgentActivityEventCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentActivityEventConnectionCgBuilder nodes(ClusterAgentActivityEventCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentActivityEventConnectionCgBuilder nodes(Consumer<ClusterAgentActivityEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ClusterAgentActivityEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentActivityEventConnectionCgBuilder nodes(ClusterAgentActivityEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentActivityEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentActivityEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentActivityEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentActivityEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>count</code>. The required ones are always parameters of the method.
     */
    public static class CountArgs extends CgFieldBuilder<CountArgs> {

        public CountArgs $_addAllArgs() {
            $_arg("limit");
            return this;
        }

        /**
         * Limit applied to the count query, returns limit + 1. When not provided, returns the exact count.
         */
        public CountArgs limit() {
            return $_arg("limit");
        }

        /**
         * Limit applied to the count query, returns limit + 1. When not provided, returns the exact count.
         */
        public CountArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }
}

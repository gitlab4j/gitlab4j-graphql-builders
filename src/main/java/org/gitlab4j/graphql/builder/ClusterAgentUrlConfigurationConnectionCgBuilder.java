package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ClusterAgentUrlConfiguration.
 */
public class ClusterAgentUrlConfigurationConnectionCgBuilder extends CgTypeBuilder<ClusterAgentUrlConfigurationConnectionCgBuilder> {

    public ClusterAgentUrlConfigurationConnectionCgBuilder() {
        super("ClusterAgentUrlConfigurationConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder edges(Consumer<ClusterAgentUrlConfigurationEdgeCgBuilder> selection) {
        return $_field("edges", new ClusterAgentUrlConfigurationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder edges(ClusterAgentUrlConfigurationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder edges(Consumer<ClusterAgentUrlConfigurationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ClusterAgentUrlConfigurationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder edges(ClusterAgentUrlConfigurationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder nodes(Consumer<ClusterAgentUrlConfigurationCgBuilder> selection) {
        return $_field("nodes", new ClusterAgentUrlConfigurationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder nodes(ClusterAgentUrlConfigurationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder nodes(Consumer<ClusterAgentUrlConfigurationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ClusterAgentUrlConfigurationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder nodes(ClusterAgentUrlConfigurationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ClusterAgentUrlConfigurationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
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

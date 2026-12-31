package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AlertManagementMetricImageUploadRegistry.
 */
public class AlertManagementMetricImageUploadRegistryConnectionCgBuilder extends CgTypeBuilder<AlertManagementMetricImageUploadRegistryConnectionCgBuilder> {

    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder() {
        super("AlertManagementMetricImageUploadRegistryConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Returns the number of items in the connection up to a limit. If the number is greater than the limit, returns `limit + 1`.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Returns the number of items in the connection up to a limit. If the number is greater than the limit, returns `limit + 1`.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder edges(Consumer<AlertManagementMetricImageUploadRegistryEdgeCgBuilder> selection) {
        return $_field("edges", new AlertManagementMetricImageUploadRegistryEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder edges(AlertManagementMetricImageUploadRegistryEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder edges(Consumer<AlertManagementMetricImageUploadRegistryEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AlertManagementMetricImageUploadRegistryEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder edges(AlertManagementMetricImageUploadRegistryEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder nodes(Consumer<AlertManagementMetricImageUploadRegistryCgBuilder> selection) {
        return $_field("nodes", new AlertManagementMetricImageUploadRegistryCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder nodes(AlertManagementMetricImageUploadRegistryCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder nodes(Consumer<AlertManagementMetricImageUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AlertManagementMetricImageUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder nodes(AlertManagementMetricImageUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementMetricImageUploadRegistryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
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
         * Limit value to be applied to the count query. Default is 1000.
         */
        public CountArgs limit() {
            return $_arg("limit");
        }

        /**
         * Limit value to be applied to the count query. Default is 1000.
         */
        public CountArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }
}

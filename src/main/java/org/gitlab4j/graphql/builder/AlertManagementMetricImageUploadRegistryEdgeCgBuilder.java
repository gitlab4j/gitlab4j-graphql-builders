package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AlertManagementMetricImageUploadRegistryEdgeCgBuilder extends CgTypeBuilder<AlertManagementMetricImageUploadRegistryEdgeCgBuilder> {

    public AlertManagementMetricImageUploadRegistryEdgeCgBuilder() {
        super("AlertManagementMetricImageUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementMetricImageUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AlertManagementMetricImageUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AlertManagementMetricImageUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementMetricImageUploadRegistryEdgeCgBuilder node(Consumer<AlertManagementMetricImageUploadRegistryCgBuilder> selection) {
        return $_field("node", new AlertManagementMetricImageUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementMetricImageUploadRegistryEdgeCgBuilder node(AlertManagementMetricImageUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementMetricImageUploadRegistryEdgeCgBuilder node(Consumer<AlertManagementMetricImageUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AlertManagementMetricImageUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementMetricImageUploadRegistryEdgeCgBuilder node(AlertManagementMetricImageUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

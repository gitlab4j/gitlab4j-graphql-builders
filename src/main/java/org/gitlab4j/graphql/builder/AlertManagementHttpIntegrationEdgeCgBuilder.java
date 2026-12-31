package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AlertManagementHttpIntegrationEdgeCgBuilder extends CgTypeBuilder<AlertManagementHttpIntegrationEdgeCgBuilder> {

    public AlertManagementHttpIntegrationEdgeCgBuilder() {
        super("AlertManagementHttpIntegrationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementHttpIntegrationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AlertManagementHttpIntegrationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AlertManagementHttpIntegrationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementHttpIntegrationEdgeCgBuilder node(Consumer<AlertManagementHttpIntegrationCgBuilder> selection) {
        return $_field("node", new AlertManagementHttpIntegrationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementHttpIntegrationEdgeCgBuilder node(AlertManagementHttpIntegrationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementHttpIntegrationEdgeCgBuilder node(Consumer<AlertManagementHttpIntegrationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AlertManagementHttpIntegrationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementHttpIntegrationEdgeCgBuilder node(AlertManagementHttpIntegrationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

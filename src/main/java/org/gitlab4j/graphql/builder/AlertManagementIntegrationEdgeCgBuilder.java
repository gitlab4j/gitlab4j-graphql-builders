package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AlertManagementIntegrationEdgeCgBuilder extends CgTypeBuilder<AlertManagementIntegrationEdgeCgBuilder> {

    public AlertManagementIntegrationEdgeCgBuilder() {
        super("AlertManagementIntegrationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementIntegrationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AlertManagementIntegrationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AlertManagementIntegrationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementIntegrationEdgeCgBuilder node(Consumer<AlertManagementIntegrationCgBuilder> selection) {
        return $_field("node", new AlertManagementIntegrationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementIntegrationEdgeCgBuilder node(AlertManagementIntegrationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementIntegrationEdgeCgBuilder node(Consumer<AlertManagementIntegrationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AlertManagementIntegrationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementIntegrationEdgeCgBuilder node(AlertManagementIntegrationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

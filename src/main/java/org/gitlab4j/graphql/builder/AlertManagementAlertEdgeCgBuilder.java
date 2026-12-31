package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AlertManagementAlertEdgeCgBuilder extends CgTypeBuilder<AlertManagementAlertEdgeCgBuilder> {

    public AlertManagementAlertEdgeCgBuilder() {
        super("AlertManagementAlertEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementAlertEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AlertManagementAlertEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AlertManagementAlertEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementAlertEdgeCgBuilder node(Consumer<AlertManagementAlertCgBuilder> selection) {
        return $_field("node", new AlertManagementAlertCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementAlertEdgeCgBuilder node(AlertManagementAlertCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementAlertEdgeCgBuilder node(Consumer<AlertManagementAlertCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AlertManagementAlertCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AlertManagementAlertEdgeCgBuilder node(AlertManagementAlertCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

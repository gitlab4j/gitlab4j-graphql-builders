package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AdminDuoAvailabilityNamespaceEdgeCgBuilder extends CgTypeBuilder<AdminDuoAvailabilityNamespaceEdgeCgBuilder> {

    public AdminDuoAvailabilityNamespaceEdgeCgBuilder() {
        super("AdminDuoAvailabilityNamespaceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AdminDuoAvailabilityNamespaceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AdminDuoAvailabilityNamespaceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AdminDuoAvailabilityNamespaceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AdminDuoAvailabilityNamespaceEdgeCgBuilder node(Consumer<AdminDuoAvailabilityNamespaceCgBuilder> selection) {
        return $_field("node", new AdminDuoAvailabilityNamespaceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AdminDuoAvailabilityNamespaceEdgeCgBuilder node(AdminDuoAvailabilityNamespaceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AdminDuoAvailabilityNamespaceEdgeCgBuilder node(Consumer<AdminDuoAvailabilityNamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AdminDuoAvailabilityNamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AdminDuoAvailabilityNamespaceEdgeCgBuilder node(AdminDuoAvailabilityNamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

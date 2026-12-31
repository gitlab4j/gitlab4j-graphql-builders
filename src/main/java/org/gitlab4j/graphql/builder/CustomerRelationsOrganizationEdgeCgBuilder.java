package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CustomerRelationsOrganizationEdgeCgBuilder extends CgTypeBuilder<CustomerRelationsOrganizationEdgeCgBuilder> {

    public CustomerRelationsOrganizationEdgeCgBuilder() {
        super("CustomerRelationsOrganizationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomerRelationsOrganizationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomerRelationsOrganizationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomerRelationsOrganizationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomerRelationsOrganizationEdgeCgBuilder node(Consumer<CustomerRelationsOrganizationCgBuilder> selection) {
        return $_field("node", new CustomerRelationsOrganizationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomerRelationsOrganizationEdgeCgBuilder node(CustomerRelationsOrganizationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomerRelationsOrganizationEdgeCgBuilder node(Consumer<CustomerRelationsOrganizationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CustomerRelationsOrganizationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomerRelationsOrganizationEdgeCgBuilder node(CustomerRelationsOrganizationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

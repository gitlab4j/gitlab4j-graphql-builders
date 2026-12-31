package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CustomerRelationsContactEdgeCgBuilder extends CgTypeBuilder<CustomerRelationsContactEdgeCgBuilder> {

    public CustomerRelationsContactEdgeCgBuilder() {
        super("CustomerRelationsContactEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomerRelationsContactEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomerRelationsContactEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomerRelationsContactEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomerRelationsContactEdgeCgBuilder node(Consumer<CustomerRelationsContactCgBuilder> selection) {
        return $_field("node", new CustomerRelationsContactCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomerRelationsContactEdgeCgBuilder node(CustomerRelationsContactCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomerRelationsContactEdgeCgBuilder node(Consumer<CustomerRelationsContactCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CustomerRelationsContactCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomerRelationsContactEdgeCgBuilder node(CustomerRelationsContactCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

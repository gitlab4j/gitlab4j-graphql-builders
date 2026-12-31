package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class OrbitSchemaPropertyEdgeCgBuilder extends CgTypeBuilder<OrbitSchemaPropertyEdgeCgBuilder> {

    public OrbitSchemaPropertyEdgeCgBuilder() {
        super("OrbitSchemaPropertyEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitSchemaPropertyEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public OrbitSchemaPropertyEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public OrbitSchemaPropertyEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public OrbitSchemaPropertyEdgeCgBuilder node(Consumer<OrbitSchemaPropertyCgBuilder> selection) {
        return $_field("node", new OrbitSchemaPropertyCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public OrbitSchemaPropertyEdgeCgBuilder node(OrbitSchemaPropertyCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public OrbitSchemaPropertyEdgeCgBuilder node(Consumer<OrbitSchemaPropertyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new OrbitSchemaPropertyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public OrbitSchemaPropertyEdgeCgBuilder node(OrbitSchemaPropertyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class OrbitSchemaEdgeEdgeCgBuilder extends CgTypeBuilder<OrbitSchemaEdgeEdgeCgBuilder> {

    public OrbitSchemaEdgeEdgeCgBuilder() {
        super("OrbitSchemaEdgeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitSchemaEdgeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public OrbitSchemaEdgeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public OrbitSchemaEdgeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public OrbitSchemaEdgeEdgeCgBuilder node(Consumer<OrbitSchemaEdgeCgBuilder> selection) {
        return $_field("node", new OrbitSchemaEdgeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public OrbitSchemaEdgeEdgeCgBuilder node(OrbitSchemaEdgeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public OrbitSchemaEdgeEdgeCgBuilder node(Consumer<OrbitSchemaEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new OrbitSchemaEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public OrbitSchemaEdgeEdgeCgBuilder node(OrbitSchemaEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class OrbitSchemaEdgeEndpointEdgeCgBuilder extends CgTypeBuilder<OrbitSchemaEdgeEndpointEdgeCgBuilder> {

    public OrbitSchemaEdgeEndpointEdgeCgBuilder() {
        super("OrbitSchemaEdgeEndpointEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitSchemaEdgeEndpointEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public OrbitSchemaEdgeEndpointEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public OrbitSchemaEdgeEndpointEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public OrbitSchemaEdgeEndpointEdgeCgBuilder node(Consumer<OrbitSchemaEdgeEndpointCgBuilder> selection) {
        return $_field("node", new OrbitSchemaEdgeEndpointCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public OrbitSchemaEdgeEndpointEdgeCgBuilder node(OrbitSchemaEdgeEndpointCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public OrbitSchemaEdgeEndpointEdgeCgBuilder node(Consumer<OrbitSchemaEdgeEndpointCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new OrbitSchemaEdgeEndpointCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public OrbitSchemaEdgeEndpointEdgeCgBuilder node(OrbitSchemaEdgeEndpointCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

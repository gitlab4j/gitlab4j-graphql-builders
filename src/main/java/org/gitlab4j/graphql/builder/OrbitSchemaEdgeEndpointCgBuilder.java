package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Pair of node kinds that an edge kind connects.
 */
public class OrbitSchemaEdgeEndpointCgBuilder extends CgTypeBuilder<OrbitSchemaEdgeEndpointCgBuilder> {

    public OrbitSchemaEdgeEndpointCgBuilder() {
        super("OrbitSchemaEdgeEndpoint");
    }

    /**
     * Node kind at the start of the edge.
     */
    public OrbitSchemaEdgeEndpointCgBuilder source(Consumer<OrbitSchemaNodeCgBuilder> selection) {
        return $_field("source", new OrbitSchemaNodeCgBuilder(), selection);
    }

    /**
     * Node kind at the start of the edge.
     */
    public OrbitSchemaEdgeEndpointCgBuilder source(OrbitSchemaNodeCgBuilder selection) {
        return $_field("source", selection);
    }

    /**
     * Node kind at the start of the edge.
     */
    public OrbitSchemaEdgeEndpointCgBuilder source(Consumer<OrbitSchemaNodeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new OrbitSchemaNodeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Node kind at the start of the edge.
     */
    public OrbitSchemaEdgeEndpointCgBuilder source(OrbitSchemaNodeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Node kind at the end of the edge.
     */
    public OrbitSchemaEdgeEndpointCgBuilder target(Consumer<OrbitSchemaNodeCgBuilder> selection) {
        return $_field("target", new OrbitSchemaNodeCgBuilder(), selection);
    }

    /**
     * Node kind at the end of the edge.
     */
    public OrbitSchemaEdgeEndpointCgBuilder target(OrbitSchemaNodeCgBuilder selection) {
        return $_field("target", selection);
    }

    /**
     * Node kind at the end of the edge.
     */
    public OrbitSchemaEdgeEndpointCgBuilder target(Consumer<OrbitSchemaNodeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("target", new OrbitSchemaNodeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Node kind at the end of the edge.
     */
    public OrbitSchemaEdgeEndpointCgBuilder target(OrbitSchemaNodeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("target", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

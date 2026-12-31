package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for OrbitSchemaEdgeEndpoint.
 */
public class OrbitSchemaEdgeEndpointConnectionCgBuilder extends CgTypeBuilder<OrbitSchemaEdgeEndpointConnectionCgBuilder> {

    public OrbitSchemaEdgeEndpointConnectionCgBuilder() {
        super("OrbitSchemaEdgeEndpointConnection");
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaEdgeEndpointConnectionCgBuilder edges(Consumer<OrbitSchemaEdgeEndpointEdgeCgBuilder> selection) {
        return $_field("edges", new OrbitSchemaEdgeEndpointEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaEdgeEndpointConnectionCgBuilder edges(OrbitSchemaEdgeEndpointEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaEdgeEndpointConnectionCgBuilder edges(Consumer<OrbitSchemaEdgeEndpointEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new OrbitSchemaEdgeEndpointEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaEdgeEndpointConnectionCgBuilder edges(OrbitSchemaEdgeEndpointEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaEdgeEndpointConnectionCgBuilder nodes(Consumer<OrbitSchemaEdgeEndpointCgBuilder> selection) {
        return $_field("nodes", new OrbitSchemaEdgeEndpointCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaEdgeEndpointConnectionCgBuilder nodes(OrbitSchemaEdgeEndpointCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaEdgeEndpointConnectionCgBuilder nodes(Consumer<OrbitSchemaEdgeEndpointCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new OrbitSchemaEdgeEndpointCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaEdgeEndpointConnectionCgBuilder nodes(OrbitSchemaEdgeEndpointCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaEdgeEndpointConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaEdgeEndpointConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaEdgeEndpointConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaEdgeEndpointConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

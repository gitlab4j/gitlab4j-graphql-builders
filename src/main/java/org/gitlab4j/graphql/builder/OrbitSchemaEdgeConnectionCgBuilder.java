package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for OrbitSchemaEdge.
 */
public class OrbitSchemaEdgeConnectionCgBuilder extends CgTypeBuilder<OrbitSchemaEdgeConnectionCgBuilder> {

    public OrbitSchemaEdgeConnectionCgBuilder() {
        super("OrbitSchemaEdgeConnection");
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaEdgeConnectionCgBuilder edges(Consumer<OrbitSchemaEdgeEdgeCgBuilder> selection) {
        return $_field("edges", new OrbitSchemaEdgeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaEdgeConnectionCgBuilder edges(OrbitSchemaEdgeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaEdgeConnectionCgBuilder edges(Consumer<OrbitSchemaEdgeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new OrbitSchemaEdgeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaEdgeConnectionCgBuilder edges(OrbitSchemaEdgeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaEdgeConnectionCgBuilder nodes(Consumer<OrbitSchemaEdgeCgBuilder> selection) {
        return $_field("nodes", new OrbitSchemaEdgeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaEdgeConnectionCgBuilder nodes(OrbitSchemaEdgeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaEdgeConnectionCgBuilder nodes(Consumer<OrbitSchemaEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new OrbitSchemaEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaEdgeConnectionCgBuilder nodes(OrbitSchemaEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaEdgeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaEdgeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaEdgeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaEdgeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

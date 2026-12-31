package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for OrbitSchemaNode.
 */
public class OrbitSchemaNodeConnectionCgBuilder extends CgTypeBuilder<OrbitSchemaNodeConnectionCgBuilder> {

    public OrbitSchemaNodeConnectionCgBuilder() {
        super("OrbitSchemaNodeConnection");
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaNodeConnectionCgBuilder edges(Consumer<OrbitSchemaNodeEdgeCgBuilder> selection) {
        return $_field("edges", new OrbitSchemaNodeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaNodeConnectionCgBuilder edges(OrbitSchemaNodeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaNodeConnectionCgBuilder edges(Consumer<OrbitSchemaNodeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new OrbitSchemaNodeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaNodeConnectionCgBuilder edges(OrbitSchemaNodeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaNodeConnectionCgBuilder nodes(Consumer<OrbitSchemaNodeCgBuilder> selection) {
        return $_field("nodes", new OrbitSchemaNodeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaNodeConnectionCgBuilder nodes(OrbitSchemaNodeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaNodeConnectionCgBuilder nodes(Consumer<OrbitSchemaNodeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new OrbitSchemaNodeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaNodeConnectionCgBuilder nodes(OrbitSchemaNodeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaNodeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaNodeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaNodeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaNodeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

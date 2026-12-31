package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for OrbitSchemaProperty.
 */
public class OrbitSchemaPropertyConnectionCgBuilder extends CgTypeBuilder<OrbitSchemaPropertyConnectionCgBuilder> {

    public OrbitSchemaPropertyConnectionCgBuilder() {
        super("OrbitSchemaPropertyConnection");
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaPropertyConnectionCgBuilder edges(Consumer<OrbitSchemaPropertyEdgeCgBuilder> selection) {
        return $_field("edges", new OrbitSchemaPropertyEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaPropertyConnectionCgBuilder edges(OrbitSchemaPropertyEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaPropertyConnectionCgBuilder edges(Consumer<OrbitSchemaPropertyEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new OrbitSchemaPropertyEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public OrbitSchemaPropertyConnectionCgBuilder edges(OrbitSchemaPropertyEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaPropertyConnectionCgBuilder nodes(Consumer<OrbitSchemaPropertyCgBuilder> selection) {
        return $_field("nodes", new OrbitSchemaPropertyCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaPropertyConnectionCgBuilder nodes(OrbitSchemaPropertyCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaPropertyConnectionCgBuilder nodes(Consumer<OrbitSchemaPropertyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new OrbitSchemaPropertyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public OrbitSchemaPropertyConnectionCgBuilder nodes(OrbitSchemaPropertyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaPropertyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaPropertyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaPropertyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public OrbitSchemaPropertyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

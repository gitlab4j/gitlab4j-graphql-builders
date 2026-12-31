package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiCatalogMcpToolEdgeCgBuilder extends CgTypeBuilder<AiCatalogMcpToolEdgeCgBuilder> {

    public AiCatalogMcpToolEdgeCgBuilder() {
        super("AiCatalogMcpToolEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogMcpToolEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiCatalogMcpToolEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiCatalogMcpToolEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogMcpToolEdgeCgBuilder node(Consumer<AiCatalogMcpToolCgBuilder> selection) {
        return $_field("node", new AiCatalogMcpToolCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogMcpToolEdgeCgBuilder node(AiCatalogMcpToolCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogMcpToolEdgeCgBuilder node(Consumer<AiCatalogMcpToolCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiCatalogMcpToolCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogMcpToolEdgeCgBuilder node(AiCatalogMcpToolCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

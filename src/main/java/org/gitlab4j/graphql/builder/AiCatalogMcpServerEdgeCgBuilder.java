package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiCatalogMcpServerEdgeCgBuilder extends CgTypeBuilder<AiCatalogMcpServerEdgeCgBuilder> {

    public AiCatalogMcpServerEdgeCgBuilder() {
        super("AiCatalogMcpServerEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogMcpServerEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiCatalogMcpServerEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiCatalogMcpServerEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogMcpServerEdgeCgBuilder node(Consumer<AiCatalogMcpServerCgBuilder> selection) {
        return $_field("node", new AiCatalogMcpServerCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogMcpServerEdgeCgBuilder node(AiCatalogMcpServerCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogMcpServerEdgeCgBuilder node(Consumer<AiCatalogMcpServerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiCatalogMcpServerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogMcpServerEdgeCgBuilder node(AiCatalogMcpServerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

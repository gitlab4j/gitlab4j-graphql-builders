package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiCatalogItemVersionEdgeCgBuilder extends CgTypeBuilder<AiCatalogItemVersionEdgeCgBuilder> {

    public AiCatalogItemVersionEdgeCgBuilder() {
        super("AiCatalogItemVersionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogItemVersionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiCatalogItemVersionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiCatalogItemVersionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogItemVersionEdgeCgBuilder node(Consumer<AiCatalogItemVersionCgBuilder> selection) {
        return $_field("node", new AiCatalogItemVersionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogItemVersionEdgeCgBuilder node(AiCatalogItemVersionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogItemVersionEdgeCgBuilder node(Consumer<AiCatalogItemVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiCatalogItemVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogItemVersionEdgeCgBuilder node(AiCatalogItemVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

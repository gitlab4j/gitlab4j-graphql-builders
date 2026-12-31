package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiCatalogBuiltInToolEdgeCgBuilder extends CgTypeBuilder<AiCatalogBuiltInToolEdgeCgBuilder> {

    public AiCatalogBuiltInToolEdgeCgBuilder() {
        super("AiCatalogBuiltInToolEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogBuiltInToolEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiCatalogBuiltInToolEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiCatalogBuiltInToolEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogBuiltInToolEdgeCgBuilder node(Consumer<AiCatalogBuiltInToolCgBuilder> selection) {
        return $_field("node", new AiCatalogBuiltInToolCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogBuiltInToolEdgeCgBuilder node(AiCatalogBuiltInToolCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogBuiltInToolEdgeCgBuilder node(Consumer<AiCatalogBuiltInToolCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiCatalogBuiltInToolCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogBuiltInToolEdgeCgBuilder node(AiCatalogBuiltInToolCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

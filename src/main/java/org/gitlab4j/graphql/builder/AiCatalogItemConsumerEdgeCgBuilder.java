package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiCatalogItemConsumerEdgeCgBuilder extends CgTypeBuilder<AiCatalogItemConsumerEdgeCgBuilder> {

    public AiCatalogItemConsumerEdgeCgBuilder() {
        super("AiCatalogItemConsumerEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogItemConsumerEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiCatalogItemConsumerEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiCatalogItemConsumerEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogItemConsumerEdgeCgBuilder node(Consumer<AiCatalogItemConsumerCgBuilder> selection) {
        return $_field("node", new AiCatalogItemConsumerCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogItemConsumerEdgeCgBuilder node(AiCatalogItemConsumerCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogItemConsumerEdgeCgBuilder node(Consumer<AiCatalogItemConsumerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiCatalogItemConsumerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogItemConsumerEdgeCgBuilder node(AiCatalogItemConsumerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiCatalogCustomAndFoundationalItemEdgeCgBuilder extends CgTypeBuilder<AiCatalogCustomAndFoundationalItemEdgeCgBuilder> {

    public AiCatalogCustomAndFoundationalItemEdgeCgBuilder() {
        super("AiCatalogCustomAndFoundationalItemEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogCustomAndFoundationalItemEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiCatalogCustomAndFoundationalItemEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiCatalogCustomAndFoundationalItemEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogCustomAndFoundationalItemEdgeCgBuilder node(Consumer<AiCatalogCustomAndFoundationalItemCgBuilder> selection) {
        return $_field("node", new AiCatalogCustomAndFoundationalItemCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogCustomAndFoundationalItemEdgeCgBuilder node(AiCatalogCustomAndFoundationalItemCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogCustomAndFoundationalItemEdgeCgBuilder node(Consumer<AiCatalogCustomAndFoundationalItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiCatalogCustomAndFoundationalItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiCatalogCustomAndFoundationalItemEdgeCgBuilder node(AiCatalogCustomAndFoundationalItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

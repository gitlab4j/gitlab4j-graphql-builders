package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiModelSelectionAllowListModelEdgeCgBuilder extends CgTypeBuilder<AiModelSelectionAllowListModelEdgeCgBuilder> {

    public AiModelSelectionAllowListModelEdgeCgBuilder() {
        super("AiModelSelectionAllowListModelEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiModelSelectionAllowListModelEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiModelSelectionAllowListModelEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiModelSelectionAllowListModelEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiModelSelectionAllowListModelEdgeCgBuilder node(Consumer<AiModelSelectionAllowListModelCgBuilder> selection) {
        return $_field("node", new AiModelSelectionAllowListModelCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiModelSelectionAllowListModelEdgeCgBuilder node(AiModelSelectionAllowListModelCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiModelSelectionAllowListModelEdgeCgBuilder node(Consumer<AiModelSelectionAllowListModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiModelSelectionAllowListModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiModelSelectionAllowListModelEdgeCgBuilder node(AiModelSelectionAllowListModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

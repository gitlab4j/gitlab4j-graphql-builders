package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CdApplicationFlowDefinitionEdgeCgBuilder extends CgTypeBuilder<CdApplicationFlowDefinitionEdgeCgBuilder> {

    public CdApplicationFlowDefinitionEdgeCgBuilder() {
        super("CdApplicationFlowDefinitionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdApplicationFlowDefinitionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CdApplicationFlowDefinitionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CdApplicationFlowDefinitionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdApplicationFlowDefinitionEdgeCgBuilder node(Consumer<CdApplicationFlowDefinitionCgBuilder> selection) {
        return $_field("node", new CdApplicationFlowDefinitionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdApplicationFlowDefinitionEdgeCgBuilder node(CdApplicationFlowDefinitionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdApplicationFlowDefinitionEdgeCgBuilder node(Consumer<CdApplicationFlowDefinitionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CdApplicationFlowDefinitionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdApplicationFlowDefinitionEdgeCgBuilder node(CdApplicationFlowDefinitionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

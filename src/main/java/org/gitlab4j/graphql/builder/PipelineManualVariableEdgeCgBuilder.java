package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PipelineManualVariableEdgeCgBuilder extends CgTypeBuilder<PipelineManualVariableEdgeCgBuilder> {

    public PipelineManualVariableEdgeCgBuilder() {
        super("PipelineManualVariableEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineManualVariableEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineManualVariableEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineManualVariableEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineManualVariableEdgeCgBuilder node(Consumer<PipelineManualVariableCgBuilder> selection) {
        return $_field("node", new PipelineManualVariableCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineManualVariableEdgeCgBuilder node(PipelineManualVariableCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineManualVariableEdgeCgBuilder node(Consumer<PipelineManualVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PipelineManualVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineManualVariableEdgeCgBuilder node(PipelineManualVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

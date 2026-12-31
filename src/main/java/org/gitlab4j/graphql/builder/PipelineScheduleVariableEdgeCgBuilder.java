package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PipelineScheduleVariableEdgeCgBuilder extends CgTypeBuilder<PipelineScheduleVariableEdgeCgBuilder> {

    public PipelineScheduleVariableEdgeCgBuilder() {
        super("PipelineScheduleVariableEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineScheduleVariableEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineScheduleVariableEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineScheduleVariableEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineScheduleVariableEdgeCgBuilder node(Consumer<PipelineScheduleVariableCgBuilder> selection) {
        return $_field("node", new PipelineScheduleVariableCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineScheduleVariableEdgeCgBuilder node(PipelineScheduleVariableCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineScheduleVariableEdgeCgBuilder node(Consumer<PipelineScheduleVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PipelineScheduleVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineScheduleVariableEdgeCgBuilder node(PipelineScheduleVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

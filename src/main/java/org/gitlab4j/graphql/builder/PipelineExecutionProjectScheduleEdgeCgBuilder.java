package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PipelineExecutionProjectScheduleEdgeCgBuilder extends CgTypeBuilder<PipelineExecutionProjectScheduleEdgeCgBuilder> {

    public PipelineExecutionProjectScheduleEdgeCgBuilder() {
        super("PipelineExecutionProjectScheduleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineExecutionProjectScheduleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineExecutionProjectScheduleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineExecutionProjectScheduleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineExecutionProjectScheduleEdgeCgBuilder node(Consumer<PipelineExecutionProjectScheduleCgBuilder> selection) {
        return $_field("node", new PipelineExecutionProjectScheduleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineExecutionProjectScheduleEdgeCgBuilder node(PipelineExecutionProjectScheduleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineExecutionProjectScheduleEdgeCgBuilder node(Consumer<PipelineExecutionProjectScheduleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PipelineExecutionProjectScheduleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineExecutionProjectScheduleEdgeCgBuilder node(PipelineExecutionProjectScheduleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

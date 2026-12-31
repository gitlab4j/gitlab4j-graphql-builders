package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PipelineExecutionPolicyEdgeCgBuilder extends CgTypeBuilder<PipelineExecutionPolicyEdgeCgBuilder> {

    public PipelineExecutionPolicyEdgeCgBuilder() {
        super("PipelineExecutionPolicyEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineExecutionPolicyEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineExecutionPolicyEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineExecutionPolicyEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineExecutionPolicyEdgeCgBuilder node(Consumer<PipelineExecutionPolicyCgBuilder> selection) {
        return $_field("node", new PipelineExecutionPolicyCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineExecutionPolicyEdgeCgBuilder node(PipelineExecutionPolicyCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineExecutionPolicyEdgeCgBuilder node(Consumer<PipelineExecutionPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PipelineExecutionPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineExecutionPolicyEdgeCgBuilder node(PipelineExecutionPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

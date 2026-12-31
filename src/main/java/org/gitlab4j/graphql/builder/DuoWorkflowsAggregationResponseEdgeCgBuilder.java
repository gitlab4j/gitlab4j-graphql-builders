package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DuoWorkflowsAggregationResponseEdgeCgBuilder extends CgTypeBuilder<DuoWorkflowsAggregationResponseEdgeCgBuilder> {

    public DuoWorkflowsAggregationResponseEdgeCgBuilder() {
        super("DuoWorkflowsAggregationResponseEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowsAggregationResponseEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoWorkflowsAggregationResponseEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoWorkflowsAggregationResponseEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowsAggregationResponseEdgeCgBuilder node(Consumer<DuoWorkflowsAggregationResponseCgBuilder> selection) {
        return $_field("node", new DuoWorkflowsAggregationResponseCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowsAggregationResponseEdgeCgBuilder node(DuoWorkflowsAggregationResponseCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowsAggregationResponseEdgeCgBuilder node(Consumer<DuoWorkflowsAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DuoWorkflowsAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowsAggregationResponseEdgeCgBuilder node(DuoWorkflowsAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

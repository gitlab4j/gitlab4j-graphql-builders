package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PipelinesAggregationResponseEdgeCgBuilder extends CgTypeBuilder<PipelinesAggregationResponseEdgeCgBuilder> {

    public PipelinesAggregationResponseEdgeCgBuilder() {
        super("PipelinesAggregationResponseEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelinesAggregationResponseEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelinesAggregationResponseEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelinesAggregationResponseEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelinesAggregationResponseEdgeCgBuilder node(Consumer<PipelinesAggregationResponseCgBuilder> selection) {
        return $_field("node", new PipelinesAggregationResponseCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelinesAggregationResponseEdgeCgBuilder node(PipelinesAggregationResponseCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelinesAggregationResponseEdgeCgBuilder node(Consumer<PipelinesAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PipelinesAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelinesAggregationResponseEdgeCgBuilder node(PipelinesAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

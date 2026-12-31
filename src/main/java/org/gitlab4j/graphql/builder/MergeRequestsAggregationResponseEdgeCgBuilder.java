package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MergeRequestsAggregationResponseEdgeCgBuilder extends CgTypeBuilder<MergeRequestsAggregationResponseEdgeCgBuilder> {

    public MergeRequestsAggregationResponseEdgeCgBuilder() {
        super("MergeRequestsAggregationResponseEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestsAggregationResponseEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestsAggregationResponseEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MergeRequestsAggregationResponseEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestsAggregationResponseEdgeCgBuilder node(Consumer<MergeRequestsAggregationResponseCgBuilder> selection) {
        return $_field("node", new MergeRequestsAggregationResponseCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestsAggregationResponseEdgeCgBuilder node(MergeRequestsAggregationResponseCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestsAggregationResponseEdgeCgBuilder node(Consumer<MergeRequestsAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MergeRequestsAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MergeRequestsAggregationResponseEdgeCgBuilder node(MergeRequestsAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

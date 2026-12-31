package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DuoUsageEventsAggregationResponseEdgeCgBuilder extends CgTypeBuilder<DuoUsageEventsAggregationResponseEdgeCgBuilder> {

    public DuoUsageEventsAggregationResponseEdgeCgBuilder() {
        super("DuoUsageEventsAggregationResponseEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoUsageEventsAggregationResponseEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoUsageEventsAggregationResponseEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoUsageEventsAggregationResponseEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoUsageEventsAggregationResponseEdgeCgBuilder node(Consumer<DuoUsageEventsAggregationResponseCgBuilder> selection) {
        return $_field("node", new DuoUsageEventsAggregationResponseCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoUsageEventsAggregationResponseEdgeCgBuilder node(DuoUsageEventsAggregationResponseCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoUsageEventsAggregationResponseEdgeCgBuilder node(Consumer<DuoUsageEventsAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DuoUsageEventsAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoUsageEventsAggregationResponseEdgeCgBuilder node(DuoUsageEventsAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

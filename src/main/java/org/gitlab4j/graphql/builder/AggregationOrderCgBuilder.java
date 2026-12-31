package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class AggregationOrderCgBuilder extends CgInputBuilder<AggregationOrderCgBuilder> {

    public AggregationOrderCgBuilder() {
        super("AggregationOrder");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AggregationOrderCgBuilder $_addAllFields() {
        $_field("direction");
        $_field("identifier");
        $_field("parameters");
        return this;
    }

    /**
     * Sorting direction.
     */
    public AggregationOrderCgBuilder direction() {
        return $_field("direction");
    }

    /**
     * Sorting direction.
     */
    public AggregationOrderCgBuilder direction(Consumer<CgInputFieldBuilder> options) {
        return $_field("direction", options);
    }

    /**
     * Dimension or metric identifier.
     */
    public AggregationOrderCgBuilder identifier() {
        return $_field("identifier");
    }

    /**
     * Dimension or metric identifier.
     */
    public AggregationOrderCgBuilder identifier(Consumer<CgInputFieldBuilder> options) {
        return $_field("identifier", options);
    }

    /**
     * Parameters for parameterized dimensions.
     */
    public AggregationOrderCgBuilder parameters() {
        return $_field("parameters");
    }

    /**
     * Parameters for parameterized dimensions.
     */
    public AggregationOrderCgBuilder parameters(Consumer<CgInputFieldBuilder> options) {
        return $_field("parameters", options);
    }
}

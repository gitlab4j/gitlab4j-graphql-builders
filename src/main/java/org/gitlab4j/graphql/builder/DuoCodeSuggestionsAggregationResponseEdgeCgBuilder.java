package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DuoCodeSuggestionsAggregationResponseEdgeCgBuilder extends CgTypeBuilder<DuoCodeSuggestionsAggregationResponseEdgeCgBuilder> {

    public DuoCodeSuggestionsAggregationResponseEdgeCgBuilder() {
        super("DuoCodeSuggestionsAggregationResponseEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoCodeSuggestionsAggregationResponseEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoCodeSuggestionsAggregationResponseEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoCodeSuggestionsAggregationResponseEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoCodeSuggestionsAggregationResponseEdgeCgBuilder node(Consumer<DuoCodeSuggestionsAggregationResponseCgBuilder> selection) {
        return $_field("node", new DuoCodeSuggestionsAggregationResponseCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoCodeSuggestionsAggregationResponseEdgeCgBuilder node(DuoCodeSuggestionsAggregationResponseCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoCodeSuggestionsAggregationResponseEdgeCgBuilder node(Consumer<DuoCodeSuggestionsAggregationResponseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DuoCodeSuggestionsAggregationResponseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoCodeSuggestionsAggregationResponseEdgeCgBuilder node(DuoCodeSuggestionsAggregationResponseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

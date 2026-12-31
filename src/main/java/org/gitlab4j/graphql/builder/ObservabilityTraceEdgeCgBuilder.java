package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ObservabilityTraceEdgeCgBuilder extends CgTypeBuilder<ObservabilityTraceEdgeCgBuilder> {

    public ObservabilityTraceEdgeCgBuilder() {
        super("ObservabilityTraceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ObservabilityTraceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ObservabilityTraceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ObservabilityTraceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ObservabilityTraceEdgeCgBuilder node(Consumer<ObservabilityTraceCgBuilder> selection) {
        return $_field("node", new ObservabilityTraceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ObservabilityTraceEdgeCgBuilder node(ObservabilityTraceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ObservabilityTraceEdgeCgBuilder node(Consumer<ObservabilityTraceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ObservabilityTraceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ObservabilityTraceEdgeCgBuilder node(ObservabilityTraceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

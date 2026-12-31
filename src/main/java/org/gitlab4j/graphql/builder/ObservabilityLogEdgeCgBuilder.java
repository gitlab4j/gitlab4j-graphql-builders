package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ObservabilityLogEdgeCgBuilder extends CgTypeBuilder<ObservabilityLogEdgeCgBuilder> {

    public ObservabilityLogEdgeCgBuilder() {
        super("ObservabilityLogEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ObservabilityLogEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ObservabilityLogEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ObservabilityLogEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ObservabilityLogEdgeCgBuilder node(Consumer<ObservabilityLogCgBuilder> selection) {
        return $_field("node", new ObservabilityLogCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ObservabilityLogEdgeCgBuilder node(ObservabilityLogCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ObservabilityLogEdgeCgBuilder node(Consumer<ObservabilityLogCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ObservabilityLogCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ObservabilityLogEdgeCgBuilder node(ObservabilityLogCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

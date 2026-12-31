package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ValueStreamEdgeCgBuilder extends CgTypeBuilder<ValueStreamEdgeCgBuilder> {

    public ValueStreamEdgeCgBuilder() {
        super("ValueStreamEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ValueStreamEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ValueStreamEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ValueStreamEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ValueStreamEdgeCgBuilder node(Consumer<ValueStreamCgBuilder> selection) {
        return $_field("node", new ValueStreamCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ValueStreamEdgeCgBuilder node(ValueStreamCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ValueStreamEdgeCgBuilder node(Consumer<ValueStreamCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ValueStreamCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ValueStreamEdgeCgBuilder node(ValueStreamCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

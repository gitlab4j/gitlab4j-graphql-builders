package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class IterationCadenceEdgeCgBuilder extends CgTypeBuilder<IterationCadenceEdgeCgBuilder> {

    public IterationCadenceEdgeCgBuilder() {
        super("IterationCadenceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IterationCadenceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public IterationCadenceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public IterationCadenceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public IterationCadenceEdgeCgBuilder node(Consumer<IterationCadenceCgBuilder> selection) {
        return $_field("node", new IterationCadenceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public IterationCadenceEdgeCgBuilder node(IterationCadenceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public IterationCadenceEdgeCgBuilder node(Consumer<IterationCadenceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new IterationCadenceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public IterationCadenceEdgeCgBuilder node(IterationCadenceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

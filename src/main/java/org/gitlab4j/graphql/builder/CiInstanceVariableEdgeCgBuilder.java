package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiInstanceVariableEdgeCgBuilder extends CgTypeBuilder<CiInstanceVariableEdgeCgBuilder> {

    public CiInstanceVariableEdgeCgBuilder() {
        super("CiInstanceVariableEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiInstanceVariableEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiInstanceVariableEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiInstanceVariableEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiInstanceVariableEdgeCgBuilder node(Consumer<CiInstanceVariableCgBuilder> selection) {
        return $_field("node", new CiInstanceVariableCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiInstanceVariableEdgeCgBuilder node(CiInstanceVariableCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiInstanceVariableEdgeCgBuilder node(Consumer<CiInstanceVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiInstanceVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiInstanceVariableEdgeCgBuilder node(CiInstanceVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

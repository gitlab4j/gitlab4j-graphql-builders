package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiGroupVariableEdgeCgBuilder extends CgTypeBuilder<CiGroupVariableEdgeCgBuilder> {

    public CiGroupVariableEdgeCgBuilder() {
        super("CiGroupVariableEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiGroupVariableEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiGroupVariableEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiGroupVariableEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiGroupVariableEdgeCgBuilder node(Consumer<CiGroupVariableCgBuilder> selection) {
        return $_field("node", new CiGroupVariableCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiGroupVariableEdgeCgBuilder node(CiGroupVariableCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiGroupVariableEdgeCgBuilder node(Consumer<CiGroupVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiGroupVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiGroupVariableEdgeCgBuilder node(CiGroupVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class InheritedCiVariableEdgeCgBuilder extends CgTypeBuilder<InheritedCiVariableEdgeCgBuilder> {

    public InheritedCiVariableEdgeCgBuilder() {
        super("InheritedCiVariableEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public InheritedCiVariableEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public InheritedCiVariableEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public InheritedCiVariableEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public InheritedCiVariableEdgeCgBuilder node(Consumer<InheritedCiVariableCgBuilder> selection) {
        return $_field("node", new InheritedCiVariableCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public InheritedCiVariableEdgeCgBuilder node(InheritedCiVariableCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public InheritedCiVariableEdgeCgBuilder node(Consumer<InheritedCiVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new InheritedCiVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public InheritedCiVariableEdgeCgBuilder node(InheritedCiVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

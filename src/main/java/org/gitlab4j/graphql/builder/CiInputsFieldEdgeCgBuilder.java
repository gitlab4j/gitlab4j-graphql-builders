package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiInputsFieldEdgeCgBuilder extends CgTypeBuilder<CiInputsFieldEdgeCgBuilder> {

    public CiInputsFieldEdgeCgBuilder() {
        super("CiInputsFieldEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiInputsFieldEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiInputsFieldEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiInputsFieldEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiInputsFieldEdgeCgBuilder node(Consumer<CiInputsFieldCgBuilder> selection) {
        return $_field("node", new CiInputsFieldCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiInputsFieldEdgeCgBuilder node(CiInputsFieldCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiInputsFieldEdgeCgBuilder node(Consumer<CiInputsFieldCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiInputsFieldCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiInputsFieldEdgeCgBuilder node(CiInputsFieldCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

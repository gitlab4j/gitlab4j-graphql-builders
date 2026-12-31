package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiJobInterfaceEdgeCgBuilder extends CgTypeBuilder<CiJobInterfaceEdgeCgBuilder> {

    public CiJobInterfaceEdgeCgBuilder() {
        super("CiJobInterfaceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobInterfaceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiJobInterfaceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiJobInterfaceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobInterfaceEdgeCgBuilder node(Consumer<CiJobInterfaceCgBuilder> selection) {
        return $_field("node", new CiJobInterfaceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobInterfaceEdgeCgBuilder node(CiJobInterfaceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobInterfaceEdgeCgBuilder node(Consumer<CiJobInterfaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiJobInterfaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobInterfaceEdgeCgBuilder node(CiJobInterfaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

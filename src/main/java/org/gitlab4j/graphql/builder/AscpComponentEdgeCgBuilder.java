package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AscpComponentEdgeCgBuilder extends CgTypeBuilder<AscpComponentEdgeCgBuilder> {

    public AscpComponentEdgeCgBuilder() {
        super("AscpComponentEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AscpComponentEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AscpComponentEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AscpComponentEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AscpComponentEdgeCgBuilder node(Consumer<AscpComponentCgBuilder> selection) {
        return $_field("node", new AscpComponentCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AscpComponentEdgeCgBuilder node(AscpComponentCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AscpComponentEdgeCgBuilder node(Consumer<AscpComponentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AscpComponentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AscpComponentEdgeCgBuilder node(AscpComponentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

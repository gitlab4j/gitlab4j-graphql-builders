package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class EgressNodeEdgeCgBuilder extends CgTypeBuilder<EgressNodeEdgeCgBuilder> {

    public EgressNodeEdgeCgBuilder() {
        super("EgressNodeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EgressNodeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public EgressNodeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public EgressNodeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public EgressNodeEdgeCgBuilder node(Consumer<EgressNodeCgBuilder> selection) {
        return $_field("node", new EgressNodeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public EgressNodeEdgeCgBuilder node(EgressNodeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public EgressNodeEdgeCgBuilder node(Consumer<EgressNodeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new EgressNodeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public EgressNodeEdgeCgBuilder node(EgressNodeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

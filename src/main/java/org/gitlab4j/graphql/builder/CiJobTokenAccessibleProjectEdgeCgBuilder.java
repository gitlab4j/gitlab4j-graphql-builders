package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiJobTokenAccessibleProjectEdgeCgBuilder extends CgTypeBuilder<CiJobTokenAccessibleProjectEdgeCgBuilder> {

    public CiJobTokenAccessibleProjectEdgeCgBuilder() {
        super("CiJobTokenAccessibleProjectEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobTokenAccessibleProjectEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiJobTokenAccessibleProjectEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiJobTokenAccessibleProjectEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobTokenAccessibleProjectEdgeCgBuilder node(Consumer<CiJobTokenAccessibleProjectCgBuilder> selection) {
        return $_field("node", new CiJobTokenAccessibleProjectCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobTokenAccessibleProjectEdgeCgBuilder node(CiJobTokenAccessibleProjectCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobTokenAccessibleProjectEdgeCgBuilder node(Consumer<CiJobTokenAccessibleProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiJobTokenAccessibleProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobTokenAccessibleProjectEdgeCgBuilder node(CiJobTokenAccessibleProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

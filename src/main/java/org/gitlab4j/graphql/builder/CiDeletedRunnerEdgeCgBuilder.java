package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiDeletedRunnerEdgeCgBuilder extends CgTypeBuilder<CiDeletedRunnerEdgeCgBuilder> {

    public CiDeletedRunnerEdgeCgBuilder() {
        super("CiDeletedRunnerEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiDeletedRunnerEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiDeletedRunnerEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiDeletedRunnerEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiDeletedRunnerEdgeCgBuilder node(Consumer<CiDeletedRunnerCgBuilder> selection) {
        return $_field("node", new CiDeletedRunnerCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiDeletedRunnerEdgeCgBuilder node(CiDeletedRunnerCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiDeletedRunnerEdgeCgBuilder node(Consumer<CiDeletedRunnerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiDeletedRunnerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiDeletedRunnerEdgeCgBuilder node(CiDeletedRunnerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

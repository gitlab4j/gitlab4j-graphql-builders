package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DuoWorkflowEdgeCgBuilder extends CgTypeBuilder<DuoWorkflowEdgeCgBuilder> {

    public DuoWorkflowEdgeCgBuilder() {
        super("DuoWorkflowEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoWorkflowEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoWorkflowEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowEdgeCgBuilder node(Consumer<DuoWorkflowCgBuilder> selection) {
        return $_field("node", new DuoWorkflowCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowEdgeCgBuilder node(DuoWorkflowCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowEdgeCgBuilder node(Consumer<DuoWorkflowCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DuoWorkflowCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowEdgeCgBuilder node(DuoWorkflowCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DuoWorkflowEventEdgeCgBuilder extends CgTypeBuilder<DuoWorkflowEventEdgeCgBuilder> {

    public DuoWorkflowEventEdgeCgBuilder() {
        super("DuoWorkflowEventEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowEventEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoWorkflowEventEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoWorkflowEventEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowEventEdgeCgBuilder node(Consumer<DuoWorkflowEventCgBuilder> selection) {
        return $_field("node", new DuoWorkflowEventCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowEventEdgeCgBuilder node(DuoWorkflowEventCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowEventEdgeCgBuilder node(Consumer<DuoWorkflowEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DuoWorkflowEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowEventEdgeCgBuilder node(DuoWorkflowEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

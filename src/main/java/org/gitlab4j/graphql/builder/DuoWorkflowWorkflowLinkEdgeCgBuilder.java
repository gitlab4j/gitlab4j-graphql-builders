package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DuoWorkflowWorkflowLinkEdgeCgBuilder extends CgTypeBuilder<DuoWorkflowWorkflowLinkEdgeCgBuilder> {

    public DuoWorkflowWorkflowLinkEdgeCgBuilder() {
        super("DuoWorkflowWorkflowLinkEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowWorkflowLinkEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoWorkflowWorkflowLinkEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoWorkflowWorkflowLinkEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowWorkflowLinkEdgeCgBuilder node(Consumer<DuoWorkflowWorkflowLinkCgBuilder> selection) {
        return $_field("node", new DuoWorkflowWorkflowLinkCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowWorkflowLinkEdgeCgBuilder node(DuoWorkflowWorkflowLinkCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowWorkflowLinkEdgeCgBuilder node(Consumer<DuoWorkflowWorkflowLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DuoWorkflowWorkflowLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowWorkflowLinkEdgeCgBuilder node(DuoWorkflowWorkflowLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

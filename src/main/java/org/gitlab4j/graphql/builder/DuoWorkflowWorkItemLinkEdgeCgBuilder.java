package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DuoWorkflowWorkItemLinkEdgeCgBuilder extends CgTypeBuilder<DuoWorkflowWorkItemLinkEdgeCgBuilder> {

    public DuoWorkflowWorkItemLinkEdgeCgBuilder() {
        super("DuoWorkflowWorkItemLinkEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowWorkItemLinkEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoWorkflowWorkItemLinkEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoWorkflowWorkItemLinkEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowWorkItemLinkEdgeCgBuilder node(Consumer<DuoWorkflowWorkItemLinkCgBuilder> selection) {
        return $_field("node", new DuoWorkflowWorkItemLinkCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowWorkItemLinkEdgeCgBuilder node(DuoWorkflowWorkItemLinkCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowWorkItemLinkEdgeCgBuilder node(Consumer<DuoWorkflowWorkItemLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DuoWorkflowWorkItemLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowWorkItemLinkEdgeCgBuilder node(DuoWorkflowWorkItemLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

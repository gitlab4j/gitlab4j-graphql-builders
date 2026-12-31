package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class WorkItemRelatedBranchEdgeCgBuilder extends CgTypeBuilder<WorkItemRelatedBranchEdgeCgBuilder> {

    public WorkItemRelatedBranchEdgeCgBuilder() {
        super("WorkItemRelatedBranchEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemRelatedBranchEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemRelatedBranchEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemRelatedBranchEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemRelatedBranchEdgeCgBuilder node(Consumer<WorkItemRelatedBranchCgBuilder> selection) {
        return $_field("node", new WorkItemRelatedBranchCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemRelatedBranchEdgeCgBuilder node(WorkItemRelatedBranchCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemRelatedBranchEdgeCgBuilder node(Consumer<WorkItemRelatedBranchCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new WorkItemRelatedBranchCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemRelatedBranchEdgeCgBuilder node(WorkItemRelatedBranchCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

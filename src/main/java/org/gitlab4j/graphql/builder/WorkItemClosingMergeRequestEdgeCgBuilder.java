package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class WorkItemClosingMergeRequestEdgeCgBuilder extends CgTypeBuilder<WorkItemClosingMergeRequestEdgeCgBuilder> {

    public WorkItemClosingMergeRequestEdgeCgBuilder() {
        super("WorkItemClosingMergeRequestEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemClosingMergeRequestEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemClosingMergeRequestEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemClosingMergeRequestEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemClosingMergeRequestEdgeCgBuilder node(Consumer<WorkItemClosingMergeRequestCgBuilder> selection) {
        return $_field("node", new WorkItemClosingMergeRequestCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemClosingMergeRequestEdgeCgBuilder node(WorkItemClosingMergeRequestCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemClosingMergeRequestEdgeCgBuilder node(Consumer<WorkItemClosingMergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new WorkItemClosingMergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemClosingMergeRequestEdgeCgBuilder node(WorkItemClosingMergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

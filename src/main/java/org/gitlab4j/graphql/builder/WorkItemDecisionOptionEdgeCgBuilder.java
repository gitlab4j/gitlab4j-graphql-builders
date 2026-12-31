package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class WorkItemDecisionOptionEdgeCgBuilder extends CgTypeBuilder<WorkItemDecisionOptionEdgeCgBuilder> {

    public WorkItemDecisionOptionEdgeCgBuilder() {
        super("WorkItemDecisionOptionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemDecisionOptionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemDecisionOptionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemDecisionOptionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemDecisionOptionEdgeCgBuilder node(Consumer<WorkItemDecisionOptionCgBuilder> selection) {
        return $_field("node", new WorkItemDecisionOptionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemDecisionOptionEdgeCgBuilder node(WorkItemDecisionOptionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemDecisionOptionEdgeCgBuilder node(Consumer<WorkItemDecisionOptionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new WorkItemDecisionOptionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemDecisionOptionEdgeCgBuilder node(WorkItemDecisionOptionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

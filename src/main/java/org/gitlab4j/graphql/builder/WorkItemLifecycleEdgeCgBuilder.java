package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class WorkItemLifecycleEdgeCgBuilder extends CgTypeBuilder<WorkItemLifecycleEdgeCgBuilder> {

    public WorkItemLifecycleEdgeCgBuilder() {
        super("WorkItemLifecycleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemLifecycleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemLifecycleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemLifecycleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemLifecycleEdgeCgBuilder node(Consumer<WorkItemLifecycleCgBuilder> selection) {
        return $_field("node", new WorkItemLifecycleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemLifecycleEdgeCgBuilder node(WorkItemLifecycleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemLifecycleEdgeCgBuilder node(Consumer<WorkItemLifecycleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new WorkItemLifecycleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemLifecycleEdgeCgBuilder node(WorkItemLifecycleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class WorkItemTimelogEdgeCgBuilder extends CgTypeBuilder<WorkItemTimelogEdgeCgBuilder> {

    public WorkItemTimelogEdgeCgBuilder() {
        super("WorkItemTimelogEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemTimelogEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemTimelogEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemTimelogEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemTimelogEdgeCgBuilder node(Consumer<WorkItemTimelogCgBuilder> selection) {
        return $_field("node", new WorkItemTimelogCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemTimelogEdgeCgBuilder node(WorkItemTimelogCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemTimelogEdgeCgBuilder node(Consumer<WorkItemTimelogCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new WorkItemTimelogCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemTimelogEdgeCgBuilder node(WorkItemTimelogCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

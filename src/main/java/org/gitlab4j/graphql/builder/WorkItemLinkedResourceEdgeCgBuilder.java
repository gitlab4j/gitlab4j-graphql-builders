package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class WorkItemLinkedResourceEdgeCgBuilder extends CgTypeBuilder<WorkItemLinkedResourceEdgeCgBuilder> {

    public WorkItemLinkedResourceEdgeCgBuilder() {
        super("WorkItemLinkedResourceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemLinkedResourceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemLinkedResourceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemLinkedResourceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemLinkedResourceEdgeCgBuilder node(Consumer<WorkItemLinkedResourceCgBuilder> selection) {
        return $_field("node", new WorkItemLinkedResourceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemLinkedResourceEdgeCgBuilder node(WorkItemLinkedResourceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemLinkedResourceEdgeCgBuilder node(Consumer<WorkItemLinkedResourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new WorkItemLinkedResourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemLinkedResourceEdgeCgBuilder node(WorkItemLinkedResourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

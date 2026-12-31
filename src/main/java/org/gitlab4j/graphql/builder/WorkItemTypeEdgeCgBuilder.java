package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class WorkItemTypeEdgeCgBuilder extends CgTypeBuilder<WorkItemTypeEdgeCgBuilder> {

    public WorkItemTypeEdgeCgBuilder() {
        super("WorkItemTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemTypeEdgeCgBuilder node(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("node", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemTypeEdgeCgBuilder node(WorkItemTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemTypeEdgeCgBuilder node(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemTypeEdgeCgBuilder node(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

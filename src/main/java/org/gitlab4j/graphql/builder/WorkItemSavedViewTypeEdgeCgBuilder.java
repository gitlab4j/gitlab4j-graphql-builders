package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class WorkItemSavedViewTypeEdgeCgBuilder extends CgTypeBuilder<WorkItemSavedViewTypeEdgeCgBuilder> {

    public WorkItemSavedViewTypeEdgeCgBuilder() {
        super("WorkItemSavedViewTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemSavedViewTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemSavedViewTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public WorkItemSavedViewTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemSavedViewTypeEdgeCgBuilder node(Consumer<WorkItemSavedViewTypeCgBuilder> selection) {
        return $_field("node", new WorkItemSavedViewTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemSavedViewTypeEdgeCgBuilder node(WorkItemSavedViewTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemSavedViewTypeEdgeCgBuilder node(Consumer<WorkItemSavedViewTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new WorkItemSavedViewTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public WorkItemSavedViewTypeEdgeCgBuilder node(WorkItemSavedViewTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

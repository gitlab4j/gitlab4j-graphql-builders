package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetHierarchyCreateInputCgBuilder extends CgInputBuilder<WorkItemWidgetHierarchyCreateInputCgBuilder> {

    public WorkItemWidgetHierarchyCreateInputCgBuilder() {
        super("WorkItemWidgetHierarchyCreateInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetHierarchyCreateInputCgBuilder $_addAllFields() {
        $_field("parentId");
        return this;
    }

    /**
     * Global ID of the parent work item.
     */
    public WorkItemWidgetHierarchyCreateInputCgBuilder parentId() {
        return $_field("parentId");
    }

    /**
     * Global ID of the parent work item.
     */
    public WorkItemWidgetHierarchyCreateInputCgBuilder parentId(Consumer<CgInputFieldBuilder> options) {
        return $_field("parentId", options);
    }
}

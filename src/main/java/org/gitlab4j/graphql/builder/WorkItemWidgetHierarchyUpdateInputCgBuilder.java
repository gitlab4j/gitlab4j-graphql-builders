package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetHierarchyUpdateInputCgBuilder extends CgInputBuilder<WorkItemWidgetHierarchyUpdateInputCgBuilder> {

    public WorkItemWidgetHierarchyUpdateInputCgBuilder() {
        super("WorkItemWidgetHierarchyUpdateInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetHierarchyUpdateInputCgBuilder $_addAllFields() {
        $_field("adjacentWorkItemId");
        $_field("childrenIds");
        $_field("parentId");
        $_field("relativePosition");
        return this;
    }

    /**
     * ID of the work item to be switched with.
     */
    public WorkItemWidgetHierarchyUpdateInputCgBuilder adjacentWorkItemId() {
        return $_field("adjacentWorkItemId");
    }

    /**
     * ID of the work item to be switched with.
     */
    public WorkItemWidgetHierarchyUpdateInputCgBuilder adjacentWorkItemId(Consumer<CgInputFieldBuilder> options) {
        return $_field("adjacentWorkItemId", options);
    }

    /**
     * Global IDs of children work items.
     */
    public WorkItemWidgetHierarchyUpdateInputCgBuilder childrenIds() {
        return $_field("childrenIds");
    }

    /**
     * Global IDs of children work items.
     */
    public WorkItemWidgetHierarchyUpdateInputCgBuilder childrenIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("childrenIds", options);
    }

    /**
     * Global ID of the parent work item. Use `null` to remove the association.
     */
    public WorkItemWidgetHierarchyUpdateInputCgBuilder parentId() {
        return $_field("parentId");
    }

    /**
     * Global ID of the parent work item. Use `null` to remove the association.
     */
    public WorkItemWidgetHierarchyUpdateInputCgBuilder parentId(Consumer<CgInputFieldBuilder> options) {
        return $_field("parentId", options);
    }

    /**
     * Type of switch. Valid values are `BEFORE` or `AFTER`.
     */
    public WorkItemWidgetHierarchyUpdateInputCgBuilder relativePosition() {
        return $_field("relativePosition");
    }

    /**
     * Type of switch. Valid values are `BEFORE` or `AFTER`.
     */
    public WorkItemWidgetHierarchyUpdateInputCgBuilder relativePosition(Consumer<CgInputFieldBuilder> options) {
        return $_field("relativePosition", options);
    }
}

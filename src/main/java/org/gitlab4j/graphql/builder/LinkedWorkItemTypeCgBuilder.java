package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class LinkedWorkItemTypeCgBuilder extends CgTypeBuilder<LinkedWorkItemTypeCgBuilder> {

    public LinkedWorkItemTypeCgBuilder() {
        super("LinkedWorkItemType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LinkedWorkItemTypeCgBuilder $_addAllFields() {
        $_field("linkCreatedAt");
        $_field("linkId");
        $_field("linkType");
        $_field("linkUpdatedAt");
        $_field("workItemState");
        return this;
    }

    /**
     * Timestamp the link was created.
     */
    public LinkedWorkItemTypeCgBuilder linkCreatedAt() {
        return $_field("linkCreatedAt");
    }

    /**
     * Timestamp the link was created.
     */
    public LinkedWorkItemTypeCgBuilder linkCreatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkCreatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the link.
     */
    public LinkedWorkItemTypeCgBuilder linkId() {
        return $_field("linkId");
    }

    /**
     * Global ID of the link.
     */
    public LinkedWorkItemTypeCgBuilder linkId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of link.
     */
    public LinkedWorkItemTypeCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * Type of link.
     */
    public LinkedWorkItemTypeCgBuilder linkType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the link was updated.
     */
    public LinkedWorkItemTypeCgBuilder linkUpdatedAt() {
        return $_field("linkUpdatedAt");
    }

    /**
     * Timestamp the link was updated.
     */
    public LinkedWorkItemTypeCgBuilder linkUpdatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkUpdatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked work item.
     */
    public LinkedWorkItemTypeCgBuilder workItem(Consumer<WorkItemCgBuilder> selection) {
        return $_field("workItem", new WorkItemCgBuilder(), selection);
    }

    /**
     * Linked work item.
     */
    public LinkedWorkItemTypeCgBuilder workItem(WorkItemCgBuilder selection) {
        return $_field("workItem", selection);
    }

    /**
     * Linked work item.
     */
    public LinkedWorkItemTypeCgBuilder workItem(Consumer<WorkItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItem", new WorkItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked work item.
     */
    public LinkedWorkItemTypeCgBuilder workItem(WorkItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItem", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the linked work item.
     */
    public LinkedWorkItemTypeCgBuilder workItemState() {
        return $_field("workItemState");
    }

    /**
     * State of the linked work item.
     */
    public LinkedWorkItemTypeCgBuilder workItemState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemState", new CgFieldBuilder.WithoutArgs(), options);
    }
}

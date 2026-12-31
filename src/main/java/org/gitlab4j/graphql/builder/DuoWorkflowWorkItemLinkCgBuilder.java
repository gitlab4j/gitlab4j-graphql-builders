package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Link between a GitLab Duo Agent Platform session and a work item.
 */
public class DuoWorkflowWorkItemLinkCgBuilder extends CgTypeBuilder<DuoWorkflowWorkItemLinkCgBuilder> {

    public DuoWorkflowWorkItemLinkCgBuilder() {
        super("DuoWorkflowWorkItemLink");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowWorkItemLinkCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("linkType");
        return this;
    }

    /**
     * Timestamp of when the link was created.
     */
    public DuoWorkflowWorkItemLinkCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the link was created.
     */
    public DuoWorkflowWorkItemLinkCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How the work item relates to the session.
     */
    public DuoWorkflowWorkItemLinkCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * How the work item relates to the session.
     */
    public DuoWorkflowWorkItemLinkCgBuilder linkType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked work item.
     */
    public DuoWorkflowWorkItemLinkCgBuilder workItem(Consumer<WorkItemCgBuilder> selection) {
        return $_field("workItem", new WorkItemCgBuilder(), selection);
    }

    /**
     * Linked work item.
     */
    public DuoWorkflowWorkItemLinkCgBuilder workItem(WorkItemCgBuilder selection) {
        return $_field("workItem", selection);
    }

    /**
     * Linked work item.
     */
    public DuoWorkflowWorkItemLinkCgBuilder workItem(Consumer<WorkItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItem", new WorkItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked work item.
     */
    public DuoWorkflowWorkItemLinkCgBuilder workItem(WorkItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItem", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowWorkItemLinkCgBuilder workflow(Consumer<DuoWorkflowCgBuilder> selection) {
        return $_field("workflow", new DuoWorkflowCgBuilder(), selection);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowWorkItemLinkCgBuilder workflow(DuoWorkflowCgBuilder selection) {
        return $_field("workflow", selection);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowWorkItemLinkCgBuilder workflow(Consumer<DuoWorkflowCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflow", new DuoWorkflowCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowWorkItemLinkCgBuilder workflow(DuoWorkflowCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflow", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

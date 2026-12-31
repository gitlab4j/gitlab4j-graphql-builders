package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A work item linked to a merge request
 */
public class MergeRequestLinkedWorkItemCgBuilder extends CgTypeBuilder<MergeRequestLinkedWorkItemCgBuilder> {

    public MergeRequestLinkedWorkItemCgBuilder() {
        super("MergeRequestLinkedWorkItem");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestLinkedWorkItemCgBuilder $_addAllFields() {
        $_field("linkType");
        return this;
    }

    /**
     * Linked external issue.
     */
    public MergeRequestLinkedWorkItemCgBuilder externalIssue(Consumer<MergeRequestExternalIssueCgBuilder> selection) {
        return $_field("externalIssue", new MergeRequestExternalIssueCgBuilder(), selection);
    }

    /**
     * Linked external issue.
     */
    public MergeRequestLinkedWorkItemCgBuilder externalIssue(MergeRequestExternalIssueCgBuilder selection) {
        return $_field("externalIssue", selection);
    }

    /**
     * Linked external issue.
     */
    public MergeRequestLinkedWorkItemCgBuilder externalIssue(Consumer<MergeRequestExternalIssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalIssue", new MergeRequestExternalIssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked external issue.
     */
    public MergeRequestLinkedWorkItemCgBuilder externalIssue(MergeRequestExternalIssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalIssue", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of relationship between the merge request and work item.
     */
    public MergeRequestLinkedWorkItemCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * Type of relationship between the merge request and work item.
     */
    public MergeRequestLinkedWorkItemCgBuilder linkType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked work item.
     */
    public MergeRequestLinkedWorkItemCgBuilder workItem(Consumer<WorkItemCgBuilder> selection) {
        return $_field("workItem", new WorkItemCgBuilder(), selection);
    }

    /**
     * Linked work item.
     */
    public MergeRequestLinkedWorkItemCgBuilder workItem(WorkItemCgBuilder selection) {
        return $_field("workItem", selection);
    }

    /**
     * Linked work item.
     */
    public MergeRequestLinkedWorkItemCgBuilder workItem(Consumer<WorkItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItem", new WorkItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked work item.
     */
    public MergeRequestLinkedWorkItemCgBuilder workItem(WorkItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItem", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A relation between a merge request and a work item
 */
public class MergeRequestWorkItemRelationCgBuilder extends CgTypeBuilder<MergeRequestWorkItemRelationCgBuilder> {

    public MergeRequestWorkItemRelationCgBuilder() {
        super("MergeRequestWorkItemRelation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestWorkItemRelationCgBuilder $_addAllFields() {
        $_field("fromMrDescription");
        $_field("id");
        $_field("linkType");
        return this;
    }

    /**
     * Whether the relation was derived from a closing pattern in the merge request description.
     */
    public MergeRequestWorkItemRelationCgBuilder fromMrDescription() {
        return $_field("fromMrDescription");
    }

    /**
     * Whether the relation was derived from a closing pattern in the merge request description.
     */
    public MergeRequestWorkItemRelationCgBuilder fromMrDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fromMrDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the merge request to work item relation.
     */
    public MergeRequestWorkItemRelationCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the merge request to work item relation.
     */
    public MergeRequestWorkItemRelationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of relationship between the merge request and the work item.
     */
    public MergeRequestWorkItemRelationCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * Type of relationship between the merge request and the work item.
     */
    public MergeRequestWorkItemRelationCgBuilder linkType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Related work item.
     */
    public MergeRequestWorkItemRelationCgBuilder workItem(Consumer<WorkItemCgBuilder> selection) {
        return $_field("workItem", new WorkItemCgBuilder(), selection);
    }

    /**
     * Related work item.
     */
    public MergeRequestWorkItemRelationCgBuilder workItem(WorkItemCgBuilder selection) {
        return $_field("workItem", selection);
    }

    /**
     * Related work item.
     */
    public MergeRequestWorkItemRelationCgBuilder workItem(Consumer<WorkItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItem", new WorkItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Related work item.
     */
    public MergeRequestWorkItemRelationCgBuilder workItem(WorkItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItem", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

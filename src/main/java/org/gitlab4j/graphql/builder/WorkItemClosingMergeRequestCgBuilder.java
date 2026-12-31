package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemClosingMergeRequestCgBuilder extends CgTypeBuilder<WorkItemClosingMergeRequestCgBuilder> {

    public WorkItemClosingMergeRequestCgBuilder() {
        super("WorkItemClosingMergeRequest");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemClosingMergeRequestCgBuilder $_addAllFields() {
        $_field("fromMrDescription");
        $_field("id");
        return this;
    }

    /**
     * Whether this merge request link was created by referencing the work item on the merge request description, using the closing pattern.
     */
    public WorkItemClosingMergeRequestCgBuilder fromMrDescription() {
        return $_field("fromMrDescription");
    }

    /**
     * Whether this merge request link was created by referencing the work item on the merge request description, using the closing pattern.
     */
    public WorkItemClosingMergeRequestCgBuilder fromMrDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fromMrDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the closing merge request association.
     */
    public WorkItemClosingMergeRequestCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the closing merge request association.
     */
    public WorkItemClosingMergeRequestCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Related merge request.
     */
    public WorkItemClosingMergeRequestCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Related merge request.
     */
    public WorkItemClosingMergeRequestCgBuilder mergeRequest(MergeRequestCgBuilder selection) {
        return $_field("mergeRequest", selection);
    }

    /**
     * Related merge request.
     */
    public WorkItemClosingMergeRequestCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Related merge request.
     */
    public WorkItemClosingMergeRequestCgBuilder mergeRequest(MergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

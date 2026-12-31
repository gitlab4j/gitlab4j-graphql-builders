package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Link between a GitLab Duo Agent Platform session and a merge request.
 */
public class DuoWorkflowMergeRequestLinkCgBuilder extends CgTypeBuilder<DuoWorkflowMergeRequestLinkCgBuilder> {

    public DuoWorkflowMergeRequestLinkCgBuilder() {
        super("DuoWorkflowMergeRequestLink");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("linkType");
        return this;
    }

    /**
     * Timestamp of when the link was created.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the link was created.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How the merge request relates to the session.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * How the merge request relates to the session.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder linkType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked merge request.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Linked merge request.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder mergeRequest(MergeRequestCgBuilder selection) {
        return $_field("mergeRequest", selection);
    }

    /**
     * Linked merge request.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked merge request.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder mergeRequest(MergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder workflow(Consumer<DuoWorkflowCgBuilder> selection) {
        return $_field("workflow", new DuoWorkflowCgBuilder(), selection);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder workflow(DuoWorkflowCgBuilder selection) {
        return $_field("workflow", selection);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder workflow(Consumer<DuoWorkflowCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflow", new DuoWorkflowCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowMergeRequestLinkCgBuilder workflow(DuoWorkflowCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflow", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

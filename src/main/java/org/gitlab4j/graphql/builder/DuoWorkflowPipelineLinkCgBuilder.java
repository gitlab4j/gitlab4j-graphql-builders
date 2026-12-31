package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Link between a GitLab Duo Agent Platform session and a pipeline.
 */
public class DuoWorkflowPipelineLinkCgBuilder extends CgTypeBuilder<DuoWorkflowPipelineLinkCgBuilder> {

    public DuoWorkflowPipelineLinkCgBuilder() {
        super("DuoWorkflowPipelineLink");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowPipelineLinkCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("linkType");
        return this;
    }

    /**
     * Timestamp of when the link was created.
     */
    public DuoWorkflowPipelineLinkCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the link was created.
     */
    public DuoWorkflowPipelineLinkCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How the pipeline relates to the session.
     */
    public DuoWorkflowPipelineLinkCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * How the pipeline relates to the session.
     */
    public DuoWorkflowPipelineLinkCgBuilder linkType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked pipeline.
     */
    public DuoWorkflowPipelineLinkCgBuilder pipeline(Consumer<PipelineCgBuilder> selection) {
        return $_field("pipeline", new PipelineCgBuilder(), selection);
    }

    /**
     * Linked pipeline.
     */
    public DuoWorkflowPipelineLinkCgBuilder pipeline(PipelineCgBuilder selection) {
        return $_field("pipeline", selection);
    }

    /**
     * Linked pipeline.
     */
    public DuoWorkflowPipelineLinkCgBuilder pipeline(Consumer<PipelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipeline", new PipelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked pipeline.
     */
    public DuoWorkflowPipelineLinkCgBuilder pipeline(PipelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipeline", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowPipelineLinkCgBuilder workflow(Consumer<DuoWorkflowCgBuilder> selection) {
        return $_field("workflow", new DuoWorkflowCgBuilder(), selection);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowPipelineLinkCgBuilder workflow(DuoWorkflowCgBuilder selection) {
        return $_field("workflow", selection);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowPipelineLinkCgBuilder workflow(Consumer<DuoWorkflowCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflow", new DuoWorkflowCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowPipelineLinkCgBuilder workflow(DuoWorkflowCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflow", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

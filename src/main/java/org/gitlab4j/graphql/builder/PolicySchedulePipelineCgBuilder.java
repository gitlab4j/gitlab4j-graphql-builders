package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a pipeline created by a scheduled security policy.
 */
public class PolicySchedulePipelineCgBuilder extends CgTypeBuilder<PolicySchedulePipelineCgBuilder> {

    public PolicySchedulePipelineCgBuilder() {
        super("PolicySchedulePipeline");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicySchedulePipelineCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        return this;
    }

    /**
     * Timestamp when the pipeline was triggered by the schedule.
     */
    public PolicySchedulePipelineCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the pipeline was triggered by the schedule.
     */
    public PolicySchedulePipelineCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the policy schedule pipeline record.
     */
    public PolicySchedulePipelineCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the policy schedule pipeline record.
     */
    public PolicySchedulePipelineCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline created by the scheduled policy.
     */
    public PolicySchedulePipelineCgBuilder pipeline(Consumer<PipelineCgBuilder> selection) {
        return $_field("pipeline", new PipelineCgBuilder(), selection);
    }

    /**
     * Pipeline created by the scheduled policy.
     */
    public PolicySchedulePipelineCgBuilder pipeline(PipelineCgBuilder selection) {
        return $_field("pipeline", selection);
    }

    /**
     * Pipeline created by the scheduled policy.
     */
    public PolicySchedulePipelineCgBuilder pipeline(Consumer<PipelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipeline", new PipelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline created by the scheduled policy.
     */
    public PolicySchedulePipelineCgBuilder pipeline(PipelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipeline", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the pipeline was created for.
     */
    public PolicySchedulePipelineCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the pipeline was created for.
     */
    public PolicySchedulePipelineCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the pipeline was created for.
     */
    public PolicySchedulePipelineCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the pipeline was created for.
     */
    public PolicySchedulePipelineCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

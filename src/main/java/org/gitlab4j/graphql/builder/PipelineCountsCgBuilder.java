package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents pipeline counts for the project
 */
public class PipelineCountsCgBuilder extends CgTypeBuilder<PipelineCountsCgBuilder> {

    public PipelineCountsCgBuilder() {
        super("PipelineCounts");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineCountsCgBuilder $_addAllFields() {
        $_field("all");
        $_field("finished");
        $_field("pending");
        $_field("running");
        return this;
    }

    /**
     * Total number of pipelines for the project.
     */
    public PipelineCountsCgBuilder all() {
        return $_field("all");
    }

    /**
     * Total number of pipelines for the project.
     */
    public PipelineCountsCgBuilder all(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("all", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of pipelines with scope FINISHED for the project
     */
    public PipelineCountsCgBuilder finished() {
        return $_field("finished");
    }

    /**
     * Number of pipelines with scope FINISHED for the project
     */
    public PipelineCountsCgBuilder finished(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("finished", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of pipelines with scope PENDING for the project
     */
    public PipelineCountsCgBuilder pending() {
        return $_field("pending");
    }

    /**
     * Number of pipelines with scope PENDING for the project
     */
    public PipelineCountsCgBuilder pending(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pending", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of pipelines with scope RUNNING for the project
     */
    public PipelineCountsCgBuilder running() {
        return $_field("running");
    }

    /**
     * Number of pipelines with scope RUNNING for the project
     */
    public PipelineCountsCgBuilder running(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("running", new CgFieldBuilder.WithoutArgs(), options);
    }
}

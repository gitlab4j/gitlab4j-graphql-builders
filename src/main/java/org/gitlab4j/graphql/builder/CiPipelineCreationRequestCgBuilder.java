package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Information about an asynchronous pipeline creation request
 */
public class CiPipelineCreationRequestCgBuilder extends CgTypeBuilder<CiPipelineCreationRequestCgBuilder> {

    public CiPipelineCreationRequestCgBuilder() {
        super("CiPipelineCreationRequest");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiPipelineCreationRequestCgBuilder $_addAllFields() {
        $_field("error");
        $_field("id");
        $_field("pipelineId");
        $_field("status");
        $_field("userInitiated");
        return this;
    }

    /**
     * Error message if pipeline creation failed.
     */
    public CiPipelineCreationRequestCgBuilder error() {
        return $_field("error");
    }

    /**
     * Error message if pipeline creation failed.
     */
    public CiPipelineCreationRequestCgBuilder error(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("error", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unique ID of the pipeline creation request.
     */
    public CiPipelineCreationRequestCgBuilder id() {
        return $_field("id");
    }

    /**
     * Unique ID of the pipeline creation request.
     */
    public CiPipelineCreationRequestCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline object created by the request.
     */
    public CiPipelineCreationRequestCgBuilder pipeline(Consumer<PipelineCgBuilder> selection) {
        return $_field("pipeline", new PipelineCgBuilder(), selection);
    }

    /**
     * Pipeline object created by the request.
     */
    public CiPipelineCreationRequestCgBuilder pipeline(PipelineCgBuilder selection) {
        return $_field("pipeline", selection);
    }

    /**
     * Pipeline object created by the request.
     */
    public CiPipelineCreationRequestCgBuilder pipeline(Consumer<PipelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipeline", new PipelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline object created by the request.
     */
    public CiPipelineCreationRequestCgBuilder pipeline(PipelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipeline", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the created pipeline if creation was successful.
     */
    public CiPipelineCreationRequestCgBuilder pipelineId() {
        return $_field("pipelineId");
    }

    /**
     * ID of the created pipeline if creation was successful.
     */
    public CiPipelineCreationRequestCgBuilder pipelineId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current status of the pipeline creation.
     */
    public CiPipelineCreationRequestCgBuilder status() {
        return $_field("status");
    }

    /**
     * Current status of the pipeline creation.
     */
    public CiPipelineCreationRequestCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the pipeline creation was explicitly requested by a user.
     */
    public CiPipelineCreationRequestCgBuilder userInitiated() {
        return $_field("userInitiated");
    }

    /**
     * Indicates whether the pipeline creation was explicitly requested by a user.
     */
    public CiPipelineCreationRequestCgBuilder userInitiated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userInitiated", new CgFieldBuilder.WithoutArgs(), options);
    }
}

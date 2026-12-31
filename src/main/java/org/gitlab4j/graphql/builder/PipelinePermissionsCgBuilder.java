package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PipelinePermissionsCgBuilder extends CgTypeBuilder<PipelinePermissionsCgBuilder> {

    public PipelinePermissionsCgBuilder() {
        super("PipelinePermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelinePermissionsCgBuilder $_addAllFields() {
        $_field("adminPipeline");
        $_field("cancelPipeline");
        $_field("destroyPipeline");
        $_field("updatePipeline");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_pipeline` on this resource
     */
    public PipelinePermissionsCgBuilder adminPipeline() {
        return $_field("adminPipeline");
    }

    /**
     * If `true`, the user can perform `admin_pipeline` on this resource
     */
    public PipelinePermissionsCgBuilder adminPipeline(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminPipeline", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `cancel_pipeline` on this resource
     */
    public PipelinePermissionsCgBuilder cancelPipeline() {
        return $_field("cancelPipeline");
    }

    /**
     * If `true`, the user can perform `cancel_pipeline` on this resource
     */
    public PipelinePermissionsCgBuilder cancelPipeline(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cancelPipeline", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `destroy_pipeline` on this resource
     */
    public PipelinePermissionsCgBuilder destroyPipeline() {
        return $_field("destroyPipeline");
    }

    /**
     * If `true`, the user can perform `destroy_pipeline` on this resource
     */
    public PipelinePermissionsCgBuilder destroyPipeline(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyPipeline", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_pipeline` on this resource
     */
    public PipelinePermissionsCgBuilder updatePipeline() {
        return $_field("updatePipeline");
    }

    /**
     * If `true`, the user can perform `update_pipeline` on this resource
     */
    public PipelinePermissionsCgBuilder updatePipeline(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatePipeline", new CgFieldBuilder.WithoutArgs(), options);
    }
}

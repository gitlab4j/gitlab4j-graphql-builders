package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PipelineSchedulePermissionsCgBuilder extends CgTypeBuilder<PipelineSchedulePermissionsCgBuilder> {

    public PipelineSchedulePermissionsCgBuilder() {
        super("PipelineSchedulePermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineSchedulePermissionsCgBuilder $_addAllFields() {
        $_field("adminPipelineSchedule");
        $_field("playPipelineSchedule");
        $_field("updatePipelineSchedule");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_pipeline_schedule` on this resource
     */
    public PipelineSchedulePermissionsCgBuilder adminPipelineSchedule() {
        return $_field("adminPipelineSchedule");
    }

    /**
     * If `true`, the user can perform `admin_pipeline_schedule` on this resource
     */
    public PipelineSchedulePermissionsCgBuilder adminPipelineSchedule(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminPipelineSchedule", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `play_pipeline_schedule` on this resource
     */
    public PipelineSchedulePermissionsCgBuilder playPipelineSchedule() {
        return $_field("playPipelineSchedule");
    }

    /**
     * If `true`, the user can perform `play_pipeline_schedule` on this resource
     */
    public PipelineSchedulePermissionsCgBuilder playPipelineSchedule(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("playPipelineSchedule", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `take_ownership_pipeline_schedule` on this resource Deprecated in GitLab 15.9: Use admin_pipeline_schedule permission to determine if the user can take ownership of a pipeline schedule.
     *
     * @deprecated Use admin_pipeline_schedule permission to determine if the user can take ownership of a pipeline schedule. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public PipelineSchedulePermissionsCgBuilder takeOwnershipPipelineSchedule() {
        return $_field("takeOwnershipPipelineSchedule");
    }

    /**
     * If `true`, the user can perform `take_ownership_pipeline_schedule` on this resource Deprecated in GitLab 15.9: Use admin_pipeline_schedule permission to determine if the user can take ownership of a pipeline schedule.
     *
     * @deprecated Use admin_pipeline_schedule permission to determine if the user can take ownership of a pipeline schedule. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public PipelineSchedulePermissionsCgBuilder takeOwnershipPipelineSchedule(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("takeOwnershipPipelineSchedule", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_pipeline_schedule` on this resource
     */
    public PipelineSchedulePermissionsCgBuilder updatePipelineSchedule() {
        return $_field("updatePipelineSchedule");
    }

    /**
     * If `true`, the user can perform `update_pipeline_schedule` on this resource
     */
    public PipelineSchedulePermissionsCgBuilder updatePipelineSchedule(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatePipelineSchedule", new CgFieldBuilder.WithoutArgs(), options);
    }
}

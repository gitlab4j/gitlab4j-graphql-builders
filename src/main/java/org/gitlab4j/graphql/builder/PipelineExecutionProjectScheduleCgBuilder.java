package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a project schedule for a pipeline execution policy.
 */
public class PipelineExecutionProjectScheduleCgBuilder extends CgTypeBuilder<PipelineExecutionProjectScheduleCgBuilder> {

    public PipelineExecutionProjectScheduleCgBuilder() {
        super("PipelineExecutionProjectSchedule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineExecutionProjectScheduleCgBuilder $_addAllFields() {
        $_field("cron");
        $_field("cronTimezone");
        $_field("id");
        $_field("nextRunAt");
        $_field("snoozedUntil");
        $_field("timeWindowSeconds");
        return this;
    }

    /**
     * Cron expression for the schedule.
     */
    public PipelineExecutionProjectScheduleCgBuilder cron() {
        return $_field("cron");
    }

    /**
     * Cron expression for the schedule.
     */
    public PipelineExecutionProjectScheduleCgBuilder cron(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cron", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timezone for the cron schedule.
     */
    public PipelineExecutionProjectScheduleCgBuilder cronTimezone() {
        return $_field("cronTimezone");
    }

    /**
     * Timezone for the cron schedule.
     */
    public PipelineExecutionProjectScheduleCgBuilder cronTimezone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cronTimezone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the schedule record.
     */
    public PipelineExecutionProjectScheduleCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the schedule record.
     */
    public PipelineExecutionProjectScheduleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the next scheduled run.
     */
    public PipelineExecutionProjectScheduleCgBuilder nextRunAt() {
        return $_field("nextRunAt");
    }

    /**
     * Timestamp of the next scheduled run.
     */
    public PipelineExecutionProjectScheduleCgBuilder nextRunAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nextRunAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the scheduled pipeline will run for.
     */
    public PipelineExecutionProjectScheduleCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the scheduled pipeline will run for.
     */
    public PipelineExecutionProjectScheduleCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the scheduled pipeline will run for.
     */
    public PipelineExecutionProjectScheduleCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the scheduled pipeline will run for.
     */
    public PipelineExecutionProjectScheduleCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp until which the schedule is snoozed.
     */
    public PipelineExecutionProjectScheduleCgBuilder snoozedUntil() {
        return $_field("snoozedUntil");
    }

    /**
     * Timestamp until which the schedule is snoozed.
     */
    public PipelineExecutionProjectScheduleCgBuilder snoozedUntil(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("snoozedUntil", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time window in seconds for distributing pipeline runs.
     */
    public PipelineExecutionProjectScheduleCgBuilder timeWindowSeconds() {
        return $_field("timeWindowSeconds");
    }

    /**
     * Time window in seconds for distributing pipeline runs.
     */
    public PipelineExecutionProjectScheduleCgBuilder timeWindowSeconds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeWindowSeconds", new CgFieldBuilder.WithoutArgs(), options);
    }
}

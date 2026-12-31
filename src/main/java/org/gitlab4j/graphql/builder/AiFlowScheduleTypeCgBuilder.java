package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a cron-based schedule for an AI flow trigger.
 */
public class AiFlowScheduleTypeCgBuilder extends CgTypeBuilder<AiFlowScheduleTypeCgBuilder> {

    public AiFlowScheduleTypeCgBuilder() {
        super("AiFlowScheduleType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiFlowScheduleTypeCgBuilder $_addAllFields() {
        $_field("active");
        $_field("consecutiveFailureCount");
        $_field("createdAt");
        $_field("cron");
        $_field("cronTimezone");
        $_field("description");
        $_field("id");
        $_field("nextRunAt");
        $_field("updatedAt");
        return this;
    }

    /**
     * Indicates the schedule is active.
     */
    public AiFlowScheduleTypeCgBuilder active() {
        return $_field("active");
    }

    /**
     * Indicates the schedule is active.
     */
    public AiFlowScheduleTypeCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive execution failures.
     */
    public AiFlowScheduleTypeCgBuilder consecutiveFailureCount() {
        return $_field("consecutiveFailureCount");
    }

    /**
     * Number of consecutive execution failures.
     */
    public AiFlowScheduleTypeCgBuilder consecutiveFailureCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("consecutiveFailureCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the flow schedule was created.
     */
    public AiFlowScheduleTypeCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the flow schedule was created.
     */
    public AiFlowScheduleTypeCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cron expression defining the schedule frequency.
     */
    public AiFlowScheduleTypeCgBuilder cron() {
        return $_field("cron");
    }

    /**
     * Cron expression defining the schedule frequency.
     */
    public AiFlowScheduleTypeCgBuilder cron(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cron", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IANA timezone for the cron expression.
     */
    public AiFlowScheduleTypeCgBuilder cronTimezone() {
        return $_field("cronTimezone");
    }

    /**
     * IANA timezone for the cron expression.
     */
    public AiFlowScheduleTypeCgBuilder cronTimezone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cronTimezone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the flow schedule.
     */
    public AiFlowScheduleTypeCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the flow schedule.
     */
    public AiFlowScheduleTypeCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow trigger the schedule executes.
     */
    public AiFlowScheduleTypeCgBuilder flowTrigger(Consumer<AiFlowTriggerTypeCgBuilder> selection) {
        return $_field("flowTrigger", new AiFlowTriggerTypeCgBuilder(), selection);
    }

    /**
     * Flow trigger the schedule executes.
     */
    public AiFlowScheduleTypeCgBuilder flowTrigger(AiFlowTriggerTypeCgBuilder selection) {
        return $_field("flowTrigger", selection);
    }

    /**
     * Flow trigger the schedule executes.
     */
    public AiFlowScheduleTypeCgBuilder flowTrigger(Consumer<AiFlowTriggerTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowTrigger", new AiFlowTriggerTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow trigger the schedule executes.
     */
    public AiFlowScheduleTypeCgBuilder flowTrigger(AiFlowTriggerTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowTrigger", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the flow schedule.
     */
    public AiFlowScheduleTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the flow schedule.
     */
    public AiFlowScheduleTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details of the most recent execution attempt, or null if the schedule has never run.
     */
    public AiFlowScheduleTypeCgBuilder lastRun(Consumer<AiFlowScheduleLastRunCgBuilder> selection) {
        return $_field("lastRun", new AiFlowScheduleLastRunCgBuilder(), selection);
    }

    /**
     * Details of the most recent execution attempt, or null if the schedule has never run.
     */
    public AiFlowScheduleTypeCgBuilder lastRun(AiFlowScheduleLastRunCgBuilder selection) {
        return $_field("lastRun", selection);
    }

    /**
     * Details of the most recent execution attempt, or null if the schedule has never run.
     */
    public AiFlowScheduleTypeCgBuilder lastRun(Consumer<AiFlowScheduleLastRunCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastRun", new AiFlowScheduleLastRunCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details of the most recent execution attempt, or null if the schedule has never run.
     */
    public AiFlowScheduleTypeCgBuilder lastRun(AiFlowScheduleLastRunCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastRun", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the next scheduled execution.
     */
    public AiFlowScheduleTypeCgBuilder nextRunAt() {
        return $_field("nextRunAt");
    }

    /**
     * Timestamp of the next scheduled execution.
     */
    public AiFlowScheduleTypeCgBuilder nextRunAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nextRunAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the flow schedule.
     */
    public AiFlowScheduleTypeCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the flow schedule.
     */
    public AiFlowScheduleTypeCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the flow schedule.
     */
    public AiFlowScheduleTypeCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the flow schedule.
     */
    public AiFlowScheduleTypeCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the flow schedule was last updated.
     */
    public AiFlowScheduleTypeCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the flow schedule was last updated.
     */
    public AiFlowScheduleTypeCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}

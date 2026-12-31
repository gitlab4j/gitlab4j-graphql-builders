package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a test run for a scheduled pipeline execution policy.
 */
public class PolicyScheduleTestRunCgBuilder extends CgTypeBuilder<PolicyScheduleTestRunCgBuilder> {

    public PolicyScheduleTestRunCgBuilder() {
        super("PolicyScheduleTestRun");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyScheduleTestRunCgBuilder $_addAllFields() {
        $_field("completed");
        $_field("createdAt");
        $_field("duration");
        $_field("errorMessage");
        $_field("finishedAt");
        $_field("id");
        $_field("startedAt");
        $_field("state");
        return this;
    }

    /**
     * Whether the test run has completed.
     */
    public PolicyScheduleTestRunCgBuilder completed() {
        return $_field("completed");
    }

    /**
     * Whether the test run has completed.
     */
    public PolicyScheduleTestRunCgBuilder completed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("completed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the test run was created.
     */
    public PolicyScheduleTestRunCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the test run was created.
     */
    public PolicyScheduleTestRunCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duration of the test run in seconds.
     */
    public PolicyScheduleTestRunCgBuilder duration() {
        return $_field("duration");
    }

    /**
     * Duration of the test run in seconds.
     */
    public PolicyScheduleTestRunCgBuilder duration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message if the test run failed.
     */
    public PolicyScheduleTestRunCgBuilder errorMessage() {
        return $_field("errorMessage");
    }

    /**
     * Error message if the test run failed.
     */
    public PolicyScheduleTestRunCgBuilder errorMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errorMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the test run finished.
     */
    public PolicyScheduleTestRunCgBuilder finishedAt() {
        return $_field("finishedAt");
    }

    /**
     * Timestamp when the test run finished.
     */
    public PolicyScheduleTestRunCgBuilder finishedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("finishedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the test run.
     */
    public PolicyScheduleTestRunCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the test run.
     */
    public PolicyScheduleTestRunCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline created by the test run.
     */
    public PolicyScheduleTestRunCgBuilder pipeline(Consumer<PipelineCgBuilder> selection) {
        return $_field("pipeline", new PipelineCgBuilder(), selection);
    }

    /**
     * Pipeline created by the test run.
     */
    public PolicyScheduleTestRunCgBuilder pipeline(PipelineCgBuilder selection) {
        return $_field("pipeline", selection);
    }

    /**
     * Pipeline created by the test run.
     */
    public PolicyScheduleTestRunCgBuilder pipeline(Consumer<PipelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipeline", new PipelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline created by the test run.
     */
    public PolicyScheduleTestRunCgBuilder pipeline(PipelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipeline", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the test run was executed on.
     */
    public PolicyScheduleTestRunCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the test run was executed on.
     */
    public PolicyScheduleTestRunCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the test run was executed on.
     */
    public PolicyScheduleTestRunCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the test run was executed on.
     */
    public PolicyScheduleTestRunCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the test run started.
     */
    public PolicyScheduleTestRunCgBuilder startedAt() {
        return $_field("startedAt");
    }

    /**
     * Timestamp when the test run started.
     */
    public PolicyScheduleTestRunCgBuilder startedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the test run.
     */
    public PolicyScheduleTestRunCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the test run.
     */
    public PolicyScheduleTestRunCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }
}

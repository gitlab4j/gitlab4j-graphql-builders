package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Node in a continuous deployment rollout flow definition tree.
 */
public class CdRolloutStepCgBuilder extends CgTypeBuilder<CdRolloutStepCgBuilder> {

    public CdRolloutStepCgBuilder() {
        super("CdRolloutStep");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdRolloutStepCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("error");
        $_field("finishedAt");
        $_field("id");
        $_field("name");
        $_field("params");
        $_field("parentPath");
        $_field("path");
        $_field("startedAt");
        $_field("state");
        $_field("stepType");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp of when the step was created.
     */
    public CdRolloutStepCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the step was created.
     */
    public CdRolloutStepCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment the step targets, null for steps that target no environment (for example a stage container or a wait step).
     */
    public CdRolloutStepCgBuilder environment(Consumer<CdEnvironmentCgBuilder> selection) {
        return $_field("environment", new CdEnvironmentCgBuilder(), selection);
    }

    /**
     * Environment the step targets, null for steps that target no environment (for example a stage container or a wait step).
     */
    public CdRolloutStepCgBuilder environment(CdEnvironmentCgBuilder selection) {
        return $_field("environment", selection);
    }

    /**
     * Environment the step targets, null for steps that target no environment (for example a stage container or a wait step).
     */
    public CdRolloutStepCgBuilder environment(Consumer<CdEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new CdEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment the step targets, null for steps that target no environment (for example a stage container or a wait step).
     */
    public CdRolloutStepCgBuilder environment(CdEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message of the step, if it failed.
     */
    public CdRolloutStepCgBuilder error() {
        return $_field("error");
    }

    /**
     * Error message of the step, if it failed.
     */
    public CdRolloutStepCgBuilder error(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("error", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the step finished.
     */
    public CdRolloutStepCgBuilder finishedAt() {
        return $_field("finishedAt");
    }

    /**
     * Timestamp of when the step finished.
     */
    public CdRolloutStepCgBuilder finishedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("finishedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the rollout step.
     */
    public CdRolloutStepCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the rollout step.
     */
    public CdRolloutStepCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the step, as defined by the flow definition.
     */
    public CdRolloutStepCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the step, as defined by the flow definition.
     */
    public CdRolloutStepCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Step-specific configuration copied from the flow definition (for example wait seconds or canary service weights).
     */
    public CdRolloutStepCgBuilder params() {
        return $_field("params");
    }

    /**
     * Step-specific configuration copied from the flow definition (for example wait seconds or canary service weights).
     */
    public CdRolloutStepCgBuilder params(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("params", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the parent step, null for a top-level step.
     */
    public CdRolloutStepCgBuilder parentPath() {
        return $_field("parentPath");
    }

    /**
     * Path of the parent step, null for a top-level step.
     */
    public CdRolloutStepCgBuilder parentPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parentPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of the step in the flow definition tree (for example "0", "0.1").
     */
    public CdRolloutStepCgBuilder path() {
        return $_field("path");
    }

    /**
     * Position of the step in the flow definition tree (for example "0", "0.1").
     */
    public CdRolloutStepCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the step started.
     */
    public CdRolloutStepCgBuilder startedAt() {
        return $_field("startedAt");
    }

    /**
     * Timestamp of when the step started.
     */
    public CdRolloutStepCgBuilder startedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the step.
     */
    public CdRolloutStepCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the step.
     */
    public CdRolloutStepCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the step, as defined by the flow definition (for example "com.gitlab.cd.steps.stage" or a deploy driver step type).
     */
    public CdRolloutStepCgBuilder stepType() {
        return $_field("stepType");
    }

    /**
     * Type of the step, as defined by the flow definition (for example "com.gitlab.cd.steps.stage" or a deploy driver step type).
     */
    public CdRolloutStepCgBuilder stepType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stepType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Nested steps, for a stage step. Empty for any other step type.
     */
    public CdRolloutStepCgBuilder steps(Consumer<CdRolloutStepCgBuilder> selection) {
        return $_field("steps", new CdRolloutStepCgBuilder(), selection);
    }

    /**
     * Nested steps, for a stage step. Empty for any other step type.
     */
    public CdRolloutStepCgBuilder steps(CdRolloutStepCgBuilder selection) {
        return $_field("steps", selection);
    }

    /**
     * Nested steps, for a stage step. Empty for any other step type.
     */
    public CdRolloutStepCgBuilder steps(Consumer<CdRolloutStepCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("steps", new CdRolloutStepCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Nested steps, for a stage step. Empty for any other step type.
     */
    public CdRolloutStepCgBuilder steps(CdRolloutStepCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("steps", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the step was last updated.
     */
    public CdRolloutStepCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the step was last updated.
     */
    public CdRolloutStepCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}

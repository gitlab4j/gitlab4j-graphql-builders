package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Node in a continuous deployment flow definition step tree, computed from its YAML and not persisted.
 */
public class CdDefinitionStepCgBuilder extends CgTypeBuilder<CdDefinitionStepCgBuilder> {

    public CdDefinitionStepCgBuilder() {
        super("CdDefinitionStep");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdDefinitionStepCgBuilder $_addAllFields() {
        $_field("name");
        $_field("params");
        $_field("parentPath");
        $_field("path");
        $_field("stepType");
        return this;
    }

    /**
     * Environment the step targets, null for steps that target no environment (for example a stage container or a wait step) or that name an environment that does not exist.
     */
    public CdDefinitionStepCgBuilder environment(Consumer<CdEnvironmentCgBuilder> selection) {
        return $_field("environment", new CdEnvironmentCgBuilder(), selection);
    }

    /**
     * Environment the step targets, null for steps that target no environment (for example a stage container or a wait step) or that name an environment that does not exist.
     */
    public CdDefinitionStepCgBuilder environment(CdEnvironmentCgBuilder selection) {
        return $_field("environment", selection);
    }

    /**
     * Environment the step targets, null for steps that target no environment (for example a stage container or a wait step) or that name an environment that does not exist.
     */
    public CdDefinitionStepCgBuilder environment(Consumer<CdEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new CdEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment the step targets, null for steps that target no environment (for example a stage container or a wait step) or that name an environment that does not exist.
     */
    public CdDefinitionStepCgBuilder environment(CdEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the step, as defined by the flow definition.
     */
    public CdDefinitionStepCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the step, as defined by the flow definition.
     */
    public CdDefinitionStepCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Step-specific configuration copied from the flow definition (for example wait seconds or canary service weights).
     */
    public CdDefinitionStepCgBuilder params() {
        return $_field("params");
    }

    /**
     * Step-specific configuration copied from the flow definition (for example wait seconds or canary service weights).
     */
    public CdDefinitionStepCgBuilder params(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("params", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the parent step, null for a top-level step.
     */
    public CdDefinitionStepCgBuilder parentPath() {
        return $_field("parentPath");
    }

    /**
     * Path of the parent step, null for a top-level step.
     */
    public CdDefinitionStepCgBuilder parentPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parentPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of the step in the flow definition tree (for example "0", "0.1").
     */
    public CdDefinitionStepCgBuilder path() {
        return $_field("path");
    }

    /**
     * Position of the step in the flow definition tree (for example "0", "0.1").
     */
    public CdDefinitionStepCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the step, as defined by the flow definition (for example "com.gitlab.cd.steps.stage" or a deploy driver step type).
     */
    public CdDefinitionStepCgBuilder stepType() {
        return $_field("stepType");
    }

    /**
     * Type of the step, as defined by the flow definition (for example "com.gitlab.cd.steps.stage" or a deploy driver step type).
     */
    public CdDefinitionStepCgBuilder stepType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stepType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Nested steps, for a stage step. Empty for any other step type.
     */
    public CdDefinitionStepCgBuilder steps(Consumer<CdDefinitionStepCgBuilder> selection) {
        return $_field("steps", new CdDefinitionStepCgBuilder(), selection);
    }

    /**
     * Nested steps, for a stage step. Empty for any other step type.
     */
    public CdDefinitionStepCgBuilder steps(CdDefinitionStepCgBuilder selection) {
        return $_field("steps", selection);
    }

    /**
     * Nested steps, for a stage step. Empty for any other step type.
     */
    public CdDefinitionStepCgBuilder steps(Consumer<CdDefinitionStepCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("steps", new CdDefinitionStepCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Nested steps, for a stage step. Empty for any other step type.
     */
    public CdDefinitionStepCgBuilder steps(CdDefinitionStepCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("steps", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

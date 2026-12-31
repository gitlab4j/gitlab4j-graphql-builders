package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment application flow definition.
 */
public class CdApplicationFlowDefinitionCgBuilder extends CgTypeBuilder<CdApplicationFlowDefinitionCgBuilder> {

    public CdApplicationFlowDefinitionCgBuilder() {
        super("CdApplicationFlowDefinition");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdApplicationFlowDefinitionCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("updatedAt");
        $_field("version");
        return this;
    }

    /**
     * Application the flow definition belongs to.
     */
    public CdApplicationFlowDefinitionCgBuilder application(Consumer<CdApplicationCgBuilder> selection) {
        return $_field("application", new CdApplicationCgBuilder(), selection);
    }

    /**
     * Application the flow definition belongs to.
     */
    public CdApplicationFlowDefinitionCgBuilder application(CdApplicationCgBuilder selection) {
        return $_field("application", selection);
    }

    /**
     * Application the flow definition belongs to.
     */
    public CdApplicationFlowDefinitionCgBuilder application(Consumer<CdApplicationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("application", new CdApplicationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Application the flow definition belongs to.
     */
    public CdApplicationFlowDefinitionCgBuilder application(CdApplicationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("application", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the application flow definition was created.
     */
    public CdApplicationFlowDefinitionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the application flow definition was created.
     */
    public CdApplicationFlowDefinitionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Body of the application flow definition. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationFlowDefinitionCgBuilder definition() {
        return $_field("definition");
    }

    /**
     * Body of the application flow definition. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationFlowDefinitionCgBuilder definition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("definition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Top-level nodes of the flow definition's static step tree, computed from its YAML and not persisted. A stage node exposes its nested steps through its own `steps` field. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdApplicationFlowDefinitionCgBuilder definitionSteps(Consumer<CdDefinitionStepCgBuilder> selection) {
        return $_field("definitionSteps", new CdDefinitionStepCgBuilder(), selection);
    }

    /**
     * Top-level nodes of the flow definition's static step tree, computed from its YAML and not persisted. A stage node exposes its nested steps through its own `steps` field. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdApplicationFlowDefinitionCgBuilder definitionSteps(CdDefinitionStepCgBuilder selection) {
        return $_field("definitionSteps", selection);
    }

    /**
     * Top-level nodes of the flow definition's static step tree, computed from its YAML and not persisted. A stage node exposes its nested steps through its own `steps` field. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdApplicationFlowDefinitionCgBuilder definitionSteps(Consumer<CdDefinitionStepCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("definitionSteps", new CdDefinitionStepCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Top-level nodes of the flow definition's static step tree, computed from its YAML and not persisted. A stage node exposes its nested steps through its own `steps` field. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdApplicationFlowDefinitionCgBuilder definitionSteps(CdDefinitionStepCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("definitionSteps", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the application flow definition.
     */
    public CdApplicationFlowDefinitionCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the application flow definition.
     */
    public CdApplicationFlowDefinitionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the application flow definition was last updated.
     */
    public CdApplicationFlowDefinitionCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the application flow definition was last updated.
     */
    public CdApplicationFlowDefinitionCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the application flow definition.
     */
    public CdApplicationFlowDefinitionCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the application flow definition.
     */
    public CdApplicationFlowDefinitionCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ComplianceFrameworkInputCgBuilder extends CgInputBuilder<ComplianceFrameworkInputCgBuilder> {

    public ComplianceFrameworkInputCgBuilder() {
        super("ComplianceFrameworkInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ComplianceFrameworkInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("description");
        $_field("color");
        $_field("default");
        $_field("pipelineConfigurationFullPath");
        $_field("projects");
        return this;
    }

    /**
     * New name for the compliance framework.
     */
    public ComplianceFrameworkInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * New name for the compliance framework.
     */
    public ComplianceFrameworkInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * New description for the compliance framework.
     */
    public ComplianceFrameworkInputCgBuilder description() {
        return $_field("description");
    }

    /**
     * New description for the compliance framework.
     */
    public ComplianceFrameworkInputCgBuilder description(Consumer<CgInputFieldBuilder> options) {
        return $_field("description", options);
    }

    /**
     * New color representation of the compliance framework in hex format. e.g. #FCA121.
     */
    public ComplianceFrameworkInputCgBuilder color() {
        return $_field("color");
    }

    /**
     * New color representation of the compliance framework in hex format. e.g. #FCA121.
     */
    public ComplianceFrameworkInputCgBuilder color(Consumer<CgInputFieldBuilder> options) {
        return $_field("color", options);
    }

    /**
     * Set the compliance framework as the default framework for the group.
     */
    public ComplianceFrameworkInputCgBuilder default_() {
        return $_field("default");
    }

    /**
     * Set the compliance framework as the default framework for the group.
     */
    public ComplianceFrameworkInputCgBuilder default_(Consumer<CgInputFieldBuilder> options) {
        return $_field("default", options);
    }

    /**
     * Full path of the compliance pipeline configuration stored in a project repository, such as `.gitlab/.compliance-gitlab-ci.yml@compliance/hipaa`. Ultimate only. Deprecated in GitLab 17.4: Use pipeline execution policies instead.
     *
     * @deprecated Use pipeline execution policies instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public ComplianceFrameworkInputCgBuilder pipelineConfigurationFullPath() {
        return $_field("pipelineConfigurationFullPath");
    }

    /**
     * Full path of the compliance pipeline configuration stored in a project repository, such as `.gitlab/.compliance-gitlab-ci.yml@compliance/hipaa`. Ultimate only. Deprecated in GitLab 17.4: Use pipeline execution policies instead.
     *
     * @deprecated Use pipeline execution policies instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public ComplianceFrameworkInputCgBuilder pipelineConfigurationFullPath(Consumer<CgInputFieldBuilder> options) {
        return $_field("pipelineConfigurationFullPath", options);
    }

    /**
     * Projects to add or remove from the compliance framework.
     */
    public ComplianceFrameworkInputCgBuilder projects() {
        return $_field("projects");
    }

    /**
     * Projects to add or remove from the compliance framework.
     */
    public ComplianceFrameworkInputCgBuilder projects(Consumer<ComplianceFrameworkProjectInputCgBuilder> selection) {
        return $_field("projects", new ComplianceFrameworkProjectInputCgBuilder(), selection);
    }

    /**
     * Projects to add or remove from the compliance framework.
     */
    public ComplianceFrameworkInputCgBuilder projects(Consumer<ComplianceFrameworkProjectInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("projects", new ComplianceFrameworkProjectInputCgBuilder(), selection, options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Duo Agent Platform enablement status checks.
 */
public class DuoWorkflowEnablementCgBuilder extends CgTypeBuilder<DuoWorkflowEnablementCgBuilder> {

    public DuoWorkflowEnablementCgBuilder() {
        super("DuoWorkflowEnablement");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowEnablementCgBuilder $_addAllFields() {
        $_field("enabled");
        $_field("enabledFoundationalFlows");
        $_field("foundationalFlowsEnabled");
        $_field("remoteFlowsEnabled");
        return this;
    }

    /**
     * Enablement checks.
     */
    public DuoWorkflowEnablementCgBuilder checks(Consumer<DuoWorkflowEnablementCheckCgBuilder> selection) {
        return $_field("checks", new DuoWorkflowEnablementCheckCgBuilder(), selection);
    }

    /**
     * Enablement checks.
     */
    public DuoWorkflowEnablementCgBuilder checks(DuoWorkflowEnablementCheckCgBuilder selection) {
        return $_field("checks", selection);
    }

    /**
     * Enablement checks.
     */
    public DuoWorkflowEnablementCgBuilder checks(Consumer<DuoWorkflowEnablementCheckCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checks", new DuoWorkflowEnablementCheckCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Enablement checks.
     */
    public DuoWorkflowEnablementCgBuilder checks(DuoWorkflowEnablementCheckCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checks", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the user can create Duo Workflows for CI in the project. Introduced in GitLab 18.9: Status: Experiment.
     */
    public DuoWorkflowEnablementCgBuilder createDuoWorkflowForCiAllowed() {
        return $_field("createDuoWorkflowForCiAllowed");
    }

    /**
     * Indicates whether the user can create Duo Workflows for CI in the project. Introduced in GitLab 18.9: Status: Experiment.
     */
    public DuoWorkflowEnablementCgBuilder createDuoWorkflowForCiAllowed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createDuoWorkflowForCiAllowed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether Duo Agent Platform is enabled for current user and the project.
     */
    public DuoWorkflowEnablementCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether Duo Agent Platform is enabled for current user and the project.
     */
    public DuoWorkflowEnablementCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * References of the foundational flows enabled for the project, for example "code_review/v1".
     */
    public DuoWorkflowEnablementCgBuilder enabledFoundationalFlows() {
        return $_field("enabledFoundationalFlows");
    }

    /**
     * References of the foundational flows enabled for the project, for example "code_review/v1".
     */
    public DuoWorkflowEnablementCgBuilder enabledFoundationalFlows(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabledFoundationalFlows", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if Duo Agent Platform foundational flows are enabled for the project.
     */
    public DuoWorkflowEnablementCgBuilder foundationalFlowsEnabled() {
        return $_field("foundationalFlowsEnabled");
    }

    /**
     * Indicates if Duo Agent Platform foundational flows are enabled for the project.
     */
    public DuoWorkflowEnablementCgBuilder foundationalFlowsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("foundationalFlowsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if Duo Agent Platform remote flows are enabled for the project.
     */
    public DuoWorkflowEnablementCgBuilder remoteFlowsEnabled() {
        return $_field("remoteFlowsEnabled");
    }

    /**
     * Indicates if Duo Agent Platform remote flows are enabled for the project.
     */
    public DuoWorkflowEnablementCgBuilder remoteFlowsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("remoteFlowsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }
}

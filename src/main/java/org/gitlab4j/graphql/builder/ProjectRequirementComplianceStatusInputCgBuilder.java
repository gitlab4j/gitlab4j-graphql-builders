package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ProjectRequirementComplianceStatusInputCgBuilder extends CgInputBuilder<ProjectRequirementComplianceStatusInputCgBuilder> {

    public ProjectRequirementComplianceStatusInputCgBuilder() {
        super("ProjectRequirementComplianceStatusInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ProjectRequirementComplianceStatusInputCgBuilder $_addAllFields() {
        $_field("requirementId");
        $_field("frameworkId");
        return this;
    }

    /**
     * Filter compliance requirement statuses by compliance requirement.
     */
    public ProjectRequirementComplianceStatusInputCgBuilder requirementId() {
        return $_field("requirementId");
    }

    /**
     * Filter compliance requirement statuses by compliance requirement.
     */
    public ProjectRequirementComplianceStatusInputCgBuilder requirementId(Consumer<CgInputFieldBuilder> options) {
        return $_field("requirementId", options);
    }

    /**
     * Filter compliance requirement statuses by compliance framework.
     */
    public ProjectRequirementComplianceStatusInputCgBuilder frameworkId() {
        return $_field("frameworkId");
    }

    /**
     * Filter compliance requirement statuses by compliance framework.
     */
    public ProjectRequirementComplianceStatusInputCgBuilder frameworkId(Consumer<CgInputFieldBuilder> options) {
        return $_field("frameworkId", options);
    }
}

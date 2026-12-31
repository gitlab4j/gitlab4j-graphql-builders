package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class GroupProjectRequirementComplianceStatusInputCgBuilder extends CgInputBuilder<GroupProjectRequirementComplianceStatusInputCgBuilder> {

    public GroupProjectRequirementComplianceStatusInputCgBuilder() {
        super("GroupProjectRequirementComplianceStatusInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public GroupProjectRequirementComplianceStatusInputCgBuilder $_addAllFields() {
        $_field("requirementId");
        $_field("frameworkId");
        $_field("projectId");
        return this;
    }

    /**
     * Filter compliance requirement statuses by compliance requirement.
     */
    public GroupProjectRequirementComplianceStatusInputCgBuilder requirementId() {
        return $_field("requirementId");
    }

    /**
     * Filter compliance requirement statuses by compliance requirement.
     */
    public GroupProjectRequirementComplianceStatusInputCgBuilder requirementId(Consumer<CgInputFieldBuilder> options) {
        return $_field("requirementId", options);
    }

    /**
     * Filter compliance requirement statuses by compliance framework.
     */
    public GroupProjectRequirementComplianceStatusInputCgBuilder frameworkId() {
        return $_field("frameworkId");
    }

    /**
     * Filter compliance requirement statuses by compliance framework.
     */
    public GroupProjectRequirementComplianceStatusInputCgBuilder frameworkId(Consumer<CgInputFieldBuilder> options) {
        return $_field("frameworkId", options);
    }

    /**
     * Filter compliance requirement statuses by project.
     */
    public GroupProjectRequirementComplianceStatusInputCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * Filter compliance requirement statuses by project.
     */
    public GroupProjectRequirementComplianceStatusInputCgBuilder projectId(Consumer<CgInputFieldBuilder> options) {
        return $_field("projectId", options);
    }
}

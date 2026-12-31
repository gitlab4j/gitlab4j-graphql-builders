package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ProjectComplianceControlStatusInputCgBuilder extends CgInputBuilder<ProjectComplianceControlStatusInputCgBuilder> {

    public ProjectComplianceControlStatusInputCgBuilder() {
        super("ProjectComplianceControlStatusInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ProjectComplianceControlStatusInputCgBuilder $_addAllFields() {
        $_field("complianceRequirementId");
        return this;
    }

    /**
     * Compliance requirement id of the statuses.
     */
    public ProjectComplianceControlStatusInputCgBuilder complianceRequirementId() {
        return $_field("complianceRequirementId");
    }

    /**
     * Compliance requirement id of the statuses.
     */
    public ProjectComplianceControlStatusInputCgBuilder complianceRequirementId(Consumer<CgInputFieldBuilder> options) {
        return $_field("complianceRequirementId", options);
    }
}

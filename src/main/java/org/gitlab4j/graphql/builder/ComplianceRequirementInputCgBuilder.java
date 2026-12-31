package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ComplianceRequirementInputCgBuilder extends CgInputBuilder<ComplianceRequirementInputCgBuilder> {

    public ComplianceRequirementInputCgBuilder() {
        super("ComplianceRequirementInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ComplianceRequirementInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("description");
        $_field("complianceRequirementsControls");
        return this;
    }

    /**
     * New name for the compliance requirement.
     */
    public ComplianceRequirementInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * New name for the compliance requirement.
     */
    public ComplianceRequirementInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * New description for the compliance requirement.
     */
    public ComplianceRequirementInputCgBuilder description() {
        return $_field("description");
    }

    /**
     * New description for the compliance requirement.
     */
    public ComplianceRequirementInputCgBuilder description(Consumer<CgInputFieldBuilder> options) {
        return $_field("description", options);
    }

    /**
     * Compliance controls of the compliance requirement.
     */
    public ComplianceRequirementInputCgBuilder complianceRequirementsControls() {
        return $_field("complianceRequirementsControls");
    }

    /**
     * Compliance controls of the compliance requirement.
     */
    public ComplianceRequirementInputCgBuilder complianceRequirementsControls(Consumer<ComplianceRequirementsControlInputCgBuilder> selection) {
        return $_field("complianceRequirementsControls", new ComplianceRequirementsControlInputCgBuilder(), selection);
    }

    /**
     * Compliance controls of the compliance requirement.
     */
    public ComplianceRequirementInputCgBuilder complianceRequirementsControls(Consumer<ComplianceRequirementsControlInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("complianceRequirementsControls", new ComplianceRequirementsControlInputCgBuilder(), selection, options);
    }
}

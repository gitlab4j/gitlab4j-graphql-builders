package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ComplianceStandardsAdherenceInputCgBuilder extends CgInputBuilder<ComplianceStandardsAdherenceInputCgBuilder> {

    public ComplianceStandardsAdherenceInputCgBuilder() {
        super("ComplianceStandardsAdherenceInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ComplianceStandardsAdherenceInputCgBuilder $_addAllFields() {
        $_field("checkName");
        $_field("standard");
        $_field("projectIds");
        return this;
    }

    /**
     * Name of the check for the compliance standard.
     */
    public ComplianceStandardsAdherenceInputCgBuilder checkName() {
        return $_field("checkName");
    }

    /**
     * Name of the check for the compliance standard.
     */
    public ComplianceStandardsAdherenceInputCgBuilder checkName(Consumer<CgInputFieldBuilder> options) {
        return $_field("checkName", options);
    }

    /**
     * Name of the compliance standard.
     */
    public ComplianceStandardsAdherenceInputCgBuilder standard() {
        return $_field("standard");
    }

    /**
     * Name of the compliance standard.
     */
    public ComplianceStandardsAdherenceInputCgBuilder standard(Consumer<CgInputFieldBuilder> options) {
        return $_field("standard", options);
    }

    /**
     * Filter compliance standards adherence by project.
     */
    public ComplianceStandardsAdherenceInputCgBuilder projectIds() {
        return $_field("projectIds");
    }

    /**
     * Filter compliance standards adherence by project.
     */
    public ComplianceStandardsAdherenceInputCgBuilder projectIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("projectIds", options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ComplianceStandardsProjectAdherenceInputCgBuilder extends CgInputBuilder<ComplianceStandardsProjectAdherenceInputCgBuilder> {

    public ComplianceStandardsProjectAdherenceInputCgBuilder() {
        super("ComplianceStandardsProjectAdherenceInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ComplianceStandardsProjectAdherenceInputCgBuilder $_addAllFields() {
        $_field("checkName");
        $_field("standard");
        return this;
    }

    /**
     * Name of the check for the compliance standard.
     */
    public ComplianceStandardsProjectAdherenceInputCgBuilder checkName() {
        return $_field("checkName");
    }

    /**
     * Name of the check for the compliance standard.
     */
    public ComplianceStandardsProjectAdherenceInputCgBuilder checkName(Consumer<CgInputFieldBuilder> options) {
        return $_field("checkName", options);
    }

    /**
     * Name of the compliance standard.
     */
    public ComplianceStandardsProjectAdherenceInputCgBuilder standard() {
        return $_field("standard");
    }

    /**
     * Name of the compliance standard.
     */
    public ComplianceStandardsProjectAdherenceInputCgBuilder standard(Consumer<CgInputFieldBuilder> options) {
        return $_field("standard", options);
    }
}

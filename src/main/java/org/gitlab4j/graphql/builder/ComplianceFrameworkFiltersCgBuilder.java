package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ComplianceFrameworkFiltersCgBuilder extends CgInputBuilder<ComplianceFrameworkFiltersCgBuilder> {

    public ComplianceFrameworkFiltersCgBuilder() {
        super("ComplianceFrameworkFilters");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ComplianceFrameworkFiltersCgBuilder $_addAllFields() {
        $_field("id");
        $_field("ids");
        $_field("not");
        $_field("presenceFilter");
        return this;
    }

    /**
     * ID of the compliance framework.
     */
    public ComplianceFrameworkFiltersCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the compliance framework.
     */
    public ComplianceFrameworkFiltersCgBuilder id(Consumer<CgInputFieldBuilder> options) {
        return $_field("id", options);
    }

    /**
     * IDs of the compliance framework.
     */
    public ComplianceFrameworkFiltersCgBuilder ids() {
        return $_field("ids");
    }

    /**
     * IDs of the compliance framework.
     */
    public ComplianceFrameworkFiltersCgBuilder ids(Consumer<CgInputFieldBuilder> options) {
        return $_field("ids", options);
    }

    /**
     * Negated compliance framework filter input.
     */
    public ComplianceFrameworkFiltersCgBuilder not() {
        return $_field("not");
    }

    /**
     * Negated compliance framework filter input.
     */
    public ComplianceFrameworkFiltersCgBuilder not(Consumer<NegatedComplianceFrameworkFiltersCgBuilder> selection) {
        return $_field("not", new NegatedComplianceFrameworkFiltersCgBuilder(), selection);
    }

    /**
     * Negated compliance framework filter input.
     */
    public ComplianceFrameworkFiltersCgBuilder not(Consumer<NegatedComplianceFrameworkFiltersCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("not", new NegatedComplianceFrameworkFiltersCgBuilder(), selection, options);
    }

    /**
     * Checks presence of compliance framework of the project, "none" and "any" values are supported.
     */
    public ComplianceFrameworkFiltersCgBuilder presenceFilter() {
        return $_field("presenceFilter");
    }

    /**
     * Checks presence of compliance framework of the project, "none" and "any" values are supported.
     */
    public ComplianceFrameworkFiltersCgBuilder presenceFilter(Consumer<CgInputFieldBuilder> options) {
        return $_field("presenceFilter", options);
    }
}

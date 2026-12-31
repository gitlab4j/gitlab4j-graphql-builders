package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class NegatedComplianceFrameworkFiltersCgBuilder extends CgInputBuilder<NegatedComplianceFrameworkFiltersCgBuilder> {

    public NegatedComplianceFrameworkFiltersCgBuilder() {
        super("NegatedComplianceFrameworkFilters");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public NegatedComplianceFrameworkFiltersCgBuilder $_addAllFields() {
        $_field("id");
        $_field("ids");
        return this;
    }

    /**
     * ID of the compliance framework.
     */
    public NegatedComplianceFrameworkFiltersCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the compliance framework.
     */
    public NegatedComplianceFrameworkFiltersCgBuilder id(Consumer<CgInputFieldBuilder> options) {
        return $_field("id", options);
    }

    /**
     * IDs of the compliance framework.
     */
    public NegatedComplianceFrameworkFiltersCgBuilder ids() {
        return $_field("ids");
    }

    /**
     * IDs of the compliance framework.
     */
    public NegatedComplianceFrameworkFiltersCgBuilder ids(Consumer<CgInputFieldBuilder> options) {
        return $_field("ids", options);
    }
}

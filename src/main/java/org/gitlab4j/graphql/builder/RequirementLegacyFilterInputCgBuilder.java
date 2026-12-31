package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class RequirementLegacyFilterInputCgBuilder extends CgInputBuilder<RequirementLegacyFilterInputCgBuilder> {

    public RequirementLegacyFilterInputCgBuilder() {
        super("RequirementLegacyFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public RequirementLegacyFilterInputCgBuilder $_addAllFields() {
        $_field("legacyIids");
        return this;
    }

    /**
     * List of legacy requirement IIDs of work items. or example `["1", "2"]`.
     */
    public RequirementLegacyFilterInputCgBuilder legacyIids() {
        return $_field("legacyIids");
    }

    /**
     * List of legacy requirement IIDs of work items. or example `["1", "2"]`.
     */
    public RequirementLegacyFilterInputCgBuilder legacyIids(Consumer<CgInputFieldBuilder> options) {
        return $_field("legacyIids", options);
    }
}

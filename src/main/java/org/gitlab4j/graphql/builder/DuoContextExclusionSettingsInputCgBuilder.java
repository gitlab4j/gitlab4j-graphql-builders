package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Input for Duo context exclusion settings
 */
public class DuoContextExclusionSettingsInputCgBuilder extends CgInputBuilder<DuoContextExclusionSettingsInputCgBuilder> {

    public DuoContextExclusionSettingsInputCgBuilder() {
        super("DuoContextExclusionSettingsInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public DuoContextExclusionSettingsInputCgBuilder $_addAllFields() {
        $_field("exclusionRules");
        return this;
    }

    /**
     * List of rules for excluding files from Duo context.
     */
    public DuoContextExclusionSettingsInputCgBuilder exclusionRules() {
        return $_field("exclusionRules");
    }

    /**
     * List of rules for excluding files from Duo context.
     */
    public DuoContextExclusionSettingsInputCgBuilder exclusionRules(Consumer<CgInputFieldBuilder> options) {
        return $_field("exclusionRules", options);
    }
}

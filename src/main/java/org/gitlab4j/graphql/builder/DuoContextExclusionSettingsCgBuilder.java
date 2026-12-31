package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Settings for Duo context exclusion rules
 */
public class DuoContextExclusionSettingsCgBuilder extends CgTypeBuilder<DuoContextExclusionSettingsCgBuilder> {

    public DuoContextExclusionSettingsCgBuilder() {
        super("DuoContextExclusionSettings");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoContextExclusionSettingsCgBuilder $_addAllFields() {
        $_field("exclusionRules");
        return this;
    }

    /**
     * List of rules for excluding files from Duo context.
     */
    public DuoContextExclusionSettingsCgBuilder exclusionRules() {
        return $_field("exclusionRules");
    }

    /**
     * List of rules for excluding files from Duo context.
     */
    public DuoContextExclusionSettingsCgBuilder exclusionRules(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("exclusionRules", new CgFieldBuilder.WithoutArgs(), options);
    }
}

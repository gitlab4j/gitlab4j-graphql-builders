package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Group of rules for a set of trigger conditions.
 */
public class AiCatalogTriggerConditionsGroupInputCgBuilder extends CgInputBuilder<AiCatalogTriggerConditionsGroupInputCgBuilder> {

    public AiCatalogTriggerConditionsGroupInputCgBuilder() {
        super("AiCatalogTriggerConditionsGroupInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiCatalogTriggerConditionsGroupInputCgBuilder $_addAllFields() {
        $_field("match");
        $_field("rules");
        return this;
    }

    /**
     * Strategy used to match the rules in the group.
     */
    public AiCatalogTriggerConditionsGroupInputCgBuilder match() {
        return $_field("match");
    }

    /**
     * Strategy used to match the rules in the group.
     */
    public AiCatalogTriggerConditionsGroupInputCgBuilder match(Consumer<CgInputFieldBuilder> options) {
        return $_field("match", options);
    }

    /**
     * Rules in the group.
     */
    public AiCatalogTriggerConditionsGroupInputCgBuilder rules() {
        return $_field("rules");
    }

    /**
     * Rules in the group.
     */
    public AiCatalogTriggerConditionsGroupInputCgBuilder rules(Consumer<AiCatalogTriggerConditionsRuleItemInputCgBuilder> selection) {
        return $_field("rules", new AiCatalogTriggerConditionsRuleItemInputCgBuilder(), selection);
    }

    /**
     * Rules in the group.
     */
    public AiCatalogTriggerConditionsGroupInputCgBuilder rules(Consumer<AiCatalogTriggerConditionsRuleItemInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("rules", new AiCatalogTriggerConditionsRuleItemInputCgBuilder(), selection, options);
    }
}

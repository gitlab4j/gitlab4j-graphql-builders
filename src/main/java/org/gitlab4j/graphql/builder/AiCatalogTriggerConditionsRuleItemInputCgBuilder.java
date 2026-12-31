package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Item within a trigger conditions group. Provide either the rule fields (`field`, `operator`, `value`) or `rules` for a nested group, but not both. `match` can only be provided with `rules`.
 */
public class AiCatalogTriggerConditionsRuleItemInputCgBuilder extends CgInputBuilder<AiCatalogTriggerConditionsRuleItemInputCgBuilder> {

    public AiCatalogTriggerConditionsRuleItemInputCgBuilder() {
        super("AiCatalogTriggerConditionsRuleItemInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AiCatalogTriggerConditionsRuleItemInputCgBuilder $_addAllFields() {
        $_field("field");
        $_field("operator");
        $_field("value");
        $_field("match");
        $_field("rules");
        return this;
    }

    /**
     * Field the rule applies to.
     */
    public AiCatalogTriggerConditionsRuleItemInputCgBuilder field() {
        return $_field("field");
    }

    /**
     * Field the rule applies to.
     */
    public AiCatalogTriggerConditionsRuleItemInputCgBuilder field(Consumer<CgInputFieldBuilder> options) {
        return $_field("field", options);
    }

    /**
     * Operator used to compare the field to the value.
     */
    public AiCatalogTriggerConditionsRuleItemInputCgBuilder operator() {
        return $_field("operator");
    }

    /**
     * Operator used to compare the field to the value.
     */
    public AiCatalogTriggerConditionsRuleItemInputCgBuilder operator(Consumer<CgInputFieldBuilder> options) {
        return $_field("operator", options);
    }

    /**
     * Value to compare the field against.
     */
    public AiCatalogTriggerConditionsRuleItemInputCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value to compare the field against.
     */
    public AiCatalogTriggerConditionsRuleItemInputCgBuilder value(Consumer<CgInputFieldBuilder> options) {
        return $_field("value", options);
    }

    /**
     * Strategy used to match the rules in the nested group.
     */
    public AiCatalogTriggerConditionsRuleItemInputCgBuilder match() {
        return $_field("match");
    }

    /**
     * Strategy used to match the rules in the nested group.
     */
    public AiCatalogTriggerConditionsRuleItemInputCgBuilder match(Consumer<CgInputFieldBuilder> options) {
        return $_field("match", options);
    }

    /**
     * Rules in the nested group.
     */
    public AiCatalogTriggerConditionsRuleItemInputCgBuilder rules() {
        return $_field("rules");
    }

    /**
     * Rules in the nested group.
     */
    public AiCatalogTriggerConditionsRuleItemInputCgBuilder rules(Consumer<AiCatalogTriggerConditionsRuleItemInputCgBuilder> selection) {
        return $_field("rules", new AiCatalogTriggerConditionsRuleItemInputCgBuilder(), selection);
    }

    /**
     * Rules in the nested group.
     */
    public AiCatalogTriggerConditionsRuleItemInputCgBuilder rules(Consumer<AiCatalogTriggerConditionsRuleItemInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("rules", new AiCatalogTriggerConditionsRuleItemInputCgBuilder(), selection, options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Conditional rule for dynamic input options
 */
public class CiInputsRuleCgBuilder extends CgTypeBuilder<CiInputsRuleCgBuilder> {

    public CiInputsRuleCgBuilder() {
        super("CiInputsRule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiInputsRuleCgBuilder $_addAllFields() {
        $_field("default");
        $_field("if");
        $_field("options");
        return this;
    }

    /**
     * Parsed condition tree for frontend eval.
     */
    public CiInputsRuleCgBuilder conditionTree(Consumer<CiInputsConditionCgBuilder> selection) {
        return $_field("conditionTree", new CiInputsConditionCgBuilder(), selection);
    }

    /**
     * Parsed condition tree for frontend eval.
     */
    public CiInputsRuleCgBuilder conditionTree(CiInputsConditionCgBuilder selection) {
        return $_field("conditionTree", selection);
    }

    /**
     * Parsed condition tree for frontend eval.
     */
    public CiInputsRuleCgBuilder conditionTree(Consumer<CiInputsConditionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("conditionTree", new CiInputsConditionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Parsed condition tree for frontend eval.
     */
    public CiInputsRuleCgBuilder conditionTree(CiInputsConditionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("conditionTree", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default value when rule matches. Can be a string, array, number, or boolean.
     */
    public CiInputsRuleCgBuilder default_() {
        return $_field("default");
    }

    /**
     * Default value when rule matches. Can be a string, array, number, or boolean.
     */
    public CiInputsRuleCgBuilder default_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("default", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Condition expression.
     */
    public CiInputsRuleCgBuilder if_() {
        return $_field("if");
    }

    /**
     * Condition expression.
     */
    public CiInputsRuleCgBuilder if_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("if", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Available options when rule matches. Each option can be a string, array, number, or boolean.
     */
    public CiInputsRuleCgBuilder options() {
        return $_field("options");
    }

    /**
     * Available options when rule matches. Each option can be a string, array, number, or boolean.
     */
    public CiInputsRuleCgBuilder options(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("options", new CgFieldBuilder.WithoutArgs(), options);
    }
}

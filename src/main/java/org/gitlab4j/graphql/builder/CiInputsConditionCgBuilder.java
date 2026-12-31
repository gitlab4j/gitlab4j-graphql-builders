package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Condition node in rule expression tree.
 */
public class CiInputsConditionCgBuilder extends CgTypeBuilder<CiInputsConditionCgBuilder> {

    public CiInputsConditionCgBuilder() {
        super("CiInputsCondition");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiInputsConditionCgBuilder $_addAllFields() {
        $_field("field");
        $_field("operator");
        $_field("value");
        return this;
    }

    /**
     * Child conditions for AND/OR nodes.
     */
    public CiInputsConditionCgBuilder children(Consumer<CiInputsConditionCgBuilder> selection) {
        return $_field("children", new CiInputsConditionCgBuilder(), selection);
    }

    /**
     * Child conditions for AND/OR nodes.
     */
    public CiInputsConditionCgBuilder children(CiInputsConditionCgBuilder selection) {
        return $_field("children", selection);
    }

    /**
     * Child conditions for AND/OR nodes.
     */
    public CiInputsConditionCgBuilder children(Consumer<CiInputsConditionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("children", new CiInputsConditionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Child conditions for AND/OR nodes.
     */
    public CiInputsConditionCgBuilder children(CiInputsConditionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("children", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Input field name for comparison nodes.
     */
    public CiInputsConditionCgBuilder field() {
        return $_field("field");
    }

    /**
     * Input field name for comparison nodes.
     */
    public CiInputsConditionCgBuilder field(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("field", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Operator type: equals, not_equals, AND, OR.
     */
    public CiInputsConditionCgBuilder operator() {
        return $_field("operator");
    }

    /**
     * Operator type: equals, not_equals, AND, OR.
     */
    public CiInputsConditionCgBuilder operator(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("operator", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Expected value for comparison nodes.
     */
    public CiInputsConditionCgBuilder value() {
        return $_field("value");
    }

    /**
     * Expected value for comparison nodes.
     */
    public CiInputsConditionCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}

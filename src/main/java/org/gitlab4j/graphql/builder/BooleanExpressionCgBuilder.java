package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * an expression with a boolean value.
 */
public class BooleanExpressionCgBuilder extends CgTypeBuilder<BooleanExpressionCgBuilder> {

    public BooleanExpressionCgBuilder() {
        super("BooleanExpression");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BooleanExpressionCgBuilder $_addAllFields() {
        $_field("field");
        $_field("operator");
        $_field("value");
        return this;
    }

    /**
     * Field the expression applies to.
     */
    public BooleanExpressionCgBuilder field() {
        return $_field("field");
    }

    /**
     * Field the expression applies to.
     */
    public BooleanExpressionCgBuilder field(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("field", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Operator of the expression.
     */
    public BooleanExpressionCgBuilder operator() {
        return $_field("operator");
    }

    /**
     * Operator of the expression.
     */
    public BooleanExpressionCgBuilder operator(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("operator", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Boolean value of the expression.
     */
    public BooleanExpressionCgBuilder value() {
        return $_field("value");
    }

    /**
     * Boolean value of the expression.
     */
    public BooleanExpressionCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}

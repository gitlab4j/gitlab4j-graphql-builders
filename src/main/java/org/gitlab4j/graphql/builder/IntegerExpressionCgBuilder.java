package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An expression with an integer value.
 */
public class IntegerExpressionCgBuilder extends CgTypeBuilder<IntegerExpressionCgBuilder> {

    public IntegerExpressionCgBuilder() {
        super("IntegerExpression");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IntegerExpressionCgBuilder $_addAllFields() {
        $_field("field");
        $_field("operator");
        $_field("value");
        return this;
    }

    /**
     * Field the expression applies to.
     */
    public IntegerExpressionCgBuilder field() {
        return $_field("field");
    }

    /**
     * Field the expression applies to.
     */
    public IntegerExpressionCgBuilder field(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("field", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Operator of the expression.
     */
    public IntegerExpressionCgBuilder operator() {
        return $_field("operator");
    }

    /**
     * Operator of the expression.
     */
    public IntegerExpressionCgBuilder operator(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("operator", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Integer value of the expression.
     */
    public IntegerExpressionCgBuilder value() {
        return $_field("value");
    }

    /**
     * Integer value of the expression.
     */
    public IntegerExpressionCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}

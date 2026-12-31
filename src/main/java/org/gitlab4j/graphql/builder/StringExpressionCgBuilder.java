package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * an expression with a string value.
 */
public class StringExpressionCgBuilder extends CgTypeBuilder<StringExpressionCgBuilder> {

    public StringExpressionCgBuilder() {
        super("StringExpression");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public StringExpressionCgBuilder $_addAllFields() {
        $_field("field");
        $_field("operator");
        $_field("value");
        return this;
    }

    /**
     * Field the expression applies to.
     */
    public StringExpressionCgBuilder field() {
        return $_field("field");
    }

    /**
     * Field the expression applies to.
     */
    public StringExpressionCgBuilder field(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("field", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Operator of the expression.
     */
    public StringExpressionCgBuilder operator() {
        return $_field("operator");
    }

    /**
     * Operator of the expression.
     */
    public StringExpressionCgBuilder operator(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("operator", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * String value of the expression.
     */
    public StringExpressionCgBuilder value() {
        return $_field("value");
    }

    /**
     * String value of the expression.
     */
    public StringExpressionCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}

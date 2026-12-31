package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Defines the common fields for all expressions.
 */
public class ExpressionInterfaceCgBuilder extends CgTypeBuilder<ExpressionInterfaceCgBuilder> {

    public ExpressionInterfaceCgBuilder() {
        super("ExpressionInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ExpressionInterfaceCgBuilder $_addAllFields() {
        $_field("field");
        $_field("operator");
        return this;
    }

    /**
     * Field the expression applies to.
     */
    public ExpressionInterfaceCgBuilder field() {
        return $_field("field");
    }

    /**
     * Field the expression applies to.
     */
    public ExpressionInterfaceCgBuilder field(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("field", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Operator of the expression.
     */
    public ExpressionInterfaceCgBuilder operator() {
        return $_field("operator");
    }

    /**
     * Operator of the expression.
     */
    public ExpressionInterfaceCgBuilder operator(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("operator", new CgFieldBuilder.WithoutArgs(), options);
    }

    public ExpressionInterfaceCgBuilder $_onBooleanExpression(Consumer<BooleanExpressionCgBuilder> selection) {
        return $_on(new BooleanExpressionCgBuilder(), selection);
    }

    public ExpressionInterfaceCgBuilder $_onBooleanExpression(BooleanExpressionCgBuilder selection) {
        return $_on(selection);
    }

    public ExpressionInterfaceCgBuilder $_onIntegerExpression(Consumer<IntegerExpressionCgBuilder> selection) {
        return $_on(new IntegerExpressionCgBuilder(), selection);
    }

    public ExpressionInterfaceCgBuilder $_onIntegerExpression(IntegerExpressionCgBuilder selection) {
        return $_on(selection);
    }

    public ExpressionInterfaceCgBuilder $_onStringExpression(Consumer<StringExpressionCgBuilder> selection) {
        return $_on(new StringExpressionCgBuilder(), selection);
    }

    public ExpressionInterfaceCgBuilder $_onStringExpression(StringExpressionCgBuilder selection) {
        return $_on(selection);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents possible value types for an expression.
 */
public class ExpressionValueCgBuilder extends CgTypeBuilder<ExpressionValueCgBuilder> {

    public ExpressionValueCgBuilder() {
        super("ExpressionValue");
    }

    public ExpressionValueCgBuilder $_onBooleanExpression(Consumer<BooleanExpressionCgBuilder> selection) {
        return $_on(new BooleanExpressionCgBuilder(), selection);
    }

    public ExpressionValueCgBuilder $_onBooleanExpression(BooleanExpressionCgBuilder selection) {
        return $_on(selection);
    }

    public ExpressionValueCgBuilder $_onIntegerExpression(Consumer<IntegerExpressionCgBuilder> selection) {
        return $_on(new IntegerExpressionCgBuilder(), selection);
    }

    public ExpressionValueCgBuilder $_onIntegerExpression(IntegerExpressionCgBuilder selection) {
        return $_on(selection);
    }

    public ExpressionValueCgBuilder $_onStringExpression(Consumer<StringExpressionCgBuilder> selection) {
        return $_on(new StringExpressionCgBuilder(), selection);
    }

    public ExpressionValueCgBuilder $_onStringExpression(StringExpressionCgBuilder selection) {
        return $_on(selection);
    }
}

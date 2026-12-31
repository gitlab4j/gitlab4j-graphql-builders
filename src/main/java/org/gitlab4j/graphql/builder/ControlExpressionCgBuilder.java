package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a control expression.
 */
public class ControlExpressionCgBuilder extends CgTypeBuilder<ControlExpressionCgBuilder> {

    public ControlExpressionCgBuilder() {
        super("ControlExpression");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ControlExpressionCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Expression details for the control.
     */
    public ControlExpressionCgBuilder expression(Consumer<ExpressionValueCgBuilder> selection) {
        return $_field("expression", new ExpressionValueCgBuilder(), selection);
    }

    /**
     * Expression details for the control.
     */
    public ControlExpressionCgBuilder expression(ExpressionValueCgBuilder selection) {
        return $_field("expression", selection);
    }

    /**
     * Expression details for the control.
     */
    public ControlExpressionCgBuilder expression(Consumer<ExpressionValueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expression", new ExpressionValueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Expression details for the control.
     */
    public ControlExpressionCgBuilder expression(ExpressionValueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expression", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID for the control.
     */
    public ControlExpressionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID for the control.
     */
    public ControlExpressionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the control.
     */
    public ControlExpressionCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the control.
     */
    public ControlExpressionCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}

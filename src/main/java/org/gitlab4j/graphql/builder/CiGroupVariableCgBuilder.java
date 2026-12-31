package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * CI/CD variables for a group.
 */
public class CiGroupVariableCgBuilder extends CgTypeBuilder<CiGroupVariableCgBuilder> {

    public CiGroupVariableCgBuilder() {
        super("CiGroupVariable");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiGroupVariableCgBuilder $_addAllFields() {
        $_field("description");
        $_field("environmentScope");
        $_field("hidden");
        $_field("id");
        $_field("key");
        $_field("masked");
        $_field("protected");
        $_field("raw");
        $_field("value");
        $_field("variableType");
        return this;
    }

    /**
     * Description of the variable.
     */
    public CiGroupVariableCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the variable.
     */
    public CiGroupVariableCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope defining the environments that can use the variable.
     */
    public CiGroupVariableCgBuilder environmentScope() {
        return $_field("environmentScope");
    }

    /**
     * Scope defining the environments that can use the variable.
     */
    public CiGroupVariableCgBuilder environmentScope(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environmentScope", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is hidden.
     */
    public CiGroupVariableCgBuilder hidden() {
        return $_field("hidden");
    }

    /**
     * Indicates whether the variable is hidden.
     */
    public CiGroupVariableCgBuilder hidden(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hidden", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the variable.
     */
    public CiGroupVariableCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the variable.
     */
    public CiGroupVariableCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the variable.
     */
    public CiGroupVariableCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the variable.
     */
    public CiGroupVariableCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is masked.
     */
    public CiGroupVariableCgBuilder masked() {
        return $_field("masked");
    }

    /**
     * Indicates whether the variable is masked.
     */
    public CiGroupVariableCgBuilder masked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("masked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is protected.
     */
    public CiGroupVariableCgBuilder protected_() {
        return $_field("protected");
    }

    /**
     * Indicates whether the variable is protected.
     */
    public CiGroupVariableCgBuilder protected_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protected", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is raw.
     */
    public CiGroupVariableCgBuilder raw() {
        return $_field("raw");
    }

    /**
     * Indicates whether the variable is raw.
     */
    public CiGroupVariableCgBuilder raw(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("raw", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the variable.
     */
    public CiGroupVariableCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the variable.
     */
    public CiGroupVariableCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the variable.
     */
    public CiGroupVariableCgBuilder variableType() {
        return $_field("variableType");
    }

    /**
     * Type of the variable.
     */
    public CiGroupVariableCgBuilder variableType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("variableType", new CgFieldBuilder.WithoutArgs(), options);
    }
}

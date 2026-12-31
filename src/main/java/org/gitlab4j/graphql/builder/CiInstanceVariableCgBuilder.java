package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * CI/CD variables for a GitLab instance.
 */
public class CiInstanceVariableCgBuilder extends CgTypeBuilder<CiInstanceVariableCgBuilder> {

    public CiInstanceVariableCgBuilder() {
        super("CiInstanceVariable");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiInstanceVariableCgBuilder $_addAllFields() {
        $_field("description");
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
    public CiInstanceVariableCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the variable.
     */
    public CiInstanceVariableCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope defining the environments that can use the variable. Deprecated in GitLab 15.3: No longer used, only available for GroupVariableType and ProjectVariableType.
     *
     * @deprecated No longer used, only available for GroupVariableType and ProjectVariableType. Deprecated in GitLab 15.3.
     */
    @Deprecated
    public CiInstanceVariableCgBuilder environmentScope() {
        return $_field("environmentScope");
    }

    /**
     * Scope defining the environments that can use the variable. Deprecated in GitLab 15.3: No longer used, only available for GroupVariableType and ProjectVariableType.
     *
     * @deprecated No longer used, only available for GroupVariableType and ProjectVariableType. Deprecated in GitLab 15.3.
     */
    @Deprecated
    public CiInstanceVariableCgBuilder environmentScope(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environmentScope", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is hidden.
     */
    public CiInstanceVariableCgBuilder hidden() {
        return $_field("hidden");
    }

    /**
     * Indicates whether the variable is hidden.
     */
    public CiInstanceVariableCgBuilder hidden(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hidden", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the variable.
     */
    public CiInstanceVariableCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the variable.
     */
    public CiInstanceVariableCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the variable.
     */
    public CiInstanceVariableCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the variable.
     */
    public CiInstanceVariableCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is masked.
     */
    public CiInstanceVariableCgBuilder masked() {
        return $_field("masked");
    }

    /**
     * Indicates whether the variable is masked.
     */
    public CiInstanceVariableCgBuilder masked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("masked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is protected.
     */
    public CiInstanceVariableCgBuilder protected_() {
        return $_field("protected");
    }

    /**
     * Indicates whether the variable is protected.
     */
    public CiInstanceVariableCgBuilder protected_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protected", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is raw.
     */
    public CiInstanceVariableCgBuilder raw() {
        return $_field("raw");
    }

    /**
     * Indicates whether the variable is raw.
     */
    public CiInstanceVariableCgBuilder raw(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("raw", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the variable.
     */
    public CiInstanceVariableCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the variable.
     */
    public CiInstanceVariableCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the variable.
     */
    public CiInstanceVariableCgBuilder variableType() {
        return $_field("variableType");
    }

    /**
     * Type of the variable.
     */
    public CiInstanceVariableCgBuilder variableType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("variableType", new CgFieldBuilder.WithoutArgs(), options);
    }
}

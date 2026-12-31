package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * CI/CD variables given to a manual job.
 */
public class CiManualVariableCgBuilder extends CgTypeBuilder<CiManualVariableCgBuilder> {

    public CiManualVariableCgBuilder() {
        super("CiManualVariable");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiManualVariableCgBuilder $_addAllFields() {
        $_field("id");
        $_field("key");
        $_field("raw");
        $_field("value");
        $_field("variableType");
        return this;
    }

    /**
     * Scope defining the environments that can use the variable. Deprecated in GitLab 15.3: No longer used, only available for GroupVariableType and ProjectVariableType.
     *
     * @deprecated No longer used, only available for GroupVariableType and ProjectVariableType. Deprecated in GitLab 15.3.
     */
    @Deprecated
    public CiManualVariableCgBuilder environmentScope() {
        return $_field("environmentScope");
    }

    /**
     * Scope defining the environments that can use the variable. Deprecated in GitLab 15.3: No longer used, only available for GroupVariableType and ProjectVariableType.
     *
     * @deprecated No longer used, only available for GroupVariableType and ProjectVariableType. Deprecated in GitLab 15.3.
     */
    @Deprecated
    public CiManualVariableCgBuilder environmentScope(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environmentScope", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the variable.
     */
    public CiManualVariableCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the variable.
     */
    public CiManualVariableCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the variable.
     */
    public CiManualVariableCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the variable.
     */
    public CiManualVariableCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is raw.
     */
    public CiManualVariableCgBuilder raw() {
        return $_field("raw");
    }

    /**
     * Indicates whether the variable is raw.
     */
    public CiManualVariableCgBuilder raw(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("raw", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the variable.
     */
    public CiManualVariableCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the variable.
     */
    public CiManualVariableCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the variable.
     */
    public CiManualVariableCgBuilder variableType() {
        return $_field("variableType");
    }

    /**
     * Type of the variable.
     */
    public CiManualVariableCgBuilder variableType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("variableType", new CgFieldBuilder.WithoutArgs(), options);
    }
}

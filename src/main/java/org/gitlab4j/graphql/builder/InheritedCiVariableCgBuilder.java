package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * CI/CD variables a project inherits from its parent group and ancestors.
 */
public class InheritedCiVariableCgBuilder extends CgTypeBuilder<InheritedCiVariableCgBuilder> {

    public InheritedCiVariableCgBuilder() {
        super("InheritedCiVariable");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public InheritedCiVariableCgBuilder $_addAllFields() {
        $_field("description");
        $_field("environmentScope");
        $_field("groupCiCdSettingsPath");
        $_field("groupName");
        $_field("hidden");
        $_field("id");
        $_field("key");
        $_field("masked");
        $_field("protected");
        $_field("raw");
        $_field("variableType");
        return this;
    }

    /**
     * Description of the variable.
     */
    public InheritedCiVariableCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the variable.
     */
    public InheritedCiVariableCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scope defining the environments that can use the variable.
     */
    public InheritedCiVariableCgBuilder environmentScope() {
        return $_field("environmentScope");
    }

    /**
     * Scope defining the environments that can use the variable.
     */
    public InheritedCiVariableCgBuilder environmentScope(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environmentScope", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the path to the CI/CD settings of the group the variable belongs to.
     */
    public InheritedCiVariableCgBuilder groupCiCdSettingsPath() {
        return $_field("groupCiCdSettingsPath");
    }

    /**
     * Indicates the path to the CI/CD settings of the group the variable belongs to.
     */
    public InheritedCiVariableCgBuilder groupCiCdSettingsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupCiCdSettingsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates group the variable belongs to.
     */
    public InheritedCiVariableCgBuilder groupName() {
        return $_field("groupName");
    }

    /**
     * Indicates group the variable belongs to.
     */
    public InheritedCiVariableCgBuilder groupName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is hidden.
     */
    public InheritedCiVariableCgBuilder hidden() {
        return $_field("hidden");
    }

    /**
     * Indicates whether the variable is hidden.
     */
    public InheritedCiVariableCgBuilder hidden(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hidden", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the variable.
     */
    public InheritedCiVariableCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the variable.
     */
    public InheritedCiVariableCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the variable.
     */
    public InheritedCiVariableCgBuilder key() {
        return $_field("key");
    }

    /**
     * Name of the variable.
     */
    public InheritedCiVariableCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is masked.
     */
    public InheritedCiVariableCgBuilder masked() {
        return $_field("masked");
    }

    /**
     * Indicates whether the variable is masked.
     */
    public InheritedCiVariableCgBuilder masked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("masked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is protected.
     */
    public InheritedCiVariableCgBuilder protected_() {
        return $_field("protected");
    }

    /**
     * Indicates whether the variable is protected.
     */
    public InheritedCiVariableCgBuilder protected_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protected", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the variable is raw.
     */
    public InheritedCiVariableCgBuilder raw() {
        return $_field("raw");
    }

    /**
     * Indicates whether the variable is raw.
     */
    public InheritedCiVariableCgBuilder raw(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("raw", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the variable.
     */
    public InheritedCiVariableCgBuilder variableType() {
        return $_field("variableType");
    }

    /**
     * Type of the variable.
     */
    public InheritedCiVariableCgBuilder variableType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("variableType", new CgFieldBuilder.WithoutArgs(), options);
    }
}

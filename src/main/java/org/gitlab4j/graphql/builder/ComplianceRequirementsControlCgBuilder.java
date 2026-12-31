package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a ComplianceRequirementsControl associated with a ComplianceRequirement
 */
public class ComplianceRequirementsControlCgBuilder extends CgTypeBuilder<ComplianceRequirementsControlCgBuilder> {

    public ComplianceRequirementsControlCgBuilder() {
        super("ComplianceRequirementsControl");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceRequirementsControlCgBuilder $_addAllFields() {
        $_field("controlType");
        $_field("expression");
        $_field("externalControlName");
        $_field("externalUrl");
        $_field("id");
        $_field("name");
        $_field("pingEnabled");
        return this;
    }

    /**
     * Compliance requirement associated with the control.
     */
    public ComplianceRequirementsControlCgBuilder complianceRequirement(Consumer<ComplianceRequirementCgBuilder> selection) {
        return $_field("complianceRequirement", new ComplianceRequirementCgBuilder(), selection);
    }

    /**
     * Compliance requirement associated with the control.
     */
    public ComplianceRequirementsControlCgBuilder complianceRequirement(ComplianceRequirementCgBuilder selection) {
        return $_field("complianceRequirement", selection);
    }

    /**
     * Compliance requirement associated with the control.
     */
    public ComplianceRequirementsControlCgBuilder complianceRequirement(Consumer<ComplianceRequirementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceRequirement", new ComplianceRequirementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance requirement associated with the control.
     */
    public ComplianceRequirementsControlCgBuilder complianceRequirement(ComplianceRequirementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceRequirement", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the compliance control.
     */
    public ComplianceRequirementsControlCgBuilder controlType() {
        return $_field("controlType");
    }

    /**
     * Type of the compliance control.
     */
    public ComplianceRequirementsControlCgBuilder controlType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("controlType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Expression of the compliance control.
     */
    public ComplianceRequirementsControlCgBuilder expression() {
        return $_field("expression");
    }

    /**
     * Expression of the compliance control.
     */
    public ComplianceRequirementsControlCgBuilder expression(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expression", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the external control.
     */
    public ComplianceRequirementsControlCgBuilder externalControlName() {
        return $_field("externalControlName");
    }

    /**
     * Name of the external control.
     */
    public ComplianceRequirementsControlCgBuilder externalControlName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalControlName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the external control.
     */
    public ComplianceRequirementsControlCgBuilder externalUrl() {
        return $_field("externalUrl");
    }

    /**
     * URL of the external control.
     */
    public ComplianceRequirementsControlCgBuilder externalUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance requirements control ID.
     */
    public ComplianceRequirementsControlCgBuilder id() {
        return $_field("id");
    }

    /**
     * Compliance requirements control ID.
     */
    public ComplianceRequirementsControlCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the compliance control.
     */
    public ComplianceRequirementsControlCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the compliance control.
     */
    public ComplianceRequirementsControlCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether ping is enabled for external controls.
     */
    public ComplianceRequirementsControlCgBuilder pingEnabled() {
        return $_field("pingEnabled");
    }

    /**
     * Whether ping is enabled for external controls.
     */
    public ComplianceRequirementsControlCgBuilder pingEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pingEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }
}

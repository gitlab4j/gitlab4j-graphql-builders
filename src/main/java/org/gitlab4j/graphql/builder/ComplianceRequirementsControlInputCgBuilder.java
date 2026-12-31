package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ComplianceRequirementsControlInputCgBuilder extends CgInputBuilder<ComplianceRequirementsControlInputCgBuilder> {

    public ComplianceRequirementsControlInputCgBuilder() {
        super("ComplianceRequirementsControlInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ComplianceRequirementsControlInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("expression");
        $_field("controlType");
        $_field("externalControlName");
        $_field("externalUrl");
        $_field("secretToken");
        $_field("pingEnabled");
        return this;
    }

    /**
     * New name for the compliance requirement control.
     */
    public ComplianceRequirementsControlInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * New name for the compliance requirement control.
     */
    public ComplianceRequirementsControlInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * Expression of the compliance control. Derived from the name of the control when omitted for an internal control.
     */
    public ComplianceRequirementsControlInputCgBuilder expression() {
        return $_field("expression");
    }

    /**
     * Expression of the compliance control. Derived from the name of the control when omitted for an internal control.
     */
    public ComplianceRequirementsControlInputCgBuilder expression(Consumer<CgInputFieldBuilder> options) {
        return $_field("expression", options);
    }

    /**
     * Type of the compliance control.
     */
    public ComplianceRequirementsControlInputCgBuilder controlType() {
        return $_field("controlType");
    }

    /**
     * Type of the compliance control.
     */
    public ComplianceRequirementsControlInputCgBuilder controlType(Consumer<CgInputFieldBuilder> options) {
        return $_field("controlType", options);
    }

    /**
     * Name of the external control.
     */
    public ComplianceRequirementsControlInputCgBuilder externalControlName() {
        return $_field("externalControlName");
    }

    /**
     * Name of the external control.
     */
    public ComplianceRequirementsControlInputCgBuilder externalControlName(Consumer<CgInputFieldBuilder> options) {
        return $_field("externalControlName", options);
    }

    /**
     * URL of the external control.
     */
    public ComplianceRequirementsControlInputCgBuilder externalUrl() {
        return $_field("externalUrl");
    }

    /**
     * URL of the external control.
     */
    public ComplianceRequirementsControlInputCgBuilder externalUrl(Consumer<CgInputFieldBuilder> options) {
        return $_field("externalUrl", options);
    }

    /**
     * Secret token for an external control.
     */
    public ComplianceRequirementsControlInputCgBuilder secretToken() {
        return $_field("secretToken");
    }

    /**
     * Secret token for an external control.
     */
    public ComplianceRequirementsControlInputCgBuilder secretToken(Consumer<CgInputFieldBuilder> options) {
        return $_field("secretToken", options);
    }

    /**
     * Whether ping is enabled for external controls.
     */
    public ComplianceRequirementsControlInputCgBuilder pingEnabled() {
        return $_field("pingEnabled");
    }

    /**
     * Whether ping is enabled for external controls.
     */
    public ComplianceRequirementsControlInputCgBuilder pingEnabled(Consumer<CgInputFieldBuilder> options) {
        return $_field("pingEnabled", options);
    }
}

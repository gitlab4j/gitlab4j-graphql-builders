package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Input type for creating a security guideline
 */
public class AscpSecurityGuidelineInputCgBuilder extends CgInputBuilder<AscpSecurityGuidelineInputCgBuilder> {

    public AscpSecurityGuidelineInputCgBuilder() {
        super("AscpSecurityGuidelineInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AscpSecurityGuidelineInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("operation");
        $_field("legitimateUse");
        $_field("securityBoundary");
        $_field("businessContext");
        $_field("severityIfViolated");
        return this;
    }

    /**
     * Policy name.
     */
    public AscpSecurityGuidelineInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Policy name.
     */
    public AscpSecurityGuidelineInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * Security-sensitive operation.
     */
    public AscpSecurityGuidelineInputCgBuilder operation() {
        return $_field("operation");
    }

    /**
     * Security-sensitive operation.
     */
    public AscpSecurityGuidelineInputCgBuilder operation(Consumer<CgInputFieldBuilder> options) {
        return $_field("operation", options);
    }

    /**
     * When the operation is expected and acceptable.
     */
    public AscpSecurityGuidelineInputCgBuilder legitimateUse() {
        return $_field("legitimateUse");
    }

    /**
     * When the operation is expected and acceptable.
     */
    public AscpSecurityGuidelineInputCgBuilder legitimateUse(Consumer<CgInputFieldBuilder> options) {
        return $_field("legitimateUse", options);
    }

    /**
     * When the operation becomes a security risk.
     */
    public AscpSecurityGuidelineInputCgBuilder securityBoundary() {
        return $_field("securityBoundary");
    }

    /**
     * When the operation becomes a security risk.
     */
    public AscpSecurityGuidelineInputCgBuilder securityBoundary(Consumer<CgInputFieldBuilder> options) {
        return $_field("securityBoundary", options);
    }

    /**
     * How to assess business impact if violated.
     */
    public AscpSecurityGuidelineInputCgBuilder businessContext() {
        return $_field("businessContext");
    }

    /**
     * How to assess business impact if violated.
     */
    public AscpSecurityGuidelineInputCgBuilder businessContext(Consumer<CgInputFieldBuilder> options) {
        return $_field("businessContext", options);
    }

    /**
     * Severity level if the guideline is violated.
     */
    public AscpSecurityGuidelineInputCgBuilder severityIfViolated() {
        return $_field("severityIfViolated");
    }

    /**
     * Severity level if the guideline is violated.
     */
    public AscpSecurityGuidelineInputCgBuilder severityIfViolated(Consumer<CgInputFieldBuilder> options) {
        return $_field("severityIfViolated", options);
    }
}

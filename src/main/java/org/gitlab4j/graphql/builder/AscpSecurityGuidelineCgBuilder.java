package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A security guideline for an ASCP component
 */
public class AscpSecurityGuidelineCgBuilder extends CgTypeBuilder<AscpSecurityGuidelineCgBuilder> {

    public AscpSecurityGuidelineCgBuilder() {
        super("AscpSecurityGuideline");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AscpSecurityGuidelineCgBuilder $_addAllFields() {
        $_field("businessContext");
        $_field("id");
        $_field("legitimateUse");
        $_field("name");
        $_field("operation");
        $_field("securityBoundary");
        $_field("severityIfViolated");
        return this;
    }

    /**
     * How to assess business impact if violated.
     */
    public AscpSecurityGuidelineCgBuilder businessContext() {
        return $_field("businessContext");
    }

    /**
     * How to assess business impact if violated.
     */
    public AscpSecurityGuidelineCgBuilder businessContext(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("businessContext", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the guideline.
     */
    public AscpSecurityGuidelineCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the guideline.
     */
    public AscpSecurityGuidelineCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the operation is expected and acceptable.
     */
    public AscpSecurityGuidelineCgBuilder legitimateUse() {
        return $_field("legitimateUse");
    }

    /**
     * When the operation is expected and acceptable.
     */
    public AscpSecurityGuidelineCgBuilder legitimateUse(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("legitimateUse", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Policy name.
     */
    public AscpSecurityGuidelineCgBuilder name() {
        return $_field("name");
    }

    /**
     * Policy name.
     */
    public AscpSecurityGuidelineCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security-sensitive operation.
     */
    public AscpSecurityGuidelineCgBuilder operation() {
        return $_field("operation");
    }

    /**
     * Security-sensitive operation.
     */
    public AscpSecurityGuidelineCgBuilder operation(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("operation", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the operation becomes a security risk.
     */
    public AscpSecurityGuidelineCgBuilder securityBoundary() {
        return $_field("securityBoundary");
    }

    /**
     * When the operation becomes a security risk.
     */
    public AscpSecurityGuidelineCgBuilder securityBoundary(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityBoundary", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity level if the guideline is violated.
     */
    public AscpSecurityGuidelineCgBuilder severityIfViolated() {
        return $_field("severityIfViolated");
    }

    /**
     * Severity level if the guideline is violated.
     */
    public AscpSecurityGuidelineCgBuilder severityIfViolated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severityIfViolated", new CgFieldBuilder.WithoutArgs(), options);
    }
}

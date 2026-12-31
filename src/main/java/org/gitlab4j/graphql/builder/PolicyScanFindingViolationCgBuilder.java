package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents policy violation for `scan_finding` report_type
 */
public class PolicyScanFindingViolationCgBuilder extends CgTypeBuilder<PolicyScanFindingViolationCgBuilder> {

    public PolicyScanFindingViolationCgBuilder() {
        super("PolicyScanFindingViolation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyScanFindingViolationCgBuilder $_addAllFields() {
        $_field("location");
        $_field("name");
        $_field("path");
        $_field("reportType");
        $_field("severity");
        return this;
    }

    /**
     * Location of the finding determined by the scanner.
     */
    public PolicyScanFindingViolationCgBuilder location() {
        return $_field("location");
    }

    /**
     * Location of the finding determined by the scanner.
     */
    public PolicyScanFindingViolationCgBuilder location(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the name of the finding.
     */
    public PolicyScanFindingViolationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Represents the name of the finding.
     */
    public PolicyScanFindingViolationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the URL path to the finding.
     */
    public PolicyScanFindingViolationCgBuilder path() {
        return $_field("path");
    }

    /**
     * Represents the URL path to the finding.
     */
    public PolicyScanFindingViolationCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the report type.
     */
    public PolicyScanFindingViolationCgBuilder reportType() {
        return $_field("reportType");
    }

    /**
     * Represents the report type.
     */
    public PolicyScanFindingViolationCgBuilder reportType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity of the finding.
     */
    public PolicyScanFindingViolationCgBuilder severity() {
        return $_field("severity");
    }

    /**
     * Severity of the finding.
     */
    public PolicyScanFindingViolationCgBuilder severity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new CgFieldBuilder.WithoutArgs(), options);
    }
}

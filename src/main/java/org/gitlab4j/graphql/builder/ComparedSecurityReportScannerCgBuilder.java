package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a compared report vulnerability scanner
 */
public class ComparedSecurityReportScannerCgBuilder extends CgTypeBuilder<ComparedSecurityReportScannerCgBuilder> {

    public ComparedSecurityReportScannerCgBuilder() {
        super("ComparedSecurityReportScanner");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComparedSecurityReportScannerCgBuilder $_addAllFields() {
        $_field("externalId");
        $_field("name");
        $_field("vendor");
        return this;
    }

    /**
     * External ID of the vulnerability scanner.
     */
    public ComparedSecurityReportScannerCgBuilder externalId() {
        return $_field("externalId");
    }

    /**
     * External ID of the vulnerability scanner.
     */
    public ComparedSecurityReportScannerCgBuilder externalId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the vulnerability scanner.
     */
    public ComparedSecurityReportScannerCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the vulnerability scanner.
     */
    public ComparedSecurityReportScannerCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vendor of the vulnerability scanner.
     */
    public ComparedSecurityReportScannerCgBuilder vendor() {
        return $_field("vendor");
    }

    /**
     * Vendor of the vulnerability scanner.
     */
    public ComparedSecurityReportScannerCgBuilder vendor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vendor", new CgFieldBuilder.WithoutArgs(), options);
    }
}

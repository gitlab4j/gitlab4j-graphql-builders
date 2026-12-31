package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the security scan information
 */
public class ScanCgBuilder extends CgTypeBuilder<ScanCgBuilder> {

    public ScanCgBuilder() {
        super("Scan");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ScanCgBuilder $_addAllFields() {
        $_field("errors");
        $_field("name");
        $_field("status");
        $_field("warnings");
        return this;
    }

    /**
     * List of errors.
     */
    public ScanCgBuilder errors() {
        return $_field("errors");
    }

    /**
     * List of errors.
     */
    public ScanCgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the scan.
     */
    public ScanCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the scan.
     */
    public ScanCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the status of the scan.
     */
    public ScanCgBuilder status() {
        return $_field("status");
    }

    /**
     * Indicates the status of the scan.
     */
    public ScanCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of warnings.
     */
    public ScanCgBuilder warnings() {
        return $_field("warnings");
    }

    /**
     * List of warnings.
     */
    public ScanCgBuilder warnings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnings", new CgFieldBuilder.WithoutArgs(), options);
    }
}

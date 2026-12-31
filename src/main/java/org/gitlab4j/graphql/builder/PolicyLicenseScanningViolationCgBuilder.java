package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents policy violation for `license_scanning` report_type
 */
public class PolicyLicenseScanningViolationCgBuilder extends CgTypeBuilder<PolicyLicenseScanningViolationCgBuilder> {

    public PolicyLicenseScanningViolationCgBuilder() {
        super("PolicyLicenseScanningViolation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PolicyLicenseScanningViolationCgBuilder $_addAllFields() {
        $_field("dependencies");
        $_field("license");
        $_field("url");
        return this;
    }

    /**
     * List of dependencies using the violated license.
     */
    public PolicyLicenseScanningViolationCgBuilder dependencies() {
        return $_field("dependencies");
    }

    /**
     * List of dependencies using the violated license.
     */
    public PolicyLicenseScanningViolationCgBuilder dependencies(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencies", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * License name.
     */
    public PolicyLicenseScanningViolationCgBuilder license() {
        return $_field("license");
    }

    /**
     * License name.
     */
    public PolicyLicenseScanningViolationCgBuilder license(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("license", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the license.
     */
    public PolicyLicenseScanningViolationCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the license.
     */
    public PolicyLicenseScanningViolationCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class LicenseCgBuilder extends CgTypeBuilder<LicenseCgBuilder> {

    public LicenseCgBuilder() {
        super("License");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LicenseCgBuilder $_addAllFields() {
        $_field("name");
        $_field("spdxIdentifier");
        $_field("url");
        return this;
    }

    /**
     * Name of the license.
     */
    public LicenseCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the license.
     */
    public LicenseCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Policy dismissals associated with the license for the dependency.
     */
    public LicenseCgBuilder policyViolations(Consumer<PolicyDismissalCgBuilder> selection) {
        return $_field("policyViolations", new PolicyDismissalCgBuilder(), selection);
    }

    /**
     * Policy dismissals associated with the license for the dependency.
     */
    public LicenseCgBuilder policyViolations(PolicyDismissalCgBuilder selection) {
        return $_field("policyViolations", selection);
    }

    /**
     * Policy dismissals associated with the license for the dependency.
     */
    public LicenseCgBuilder policyViolations(Consumer<PolicyDismissalCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyViolations", new PolicyDismissalCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Policy dismissals associated with the license for the dependency.
     */
    public LicenseCgBuilder policyViolations(PolicyDismissalCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyViolations", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the SPDX identifier.
     */
    public LicenseCgBuilder spdxIdentifier() {
        return $_field("spdxIdentifier");
    }

    /**
     * Name of the SPDX identifier.
     */
    public LicenseCgBuilder spdxIdentifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("spdxIdentifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * License URL in relation to SPDX.
     */
    public LicenseCgBuilder url() {
        return $_field("url");
    }

    /**
     * License URL in relation to SPDX.
     */
    public LicenseCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}

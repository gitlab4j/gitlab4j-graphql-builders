package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a DAST Pre Scan Verification
 */
public class DastPreScanVerificationCgBuilder extends CgTypeBuilder<DastPreScanVerificationCgBuilder> {

    public DastPreScanVerificationCgBuilder() {
        super("DastPreScanVerification");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastPreScanVerificationCgBuilder $_addAllFields() {
        $_field("status");
        $_field("valid");
        return this;
    }

    /**
     * Pre Scan Verifications Steps.
     */
    public DastPreScanVerificationCgBuilder preScanVerificationSteps(Consumer<DastPreScanVerificationStepCgBuilder> selection) {
        return $_field("preScanVerificationSteps", new DastPreScanVerificationStepCgBuilder(), selection);
    }

    /**
     * Pre Scan Verifications Steps.
     */
    public DastPreScanVerificationCgBuilder preScanVerificationSteps(DastPreScanVerificationStepCgBuilder selection) {
        return $_field("preScanVerificationSteps", selection);
    }

    /**
     * Pre Scan Verifications Steps.
     */
    public DastPreScanVerificationCgBuilder preScanVerificationSteps(Consumer<DastPreScanVerificationStepCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("preScanVerificationSteps", new DastPreScanVerificationStepCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pre Scan Verifications Steps.
     */
    public DastPreScanVerificationCgBuilder preScanVerificationSteps(DastPreScanVerificationStepCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("preScanVerificationSteps", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the pre scan verification.
     */
    public DastPreScanVerificationCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the pre scan verification.
     */
    public DastPreScanVerificationCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether or not the configuration has changed after the last pre scan run.
     */
    public DastPreScanVerificationCgBuilder valid() {
        return $_field("valid");
    }

    /**
     * Whether or not the configuration has changed after the last pre scan run.
     */
    public DastPreScanVerificationCgBuilder valid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("valid", new CgFieldBuilder.WithoutArgs(), options);
    }
}

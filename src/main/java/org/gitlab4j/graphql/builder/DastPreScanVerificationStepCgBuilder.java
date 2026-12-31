package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a DAST Pre Scan Verification Step
 */
public class DastPreScanVerificationStepCgBuilder extends CgTypeBuilder<DastPreScanVerificationStepCgBuilder> {

    public DastPreScanVerificationStepCgBuilder() {
        super("DastPreScanVerificationStep");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastPreScanVerificationStepCgBuilder $_addAllFields() {
        $_field("checkType");
        $_field("errors");
        $_field("success");
        return this;
    }

    /**
     * Type of the pre scan verification check.
     */
    public DastPreScanVerificationStepCgBuilder checkType() {
        return $_field("checkType");
    }

    /**
     * Type of the pre scan verification check.
     */
    public DastPreScanVerificationStepCgBuilder checkType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checkType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Errors that occurred in the pre scan verification step.
     */
    public DastPreScanVerificationStepCgBuilder errors() {
        return $_field("errors");
    }

    /**
     * Errors that occurred in the pre scan verification step.
     */
    public DastPreScanVerificationStepCgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the pre scan verification step. Deprecated in GitLab 15.10: Renamed.
     *
     * @deprecated Renamed. Use `DastPreScanVerificationStep.checkType` instead. Deprecated in GitLab 15.10.
     */
    @Deprecated
    public DastPreScanVerificationStepCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the pre scan verification step. Deprecated in GitLab 15.10: Renamed.
     *
     * @deprecated Renamed. Use `DastPreScanVerificationStep.checkType` instead. Deprecated in GitLab 15.10.
     */
    @Deprecated
    public DastPreScanVerificationStepCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether or not the pre scan verification step has errors.
     */
    public DastPreScanVerificationStepCgBuilder success() {
        return $_field("success");
    }

    /**
     * Whether or not the pre scan verification step has errors.
     */
    public DastPreScanVerificationStepCgBuilder success(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("success", new CgFieldBuilder.WithoutArgs(), options);
    }
}

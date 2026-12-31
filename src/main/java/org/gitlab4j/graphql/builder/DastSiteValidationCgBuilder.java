package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a DAST Site Validation
 */
public class DastSiteValidationCgBuilder extends CgTypeBuilder<DastSiteValidationCgBuilder> {

    public DastSiteValidationCgBuilder() {
        super("DastSiteValidation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastSiteValidationCgBuilder $_addAllFields() {
        $_field("id");
        $_field("normalizedTargetUrl");
        $_field("status");
        $_field("validationStartedAt");
        return this;
    }

    /**
     * Global ID of the site validation.
     */
    public DastSiteValidationCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the site validation.
     */
    public DastSiteValidationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Normalized URL of the target to be validated.
     */
    public DastSiteValidationCgBuilder normalizedTargetUrl() {
        return $_field("normalizedTargetUrl");
    }

    /**
     * Normalized URL of the target to be validated.
     */
    public DastSiteValidationCgBuilder normalizedTargetUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("normalizedTargetUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the site validation.
     */
    public DastSiteValidationCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the site validation.
     */
    public DastSiteValidationCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the validation started.
     */
    public DastSiteValidationCgBuilder validationStartedAt() {
        return $_field("validationStartedAt");
    }

    /**
     * Timestamp of when the validation started.
     */
    public DastSiteValidationCgBuilder validationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("validationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}

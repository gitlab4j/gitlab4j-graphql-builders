package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Security scan feature configuration.
 */
public class SecurityScanFeatureCgBuilder extends CgTypeBuilder<SecurityScanFeatureCgBuilder> {

    public SecurityScanFeatureCgBuilder() {
        super("SecurityScanFeature");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityScanFeatureCgBuilder $_addAllFields() {
        $_field("available");
        $_field("canEnableByMergeRequest");
        $_field("canUserConfigure");
        $_field("configurationPath");
        $_field("configured");
        $_field("metaInfoPath");
        $_field("onDemandAvailable");
        $_field("type");
        return this;
    }

    /**
     * Whether the security scan is available for the project.
     */
    public SecurityScanFeatureCgBuilder available() {
        return $_field("available");
    }

    /**
     * Whether the security scan is available for the project.
     */
    public SecurityScanFeatureCgBuilder available(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("available", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the security scan can be enabled via merge request.
     */
    public SecurityScanFeatureCgBuilder canEnableByMergeRequest() {
        return $_field("canEnableByMergeRequest");
    }

    /**
     * Whether the security scan can be enabled via merge request.
     */
    public SecurityScanFeatureCgBuilder canEnableByMergeRequest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canEnableByMergeRequest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user can configure the security scan.
     */
    public SecurityScanFeatureCgBuilder canUserConfigure() {
        return $_field("canUserConfigure");
    }

    /**
     * Whether the current user can configure the security scan.
     */
    public SecurityScanFeatureCgBuilder canUserConfigure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canUserConfigure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to configure the security scan.
     */
    public SecurityScanFeatureCgBuilder configurationPath() {
        return $_field("configurationPath");
    }

    /**
     * Path to configure the security scan.
     */
    public SecurityScanFeatureCgBuilder configurationPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configurationPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the security scan is configured for the project.
     */
    public SecurityScanFeatureCgBuilder configured() {
        return $_field("configured");
    }

    /**
     * Whether the security scan is configured for the project.
     */
    public SecurityScanFeatureCgBuilder configured(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configured", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to additional information about the security scan.
     */
    public SecurityScanFeatureCgBuilder metaInfoPath() {
        return $_field("metaInfoPath");
    }

    /**
     * Path to additional information about the security scan.
     */
    public SecurityScanFeatureCgBuilder metaInfoPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metaInfoPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether on-demand scanning is available for the scan type.
     */
    public SecurityScanFeatureCgBuilder onDemandAvailable() {
        return $_field("onDemandAvailable");
    }

    /**
     * Whether on-demand scanning is available for the scan type.
     */
    public SecurityScanFeatureCgBuilder onDemandAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("onDemandAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Additional security features specific to the scan type.
     */
    public SecurityScanFeatureCgBuilder securityFeatures(Consumer<SecurityFeatureCgBuilder> selection) {
        return $_field("securityFeatures", new SecurityFeatureCgBuilder(), selection);
    }

    /**
     * Additional security features specific to the scan type.
     */
    public SecurityScanFeatureCgBuilder securityFeatures(SecurityFeatureCgBuilder selection) {
        return $_field("securityFeatures", selection);
    }

    /**
     * Additional security features specific to the scan type.
     */
    public SecurityScanFeatureCgBuilder securityFeatures(Consumer<SecurityFeatureCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityFeatures", new SecurityFeatureCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Additional security features specific to the scan type.
     */
    public SecurityScanFeatureCgBuilder securityFeatures(SecurityFeatureCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityFeatures", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of security scan (e.g., sast, dast, secret_detection).
     */
    public SecurityScanFeatureCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of security scan (e.g., sast, dast, secret_detection).
     */
    public SecurityScanFeatureCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}

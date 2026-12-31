package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a DAST Site Profile
 */
public class DastSiteProfileCgBuilder extends CgTypeBuilder<DastSiteProfileCgBuilder> {

    public DastSiteProfileCgBuilder() {
        super("DastSiteProfile");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastSiteProfileCgBuilder $_addAllFields() {
        $_field("editPath");
        $_field("excludedUrls");
        $_field("id");
        $_field("normalizedTargetUrl");
        $_field("optionalVariables");
        $_field("profileName");
        $_field("referencedInSecurityPolicies");
        $_field("requestHeaders");
        $_field("scanFilePath");
        $_field("scanMethod");
        $_field("targetType");
        $_field("targetUrl");
        $_field("validationStartedAt");
        $_field("validationStatus");
        return this;
    }

    /**
     * Target authentication details.
     */
    public DastSiteProfileCgBuilder auth(Consumer<DastSiteProfileAuthCgBuilder> selection) {
        return $_field("auth", new DastSiteProfileAuthCgBuilder(), selection);
    }

    /**
     * Target authentication details.
     */
    public DastSiteProfileCgBuilder auth(DastSiteProfileAuthCgBuilder selection) {
        return $_field("auth", selection);
    }

    /**
     * Target authentication details.
     */
    public DastSiteProfileCgBuilder auth(Consumer<DastSiteProfileAuthCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("auth", new DastSiteProfileAuthCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target authentication details.
     */
    public DastSiteProfileCgBuilder auth(DastSiteProfileAuthCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("auth", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative web path to the edit page of a site profile.
     */
    public DastSiteProfileCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * Relative web path to the edit page of a site profile.
     */
    public DastSiteProfileCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URLs to skip during an authenticated scan.
     */
    public DastSiteProfileCgBuilder excludedUrls() {
        return $_field("excludedUrls");
    }

    /**
     * URLs to skip during an authenticated scan.
     */
    public DastSiteProfileCgBuilder excludedUrls(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("excludedUrls", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the site profile.
     */
    public DastSiteProfileCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the site profile.
     */
    public DastSiteProfileCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Normalized URL of the target to be scanned.
     */
    public DastSiteProfileCgBuilder normalizedTargetUrl() {
        return $_field("normalizedTargetUrl");
    }

    /**
     * Normalized URL of the target to be scanned.
     */
    public DastSiteProfileCgBuilder normalizedTargetUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("normalizedTargetUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Optional variables that can be configured for DAST scans.
     */
    public DastSiteProfileCgBuilder optionalVariables() {
        return $_field("optionalVariables");
    }

    /**
     * Optional variables that can be configured for DAST scans.
     */
    public DastSiteProfileCgBuilder optionalVariables(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("optionalVariables", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the site profile.
     */
    public DastSiteProfileCgBuilder profileName() {
        return $_field("profileName");
    }

    /**
     * Name of the site profile.
     */
    public DastSiteProfileCgBuilder profileName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("profileName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of security policy names that are referencing given project.
     */
    public DastSiteProfileCgBuilder referencedInSecurityPolicies() {
        return $_field("referencedInSecurityPolicies");
    }

    /**
     * List of security policy names that are referencing given project.
     */
    public DastSiteProfileCgBuilder referencedInSecurityPolicies(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("referencedInSecurityPolicies", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Comma-separated list of request header names and values to be added to every request made by DAST.
     */
    public DastSiteProfileCgBuilder requestHeaders() {
        return $_field("requestHeaders");
    }

    /**
     * Comma-separated list of request header names and values to be added to every request made by DAST.
     */
    public DastSiteProfileCgBuilder requestHeaders(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestHeaders", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scan File Path used as input for the scanner.
     */
    public DastSiteProfileCgBuilder scanFilePath() {
        return $_field("scanFilePath");
    }

    /**
     * Scan File Path used as input for the scanner.
     */
    public DastSiteProfileCgBuilder scanFilePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanFilePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scan method used by the scanner.
     */
    public DastSiteProfileCgBuilder scanMethod() {
        return $_field("scanMethod");
    }

    /**
     * Scan method used by the scanner.
     */
    public DastSiteProfileCgBuilder scanMethod(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanMethod", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of target to be scanned.
     */
    public DastSiteProfileCgBuilder targetType() {
        return $_field("targetType");
    }

    /**
     * Type of target to be scanned.
     */
    public DastSiteProfileCgBuilder targetType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the target to be scanned.
     */
    public DastSiteProfileCgBuilder targetUrl() {
        return $_field("targetUrl");
    }

    /**
     * URL of the target to be scanned.
     */
    public DastSiteProfileCgBuilder targetUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public DastSiteProfileCgBuilder userPermissions(Consumer<DastSiteProfilePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new DastSiteProfilePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public DastSiteProfileCgBuilder userPermissions(DastSiteProfilePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public DastSiteProfileCgBuilder userPermissions(Consumer<DastSiteProfilePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new DastSiteProfilePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public DastSiteProfileCgBuilder userPermissions(DastSiteProfilePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Site profile validation start time.
     */
    public DastSiteProfileCgBuilder validationStartedAt() {
        return $_field("validationStartedAt");
    }

    /**
     * Site profile validation start time.
     */
    public DastSiteProfileCgBuilder validationStartedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("validationStartedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current validation status of the site profile.
     */
    public DastSiteProfileCgBuilder validationStatus() {
        return $_field("validationStatus");
    }

    /**
     * Current validation status of the site profile.
     */
    public DastSiteProfileCgBuilder validationStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("validationStatus", new CgFieldBuilder.WithoutArgs(), options);
    }
}

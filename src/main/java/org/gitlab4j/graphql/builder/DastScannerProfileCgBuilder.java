package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a DAST scanner profile
 */
public class DastScannerProfileCgBuilder extends CgTypeBuilder<DastScannerProfileCgBuilder> {

    public DastScannerProfileCgBuilder() {
        super("DastScannerProfile");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastScannerProfileCgBuilder $_addAllFields() {
        $_field("editPath");
        $_field("id");
        $_field("profileName");
        $_field("referencedInSecurityPolicies");
        $_field("scanType");
        $_field("showDebugMessages");
        $_field("spiderTimeout");
        $_field("targetTimeout");
        $_field("useAjaxSpider");
        return this;
    }

    /**
     * Relative web path to the edit page of a scanner profile.
     */
    public DastScannerProfileCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * Relative web path to the edit page of a scanner profile.
     */
    public DastScannerProfileCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the DAST scanner profile.
     */
    public DastScannerProfileCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the DAST scanner profile.
     */
    public DastScannerProfileCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the DAST scanner profile.
     */
    public DastScannerProfileCgBuilder profileName() {
        return $_field("profileName");
    }

    /**
     * Name of the DAST scanner profile.
     */
    public DastScannerProfileCgBuilder profileName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("profileName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of security policy names that are referencing given project.
     */
    public DastScannerProfileCgBuilder referencedInSecurityPolicies() {
        return $_field("referencedInSecurityPolicies");
    }

    /**
     * List of security policy names that are referencing given project.
     */
    public DastScannerProfileCgBuilder referencedInSecurityPolicies(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("referencedInSecurityPolicies", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the type of DAST scan that will run. Either a Passive Scan or an Active Scan.
     */
    public DastScannerProfileCgBuilder scanType() {
        return $_field("scanType");
    }

    /**
     * Indicates the type of DAST scan that will run. Either a Passive Scan or an Active Scan.
     */
    public DastScannerProfileCgBuilder scanType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if debug messages should be included in DAST console output. True to include the debug messages.
     */
    public DastScannerProfileCgBuilder showDebugMessages() {
        return $_field("showDebugMessages");
    }

    /**
     * Indicates if debug messages should be included in DAST console output. True to include the debug messages.
     */
    public DastScannerProfileCgBuilder showDebugMessages(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("showDebugMessages", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum number of minutes allowed for the spider to traverse the site.
     */
    public DastScannerProfileCgBuilder spiderTimeout() {
        return $_field("spiderTimeout");
    }

    /**
     * Maximum number of minutes allowed for the spider to traverse the site.
     */
    public DastScannerProfileCgBuilder spiderTimeout(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("spiderTimeout", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runner tags associated with the scanner profile. Deprecated in GitLab 15.8: Moved to DastProfile.
     *
     * @deprecated Moved to DastProfile. Deprecated in GitLab 15.8.
     */
    @Deprecated
    public DastScannerProfileCgBuilder tagList() {
        return $_field("tagList");
    }

    /**
     * Runner tags associated with the scanner profile. Deprecated in GitLab 15.8: Moved to DastProfile.
     *
     * @deprecated Moved to DastProfile. Deprecated in GitLab 15.8.
     */
    @Deprecated
    public DastScannerProfileCgBuilder tagList(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagList", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum number of seconds allowed for the site under test to respond to a request.
     */
    public DastScannerProfileCgBuilder targetTimeout() {
        return $_field("targetTimeout");
    }

    /**
     * Maximum number of seconds allowed for the site under test to respond to a request.
     */
    public DastScannerProfileCgBuilder targetTimeout(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetTimeout", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the AJAX spider should be used to crawl the target site. True to run the AJAX spider in addition to the traditional spider, and false to run only the traditional spider.
     */
    public DastScannerProfileCgBuilder useAjaxSpider() {
        return $_field("useAjaxSpider");
    }

    /**
     * Indicates if the AJAX spider should be used to crawl the target site. True to run the AJAX spider in addition to the traditional spider, and false to run only the traditional spider.
     */
    public DastScannerProfileCgBuilder useAjaxSpider(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("useAjaxSpider", new CgFieldBuilder.WithoutArgs(), options);
    }
}

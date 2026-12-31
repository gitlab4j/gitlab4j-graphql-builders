package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a DAST Profile
 */
public class DastProfileCgBuilder extends CgTypeBuilder<DastProfileCgBuilder> {

    public DastProfileCgBuilder() {
        super("DastProfile");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastProfileCgBuilder $_addAllFields() {
        $_field("description");
        $_field("editPath");
        $_field("id");
        $_field("name");
        $_field("tagList");
        return this;
    }

    /**
     * Associated branch.
     */
    public DastProfileCgBuilder branch(Consumer<DastProfileBranchCgBuilder> selection) {
        return $_field("branch", new DastProfileBranchCgBuilder(), selection);
    }

    /**
     * Associated branch.
     */
    public DastProfileCgBuilder branch(DastProfileBranchCgBuilder selection) {
        return $_field("branch", selection);
    }

    /**
     * Associated branch.
     */
    public DastProfileCgBuilder branch(Consumer<DastProfileBranchCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("branch", new DastProfileBranchCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Associated branch.
     */
    public DastProfileCgBuilder branch(DastProfileBranchCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("branch", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * DAST Pre Scan Verification associated with the site profile. Will always return `null` if `dast_on_demand_scans_scheduler` feature flag is disabled.
     */
    public DastProfileCgBuilder dastPreScanVerification(Consumer<DastPreScanVerificationCgBuilder> selection) {
        return $_field("dastPreScanVerification", new DastPreScanVerificationCgBuilder(), selection);
    }

    /**
     * DAST Pre Scan Verification associated with the site profile. Will always return `null` if `dast_on_demand_scans_scheduler` feature flag is disabled.
     */
    public DastProfileCgBuilder dastPreScanVerification(DastPreScanVerificationCgBuilder selection) {
        return $_field("dastPreScanVerification", selection);
    }

    /**
     * DAST Pre Scan Verification associated with the site profile. Will always return `null` if `dast_on_demand_scans_scheduler` feature flag is disabled.
     */
    public DastProfileCgBuilder dastPreScanVerification(Consumer<DastPreScanVerificationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dastPreScanVerification", new DastPreScanVerificationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * DAST Pre Scan Verification associated with the site profile. Will always return `null` if `dast_on_demand_scans_scheduler` feature flag is disabled.
     */
    public DastProfileCgBuilder dastPreScanVerification(DastPreScanVerificationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dastPreScanVerification", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Associated profile schedule.
     */
    public DastProfileCgBuilder dastProfileSchedule(Consumer<DastProfileScheduleCgBuilder> selection) {
        return $_field("dastProfileSchedule", new DastProfileScheduleCgBuilder(), selection);
    }

    /**
     * Associated profile schedule.
     */
    public DastProfileCgBuilder dastProfileSchedule(DastProfileScheduleCgBuilder selection) {
        return $_field("dastProfileSchedule", selection);
    }

    /**
     * Associated profile schedule.
     */
    public DastProfileCgBuilder dastProfileSchedule(Consumer<DastProfileScheduleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dastProfileSchedule", new DastProfileScheduleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Associated profile schedule.
     */
    public DastProfileCgBuilder dastProfileSchedule(DastProfileScheduleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dastProfileSchedule", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Associated scanner profile.
     */
    public DastProfileCgBuilder dastScannerProfile(Consumer<DastScannerProfileCgBuilder> selection) {
        return $_field("dastScannerProfile", new DastScannerProfileCgBuilder(), selection);
    }

    /**
     * Associated scanner profile.
     */
    public DastProfileCgBuilder dastScannerProfile(DastScannerProfileCgBuilder selection) {
        return $_field("dastScannerProfile", selection);
    }

    /**
     * Associated scanner profile.
     */
    public DastProfileCgBuilder dastScannerProfile(Consumer<DastScannerProfileCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dastScannerProfile", new DastScannerProfileCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Associated scanner profile.
     */
    public DastProfileCgBuilder dastScannerProfile(DastScannerProfileCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dastScannerProfile", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Associated site profile.
     */
    public DastProfileCgBuilder dastSiteProfile(Consumer<DastSiteProfileCgBuilder> selection) {
        return $_field("dastSiteProfile", new DastSiteProfileCgBuilder(), selection);
    }

    /**
     * Associated site profile.
     */
    public DastProfileCgBuilder dastSiteProfile(DastSiteProfileCgBuilder selection) {
        return $_field("dastSiteProfile", selection);
    }

    /**
     * Associated site profile.
     */
    public DastProfileCgBuilder dastSiteProfile(Consumer<DastSiteProfileCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dastSiteProfile", new DastSiteProfileCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Associated site profile.
     */
    public DastProfileCgBuilder dastSiteProfile(DastSiteProfileCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dastSiteProfile", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the scan.
     */
    public DastProfileCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the scan.
     */
    public DastProfileCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative web path to the edit page of a profile.
     */
    public DastProfileCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * Relative web path to the edit page of a profile.
     */
    public DastProfileCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the profile.
     */
    public DastProfileCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the profile.
     */
    public DastProfileCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the profile.
     */
    public DastProfileCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the profile.
     */
    public DastProfileCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runner tags associated with the profile.
     */
    public DastProfileCgBuilder tagList() {
        return $_field("tagList");
    }

    /**
     * Runner tags associated with the profile.
     */
    public DastProfileCgBuilder tagList(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagList", new CgFieldBuilder.WithoutArgs(), options);
    }
}

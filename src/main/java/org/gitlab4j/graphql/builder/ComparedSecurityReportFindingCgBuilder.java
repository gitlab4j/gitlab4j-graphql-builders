package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents finding.
 */
public class ComparedSecurityReportFindingCgBuilder extends CgTypeBuilder<ComparedSecurityReportFindingCgBuilder> {

    public ComparedSecurityReportFindingCgBuilder() {
        super("ComparedSecurityReportFinding");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComparedSecurityReportFindingCgBuilder $_addAllFields() {
        $_field("description");
        $_field("foundByPipelineIid");
        $_field("severity");
        $_field("state");
        $_field("title");
        $_field("unverified");
        $_field("uuid");
        return this;
    }

    /**
     * Indicates whether the specific finding can be resolved with AI. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder aiResolutionEnabled() {
        return $_field("aiResolutionEnabled");
    }

    /**
     * Indicates whether the specific finding can be resolved with AI. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder aiResolutionEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiResolutionEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The severity that will be automatically applied after merge by a severity override policy. Returns `null` if no severity override policy matches. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder autoSeverityOverride() {
        return $_field("autoSeverityOverride");
    }

    /**
     * The severity that will be automatically applied after merge by a severity override policy. Returns `null` if no severity override policy matches. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder autoSeverityOverride(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autoSeverityOverride", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the vulnerability finding.
     */
    public ComparedSecurityReportFindingCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the vulnerability finding.
     */
    public ComparedSecurityReportFindingCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details of the vulnerability finding. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder details(Consumer<VulnerabilityDetailCgBuilder> selection) {
        return $_field("details", new VulnerabilityDetailCgBuilder(), selection);
    }

    /**
     * Details of the vulnerability finding. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder details(VulnerabilityDetailCgBuilder selection) {
        return $_field("details", selection);
    }

    /**
     * Details of the vulnerability finding. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder details(Consumer<VulnerabilityDetailCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("details", new VulnerabilityDetailCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details of the vulnerability finding. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder details(VulnerabilityDetailCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("details", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IID of the pipeline.
     */
    public ComparedSecurityReportFindingCgBuilder foundByPipelineIid() {
        return $_field("foundByPipelineIid");
    }

    /**
     * IID of the pipeline.
     */
    public ComparedSecurityReportFindingCgBuilder foundByPipelineIid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("foundByPipelineIid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifiers of the vulnerability finding. Introduced in GitLab 16.3: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder identifiers(Consumer<VulnerabilityIdentifierCgBuilder> selection) {
        return $_field("identifiers", new VulnerabilityIdentifierCgBuilder(), selection);
    }

    /**
     * Identifiers of the vulnerability finding. Introduced in GitLab 16.3: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder identifiers(VulnerabilityIdentifierCgBuilder selection) {
        return $_field("identifiers", selection);
    }

    /**
     * Identifiers of the vulnerability finding. Introduced in GitLab 16.3: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder identifiers(Consumer<VulnerabilityIdentifierCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifiers", new VulnerabilityIdentifierCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifiers of the vulnerability finding. Introduced in GitLab 16.3: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder identifiers(VulnerabilityIdentifierCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifiers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Location of the vulnerability finding. Introduced in GitLab 16.3: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder location(Consumer<VulnerabilityLocationCgBuilder> selection) {
        return $_field("location", new VulnerabilityLocationCgBuilder(), selection);
    }

    /**
     * Location of the vulnerability finding. Introduced in GitLab 16.3: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder location(VulnerabilityLocationCgBuilder selection) {
        return $_field("location", selection);
    }

    /**
     * Location of the vulnerability finding. Introduced in GitLab 16.3: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder location(Consumer<VulnerabilityLocationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new VulnerabilityLocationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Location of the vulnerability finding. Introduced in GitLab 16.3: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder location(VulnerabilityLocationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the finding matches an auto-dismiss policy. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder matchesAutoDismissPolicy() {
        return $_field("matchesAutoDismissPolicy");
    }

    /**
     * Indicates whether the finding matches an auto-dismiss policy. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ComparedSecurityReportFindingCgBuilder matchesAutoDismissPolicy(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("matchesAutoDismissPolicy", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compared report vulnerability scanner.
     */
    public ComparedSecurityReportFindingCgBuilder scanner(Consumer<ComparedSecurityReportScannerCgBuilder> selection) {
        return $_field("scanner", new ComparedSecurityReportScannerCgBuilder(), selection);
    }

    /**
     * Compared report vulnerability scanner.
     */
    public ComparedSecurityReportFindingCgBuilder scanner(ComparedSecurityReportScannerCgBuilder selection) {
        return $_field("scanner", selection);
    }

    /**
     * Compared report vulnerability scanner.
     */
    public ComparedSecurityReportFindingCgBuilder scanner(Consumer<ComparedSecurityReportScannerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanner", new ComparedSecurityReportScannerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compared report vulnerability scanner.
     */
    public ComparedSecurityReportFindingCgBuilder scanner(ComparedSecurityReportScannerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanner", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity of the vulnerability finding.
     */
    public ComparedSecurityReportFindingCgBuilder severity() {
        return $_field("severity");
    }

    /**
     * Severity of the vulnerability finding.
     */
    public ComparedSecurityReportFindingCgBuilder severity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Finding status.
     */
    public ComparedSecurityReportFindingCgBuilder state() {
        return $_field("state");
    }

    /**
     * Finding status.
     */
    public ComparedSecurityReportFindingCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the vulnerability finding.
     */
    public ComparedSecurityReportFindingCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the vulnerability finding.
     */
    public ComparedSecurityReportFindingCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the finding was detected without an identified source (untrusted input).
     */
    public ComparedSecurityReportFindingCgBuilder unverified() {
        return $_field("unverified");
    }

    /**
     * Indicates whether the finding was detected without an identified source (untrusted input).
     */
    public ComparedSecurityReportFindingCgBuilder unverified(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("unverified", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * UUIDv5 digest based on the vulnerability's report type, primary identifier, location, fingerprint, project identifier.
     */
    public ComparedSecurityReportFindingCgBuilder uuid() {
        return $_field("uuid");
    }

    /**
     * UUIDv5 digest based on the vulnerability's report type, primary identifier, location, fingerprint, project identifier.
     */
    public ComparedSecurityReportFindingCgBuilder uuid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uuid", new CgFieldBuilder.WithoutArgs(), options);
    }
}

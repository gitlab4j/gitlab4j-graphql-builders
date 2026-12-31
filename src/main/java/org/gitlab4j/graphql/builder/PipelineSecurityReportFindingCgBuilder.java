package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents vulnerability finding of a security report on the pipeline.
 */
public class PipelineSecurityReportFindingCgBuilder extends CgTypeBuilder<PipelineSecurityReportFindingCgBuilder> {

    public PipelineSecurityReportFindingCgBuilder() {
        super("PipelineSecurityReportFinding");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineSecurityReportFindingCgBuilder $_addAllFields() {
        $_field("aiResolutionAvailable");
        $_field("aiResolutionEnabled");
        $_field("description");
        $_field("descriptionHtml");
        $_field("dismissalReason");
        $_field("dismissedAt");
        $_field("falsePositive");
        $_field("originalSeverity");
        $_field("reportType");
        $_field("severity");
        $_field("solution");
        $_field("solutionHtml");
        $_field("state");
        $_field("stateComment");
        $_field("title");
        $_field("unverified");
        $_field("uuid");
        return this;
    }

    /**
     * Indicates whether the type of finding can be resolved with AI.
     */
    public PipelineSecurityReportFindingCgBuilder aiResolutionAvailable() {
        return $_field("aiResolutionAvailable");
    }

    /**
     * Indicates whether the type of finding can be resolved with AI.
     */
    public PipelineSecurityReportFindingCgBuilder aiResolutionAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiResolutionAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the specific finding can be resolved with AI.
     */
    public PipelineSecurityReportFindingCgBuilder aiResolutionEnabled() {
        return $_field("aiResolutionEnabled");
    }

    /**
     * Indicates whether the specific finding can be resolved with AI.
     */
    public PipelineSecurityReportFindingCgBuilder aiResolutionEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiResolutionEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of assets associated with the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder assets(Consumer<AssetTypeCgBuilder> selection) {
        return $_field("assets", new AssetTypeCgBuilder(), selection);
    }

    /**
     * List of assets associated with the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder assets(AssetTypeCgBuilder selection) {
        return $_field("assets", selection);
    }

    /**
     * List of assets associated with the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder assets(Consumer<AssetTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assets", new AssetTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of assets associated with the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder assets(AssetTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assets", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public PipelineSecurityReportFindingCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public PipelineSecurityReportFindingCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details of the security finding.
     */
    public PipelineSecurityReportFindingCgBuilder details(Consumer<VulnerabilityDetailCgBuilder> selection) {
        return $_field("details", new VulnerabilityDetailCgBuilder(), selection);
    }

    /**
     * Details of the security finding.
     */
    public PipelineSecurityReportFindingCgBuilder details(VulnerabilityDetailCgBuilder selection) {
        return $_field("details", selection);
    }

    /**
     * Details of the security finding.
     */
    public PipelineSecurityReportFindingCgBuilder details(Consumer<VulnerabilityDetailCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("details", new VulnerabilityDetailCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details of the security finding.
     */
    public PipelineSecurityReportFindingCgBuilder details(VulnerabilityDetailCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("details", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason for the dismissal of the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder dismissalReason() {
        return $_field("dismissalReason");
    }

    /**
     * Reason for the dismissal of the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder dismissalReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dismissalReason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time of the dismissal of the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder dismissedAt() {
        return $_field("dismissedAt");
    }

    /**
     * Time of the dismissal of the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder dismissedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dismissedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who dismissed the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder dismissedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("dismissedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who dismissed the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder dismissedBy(UserCoreCgBuilder selection) {
        return $_field("dismissedBy", selection);
    }

    /**
     * User who dismissed the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder dismissedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dismissedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who dismissed the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder dismissedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dismissedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Evidence for the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder evidence(Consumer<VulnerabilityEvidenceCgBuilder> selection) {
        return $_field("evidence", new VulnerabilityEvidenceCgBuilder(), selection);
    }

    /**
     * Evidence for the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder evidence(VulnerabilityEvidenceCgBuilder selection) {
        return $_field("evidence", selection);
    }

    /**
     * Evidence for the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder evidence(Consumer<VulnerabilityEvidenceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("evidence", new VulnerabilityEvidenceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Evidence for the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder evidence(VulnerabilityEvidenceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("evidence", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the vulnerability is a false positive.
     */
    public PipelineSecurityReportFindingCgBuilder falsePositive() {
        return $_field("falsePositive");
    }

    /**
     * Indicates whether the vulnerability is a false positive.
     */
    public PipelineSecurityReportFindingCgBuilder falsePositive(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("falsePositive", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the secret token associated with this finding.
     */
    public PipelineSecurityReportFindingCgBuilder findingTokenStatus(Consumer<VulnerabilityFindingTokenStatusCgBuilder> selection) {
        return $_field("findingTokenStatus", new VulnerabilityFindingTokenStatusCgBuilder(), selection);
    }

    /**
     * Status of the secret token associated with this finding.
     */
    public PipelineSecurityReportFindingCgBuilder findingTokenStatus(VulnerabilityFindingTokenStatusCgBuilder selection) {
        return $_field("findingTokenStatus", selection);
    }

    /**
     * Status of the secret token associated with this finding.
     */
    public PipelineSecurityReportFindingCgBuilder findingTokenStatus(Consumer<VulnerabilityFindingTokenStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("findingTokenStatus", new VulnerabilityFindingTokenStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the secret token associated with this finding.
     */
    public PipelineSecurityReportFindingCgBuilder findingTokenStatus(VulnerabilityFindingTokenStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("findingTokenStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifiers of the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder identifiers(Consumer<VulnerabilityIdentifierCgBuilder> selection) {
        return $_field("identifiers", new VulnerabilityIdentifierCgBuilder(), selection);
    }

    /**
     * Identifiers of the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder identifiers(VulnerabilityIdentifierCgBuilder selection) {
        return $_field("identifiers", selection);
    }

    /**
     * Identifiers of the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder identifiers(Consumer<VulnerabilityIdentifierCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifiers", new VulnerabilityIdentifierCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifiers of the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder identifiers(VulnerabilityIdentifierCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifiers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of issue links related to the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder issueLinks(Consumer<VulnerabilityIssueLinkConnectionCgBuilder> selection) {
        return $_field("issueLinks", new VulnerabilityIssueLinkConnectionCgBuilder(), selection);
    }

    /**
     * List of issue links related to the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder issueLinks(VulnerabilityIssueLinkConnectionCgBuilder selection) {
        return $_field("issueLinks", selection);
    }

    /**
     * List of issue links related to the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder issueLinks(Consumer<VulnerabilityIssueLinkConnectionCgBuilder> selection, Consumer<IssueLinksArgs> options) {
        return $_field("issueLinks", new VulnerabilityIssueLinkConnectionCgBuilder(), selection, new IssueLinksArgs(), options);
    }

    /**
     * List of issue links related to the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder issueLinks(VulnerabilityIssueLinkConnectionCgBuilder selection, Consumer<IssueLinksArgs> options) {
        return $_field("issueLinks", selection, new IssueLinksArgs(), options);
    }

    /**
     * List of links associated with the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder links(Consumer<VulnerabilityLinkCgBuilder> selection) {
        return $_field("links", new VulnerabilityLinkCgBuilder(), selection);
    }

    /**
     * List of links associated with the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder links(VulnerabilityLinkCgBuilder selection) {
        return $_field("links", selection);
    }

    /**
     * List of links associated with the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder links(Consumer<VulnerabilityLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("links", new VulnerabilityLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of links associated with the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder links(VulnerabilityLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("links", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Location metadata for the vulnerability. Its fields depend on the type of security scan that found the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder location(Consumer<VulnerabilityLocationCgBuilder> selection) {
        return $_field("location", new VulnerabilityLocationCgBuilder(), selection);
    }

    /**
     * Location metadata for the vulnerability. Its fields depend on the type of security scan that found the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder location(VulnerabilityLocationCgBuilder selection) {
        return $_field("location", selection);
    }

    /**
     * Location metadata for the vulnerability. Its fields depend on the type of security scan that found the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder location(Consumer<VulnerabilityLocationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new VulnerabilityLocationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Location metadata for the vulnerability. Its fields depend on the type of security scan that found the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder location(VulnerabilityLocationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request that fixes the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Merge request that fixes the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder mergeRequest(MergeRequestCgBuilder selection) {
        return $_field("mergeRequest", selection);
    }

    /**
     * Merge request that fixes the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request that fixes the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder mergeRequest(MergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity of the vulnerability finding before any overrides.
     */
    public PipelineSecurityReportFindingCgBuilder originalSeverity() {
        return $_field("originalSeverity");
    }

    /**
     * Severity of the vulnerability finding before any overrides.
     */
    public PipelineSecurityReportFindingCgBuilder originalSeverity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("originalSeverity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project on which the vulnerability finding was found.
     */
    public PipelineSecurityReportFindingCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project on which the vulnerability finding was found.
     */
    public PipelineSecurityReportFindingCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project on which the vulnerability finding was found.
     */
    public PipelineSecurityReportFindingCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project on which the vulnerability finding was found.
     */
    public PipelineSecurityReportFindingCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Remediations of the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder remediations(Consumer<VulnerabilityRemediationTypeCgBuilder> selection) {
        return $_field("remediations", new VulnerabilityRemediationTypeCgBuilder(), selection);
    }

    /**
     * Remediations of the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder remediations(VulnerabilityRemediationTypeCgBuilder selection) {
        return $_field("remediations", selection);
    }

    /**
     * Remediations of the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder remediations(Consumer<VulnerabilityRemediationTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("remediations", new VulnerabilityRemediationTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Remediations of the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder remediations(VulnerabilityRemediationTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("remediations", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the security report that found the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder reportType() {
        return $_field("reportType");
    }

    /**
     * Type of the security report that found the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder reportType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scanner metadata for the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder scanner(Consumer<VulnerabilityScannerCgBuilder> selection) {
        return $_field("scanner", new VulnerabilityScannerCgBuilder(), selection);
    }

    /**
     * Scanner metadata for the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder scanner(VulnerabilityScannerCgBuilder selection) {
        return $_field("scanner", selection);
    }

    /**
     * Scanner metadata for the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder scanner(Consumer<VulnerabilityScannerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanner", new VulnerabilityScannerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scanner metadata for the vulnerability.
     */
    public PipelineSecurityReportFindingCgBuilder scanner(VulnerabilityScannerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanner", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity of the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder severity() {
        return $_field("severity");
    }

    /**
     * Severity of the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder severity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of severity changes for the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder severityOverrides(Consumer<SeverityOverrideConnectionCgBuilder> selection) {
        return $_field("severityOverrides", new SeverityOverrideConnectionCgBuilder(), selection);
    }

    /**
     * List of severity changes for the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder severityOverrides(SeverityOverrideConnectionCgBuilder selection) {
        return $_field("severityOverrides", selection);
    }

    /**
     * List of severity changes for the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder severityOverrides(Consumer<SeverityOverrideConnectionCgBuilder> selection, Consumer<SeverityOverridesArgs> options) {
        return $_field("severityOverrides", new SeverityOverrideConnectionCgBuilder(), selection, new SeverityOverridesArgs(), options);
    }

    /**
     * List of severity changes for the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder severityOverrides(SeverityOverrideConnectionCgBuilder selection, Consumer<SeverityOverridesArgs> options) {
        return $_field("severityOverrides", selection, new SeverityOverridesArgs(), options);
    }

    /**
     * Solution for resolving the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder solution() {
        return $_field("solution");
    }

    /**
     * Solution for resolving the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder solution(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("solution", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `solution`
     */
    public PipelineSecurityReportFindingCgBuilder solutionHtml() {
        return $_field("solutionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `solution`
     */
    public PipelineSecurityReportFindingCgBuilder solutionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("solutionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Finding status.
     */
    public PipelineSecurityReportFindingCgBuilder state() {
        return $_field("state");
    }

    /**
     * Finding status.
     */
    public PipelineSecurityReportFindingCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Comment for the state of the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder stateComment() {
        return $_field("stateComment");
    }

    /**
     * Comment for the state of the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder stateComment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stateComment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the vulnerability finding.
     */
    public PipelineSecurityReportFindingCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the finding was detected without an identified source (untrusted input).
     */
    public PipelineSecurityReportFindingCgBuilder unverified() {
        return $_field("unverified");
    }

    /**
     * Indicates whether the finding was detected without an identified source (untrusted input).
     */
    public PipelineSecurityReportFindingCgBuilder unverified(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("unverified", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PipelineSecurityReportFindingCgBuilder userPermissions(Consumer<PipelineSecurityReportFindingPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new PipelineSecurityReportFindingPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PipelineSecurityReportFindingCgBuilder userPermissions(PipelineSecurityReportFindingPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PipelineSecurityReportFindingCgBuilder userPermissions(Consumer<PipelineSecurityReportFindingPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new PipelineSecurityReportFindingPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PipelineSecurityReportFindingCgBuilder userPermissions(PipelineSecurityReportFindingPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * UUIDv5 digest based on the vulnerability's report type, primary identifier, location, fingerprint, project identifier.
     */
    public PipelineSecurityReportFindingCgBuilder uuid() {
        return $_field("uuid");
    }

    /**
     * UUIDv5 digest based on the vulnerability's report type, primary identifier, location, fingerprint, project identifier.
     */
    public PipelineSecurityReportFindingCgBuilder uuid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uuid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Validity state derived from the token status and current vendor support. Introduced in GitLab 19.5: Status: Experiment.
     */
    public PipelineSecurityReportFindingCgBuilder validityDisplayState() {
        return $_field("validityDisplayState");
    }

    /**
     * Validity state derived from the token status and current vendor support. Introduced in GitLab 19.5: Status: Experiment.
     */
    public PipelineSecurityReportFindingCgBuilder validityDisplayState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("validityDisplayState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability related to the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder vulnerability(Consumer<VulnerabilityCgBuilder> selection) {
        return $_field("vulnerability", new VulnerabilityCgBuilder(), selection);
    }

    /**
     * Vulnerability related to the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder vulnerability(VulnerabilityCgBuilder selection) {
        return $_field("vulnerability", selection);
    }

    /**
     * Vulnerability related to the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder vulnerability(Consumer<VulnerabilityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerability", new VulnerabilityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability related to the security report finding.
     */
    public PipelineSecurityReportFindingCgBuilder vulnerability(VulnerabilityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerability", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>issueLinks</code>. The required ones are always parameters of the method.
     */
    public static class IssueLinksArgs extends CgFieldBuilder<IssueLinksArgs> {

        public IssueLinksArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IssueLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IssueLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IssueLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IssueLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IssueLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IssueLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IssueLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IssueLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>severityOverrides</code>. The required ones are always parameters of the method.
     */
    public static class SeverityOverridesArgs extends CgFieldBuilder<SeverityOverridesArgs> {

        public SeverityOverridesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SeverityOverridesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SeverityOverridesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SeverityOverridesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SeverityOverridesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SeverityOverridesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SeverityOverridesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SeverityOverridesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SeverityOverridesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

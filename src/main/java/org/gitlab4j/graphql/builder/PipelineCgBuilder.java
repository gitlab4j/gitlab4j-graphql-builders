package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PipelineCgBuilder extends CgTypeBuilder<PipelineCgBuilder> {

    public PipelineCgBuilder() {
        super("Pipeline");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineCgBuilder $_addAllFields() {
        $_field("active");
        $_field("beforeSha");
        $_field("cancelable");
        $_field("child");
        $_field("commitAuthorGravatar");
        $_field("commitAuthorName");
        $_field("commitPath");
        $_field("commitTitle");
        $_field("committedAt");
        $_field("complete");
        $_field("computeMinutes");
        $_field("configSource");
        $_field("coverage");
        $_field("createdAt");
        $_field("duration");
        $_field("failedJobsCount");
        $_field("failureReason");
        $_field("finishedAt");
        $_field("hasManualActions");
        $_field("hasScheduledActions");
        $_field("id");
        $_field("iid");
        $_field("latest");
        $_field("mergeRequestEventType");
        $_field("name");
        $_field("path");
        $_field("queuedDuration");
        $_field("ref");
        $_field("refPath");
        $_field("refText");
        $_field("retryable");
        $_field("sha");
        $_field("source");
        $_field("startedAt");
        $_field("status");
        $_field("stuck");
        $_field("totalJobs");
        $_field("trigger");
        $_field("triggeredByPath");
        $_field("troubleshootJobWithAi");
        $_field("type");
        $_field("updatedAt");
        $_field("usesNeeds");
        $_field("warnings");
        $_field("yamlErrorMessages");
        $_field("yamlErrors");
        return this;
    }

    /**
     * Indicates if the pipeline is active.
     */
    public PipelineCgBuilder active() {
        return $_field("active");
    }

    /**
     * Indicates if the pipeline is active.
     */
    public PipelineCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Base SHA of the source branch.
     */
    public PipelineCgBuilder beforeSha() {
        return $_field("beforeSha");
    }

    /**
     * Base SHA of the source branch.
     */
    public PipelineCgBuilder beforeSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("beforeSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Specifies if a pipeline can be canceled.
     */
    public PipelineCgBuilder cancelable() {
        return $_field("cancelable");
    }

    /**
     * Specifies if a pipeline can be canceled.
     */
    public PipelineCgBuilder cancelable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cancelable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If the pipeline is a child or not.
     */
    public PipelineCgBuilder child() {
        return $_field("child");
    }

    /**
     * If the pipeline is a child or not.
     */
    public PipelineCgBuilder child(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("child", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code Quality report summary for a pipeline.
     */
    public PipelineCgBuilder codeQualityReportSummary(Consumer<CodeQualityReportSummaryCgBuilder> selection) {
        return $_field("codeQualityReportSummary", new CodeQualityReportSummaryCgBuilder(), selection);
    }

    /**
     * Code Quality report summary for a pipeline.
     */
    public PipelineCgBuilder codeQualityReportSummary(CodeQualityReportSummaryCgBuilder selection) {
        return $_field("codeQualityReportSummary", selection);
    }

    /**
     * Code Quality report summary for a pipeline.
     */
    public PipelineCgBuilder codeQualityReportSummary(Consumer<CodeQualityReportSummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeQualityReportSummary", new CodeQualityReportSummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code Quality report summary for a pipeline.
     */
    public PipelineCgBuilder codeQualityReportSummary(CodeQualityReportSummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeQualityReportSummary", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code Quality degradations reported on the pipeline.
     */
    public PipelineCgBuilder codeQualityReports(Consumer<CodeQualityDegradationConnectionCgBuilder> selection) {
        return $_field("codeQualityReports", new CodeQualityDegradationConnectionCgBuilder(), selection);
    }

    /**
     * Code Quality degradations reported on the pipeline.
     */
    public PipelineCgBuilder codeQualityReports(CodeQualityDegradationConnectionCgBuilder selection) {
        return $_field("codeQualityReports", selection);
    }

    /**
     * Code Quality degradations reported on the pipeline.
     */
    public PipelineCgBuilder codeQualityReports(Consumer<CodeQualityDegradationConnectionCgBuilder> selection, Consumer<CodeQualityReportsArgs> options) {
        return $_field("codeQualityReports", new CodeQualityDegradationConnectionCgBuilder(), selection, new CodeQualityReportsArgs(), options);
    }

    /**
     * Code Quality degradations reported on the pipeline.
     */
    public PipelineCgBuilder codeQualityReports(CodeQualityDegradationConnectionCgBuilder selection, Consumer<CodeQualityReportsArgs> options) {
        return $_field("codeQualityReports", selection, new CodeQualityReportsArgs(), options);
    }

    /**
     * Git commit of the pipeline.
     */
    public PipelineCgBuilder commit(Consumer<CommitCgBuilder> selection) {
        return $_field("commit", new CommitCgBuilder(), selection);
    }

    /**
     * Git commit of the pipeline.
     */
    public PipelineCgBuilder commit(CommitCgBuilder selection) {
        return $_field("commit", selection);
    }

    /**
     * Git commit of the pipeline.
     */
    public PipelineCgBuilder commit(Consumer<CommitCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", new CommitCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git commit of the pipeline.
     */
    public PipelineCgBuilder commit(CommitCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Gravatar URL of the author of the pipeline's commit.
     */
    public PipelineCgBuilder commitAuthorGravatar() {
        return $_field("commitAuthorGravatar");
    }

    /**
     * Gravatar URL of the author of the pipeline's commit.
     */
    public PipelineCgBuilder commitAuthorGravatar(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitAuthorGravatar", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the author of the pipeline's commit.
     */
    public PipelineCgBuilder commitAuthorName() {
        return $_field("commitAuthorName");
    }

    /**
     * Name of the author of the pipeline's commit.
     */
    public PipelineCgBuilder commitAuthorName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitAuthorName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the commit that triggered the pipeline.
     */
    public PipelineCgBuilder commitPath() {
        return $_field("commitPath");
    }

    /**
     * Path to the commit that triggered the pipeline.
     */
    public PipelineCgBuilder commitPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the pipeline's commit.
     */
    public PipelineCgBuilder commitTitle() {
        return $_field("commitTitle");
    }

    /**
     * Title of the pipeline's commit.
     */
    public PipelineCgBuilder commitTitle(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitTitle", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the pipeline's commit.
     */
    public PipelineCgBuilder committedAt() {
        return $_field("committedAt");
    }

    /**
     * Timestamp of the pipeline's commit.
     */
    public PipelineCgBuilder committedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("committedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if a pipeline is complete.
     */
    public PipelineCgBuilder complete() {
        return $_field("complete");
    }

    /**
     * Indicates if a pipeline is complete.
     */
    public PipelineCgBuilder complete(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complete", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total minutes consumed by the pipeline.
     */
    public PipelineCgBuilder computeMinutes() {
        return $_field("computeMinutes");
    }

    /**
     * Total minutes consumed by the pipeline.
     */
    public PipelineCgBuilder computeMinutes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("computeMinutes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Configuration source of the pipeline (UNKNOWN_SOURCE, REPOSITORY_SOURCE, AUTO_DEVOPS_SOURCE, WEBIDE_SOURCE, REMOTE_SOURCE, EXTERNAL_PROJECT_SOURCE, BRIDGE_SOURCE, PARAMETER_SOURCE, COMPLIANCE_SOURCE, SECURITY_POLICIES_DEFAULT_SOURCE, PIPELINE_EXECUTION_POLICY_FORCED, SECURITY_SCAN_PROFILES_SOURCE)
     */
    public PipelineCgBuilder configSource() {
        return $_field("configSource");
    }

    /**
     * Configuration source of the pipeline (UNKNOWN_SOURCE, REPOSITORY_SOURCE, AUTO_DEVOPS_SOURCE, WEBIDE_SOURCE, REMOTE_SOURCE, EXTERNAL_PROJECT_SOURCE, BRIDGE_SOURCE, PARAMETER_SOURCE, COMPLIANCE_SOURCE, SECURITY_POLICIES_DEFAULT_SOURCE, PIPELINE_EXECUTION_POLICY_FORCED, SECURITY_SCAN_PROFILES_SOURCE)
     */
    public PipelineCgBuilder configSource(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configSource", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Coverage percentage.
     */
    public PipelineCgBuilder coverage() {
        return $_field("coverage");
    }

    /**
     * Coverage percentage.
     */
    public PipelineCgBuilder coverage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("coverage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the pipeline's creation.
     */
    public PipelineCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of the pipeline's creation.
     */
    public PipelineCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * DAST profile associated with the pipeline.
     */
    public PipelineCgBuilder dastProfile(Consumer<DastProfileCgBuilder> selection) {
        return $_field("dastProfile", new DastProfileCgBuilder(), selection);
    }

    /**
     * DAST profile associated with the pipeline.
     */
    public PipelineCgBuilder dastProfile(DastProfileCgBuilder selection) {
        return $_field("dastProfile", selection);
    }

    /**
     * DAST profile associated with the pipeline.
     */
    public PipelineCgBuilder dastProfile(Consumer<DastProfileCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dastProfile", new DastProfileCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * DAST profile associated with the pipeline.
     */
    public PipelineCgBuilder dastProfile(DastProfileCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dastProfile", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Detailed status of the pipeline.
     */
    public PipelineCgBuilder detailedStatus(Consumer<DetailedStatusCgBuilder> selection) {
        return $_field("detailedStatus", new DetailedStatusCgBuilder(), selection);
    }

    /**
     * Detailed status of the pipeline.
     */
    public PipelineCgBuilder detailedStatus(DetailedStatusCgBuilder selection) {
        return $_field("detailedStatus", selection);
    }

    /**
     * Detailed status of the pipeline.
     */
    public PipelineCgBuilder detailedStatus(Consumer<DetailedStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailedStatus", new DetailedStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Detailed status of the pipeline.
     */
    public PipelineCgBuilder detailedStatus(DetailedStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailedStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Latest pipelines triggered by the pipeline. Pipelines from trigger jobs that have since been retried are excluded.
     */
    public PipelineCgBuilder downstream(Consumer<PipelineConnectionCgBuilder> selection) {
        return $_field("downstream", new PipelineConnectionCgBuilder(), selection);
    }

    /**
     * Latest pipelines triggered by the pipeline. Pipelines from trigger jobs that have since been retried are excluded.
     */
    public PipelineCgBuilder downstream(PipelineConnectionCgBuilder selection) {
        return $_field("downstream", selection);
    }

    /**
     * Latest pipelines triggered by the pipeline. Pipelines from trigger jobs that have since been retried are excluded.
     */
    public PipelineCgBuilder downstream(Consumer<PipelineConnectionCgBuilder> selection, Consumer<DownstreamArgs> options) {
        return $_field("downstream", new PipelineConnectionCgBuilder(), selection, new DownstreamArgs(), options);
    }

    /**
     * Latest pipelines triggered by the pipeline. Pipelines from trigger jobs that have since been retried are excluded.
     */
    public PipelineCgBuilder downstream(PipelineConnectionCgBuilder selection, Consumer<DownstreamArgs> options) {
        return $_field("downstream", selection, new DownstreamArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the pipeline.
     */
    public PipelineCgBuilder duoWorkflowLinks(Consumer<DuoWorkflowPipelineLinkConnectionCgBuilder> selection) {
        return $_field("duoWorkflowLinks", new DuoWorkflowPipelineLinkConnectionCgBuilder(), selection);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the pipeline.
     */
    public PipelineCgBuilder duoWorkflowLinks(DuoWorkflowPipelineLinkConnectionCgBuilder selection) {
        return $_field("duoWorkflowLinks", selection);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the pipeline.
     */
    public PipelineCgBuilder duoWorkflowLinks(Consumer<DuoWorkflowPipelineLinkConnectionCgBuilder> selection, Consumer<DuoWorkflowLinksArgs> options) {
        return $_field("duoWorkflowLinks", new DuoWorkflowPipelineLinkConnectionCgBuilder(), selection, new DuoWorkflowLinksArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the pipeline.
     */
    public PipelineCgBuilder duoWorkflowLinks(DuoWorkflowPipelineLinkConnectionCgBuilder selection, Consumer<DuoWorkflowLinksArgs> options) {
        return $_field("duoWorkflowLinks", selection, new DuoWorkflowLinksArgs(), options);
    }

    /**
     * Duo Workflow sessions associated with the pipeline. Introduced in GitLab 19.3: Status: Experiment.
     */
    public PipelineCgBuilder duoWorkflows(Consumer<DuoWorkflowConnectionCgBuilder> selection) {
        return $_field("duoWorkflows", new DuoWorkflowConnectionCgBuilder(), selection);
    }

    /**
     * Duo Workflow sessions associated with the pipeline. Introduced in GitLab 19.3: Status: Experiment.
     */
    public PipelineCgBuilder duoWorkflows(DuoWorkflowConnectionCgBuilder selection) {
        return $_field("duoWorkflows", selection);
    }

    /**
     * Duo Workflow sessions associated with the pipeline. Introduced in GitLab 19.3: Status: Experiment.
     */
    public PipelineCgBuilder duoWorkflows(Consumer<DuoWorkflowConnectionCgBuilder> selection, Consumer<DuoWorkflowsArgs> options) {
        return $_field("duoWorkflows", new DuoWorkflowConnectionCgBuilder(), selection, new DuoWorkflowsArgs(), options);
    }

    /**
     * Duo Workflow sessions associated with the pipeline. Introduced in GitLab 19.3: Status: Experiment.
     */
    public PipelineCgBuilder duoWorkflows(DuoWorkflowConnectionCgBuilder selection, Consumer<DuoWorkflowsArgs> options) {
        return $_field("duoWorkflows", selection, new DuoWorkflowsArgs(), options);
    }

    /**
     * Duration of the pipeline in seconds.
     */
    public PipelineCgBuilder duration() {
        return $_field("duration");
    }

    /**
     * Duration of the pipeline in seconds.
     */
    public PipelineCgBuilder duration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Partial scans present in the pipeline and its descendents for each report type Introduced in GitLab 18.3: Status: Experiment.
     */
    public PipelineCgBuilder enabledPartialSecurityScans(Consumer<EnabledSecurityScansCgBuilder> selection) {
        return $_field("enabledPartialSecurityScans", new EnabledSecurityScansCgBuilder(), selection);
    }

    /**
     * Partial scans present in the pipeline and its descendents for each report type Introduced in GitLab 18.3: Status: Experiment.
     */
    public PipelineCgBuilder enabledPartialSecurityScans(EnabledSecurityScansCgBuilder selection) {
        return $_field("enabledPartialSecurityScans", selection);
    }

    /**
     * Partial scans present in the pipeline and its descendents for each report type Introduced in GitLab 18.3: Status: Experiment.
     */
    public PipelineCgBuilder enabledPartialSecurityScans(Consumer<EnabledSecurityScansCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabledPartialSecurityScans", new EnabledSecurityScansCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Partial scans present in the pipeline and its descendents for each report type Introduced in GitLab 18.3: Status: Experiment.
     */
    public PipelineCgBuilder enabledPartialSecurityScans(EnabledSecurityScansCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabledPartialSecurityScans", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security scans present in the pipeline and its descendents for each report type Introduced in GitLab 18.3: Status: Experiment.
     */
    public PipelineCgBuilder enabledSecurityScans(Consumer<EnabledSecurityScansCgBuilder> selection) {
        return $_field("enabledSecurityScans", new EnabledSecurityScansCgBuilder(), selection);
    }

    /**
     * Security scans present in the pipeline and its descendents for each report type Introduced in GitLab 18.3: Status: Experiment.
     */
    public PipelineCgBuilder enabledSecurityScans(EnabledSecurityScansCgBuilder selection) {
        return $_field("enabledSecurityScans", selection);
    }

    /**
     * Security scans present in the pipeline and its descendents for each report type Introduced in GitLab 18.3: Status: Experiment.
     */
    public PipelineCgBuilder enabledSecurityScans(Consumer<EnabledSecurityScansCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabledSecurityScans", new EnabledSecurityScansCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security scans present in the pipeline and its descendents for each report type Introduced in GitLab 18.3: Status: Experiment.
     */
    public PipelineCgBuilder enabledSecurityScans(EnabledSecurityScansCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabledSecurityScans", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline error messages.
     */
    public PipelineCgBuilder errorMessages(Consumer<PipelineMessageConnectionCgBuilder> selection) {
        return $_field("errorMessages", new PipelineMessageConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline error messages.
     */
    public PipelineCgBuilder errorMessages(PipelineMessageConnectionCgBuilder selection) {
        return $_field("errorMessages", selection);
    }

    /**
     * Pipeline error messages.
     */
    public PipelineCgBuilder errorMessages(Consumer<PipelineMessageConnectionCgBuilder> selection, Consumer<ErrorMessagesArgs> options) {
        return $_field("errorMessages", new PipelineMessageConnectionCgBuilder(), selection, new ErrorMessagesArgs(), options);
    }

    /**
     * Pipeline error messages.
     */
    public PipelineCgBuilder errorMessages(PipelineMessageConnectionCgBuilder selection, Consumer<ErrorMessagesArgs> options) {
        return $_field("errorMessages", selection, new ErrorMessagesArgs(), options);
    }

    /**
     * Number of failed jobs in the pipeline, including trigger jobs and external jobs.
     */
    public PipelineCgBuilder failedJobsCount() {
        return $_field("failedJobsCount");
    }

    /**
     * Number of failed jobs in the pipeline, including trigger jobs and external jobs.
     */
    public PipelineCgBuilder failedJobsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("failedJobsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason why the pipeline failed.
     */
    public PipelineCgBuilder failureReason() {
        return $_field("failureReason");
    }

    /**
     * Reason why the pipeline failed.
     */
    public PipelineCgBuilder failureReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("failureReason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the pipeline's completion.
     */
    public PipelineCgBuilder finishedAt() {
        return $_field("finishedAt");
    }

    /**
     * Timestamp of the pipeline's completion.
     */
    public PipelineCgBuilder finishedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("finishedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the pipeline has manual actions.
     */
    public PipelineCgBuilder hasManualActions() {
        return $_field("hasManualActions");
    }

    /**
     * Indicates if the pipeline has manual actions.
     */
    public PipelineCgBuilder hasManualActions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasManualActions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the pipeline has scheduled actions.
     */
    public PipelineCgBuilder hasScheduledActions() {
        return $_field("hasScheduledActions");
    }

    /**
     * Indicates if the pipeline has scheduled actions.
     */
    public PipelineCgBuilder hasScheduledActions(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasScheduledActions", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the pipeline.
     */
    public PipelineCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the pipeline.
     */
    public PipelineCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the pipeline.
     */
    public PipelineCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the pipeline.
     */
    public PipelineCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Specific job in the pipeline, either by name or ID.
     */
    public PipelineCgBuilder job(Consumer<CiJobCgBuilder> selection) {
        return $_field("job", new CiJobCgBuilder(), selection);
    }

    /**
     * Specific job in the pipeline, either by name or ID.
     */
    public PipelineCgBuilder job(CiJobCgBuilder selection) {
        return $_field("job", selection);
    }

    /**
     * Specific job in the pipeline, either by name or ID.
     */
    public PipelineCgBuilder job(Consumer<CiJobCgBuilder> selection, Consumer<JobArgs> options) {
        return $_field("job", new CiJobCgBuilder(), selection, new JobArgs(), options);
    }

    /**
     * Specific job in the pipeline, either by name or ID.
     */
    public PipelineCgBuilder job(CiJobCgBuilder selection, Consumer<JobArgs> options) {
        return $_field("job", selection, new JobArgs(), options);
    }

    /**
     * Job artifacts of the pipeline.
     */
    public PipelineCgBuilder jobArtifacts(Consumer<CiJobArtifactCgBuilder> selection) {
        return $_field("jobArtifacts", new CiJobArtifactCgBuilder(), selection);
    }

    /**
     * Job artifacts of the pipeline.
     */
    public PipelineCgBuilder jobArtifacts(CiJobArtifactCgBuilder selection) {
        return $_field("jobArtifacts", selection);
    }

    /**
     * Job artifacts of the pipeline.
     */
    public PipelineCgBuilder jobArtifacts(Consumer<CiJobArtifactCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobArtifacts", new CiJobArtifactCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Job artifacts of the pipeline.
     */
    public PipelineCgBuilder jobArtifacts(CiJobArtifactCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobArtifacts", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Jobs belonging to the pipeline.
     */
    public PipelineCgBuilder jobs(Consumer<CiJobConnectionCgBuilder> selection) {
        return $_field("jobs", new CiJobConnectionCgBuilder(), selection);
    }

    /**
     * Jobs belonging to the pipeline.
     */
    public PipelineCgBuilder jobs(CiJobConnectionCgBuilder selection) {
        return $_field("jobs", selection);
    }

    /**
     * Jobs belonging to the pipeline.
     */
    public PipelineCgBuilder jobs(Consumer<CiJobConnectionCgBuilder> selection, Consumer<JobsArgs> options) {
        return $_field("jobs", new CiJobConnectionCgBuilder(), selection, new JobsArgs(), options);
    }

    /**
     * Jobs belonging to the pipeline.
     */
    public PipelineCgBuilder jobs(CiJobConnectionCgBuilder selection, Consumer<JobsArgs> options) {
        return $_field("jobs", selection, new JobsArgs(), options);
    }

    /**
     * If the pipeline is the latest one or not.
     */
    public PipelineCgBuilder latest() {
        return $_field("latest");
    }

    /**
     * If the pipeline is the latest one or not.
     */
    public PipelineCgBuilder latest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CI/CD variables added to a manual pipeline.
     */
    public PipelineCgBuilder manualVariables(Consumer<PipelineManualVariableConnectionCgBuilder> selection) {
        return $_field("manualVariables", new PipelineManualVariableConnectionCgBuilder(), selection);
    }

    /**
     * CI/CD variables added to a manual pipeline.
     */
    public PipelineCgBuilder manualVariables(PipelineManualVariableConnectionCgBuilder selection) {
        return $_field("manualVariables", selection);
    }

    /**
     * CI/CD variables added to a manual pipeline.
     */
    public PipelineCgBuilder manualVariables(Consumer<PipelineManualVariableConnectionCgBuilder> selection, Consumer<ManualVariablesArgs> options) {
        return $_field("manualVariables", new PipelineManualVariableConnectionCgBuilder(), selection, new ManualVariablesArgs(), options);
    }

    /**
     * CI/CD variables added to a manual pipeline.
     */
    public PipelineCgBuilder manualVariables(PipelineManualVariableConnectionCgBuilder selection, Consumer<ManualVariablesArgs> options) {
        return $_field("manualVariables", selection, new ManualVariablesArgs(), options);
    }

    /**
     * MR which the Pipeline is attached to.
     */
    public PipelineCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection);
    }

    /**
     * MR which the Pipeline is attached to.
     */
    public PipelineCgBuilder mergeRequest(MergeRequestCgBuilder selection) {
        return $_field("mergeRequest", selection);
    }

    /**
     * MR which the Pipeline is attached to.
     */
    public PipelineCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * MR which the Pipeline is attached to.
     */
    public PipelineCgBuilder mergeRequest(MergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Event type of the pipeline associated with a merge request.
     */
    public PipelineCgBuilder mergeRequestEventType() {
        return $_field("mergeRequestEventType");
    }

    /**
     * Event type of the pipeline associated with a merge request.
     */
    public PipelineCgBuilder mergeRequestEventType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestEventType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the pipeline.
     */
    public PipelineCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the pipeline.
     */
    public PipelineCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative path to the pipeline's page.
     */
    public PipelineCgBuilder path() {
        return $_field("path");
    }

    /**
     * Relative path to the pipeline's page.
     */
    public PipelineCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline schedule that triggered the pipeline.
     */
    public PipelineCgBuilder pipelineSchedule(Consumer<PipelineScheduleCgBuilder> selection) {
        return $_field("pipelineSchedule", new PipelineScheduleCgBuilder(), selection);
    }

    /**
     * Pipeline schedule that triggered the pipeline.
     */
    public PipelineCgBuilder pipelineSchedule(PipelineScheduleCgBuilder selection) {
        return $_field("pipelineSchedule", selection);
    }

    /**
     * Pipeline schedule that triggered the pipeline.
     */
    public PipelineCgBuilder pipelineSchedule(Consumer<PipelineScheduleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineSchedule", new PipelineScheduleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline schedule that triggered the pipeline.
     */
    public PipelineCgBuilder pipelineSchedule(PipelineScheduleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineSchedule", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the pipeline belongs to.
     */
    public PipelineCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the pipeline belongs to.
     */
    public PipelineCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the pipeline belongs to.
     */
    public PipelineCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the pipeline belongs to.
     */
    public PipelineCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How long the pipeline was queued before starting.
     */
    public PipelineCgBuilder queuedDuration() {
        return $_field("queuedDuration");
    }

    /**
     * How long the pipeline was queued before starting.
     */
    public PipelineCgBuilder queuedDuration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("queuedDuration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reference to the branch from which the pipeline was triggered.
     */
    public PipelineCgBuilder ref() {
        return $_field("ref");
    }

    /**
     * Reference to the branch from which the pipeline was triggered.
     */
    public PipelineCgBuilder ref(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ref", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reference path to the branch from which the pipeline was triggered.
     */
    public PipelineCgBuilder refPath() {
        return $_field("refPath");
    }

    /**
     * Reference path to the branch from which the pipeline was triggered.
     */
    public PipelineCgBuilder refPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("refPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reference text from the presenter.
     */
    public PipelineCgBuilder refText() {
        return $_field("refText");
    }

    /**
     * Reference text from the presenter.
     */
    public PipelineCgBuilder refText(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("refText", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Specifies if a pipeline's jobs can be retried.
     */
    public PipelineCgBuilder retryable() {
        return $_field("retryable");
    }

    /**
     * Specifies if a pipeline's jobs can be retried.
     */
    public PipelineCgBuilder retryable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retryable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability finding reported on the pipeline.
     */
    public PipelineCgBuilder securityReportFinding(Consumer<PipelineSecurityReportFindingCgBuilder> selection) {
        return $_field("securityReportFinding", new PipelineSecurityReportFindingCgBuilder(), selection);
    }

    /**
     * Vulnerability finding reported on the pipeline.
     */
    public PipelineCgBuilder securityReportFinding(PipelineSecurityReportFindingCgBuilder selection) {
        return $_field("securityReportFinding", selection);
    }

    /**
     * Vulnerability finding reported on the pipeline.
     */
    public PipelineCgBuilder securityReportFinding(Consumer<PipelineSecurityReportFindingCgBuilder> selection, Consumer<SecurityReportFindingArgs> options) {
        return $_field("securityReportFinding", new PipelineSecurityReportFindingCgBuilder(), selection, new SecurityReportFindingArgs(), options);
    }

    /**
     * Vulnerability finding reported on the pipeline.
     */
    public PipelineCgBuilder securityReportFinding(PipelineSecurityReportFindingCgBuilder selection, Consumer<SecurityReportFindingArgs> options) {
        return $_field("securityReportFinding", selection, new SecurityReportFindingArgs(), options);
    }

    /**
     * Vulnerability findings reported on the pipeline. By default all the states except dismissed are included in the response.
     */
    public PipelineCgBuilder securityReportFindings(Consumer<PipelineSecurityReportFindingConnectionCgBuilder> selection) {
        return $_field("securityReportFindings", new PipelineSecurityReportFindingConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerability findings reported on the pipeline. By default all the states except dismissed are included in the response.
     */
    public PipelineCgBuilder securityReportFindings(PipelineSecurityReportFindingConnectionCgBuilder selection) {
        return $_field("securityReportFindings", selection);
    }

    /**
     * Vulnerability findings reported on the pipeline. By default all the states except dismissed are included in the response.
     */
    public PipelineCgBuilder securityReportFindings(Consumer<PipelineSecurityReportFindingConnectionCgBuilder> selection, Consumer<SecurityReportFindingsArgs> options) {
        return $_field("securityReportFindings", new PipelineSecurityReportFindingConnectionCgBuilder(), selection, new SecurityReportFindingsArgs(), options);
    }

    /**
     * Vulnerability findings reported on the pipeline. By default all the states except dismissed are included in the response.
     */
    public PipelineCgBuilder securityReportFindings(PipelineSecurityReportFindingConnectionCgBuilder selection, Consumer<SecurityReportFindingsArgs> options) {
        return $_field("securityReportFindings", selection, new SecurityReportFindingsArgs(), options);
    }

    /**
     * Vulnerability and scanned resource counts for each security scanner of the pipeline.
     */
    public PipelineCgBuilder securityReportSummary(Consumer<SecurityReportSummaryCgBuilder> selection) {
        return $_field("securityReportSummary", new SecurityReportSummaryCgBuilder(), selection);
    }

    /**
     * Vulnerability and scanned resource counts for each security scanner of the pipeline.
     */
    public PipelineCgBuilder securityReportSummary(SecurityReportSummaryCgBuilder selection) {
        return $_field("securityReportSummary", selection);
    }

    /**
     * Vulnerability and scanned resource counts for each security scanner of the pipeline.
     */
    public PipelineCgBuilder securityReportSummary(Consumer<SecurityReportSummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityReportSummary", new SecurityReportSummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability and scanned resource counts for each security scanner of the pipeline.
     */
    public PipelineCgBuilder securityReportSummary(SecurityReportSummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityReportSummary", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA of the pipeline's commit.
     */
    public PipelineCgBuilder sha() {
        return $_field("sha");
    }

    /**
     * SHA of the pipeline's commit.
     */
    public PipelineCgBuilder sha(Consumer<ShaArgs> options) {
        return $_field("sha", new ShaArgs(), options);
    }

    /**
     * Source of the pipeline.
     */
    public PipelineCgBuilder source() {
        return $_field("source");
    }

    /**
     * Source of the pipeline.
     */
    public PipelineCgBuilder source(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Job where pipeline was triggered from.
     */
    public PipelineCgBuilder sourceJob(Consumer<CiJobCgBuilder> selection) {
        return $_field("sourceJob", new CiJobCgBuilder(), selection);
    }

    /**
     * Job where pipeline was triggered from.
     */
    public PipelineCgBuilder sourceJob(CiJobCgBuilder selection) {
        return $_field("sourceJob", selection);
    }

    /**
     * Job where pipeline was triggered from.
     */
    public PipelineCgBuilder sourceJob(Consumer<CiJobCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceJob", new CiJobCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Job where pipeline was triggered from.
     */
    public PipelineCgBuilder sourceJob(CiJobCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceJob", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stages of the pipeline.
     */
    public PipelineCgBuilder stages(Consumer<CiStageConnectionCgBuilder> selection) {
        return $_field("stages", new CiStageConnectionCgBuilder(), selection);
    }

    /**
     * Stages of the pipeline.
     */
    public PipelineCgBuilder stages(CiStageConnectionCgBuilder selection) {
        return $_field("stages", selection);
    }

    /**
     * Stages of the pipeline.
     */
    public PipelineCgBuilder stages(Consumer<CiStageConnectionCgBuilder> selection, Consumer<StagesArgs> options) {
        return $_field("stages", new CiStageConnectionCgBuilder(), selection, new StagesArgs(), options);
    }

    /**
     * Stages of the pipeline.
     */
    public PipelineCgBuilder stages(CiStageConnectionCgBuilder selection, Consumer<StagesArgs> options) {
        return $_field("stages", selection, new StagesArgs(), options);
    }

    /**
     * Timestamp when the pipeline was started.
     */
    public PipelineCgBuilder startedAt() {
        return $_field("startedAt");
    }

    /**
     * Timestamp when the pipeline was started.
     */
    public PipelineCgBuilder startedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the pipeline (CREATED, WAITING_FOR_RESOURCE, PREPARING, WAITING_FOR_CALLBACK, PENDING, RUNNING, FAILED, SUCCESS, CANCELED, CANCELING, SKIPPED, MANUAL, SCHEDULED)
     */
    public PipelineCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the pipeline (CREATED, WAITING_FOR_RESOURCE, PREPARING, WAITING_FOR_CALLBACK, PENDING, RUNNING, FAILED, SUCCESS, CANCELED, CANCELING, SKIPPED, MANUAL, SCHEDULED)
     */
    public PipelineCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If the pipeline is stuck.
     */
    public PipelineCgBuilder stuck() {
        return $_field("stuck");
    }

    /**
     * If the pipeline is stuck.
     */
    public PipelineCgBuilder stuck(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stuck", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summary of the test report generated by the pipeline.
     */
    public PipelineCgBuilder testReportSummary(Consumer<TestReportSummaryCgBuilder> selection) {
        return $_field("testReportSummary", new TestReportSummaryCgBuilder(), selection);
    }

    /**
     * Summary of the test report generated by the pipeline.
     */
    public PipelineCgBuilder testReportSummary(TestReportSummaryCgBuilder selection) {
        return $_field("testReportSummary", selection);
    }

    /**
     * Summary of the test report generated by the pipeline.
     */
    public PipelineCgBuilder testReportSummary(Consumer<TestReportSummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("testReportSummary", new TestReportSummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summary of the test report generated by the pipeline.
     */
    public PipelineCgBuilder testReportSummary(TestReportSummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("testReportSummary", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A specific test suite in a pipeline test report.
     */
    public PipelineCgBuilder testSuite(Consumer<TestSuiteCgBuilder> selection) {
        return $_field("testSuite", new TestSuiteCgBuilder(), selection);
    }

    /**
     * A specific test suite in a pipeline test report.
     */
    public PipelineCgBuilder testSuite(TestSuiteCgBuilder selection) {
        return $_field("testSuite", selection);
    }

    /**
     * A specific test suite in a pipeline test report.
     */
    public PipelineCgBuilder testSuite(Consumer<TestSuiteCgBuilder> selection, Consumer<TestSuiteArgs> options) {
        return $_field("testSuite", new TestSuiteCgBuilder(), selection, new TestSuiteArgs(), options);
    }

    /**
     * A specific test suite in a pipeline test report.
     */
    public PipelineCgBuilder testSuite(TestSuiteCgBuilder selection, Consumer<TestSuiteArgs> options) {
        return $_field("testSuite", selection, new TestSuiteArgs(), options);
    }

    /**
     * Total number of jobs in the pipeline.
     */
    public PipelineCgBuilder totalJobs() {
        return $_field("totalJobs");
    }

    /**
     * Total number of jobs in the pipeline.
     */
    public PipelineCgBuilder totalJobs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalJobs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If the pipeline was created by a Trigger request.
     */
    public PipelineCgBuilder trigger() {
        return $_field("trigger");
    }

    /**
     * If the pipeline was created by a Trigger request.
     */
    public PipelineCgBuilder trigger(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trigger", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path that triggered the pipeline.
     */
    public PipelineCgBuilder triggeredByPath() {
        return $_field("triggeredByPath");
    }

    /**
     * Path that triggered the pipeline.
     */
    public PipelineCgBuilder triggeredByPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggeredByPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If the user can troubleshoot jobs of a pipeline.
     */
    public PipelineCgBuilder troubleshootJobWithAi() {
        return $_field("troubleshootJobWithAi");
    }

    /**
     * If the user can troubleshoot jobs of a pipeline.
     */
    public PipelineCgBuilder troubleshootJobWithAi(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("troubleshootJobWithAi", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the pipeline.
     */
    public PipelineCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the pipeline.
     */
    public PipelineCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the pipeline's last activity.
     */
    public PipelineCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of the pipeline's last activity.
     */
    public PipelineCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline that triggered the pipeline.
     */
    public PipelineCgBuilder upstream(Consumer<PipelineCgBuilder> selection) {
        return $_field("upstream", new PipelineCgBuilder(), selection);
    }

    /**
     * Pipeline that triggered the pipeline.
     */
    public PipelineCgBuilder upstream(PipelineCgBuilder selection) {
        return $_field("upstream", selection);
    }

    /**
     * Pipeline that triggered the pipeline.
     */
    public PipelineCgBuilder upstream(Consumer<PipelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstream", new PipelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline that triggered the pipeline.
     */
    public PipelineCgBuilder upstream(PipelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstream", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline user.
     */
    public PipelineCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * Pipeline user.
     */
    public PipelineCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * Pipeline user.
     */
    public PipelineCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline user.
     */
    public PipelineCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PipelineCgBuilder userPermissions(Consumer<PipelinePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new PipelinePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PipelineCgBuilder userPermissions(PipelinePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PipelineCgBuilder userPermissions(Consumer<PipelinePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new PipelinePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PipelineCgBuilder userPermissions(PipelinePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the pipeline has jobs with `needs` dependencies.
     */
    public PipelineCgBuilder usesNeeds() {
        return $_field("usesNeeds");
    }

    /**
     * Indicates if the pipeline has jobs with `needs` dependencies.
     */
    public PipelineCgBuilder usesNeeds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("usesNeeds", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline warning messages. Always empty for pipelines created in 19.5 and later due to database concerns.
     */
    public PipelineCgBuilder warningMessages(Consumer<PipelineMessageConnectionCgBuilder> selection) {
        return $_field("warningMessages", new PipelineMessageConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline warning messages. Always empty for pipelines created in 19.5 and later due to database concerns.
     */
    public PipelineCgBuilder warningMessages(PipelineMessageConnectionCgBuilder selection) {
        return $_field("warningMessages", selection);
    }

    /**
     * Pipeline warning messages. Always empty for pipelines created in 19.5 and later due to database concerns.
     */
    public PipelineCgBuilder warningMessages(Consumer<PipelineMessageConnectionCgBuilder> selection, Consumer<WarningMessagesArgs> options) {
        return $_field("warningMessages", new PipelineMessageConnectionCgBuilder(), selection, new WarningMessagesArgs(), options);
    }

    /**
     * Pipeline warning messages. Always empty for pipelines created in 19.5 and later due to database concerns.
     */
    public PipelineCgBuilder warningMessages(PipelineMessageConnectionCgBuilder selection, Consumer<WarningMessagesArgs> options) {
        return $_field("warningMessages", selection, new WarningMessagesArgs(), options);
    }

    /**
     * Indicates if a pipeline has warnings.
     */
    public PipelineCgBuilder warnings() {
        return $_field("warnings");
    }

    /**
     * Indicates if a pipeline has warnings.
     */
    public PipelineCgBuilder warnings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnings", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline YAML errors.
     */
    public PipelineCgBuilder yamlErrorMessages() {
        return $_field("yamlErrorMessages");
    }

    /**
     * Pipeline YAML errors.
     */
    public PipelineCgBuilder yamlErrorMessages(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("yamlErrorMessages", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If the pipeline has YAML errors.
     */
    public PipelineCgBuilder yamlErrors() {
        return $_field("yamlErrors");
    }

    /**
     * If the pipeline has YAML errors.
     */
    public PipelineCgBuilder yamlErrors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("yamlErrors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>codeQualityReports</code>. The required ones are always parameters of the method.
     */
    public static class CodeQualityReportsArgs extends CgFieldBuilder<CodeQualityReportsArgs> {

        public CodeQualityReportsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CodeQualityReportsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CodeQualityReportsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CodeQualityReportsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CodeQualityReportsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CodeQualityReportsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CodeQualityReportsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CodeQualityReportsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CodeQualityReportsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>downstream</code>. The required ones are always parameters of the method.
     */
    public static class DownstreamArgs extends CgFieldBuilder<DownstreamArgs> {

        public DownstreamArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DownstreamArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DownstreamArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DownstreamArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DownstreamArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DownstreamArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DownstreamArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DownstreamArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DownstreamArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>duoWorkflowLinks</code>. The required ones are always parameters of the method.
     */
    public static class DuoWorkflowLinksArgs extends CgFieldBuilder<DuoWorkflowLinksArgs> {

        public DuoWorkflowLinksArgs $_addAllArgs() {
            $_arg("linkType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter links by their link type.
         */
        public DuoWorkflowLinksArgs linkType() {
            return $_arg("linkType");
        }

        /**
         * Filter links by their link type.
         */
        public DuoWorkflowLinksArgs linkType(Consumer<CgArgBuilder> options) {
            return $_arg("linkType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>duoWorkflows</code>. The required ones are always parameters of the method.
     */
    public static class DuoWorkflowsArgs extends CgFieldBuilder<DuoWorkflowsArgs> {

        public DuoWorkflowsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>errorMessages</code>. The required ones are always parameters of the method.
     */
    public static class ErrorMessagesArgs extends CgFieldBuilder<ErrorMessagesArgs> {

        public ErrorMessagesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ErrorMessagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ErrorMessagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ErrorMessagesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ErrorMessagesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ErrorMessagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ErrorMessagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ErrorMessagesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ErrorMessagesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>job</code>. The required ones are always parameters of the method.
     */
    public static class JobArgs extends CgFieldBuilder<JobArgs> {

        public JobArgs $_addAllArgs() {
            $_arg("id");
            $_arg("name");
            return this;
        }

        /**
         * ID of the job.
         */
        public JobArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the job.
         */
        public JobArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Name of the job.
         */
        public JobArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the job.
         */
        public JobArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>jobs</code>. The required ones are always parameters of the method.
     */
    public static class JobsArgs extends CgFieldBuilder<JobsArgs> {

        public JobsArgs $_addAllArgs() {
            $_arg("jobKind");
            $_arg("retried");
            $_arg("securityReportTypes");
            $_arg("statuses");
            $_arg("whenExecuted");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter jobs by kind.
         */
        public JobsArgs jobKind() {
            return $_arg("jobKind");
        }

        /**
         * Filter jobs by kind.
         */
        public JobsArgs jobKind(Consumer<CgArgBuilder> options) {
            return $_arg("jobKind", options);
        }

        /**
         * Filter jobs by retry-status.
         */
        public JobsArgs retried() {
            return $_arg("retried");
        }

        /**
         * Filter jobs by retry-status.
         */
        public JobsArgs retried(Consumer<CgArgBuilder> options) {
            return $_arg("retried", options);
        }

        /**
         * Filter jobs by the type of security report they produce.
         */
        public JobsArgs securityReportTypes() {
            return $_arg("securityReportTypes");
        }

        /**
         * Filter jobs by the type of security report they produce.
         */
        public JobsArgs securityReportTypes(Consumer<CgArgBuilder> options) {
            return $_arg("securityReportTypes", options);
        }

        /**
         * Filter jobs by status.
         */
        public JobsArgs statuses() {
            return $_arg("statuses");
        }

        /**
         * Filter jobs by status.
         */
        public JobsArgs statuses(Consumer<CgArgBuilder> options) {
            return $_arg("statuses", options);
        }

        /**
         * Filter jobs by when they are executed.
         */
        public JobsArgs whenExecuted() {
            return $_arg("whenExecuted");
        }

        /**
         * Filter jobs by when they are executed.
         */
        public JobsArgs whenExecuted(Consumer<CgArgBuilder> options) {
            return $_arg("whenExecuted", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public JobsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public JobsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public JobsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public JobsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public JobsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public JobsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public JobsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public JobsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>manualVariables</code>. The required ones are always parameters of the method.
     */
    public static class ManualVariablesArgs extends CgFieldBuilder<ManualVariablesArgs> {

        public ManualVariablesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ManualVariablesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ManualVariablesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ManualVariablesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ManualVariablesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ManualVariablesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ManualVariablesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ManualVariablesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ManualVariablesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityReportFinding</code>. The required ones are always parameters of the method.
     */
    public static class SecurityReportFindingArgs extends CgFieldBuilder<SecurityReportFindingArgs> {

        public SecurityReportFindingArgs $_addAllArgs() {
            $_arg("uuid");
            return this;
        }

        /**
         * UUID of the security report finding.
         */
        public SecurityReportFindingArgs uuid() {
            return $_arg("uuid");
        }

        /**
         * UUID of the security report finding.
         */
        public SecurityReportFindingArgs uuid(Consumer<CgArgBuilder> options) {
            return $_arg("uuid", options);
        }
    }

    /**
     * Arguments of <code>securityReportFindings</code>. The required ones are always parameters of the method.
     */
    public static class SecurityReportFindingsArgs extends CgFieldBuilder<SecurityReportFindingsArgs> {

        public SecurityReportFindingsArgs $_addAllArgs() {
            $_arg("reportType");
            $_arg("severity");
            $_arg("scanner");
            $_arg("state");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter vulnerability findings by report type.
         */
        public SecurityReportFindingsArgs reportType() {
            return $_arg("reportType");
        }

        /**
         * Filter vulnerability findings by report type.
         */
        public SecurityReportFindingsArgs reportType(Consumer<CgArgBuilder> options) {
            return $_arg("reportType", options);
        }

        /**
         * Filter vulnerability findings by severity.
         */
        public SecurityReportFindingsArgs severity() {
            return $_arg("severity");
        }

        /**
         * Filter vulnerability findings by severity.
         */
        public SecurityReportFindingsArgs severity(Consumer<CgArgBuilder> options) {
            return $_arg("severity", options);
        }

        /**
         * Filter vulnerability findings by Scanner.externalId.
         */
        public SecurityReportFindingsArgs scanner() {
            return $_arg("scanner");
        }

        /**
         * Filter vulnerability findings by Scanner.externalId.
         */
        public SecurityReportFindingsArgs scanner(Consumer<CgArgBuilder> options) {
            return $_arg("scanner", options);
        }

        /**
         * Filter vulnerability findings by state.
         */
        public SecurityReportFindingsArgs state() {
            return $_arg("state");
        }

        /**
         * Filter vulnerability findings by state.
         */
        public SecurityReportFindingsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * List vulnerability findings by sort order.
         */
        public SecurityReportFindingsArgs sort() {
            return $_arg("sort");
        }

        /**
         * List vulnerability findings by sort order.
         */
        public SecurityReportFindingsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityReportFindingsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityReportFindingsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityReportFindingsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityReportFindingsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityReportFindingsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityReportFindingsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityReportFindingsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityReportFindingsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>sha</code>. The required ones are always parameters of the method.
     */
    public static class ShaArgs extends CgFieldBuilder<ShaArgs> {

        public ShaArgs $_addAllArgs() {
            $_arg("format");
            return this;
        }

        /**
         * Format of the SHA.
         */
        public ShaArgs format() {
            return $_arg("format");
        }

        /**
         * Format of the SHA.
         */
        public ShaArgs format(Consumer<CgArgBuilder> options) {
            return $_arg("format", options);
        }
    }

    /**
     * Arguments of <code>stages</code>. The required ones are always parameters of the method.
     */
    public static class StagesArgs extends CgFieldBuilder<StagesArgs> {

        public StagesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public StagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public StagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public StagesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public StagesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public StagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public StagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public StagesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public StagesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>testSuite</code>. The required ones are always parameters of the method.
     */
    public static class TestSuiteArgs extends CgFieldBuilder<TestSuiteArgs> {

        public TestSuiteArgs $_addAllArgs() {
            $_arg("buildIds");
            return this;
        }

        /**
         * IDs of the builds used to run the test suite.
         */
        public TestSuiteArgs buildIds() {
            return $_arg("buildIds");
        }

        /**
         * IDs of the builds used to run the test suite.
         */
        public TestSuiteArgs buildIds(Consumer<CgArgBuilder> options) {
            return $_arg("buildIds", options);
        }
    }

    /**
     * Arguments of <code>warningMessages</code>. The required ones are always parameters of the method.
     */
    public static class WarningMessagesArgs extends CgFieldBuilder<WarningMessagesArgs> {

        public WarningMessagesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WarningMessagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WarningMessagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WarningMessagesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WarningMessagesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WarningMessagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WarningMessagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WarningMessagesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WarningMessagesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

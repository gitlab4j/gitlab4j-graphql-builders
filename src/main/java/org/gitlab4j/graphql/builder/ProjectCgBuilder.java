package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ProjectCgBuilder extends CgTypeBuilder<ProjectCgBuilder> {

    public ProjectCgBuilder() {
        super("Project");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectCgBuilder $_addAllFields() {
        $_field("actualRepositorySizeLimit");
        $_field("adminEditPath");
        $_field("adminShowPath");
        $_field("allowMergeOnSkippedPipeline");
        $_field("allowsMultipleMergeRequestAssignees");
        $_field("allowsMultipleMergeRequestReviewers");
        $_field("archived");
        $_field("autocloseReferencedIssues");
        $_field("avatarUrl");
        $_field("ciConfigPathOrDefault");
        $_field("containerRegistryEnabled");
        $_field("containerRepositoriesCount");
        $_field("containerScanningForRegistryEnabled");
        $_field("createdAt");
        $_field("description");
        $_field("descriptionHtml");
        $_field("editPath");
        $_field("forksCount");
        $_field("fullPath");
        $_field("hasJiraVulnerabilityIssueCreationEnabled");
        $_field("httpUrlToRepo");
        $_field("id");
        $_field("importStatus");
        $_field("isForked");
        $_field("issuesEnabled");
        $_field("jiraImportStatus");
        $_field("jobsEnabled");
        $_field("lastActivityAt");
        $_field("lfsEnabled");
        $_field("mergeCommitTemplate");
        $_field("mergeRequestTitleRegex");
        $_field("mergeRequestTitleRegexDescription");
        $_field("mergeRequestsDefaultTargetSelf");
        $_field("mergeRequestsDisableCommittersApproval");
        $_field("mergeRequestsEnabled");
        $_field("mergeRequestsFfOnlyEnabled");
        $_field("name");
        $_field("nameWithNamespace");
        $_field("onlyAllowMergeIfAllDiscussionsAreResolved");
        $_field("onlyAllowMergeIfAllStatusChecksPassed");
        $_field("onlyAllowMergeIfPipelineSucceeds");
        $_field("openIssuesCount");
        $_field("openMergeRequestsCount");
        $_field("pagesForceHttps");
        $_field("pagesUseUniqueDomain");
        $_field("path");
        $_field("preReceiveSecretDetectionEnabled");
        $_field("preventMergeWithoutJiraIssueEnabled");
        $_field("printingMergeRequestLinkEnabled");
        $_field("publicJobs");
        $_field("removeSourceBranchAfterMerge");
        $_field("repositorySizeExcess");
        $_field("requestAccessEnabled");
        $_field("secretPushProtectionEnabled");
        $_field("securityConfigurationPath");
        $_field("securityDashboardPath");
        $_field("serviceDeskAddress");
        $_field("serviceDeskEnabled");
        $_field("sharedRunnersEnabled");
        $_field("snippetsEnabled");
        $_field("squashCommitTemplate");
        $_field("squashReadOnly");
        $_field("sshUrlToRepo");
        $_field("starCount");
        $_field("suggestionCommitMessage");
        $_field("topics");
        $_field("updatedAt");
        $_field("visibility");
        $_field("webPath");
        $_field("webUrl");
        $_field("wikiEnabled");
        return this;
    }

    /**
     * Size limit for the repository in bytes.
     */
    public ProjectCgBuilder actualRepositorySizeLimit() {
        return $_field("actualRepositorySizeLimit");
    }

    /**
     * Size limit for the repository in bytes.
     */
    public ProjectCgBuilder actualRepositorySizeLimit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actualRepositorySizeLimit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Admin path for editing project. Only available to admins.
     */
    public ProjectCgBuilder adminEditPath() {
        return $_field("adminEditPath");
    }

    /**
     * Admin path for editing project. Only available to admins.
     */
    public ProjectCgBuilder adminEditPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminEditPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Admin path of the project. Only available to admins.
     */
    public ProjectCgBuilder adminShowPath() {
        return $_field("adminShowPath");
    }

    /**
     * Admin path of the project. Only available to admins.
     */
    public ProjectCgBuilder adminShowPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminShowPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Agent configurations defined by the project
     */
    public ProjectCgBuilder agentConfigurations(Consumer<AgentConfigurationConnectionCgBuilder> selection) {
        return $_field("agentConfigurations", new AgentConfigurationConnectionCgBuilder(), selection);
    }

    /**
     * Agent configurations defined by the project
     */
    public ProjectCgBuilder agentConfigurations(AgentConfigurationConnectionCgBuilder selection) {
        return $_field("agentConfigurations", selection);
    }

    /**
     * Agent configurations defined by the project
     */
    public ProjectCgBuilder agentConfigurations(Consumer<AgentConfigurationConnectionCgBuilder> selection, Consumer<AgentConfigurationsArgs> options) {
        return $_field("agentConfigurations", new AgentConfigurationConnectionCgBuilder(), selection, new AgentConfigurationsArgs(), options);
    }

    /**
     * Agent configurations defined by the project
     */
    public ProjectCgBuilder agentConfigurations(AgentConfigurationConnectionCgBuilder selection, Consumer<AgentConfigurationsArgs> options) {
        return $_field("agentConfigurations", selection, new AgentConfigurationsArgs(), options);
    }

    /**
     * AI Catalog item of the project. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder aiCatalogItem(Consumer<AiCatalogItemCgBuilder> selection) {
        return $_field("aiCatalogItem", new AiCatalogItemCgBuilder(), selection);
    }

    /**
     * AI Catalog item of the project. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder aiCatalogItem(AiCatalogItemCgBuilder selection) {
        return $_field("aiCatalogItem", selection);
    }

    /**
     * AI Catalog item of the project. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder aiCatalogItem(Consumer<AiCatalogItemCgBuilder> selection, Consumer<AiCatalogItemArgs> options) {
        return $_field("aiCatalogItem", new AiCatalogItemCgBuilder(), selection, new AiCatalogItemArgs(), options);
    }

    /**
     * AI Catalog item of the project. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder aiCatalogItem(AiCatalogItemCgBuilder selection, Consumer<AiCatalogItemArgs> options) {
        return $_field("aiCatalogItem", selection, new AiCatalogItemArgs(), options);
    }

    /**
     * AI Catalog item configuration for the given item in the project. Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectCgBuilder aiCatalogItemConsumerForItem(Consumer<AiCatalogItemConsumerCgBuilder> selection) {
        return $_field("aiCatalogItemConsumerForItem", new AiCatalogItemConsumerCgBuilder(), selection);
    }

    /**
     * AI Catalog item configuration for the given item in the project. Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectCgBuilder aiCatalogItemConsumerForItem(AiCatalogItemConsumerCgBuilder selection) {
        return $_field("aiCatalogItemConsumerForItem", selection);
    }

    /**
     * AI Catalog item configuration for the given item in the project. Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectCgBuilder aiCatalogItemConsumerForItem(Consumer<AiCatalogItemConsumerCgBuilder> selection, Consumer<AiCatalogItemConsumerForItemArgs> options) {
        return $_field("aiCatalogItemConsumerForItem", new AiCatalogItemConsumerCgBuilder(), selection, new AiCatalogItemConsumerForItemArgs(), options);
    }

    /**
     * AI Catalog item configuration for the given item in the project. Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectCgBuilder aiCatalogItemConsumerForItem(AiCatalogItemConsumerCgBuilder selection, Consumer<AiCatalogItemConsumerForItemArgs> options) {
        return $_field("aiCatalogItemConsumerForItem", selection, new AiCatalogItemConsumerForItemArgs(), options);
    }

    /**
     * AI Catalog items of the project. This field can be resolved for only one project in any single request. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectCgBuilder aiCatalogItems(Consumer<AiCatalogItemConnectionCgBuilder> selection) {
        return $_field("aiCatalogItems", new AiCatalogItemConnectionCgBuilder(), selection);
    }

    /**
     * AI Catalog items of the project. This field can be resolved for only one project in any single request. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectCgBuilder aiCatalogItems(AiCatalogItemConnectionCgBuilder selection) {
        return $_field("aiCatalogItems", selection);
    }

    /**
     * AI Catalog items of the project. This field can be resolved for only one project in any single request. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectCgBuilder aiCatalogItems(Consumer<AiCatalogItemConnectionCgBuilder> selection, Consumer<AiCatalogItemsArgs> options) {
        return $_field("aiCatalogItems", new AiCatalogItemConnectionCgBuilder(), selection, new AiCatalogItemsArgs(), options);
    }

    /**
     * AI Catalog items of the project. This field can be resolved for only one project in any single request. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectCgBuilder aiCatalogItems(AiCatalogItemConnectionCgBuilder selection, Consumer<AiCatalogItemsArgs> options) {
        return $_field("aiCatalogItems", selection, new AiCatalogItemsArgs(), options);
    }

    /**
     * AI flow triggers of the project. This field can only be resolved for one project per request. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectCgBuilder aiFlowTriggers(Consumer<AiFlowTriggerTypeConnectionCgBuilder> selection) {
        return $_field("aiFlowTriggers", new AiFlowTriggerTypeConnectionCgBuilder(), selection);
    }

    /**
     * AI flow triggers of the project. This field can only be resolved for one project per request. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectCgBuilder aiFlowTriggers(AiFlowTriggerTypeConnectionCgBuilder selection) {
        return $_field("aiFlowTriggers", selection);
    }

    /**
     * AI flow triggers of the project. This field can only be resolved for one project per request. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectCgBuilder aiFlowTriggers(Consumer<AiFlowTriggerTypeConnectionCgBuilder> selection, Consumer<AiFlowTriggersArgs> options) {
        return $_field("aiFlowTriggers", new AiFlowTriggerTypeConnectionCgBuilder(), selection, new AiFlowTriggersArgs(), options);
    }

    /**
     * AI flow triggers of the project. This field can only be resolved for one project per request. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectCgBuilder aiFlowTriggers(AiFlowTriggerTypeConnectionCgBuilder selection, Consumer<AiFlowTriggersArgs> options) {
        return $_field("aiFlowTriggers", selection, new AiFlowTriggersArgs(), options);
    }

    /**
     * Aggregated AI governance dashboard metrics. Returns null when the `ai_governance_dashboard` feature flag is disabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder aiGovernanceMetrics(Consumer<AiGovernanceMetricsCgBuilder> selection) {
        return $_field("aiGovernanceMetrics", new AiGovernanceMetricsCgBuilder(), selection);
    }

    /**
     * Aggregated AI governance dashboard metrics. Returns null when the `ai_governance_dashboard` feature flag is disabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder aiGovernanceMetrics(AiGovernanceMetricsCgBuilder selection) {
        return $_field("aiGovernanceMetrics", selection);
    }

    /**
     * Aggregated AI governance dashboard metrics. Returns null when the `ai_governance_dashboard` feature flag is disabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder aiGovernanceMetrics(Consumer<AiGovernanceMetricsCgBuilder> selection, Consumer<AiGovernanceMetricsArgs> options) {
        return $_field("aiGovernanceMetrics", new AiGovernanceMetricsCgBuilder(), selection, new AiGovernanceMetricsArgs(), options);
    }

    /**
     * Aggregated AI governance dashboard metrics. Returns null when the `ai_governance_dashboard` feature flag is disabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder aiGovernanceMetrics(AiGovernanceMetricsCgBuilder selection, Consumer<AiGovernanceMetricsArgs> options) {
        return $_field("aiGovernanceMetrics", selection, new AiGovernanceMetricsArgs(), options);
    }

    /**
     * AI sessions for the project, from GitLab Duo and external agents. Returns no sessions when the `ai_governance_sessions_api` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder aiGovernanceSessions(Consumer<AiGovernanceSessionConnectionCgBuilder> selection) {
        return $_field("aiGovernanceSessions", new AiGovernanceSessionConnectionCgBuilder(), selection);
    }

    /**
     * AI sessions for the project, from GitLab Duo and external agents. Returns no sessions when the `ai_governance_sessions_api` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder aiGovernanceSessions(AiGovernanceSessionConnectionCgBuilder selection) {
        return $_field("aiGovernanceSessions", selection);
    }

    /**
     * AI sessions for the project, from GitLab Duo and external agents. Returns no sessions when the `ai_governance_sessions_api` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder aiGovernanceSessions(Consumer<AiGovernanceSessionConnectionCgBuilder> selection, Consumer<AiGovernanceSessionsArgs> options) {
        return $_field("aiGovernanceSessions", new AiGovernanceSessionConnectionCgBuilder(), selection, new AiGovernanceSessionsArgs(), options);
    }

    /**
     * AI sessions for the project, from GitLab Duo and external agents. Returns no sessions when the `ai_governance_sessions_api` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder aiGovernanceSessions(AiGovernanceSessionConnectionCgBuilder selection, Consumer<AiGovernanceSessionsArgs> options) {
        return $_field("aiGovernanceSessions", selection, new AiGovernanceSessionsArgs(), options);
    }

    /**
     * Top tools invoked by AI agents, with invocation counts. Returns null when the `ai_governance_dashboard` or `ai_governance_tool_calls` feature flag is disabled or when ClickHouse is not enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder aiGovernanceToolCalls(Consumer<AiGovernanceToolCallsReportCgBuilder> selection) {
        return $_field("aiGovernanceToolCalls", new AiGovernanceToolCallsReportCgBuilder(), selection);
    }

    /**
     * Top tools invoked by AI agents, with invocation counts. Returns null when the `ai_governance_dashboard` or `ai_governance_tool_calls` feature flag is disabled or when ClickHouse is not enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder aiGovernanceToolCalls(AiGovernanceToolCallsReportCgBuilder selection) {
        return $_field("aiGovernanceToolCalls", selection);
    }

    /**
     * Top tools invoked by AI agents, with invocation counts. Returns null when the `ai_governance_dashboard` or `ai_governance_tool_calls` feature flag is disabled or when ClickHouse is not enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder aiGovernanceToolCalls(Consumer<AiGovernanceToolCallsReportCgBuilder> selection, Consumer<AiGovernanceToolCallsArgs> options) {
        return $_field("aiGovernanceToolCalls", new AiGovernanceToolCallsReportCgBuilder(), selection, new AiGovernanceToolCallsArgs(), options);
    }

    /**
     * Top tools invoked by AI agents, with invocation counts. Returns null when the `ai_governance_dashboard` or `ai_governance_tool_calls` feature flag is disabled or when ClickHouse is not enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder aiGovernanceToolCalls(AiGovernanceToolCallsReportCgBuilder selection, Consumer<AiGovernanceToolCallsArgs> options) {
        return $_field("aiGovernanceToolCalls", selection, new AiGovernanceToolCallsArgs(), options);
    }

    /**
     * AI-related metrics. Introduced in GitLab 16.11: Status: Experiment.
     */
    public ProjectCgBuilder aiMetrics(Consumer<AiMetricsCgBuilder> selection) {
        return $_field("aiMetrics", new AiMetricsCgBuilder(), selection);
    }

    /**
     * AI-related metrics. Introduced in GitLab 16.11: Status: Experiment.
     */
    public ProjectCgBuilder aiMetrics(AiMetricsCgBuilder selection) {
        return $_field("aiMetrics", selection);
    }

    /**
     * AI-related metrics. Introduced in GitLab 16.11: Status: Experiment.
     */
    public ProjectCgBuilder aiMetrics(Consumer<AiMetricsCgBuilder> selection, Consumer<AiMetricsArgs> options) {
        return $_field("aiMetrics", new AiMetricsCgBuilder(), selection, new AiMetricsArgs(), options);
    }

    /**
     * AI-related metrics. Introduced in GitLab 16.11: Status: Experiment.
     */
    public ProjectCgBuilder aiMetrics(AiMetricsCgBuilder selection, Consumer<AiMetricsArgs> options) {
        return $_field("aiMetrics", selection, new AiMetricsArgs(), options);
    }

    /**
     * AI-related data. Introduced in GitLab 17.5: Status: Experiment.
     */
    public ProjectCgBuilder aiUsageData(Consumer<AiUsageDataCgBuilder> selection) {
        return $_field("aiUsageData", new AiUsageDataCgBuilder(), selection);
    }

    /**
     * AI-related data. Introduced in GitLab 17.5: Status: Experiment.
     */
    public ProjectCgBuilder aiUsageData(AiUsageDataCgBuilder selection) {
        return $_field("aiUsageData", selection);
    }

    /**
     * AI-related data. Introduced in GitLab 17.5: Status: Experiment.
     */
    public ProjectCgBuilder aiUsageData(Consumer<AiUsageDataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiUsageData", new AiUsageDataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI-related data. Introduced in GitLab 17.5: Status: Experiment.
     */
    public ProjectCgBuilder aiUsageData(AiUsageDataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiUsageData", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI-related user metrics. Introduced in GitLab 17.5: Status: Experiment.
     */
    public ProjectCgBuilder aiUserMetrics(Consumer<AiUserMetricsConnectionCgBuilder> selection) {
        return $_field("aiUserMetrics", new AiUserMetricsConnectionCgBuilder(), selection);
    }

    /**
     * AI-related user metrics. Introduced in GitLab 17.5: Status: Experiment.
     */
    public ProjectCgBuilder aiUserMetrics(AiUserMetricsConnectionCgBuilder selection) {
        return $_field("aiUserMetrics", selection);
    }

    /**
     * AI-related user metrics. Introduced in GitLab 17.5: Status: Experiment.
     */
    public ProjectCgBuilder aiUserMetrics(Consumer<AiUserMetricsConnectionCgBuilder> selection, Consumer<AiUserMetricsArgs> options) {
        return $_field("aiUserMetrics", new AiUserMetricsConnectionCgBuilder(), selection, new AiUserMetricsArgs(), options);
    }

    /**
     * AI-related user metrics. Introduced in GitLab 17.5: Status: Experiment.
     */
    public ProjectCgBuilder aiUserMetrics(AiUserMetricsConnectionCgBuilder selection, Consumer<AiUserMetricsArgs> options) {
        return $_field("aiUserMetrics", selection, new AiUserMetricsArgs(), options);
    }

    /**
     * X-ray reports of the project. Introduced in GitLab 17.8: Status: Experiment.
     */
    public ProjectCgBuilder aiXrayReports(Consumer<AiXrayReportConnectionCgBuilder> selection) {
        return $_field("aiXrayReports", new AiXrayReportConnectionCgBuilder(), selection);
    }

    /**
     * X-ray reports of the project. Introduced in GitLab 17.8: Status: Experiment.
     */
    public ProjectCgBuilder aiXrayReports(AiXrayReportConnectionCgBuilder selection) {
        return $_field("aiXrayReports", selection);
    }

    /**
     * X-ray reports of the project. Introduced in GitLab 17.8: Status: Experiment.
     */
    public ProjectCgBuilder aiXrayReports(Consumer<AiXrayReportConnectionCgBuilder> selection, Consumer<AiXrayReportsArgs> options) {
        return $_field("aiXrayReports", new AiXrayReportConnectionCgBuilder(), selection, new AiXrayReportsArgs(), options);
    }

    /**
     * X-ray reports of the project. Introduced in GitLab 17.8: Status: Experiment.
     */
    public ProjectCgBuilder aiXrayReports(AiXrayReportConnectionCgBuilder selection, Consumer<AiXrayReportsArgs> options) {
        return $_field("aiXrayReports", selection, new AiXrayReportsArgs(), options);
    }

    /**
     * A single Alert Management alert of the project.
     */
    public ProjectCgBuilder alertManagementAlert(Consumer<AlertManagementAlertCgBuilder> selection) {
        return $_field("alertManagementAlert", new AlertManagementAlertCgBuilder(), selection);
    }

    /**
     * A single Alert Management alert of the project.
     */
    public ProjectCgBuilder alertManagementAlert(AlertManagementAlertCgBuilder selection) {
        return $_field("alertManagementAlert", selection);
    }

    /**
     * A single Alert Management alert of the project.
     */
    public ProjectCgBuilder alertManagementAlert(Consumer<AlertManagementAlertCgBuilder> selection, Consumer<AlertManagementAlertArgs> options) {
        return $_field("alertManagementAlert", new AlertManagementAlertCgBuilder(), selection, new AlertManagementAlertArgs(), options);
    }

    /**
     * A single Alert Management alert of the project.
     */
    public ProjectCgBuilder alertManagementAlert(AlertManagementAlertCgBuilder selection, Consumer<AlertManagementAlertArgs> options) {
        return $_field("alertManagementAlert", selection, new AlertManagementAlertArgs(), options);
    }

    /**
     * Counts of alerts by status for the project.
     */
    public ProjectCgBuilder alertManagementAlertStatusCounts(Consumer<AlertManagementAlertStatusCountsTypeCgBuilder> selection) {
        return $_field("alertManagementAlertStatusCounts", new AlertManagementAlertStatusCountsTypeCgBuilder(), selection);
    }

    /**
     * Counts of alerts by status for the project.
     */
    public ProjectCgBuilder alertManagementAlertStatusCounts(AlertManagementAlertStatusCountsTypeCgBuilder selection) {
        return $_field("alertManagementAlertStatusCounts", selection);
    }

    /**
     * Counts of alerts by status for the project.
     */
    public ProjectCgBuilder alertManagementAlertStatusCounts(Consumer<AlertManagementAlertStatusCountsTypeCgBuilder> selection, Consumer<AlertManagementAlertStatusCountsArgs> options) {
        return $_field("alertManagementAlertStatusCounts", new AlertManagementAlertStatusCountsTypeCgBuilder(), selection, new AlertManagementAlertStatusCountsArgs(), options);
    }

    /**
     * Counts of alerts by status for the project.
     */
    public ProjectCgBuilder alertManagementAlertStatusCounts(AlertManagementAlertStatusCountsTypeCgBuilder selection, Consumer<AlertManagementAlertStatusCountsArgs> options) {
        return $_field("alertManagementAlertStatusCounts", selection, new AlertManagementAlertStatusCountsArgs(), options);
    }

    /**
     * Alert Management alerts of the project.
     */
    public ProjectCgBuilder alertManagementAlerts(Consumer<AlertManagementAlertConnectionCgBuilder> selection) {
        return $_field("alertManagementAlerts", new AlertManagementAlertConnectionCgBuilder(), selection);
    }

    /**
     * Alert Management alerts of the project.
     */
    public ProjectCgBuilder alertManagementAlerts(AlertManagementAlertConnectionCgBuilder selection) {
        return $_field("alertManagementAlerts", selection);
    }

    /**
     * Alert Management alerts of the project.
     */
    public ProjectCgBuilder alertManagementAlerts(Consumer<AlertManagementAlertConnectionCgBuilder> selection, Consumer<AlertManagementAlertsArgs> options) {
        return $_field("alertManagementAlerts", new AlertManagementAlertConnectionCgBuilder(), selection, new AlertManagementAlertsArgs(), options);
    }

    /**
     * Alert Management alerts of the project.
     */
    public ProjectCgBuilder alertManagementAlerts(AlertManagementAlertConnectionCgBuilder selection, Consumer<AlertManagementAlertsArgs> options) {
        return $_field("alertManagementAlerts", selection, new AlertManagementAlertsArgs(), options);
    }

    /**
     * HTTP Integrations which can receive alerts for the project.
     */
    public ProjectCgBuilder alertManagementHttpIntegrations(Consumer<AlertManagementHttpIntegrationConnectionCgBuilder> selection) {
        return $_field("alertManagementHttpIntegrations", new AlertManagementHttpIntegrationConnectionCgBuilder(), selection);
    }

    /**
     * HTTP Integrations which can receive alerts for the project.
     */
    public ProjectCgBuilder alertManagementHttpIntegrations(AlertManagementHttpIntegrationConnectionCgBuilder selection) {
        return $_field("alertManagementHttpIntegrations", selection);
    }

    /**
     * HTTP Integrations which can receive alerts for the project.
     */
    public ProjectCgBuilder alertManagementHttpIntegrations(Consumer<AlertManagementHttpIntegrationConnectionCgBuilder> selection, Consumer<AlertManagementHttpIntegrationsArgs> options) {
        return $_field("alertManagementHttpIntegrations", new AlertManagementHttpIntegrationConnectionCgBuilder(), selection, new AlertManagementHttpIntegrationsArgs(), options);
    }

    /**
     * HTTP Integrations which can receive alerts for the project.
     */
    public ProjectCgBuilder alertManagementHttpIntegrations(AlertManagementHttpIntegrationConnectionCgBuilder selection, Consumer<AlertManagementHttpIntegrationsArgs> options) {
        return $_field("alertManagementHttpIntegrations", selection, new AlertManagementHttpIntegrationsArgs(), options);
    }

    /**
     * Integrations which can receive alerts for the project. Deprecated in GitLab 18.2: Use `alertManagementHttpIntegrations`.
     *
     * @deprecated Use `alertManagementHttpIntegrations`. Deprecated in GitLab 18.2.
     */
    @Deprecated
    public ProjectCgBuilder alertManagementIntegrations(Consumer<AlertManagementIntegrationConnectionCgBuilder> selection) {
        return $_field("alertManagementIntegrations", new AlertManagementIntegrationConnectionCgBuilder(), selection);
    }

    /**
     * Integrations which can receive alerts for the project. Deprecated in GitLab 18.2: Use `alertManagementHttpIntegrations`.
     *
     * @deprecated Use `alertManagementHttpIntegrations`. Deprecated in GitLab 18.2.
     */
    @Deprecated
    public ProjectCgBuilder alertManagementIntegrations(AlertManagementIntegrationConnectionCgBuilder selection) {
        return $_field("alertManagementIntegrations", selection);
    }

    /**
     * Integrations which can receive alerts for the project. Deprecated in GitLab 18.2: Use `alertManagementHttpIntegrations`.
     *
     * @deprecated Use `alertManagementHttpIntegrations`. Deprecated in GitLab 18.2.
     */
    @Deprecated
    public ProjectCgBuilder alertManagementIntegrations(Consumer<AlertManagementIntegrationConnectionCgBuilder> selection, Consumer<AlertManagementIntegrationsArgs> options) {
        return $_field("alertManagementIntegrations", new AlertManagementIntegrationConnectionCgBuilder(), selection, new AlertManagementIntegrationsArgs(), options);
    }

    /**
     * Integrations which can receive alerts for the project. Deprecated in GitLab 18.2: Use `alertManagementHttpIntegrations`.
     *
     * @deprecated Use `alertManagementHttpIntegrations`. Deprecated in GitLab 18.2.
     */
    @Deprecated
    public ProjectCgBuilder alertManagementIntegrations(AlertManagementIntegrationConnectionCgBuilder selection, Consumer<AlertManagementIntegrationsArgs> options) {
        return $_field("alertManagementIntegrations", selection, new AlertManagementIntegrationsArgs(), options);
    }

    /**
     * Extract alert fields from payload for custom mapping.
     */
    public ProjectCgBuilder alertManagementPayloadFields(Consumer<AlertManagementPayloadAlertFieldCgBuilder> selection) {
        return $_field("alertManagementPayloadFields", new AlertManagementPayloadAlertFieldCgBuilder(), selection);
    }

    /**
     * Extract alert fields from payload for custom mapping.
     */
    public ProjectCgBuilder alertManagementPayloadFields(AlertManagementPayloadAlertFieldCgBuilder selection) {
        return $_field("alertManagementPayloadFields", selection);
    }

    /**
     * Extract alert fields from payload for custom mapping.
     */
    public ProjectCgBuilder alertManagementPayloadFields(Consumer<AlertManagementPayloadAlertFieldCgBuilder> selection, Consumer<AlertManagementPayloadFieldsArgs> options) {
        return $_field("alertManagementPayloadFields", new AlertManagementPayloadAlertFieldCgBuilder(), selection, new AlertManagementPayloadFieldsArgs(), options);
    }

    /**
     * Extract alert fields from payload for custom mapping.
     */
    public ProjectCgBuilder alertManagementPayloadFields(AlertManagementPayloadAlertFieldCgBuilder selection, Consumer<AlertManagementPayloadFieldsArgs> options) {
        return $_field("alertManagementPayloadFields", selection, new AlertManagementPayloadFieldsArgs(), options);
    }

    /**
     * If `only_allow_merge_if_pipeline_succeeds` is true, indicates if merge requests of the project can also be merged with skipped jobs.
     */
    public ProjectCgBuilder allowMergeOnSkippedPipeline() {
        return $_field("allowMergeOnSkippedPipeline");
    }

    /**
     * If `only_allow_merge_if_pipeline_succeeds` is true, indicates if merge requests of the project can also be merged with skipped jobs.
     */
    public ProjectCgBuilder allowMergeOnSkippedPipeline(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowMergeOnSkippedPipeline", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project allows assigning multiple users to a merge request.
     */
    public ProjectCgBuilder allowsMultipleMergeRequestAssignees() {
        return $_field("allowsMultipleMergeRequestAssignees");
    }

    /**
     * Project allows assigning multiple users to a merge request.
     */
    public ProjectCgBuilder allowsMultipleMergeRequestAssignees(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowsMultipleMergeRequestAssignees", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project allows assigning multiple reviewers to a merge request.
     */
    public ProjectCgBuilder allowsMultipleMergeRequestReviewers() {
        return $_field("allowsMultipleMergeRequestReviewers");
    }

    /**
     * Project allows assigning multiple reviewers to a merge request.
     */
    public ProjectCgBuilder allowsMultipleMergeRequestReviewers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowsMultipleMergeRequestReviewers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project analytics aggregation endpoints. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder analytics(Consumer<AnalyticsCgBuilder> selection) {
        return $_field("analytics", new AnalyticsCgBuilder(), selection);
    }

    /**
     * Project analytics aggregation endpoints. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder analytics(AnalyticsCgBuilder selection) {
        return $_field("analytics", selection);
    }

    /**
     * Project analytics aggregation endpoints. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder analytics(Consumer<AnalyticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analytics", new AnalyticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project analytics aggregation endpoints. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder analytics(AnalyticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analytics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status for all analyzers in the project.
     */
    public ProjectCgBuilder analyzerStatuses(Consumer<AnalyzerProjectStatusTypeCgBuilder> selection) {
        return $_field("analyzerStatuses", new AnalyzerProjectStatusTypeCgBuilder(), selection);
    }

    /**
     * Status for all analyzers in the project.
     */
    public ProjectCgBuilder analyzerStatuses(AnalyzerProjectStatusTypeCgBuilder selection) {
        return $_field("analyzerStatuses", selection);
    }

    /**
     * Status for all analyzers in the project.
     */
    public ProjectCgBuilder analyzerStatuses(Consumer<AnalyzerProjectStatusTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analyzerStatuses", new AnalyzerProjectStatusTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status for all analyzers in the project.
     */
    public ProjectCgBuilder analyzerStatuses(AnalyzerProjectStatusTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analyzerStatuses", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * API fuzzing configuration for the project.
     */
    public ProjectCgBuilder apiFuzzingCiConfiguration(Consumer<ApiFuzzingCiConfigurationCgBuilder> selection) {
        return $_field("apiFuzzingCiConfiguration", new ApiFuzzingCiConfigurationCgBuilder(), selection);
    }

    /**
     * API fuzzing configuration for the project.
     */
    public ProjectCgBuilder apiFuzzingCiConfiguration(ApiFuzzingCiConfigurationCgBuilder selection) {
        return $_field("apiFuzzingCiConfiguration", selection);
    }

    /**
     * API fuzzing configuration for the project.
     */
    public ProjectCgBuilder apiFuzzingCiConfiguration(Consumer<ApiFuzzingCiConfigurationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("apiFuzzingCiConfiguration", new ApiFuzzingCiConfigurationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * API fuzzing configuration for the project.
     */
    public ProjectCgBuilder apiFuzzingCiConfiguration(ApiFuzzingCiConfigurationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("apiFuzzingCiConfiguration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approval Policies of the project
     */
    public ProjectCgBuilder approvalPolicies(Consumer<ApprovalPolicyConnectionCgBuilder> selection) {
        return $_field("approvalPolicies", new ApprovalPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Approval Policies of the project
     */
    public ProjectCgBuilder approvalPolicies(ApprovalPolicyConnectionCgBuilder selection) {
        return $_field("approvalPolicies", selection);
    }

    /**
     * Approval Policies of the project
     */
    public ProjectCgBuilder approvalPolicies(Consumer<ApprovalPolicyConnectionCgBuilder> selection, Consumer<ApprovalPoliciesArgs> options) {
        return $_field("approvalPolicies", new ApprovalPolicyConnectionCgBuilder(), selection, new ApprovalPoliciesArgs(), options);
    }

    /**
     * Approval Policies of the project
     */
    public ProjectCgBuilder approvalPolicies(ApprovalPolicyConnectionCgBuilder selection, Consumer<ApprovalPoliciesArgs> options) {
        return $_field("approvalPolicies", selection, new ApprovalPoliciesArgs(), options);
    }

    /**
     * Indicates if the project or any ancestor is archived.
     */
    public ProjectCgBuilder archived() {
        return $_field("archived");
    }

    /**
     * Indicates if the project or any ancestor is archived.
     */
    public ProjectCgBuilder archived(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("archived", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ASCP business components in the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder ascpComponents(Consumer<AscpComponentConnectionCgBuilder> selection) {
        return $_field("ascpComponents", new AscpComponentConnectionCgBuilder(), selection);
    }

    /**
     * ASCP business components in the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder ascpComponents(AscpComponentConnectionCgBuilder selection) {
        return $_field("ascpComponents", selection);
    }

    /**
     * ASCP business components in the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder ascpComponents(Consumer<AscpComponentConnectionCgBuilder> selection, Consumer<AscpComponentsArgs> options) {
        return $_field("ascpComponents", new AscpComponentConnectionCgBuilder(), selection, new AscpComponentsArgs(), options);
    }

    /**
     * ASCP business components in the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder ascpComponents(AscpComponentConnectionCgBuilder selection, Consumer<AscpComponentsArgs> options) {
        return $_field("ascpComponents", selection, new AscpComponentsArgs(), options);
    }

    /**
     * ASCP security scans for this project. Introduced in GitLab 18.10: Status: Experiment.
     */
    public ProjectCgBuilder ascpScans(Consumer<AscpScanConnectionCgBuilder> selection) {
        return $_field("ascpScans", new AscpScanConnectionCgBuilder(), selection);
    }

    /**
     * ASCP security scans for this project. Introduced in GitLab 18.10: Status: Experiment.
     */
    public ProjectCgBuilder ascpScans(AscpScanConnectionCgBuilder selection) {
        return $_field("ascpScans", selection);
    }

    /**
     * ASCP security scans for this project. Introduced in GitLab 18.10: Status: Experiment.
     */
    public ProjectCgBuilder ascpScans(Consumer<AscpScanConnectionCgBuilder> selection, Consumer<AscpScansArgs> options) {
        return $_field("ascpScans", new AscpScanConnectionCgBuilder(), selection, new AscpScansArgs(), options);
    }

    /**
     * ASCP security scans for this project. Introduced in GitLab 18.10: Status: Experiment.
     */
    public ProjectCgBuilder ascpScans(AscpScanConnectionCgBuilder selection, Consumer<AscpScansArgs> options) {
        return $_field("ascpScans", selection, new AscpScansArgs(), options);
    }

    /**
     * Indicates if issues referenced by merge requests and commits within the default branch are closed automatically.
     */
    public ProjectCgBuilder autocloseReferencedIssues() {
        return $_field("autocloseReferencedIssues");
    }

    /**
     * Indicates if issues referenced by merge requests and commits within the default branch are closed automatically.
     */
    public ProjectCgBuilder autocloseReferencedIssues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autocloseReferencedIssues", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Search users for autocompletion
     */
    public ProjectCgBuilder autocompleteUsers(Consumer<AutocompletedUserCgBuilder> selection) {
        return $_field("autocompleteUsers", new AutocompletedUserCgBuilder(), selection);
    }

    /**
     * Search users for autocompletion
     */
    public ProjectCgBuilder autocompleteUsers(AutocompletedUserCgBuilder selection) {
        return $_field("autocompleteUsers", selection);
    }

    /**
     * Search users for autocompletion
     */
    public ProjectCgBuilder autocompleteUsers(Consumer<AutocompletedUserCgBuilder> selection, Consumer<AutocompleteUsersArgs> options) {
        return $_field("autocompleteUsers", new AutocompletedUserCgBuilder(), selection, new AutocompleteUsersArgs(), options);
    }

    /**
     * Search users for autocompletion
     */
    public ProjectCgBuilder autocompleteUsers(AutocompletedUserCgBuilder selection, Consumer<AutocompleteUsersArgs> options) {
        return $_field("autocompleteUsers", selection, new AutocompleteUsersArgs(), options);
    }

    /**
     * List of available deploy keys
     */
    public ProjectCgBuilder availableDeployKeys(Consumer<AccessLevelDeployKeyConnectionCgBuilder> selection) {
        return $_field("availableDeployKeys", new AccessLevelDeployKeyConnectionCgBuilder(), selection);
    }

    /**
     * List of available deploy keys
     */
    public ProjectCgBuilder availableDeployKeys(AccessLevelDeployKeyConnectionCgBuilder selection) {
        return $_field("availableDeployKeys", selection);
    }

    /**
     * List of available deploy keys
     */
    public ProjectCgBuilder availableDeployKeys(Consumer<AccessLevelDeployKeyConnectionCgBuilder> selection, Consumer<AvailableDeployKeysArgs> options) {
        return $_field("availableDeployKeys", new AccessLevelDeployKeyConnectionCgBuilder(), selection, new AvailableDeployKeysArgs(), options);
    }

    /**
     * List of available deploy keys
     */
    public ProjectCgBuilder availableDeployKeys(AccessLevelDeployKeyConnectionCgBuilder selection, Consumer<AvailableDeployKeysArgs> options) {
        return $_field("availableDeployKeys", selection, new AvailableDeployKeysArgs(), options);
    }

    /**
     * Avatar URL of the project.
     */
    public ProjectCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * Avatar URL of the project.
     */
    public ProjectCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A single board of the project.
     */
    public ProjectCgBuilder board(Consumer<BoardCgBuilder> selection) {
        return $_field("board", new BoardCgBuilder(), selection);
    }

    /**
     * A single board of the project.
     */
    public ProjectCgBuilder board(BoardCgBuilder selection) {
        return $_field("board", selection);
    }

    /**
     * A single board of the project.
     */
    public ProjectCgBuilder board(Consumer<BoardCgBuilder> selection, Consumer<BoardArgs> options) {
        return $_field("board", new BoardCgBuilder(), selection, new BoardArgs(), options);
    }

    /**
     * A single board of the project.
     */
    public ProjectCgBuilder board(BoardCgBuilder selection, Consumer<BoardArgs> options) {
        return $_field("board", selection, new BoardArgs(), options);
    }

    /**
     * Boards of the project.
     */
    public ProjectCgBuilder boards(Consumer<BoardConnectionCgBuilder> selection) {
        return $_field("boards", new BoardConnectionCgBuilder(), selection);
    }

    /**
     * Boards of the project.
     */
    public ProjectCgBuilder boards(BoardConnectionCgBuilder selection) {
        return $_field("boards", selection);
    }

    /**
     * Boards of the project.
     */
    public ProjectCgBuilder boards(Consumer<BoardConnectionCgBuilder> selection, Consumer<BoardsArgs> options) {
        return $_field("boards", new BoardConnectionCgBuilder(), selection, new BoardsArgs(), options);
    }

    /**
     * Boards of the project.
     */
    public ProjectCgBuilder boards(BoardConnectionCgBuilder selection, Consumer<BoardsArgs> options) {
        return $_field("boards", selection, new BoardsArgs(), options);
    }

    /**
     * Branch rules configured for the project.
     */
    public ProjectCgBuilder branchRules(Consumer<BranchRuleConnectionCgBuilder> selection) {
        return $_field("branchRules", new BranchRuleConnectionCgBuilder(), selection);
    }

    /**
     * Branch rules configured for the project.
     */
    public ProjectCgBuilder branchRules(BranchRuleConnectionCgBuilder selection) {
        return $_field("branchRules", selection);
    }

    /**
     * Branch rules configured for the project.
     */
    public ProjectCgBuilder branchRules(Consumer<BranchRuleConnectionCgBuilder> selection, Consumer<BranchRulesArgs> options) {
        return $_field("branchRules", new BranchRuleConnectionCgBuilder(), selection, new BranchRulesArgs(), options);
    }

    /**
     * Branch rules configured for the project.
     */
    public ProjectCgBuilder branchRules(BranchRuleConnectionCgBuilder selection, Consumer<BranchRulesArgs> options) {
        return $_field("branchRules", selection, new BranchRulesArgs(), options);
    }

    /**
     * Authorized cluster agents for the project through ci_access keyword.
     */
    public ProjectCgBuilder ciAccessAuthorizedAgents(Consumer<ClusterAgentAuthorizationCiAccessConnectionCgBuilder> selection) {
        return $_field("ciAccessAuthorizedAgents", new ClusterAgentAuthorizationCiAccessConnectionCgBuilder(), selection);
    }

    /**
     * Authorized cluster agents for the project through ci_access keyword.
     */
    public ProjectCgBuilder ciAccessAuthorizedAgents(ClusterAgentAuthorizationCiAccessConnectionCgBuilder selection) {
        return $_field("ciAccessAuthorizedAgents", selection);
    }

    /**
     * Authorized cluster agents for the project through ci_access keyword.
     */
    public ProjectCgBuilder ciAccessAuthorizedAgents(Consumer<ClusterAgentAuthorizationCiAccessConnectionCgBuilder> selection, Consumer<CiAccessAuthorizedAgentsArgs> options) {
        return $_field("ciAccessAuthorizedAgents", new ClusterAgentAuthorizationCiAccessConnectionCgBuilder(), selection, new CiAccessAuthorizedAgentsArgs(), options);
    }

    /**
     * Authorized cluster agents for the project through ci_access keyword.
     */
    public ProjectCgBuilder ciAccessAuthorizedAgents(ClusterAgentAuthorizationCiAccessConnectionCgBuilder selection, Consumer<CiAccessAuthorizedAgentsArgs> options) {
        return $_field("ciAccessAuthorizedAgents", selection, new CiAccessAuthorizedAgentsArgs(), options);
    }

    /**
     * CI/CD settings for the project.
     */
    public ProjectCgBuilder ciCdSettings(Consumer<ProjectCiCdSettingCgBuilder> selection) {
        return $_field("ciCdSettings", new ProjectCiCdSettingCgBuilder(), selection);
    }

    /**
     * CI/CD settings for the project.
     */
    public ProjectCgBuilder ciCdSettings(ProjectCiCdSettingCgBuilder selection) {
        return $_field("ciCdSettings", selection);
    }

    /**
     * CI/CD settings for the project.
     */
    public ProjectCgBuilder ciCdSettings(Consumer<ProjectCiCdSettingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciCdSettings", new ProjectCiCdSettingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CI/CD settings for the project.
     */
    public ProjectCgBuilder ciCdSettings(ProjectCiCdSettingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciCdSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the CI configuration file. Returns an empty string if the user does not have permission to read the repository.
     */
    public ProjectCgBuilder ciConfigPathOrDefault() {
        return $_field("ciConfigPathOrDefault");
    }

    /**
     * Path of the CI configuration file. Returns an empty string if the user does not have permission to read the repository.
     */
    public ProjectCgBuilder ciConfigPathOrDefault(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciConfigPathOrDefault", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CI/CD config variable. Introduced in GitLab 15.3: Status: Experiment.
     */
    public ProjectCgBuilder ciConfigVariables(Consumer<CiConfigVariableCgBuilder> selection) {
        return $_field("ciConfigVariables", new CiConfigVariableCgBuilder(), selection);
    }

    /**
     * CI/CD config variable. Introduced in GitLab 15.3: Status: Experiment.
     */
    public ProjectCgBuilder ciConfigVariables(CiConfigVariableCgBuilder selection) {
        return $_field("ciConfigVariables", selection);
    }

    /**
     * CI/CD config variable. Introduced in GitLab 15.3: Status: Experiment.
     */
    public ProjectCgBuilder ciConfigVariables(Consumer<CiConfigVariableCgBuilder> selection, Consumer<CiConfigVariablesArgs> options) {
        return $_field("ciConfigVariables", new CiConfigVariableCgBuilder(), selection, new CiConfigVariablesArgs(), options);
    }

    /**
     * CI/CD config variable. Introduced in GitLab 15.3: Status: Experiment.
     */
    public ProjectCgBuilder ciConfigVariables(CiConfigVariableCgBuilder selection, Consumer<CiConfigVariablesArgs> options) {
        return $_field("ciConfigVariables", selection, new CiConfigVariablesArgs(), options);
    }

    /**
     * Pipeline subscriptions where this project is the upstream project.When this project's pipeline completes, a pipeline is triggered in the downstream project. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciDownstreamProjectSubscriptions(Consumer<CiProjectSubscriptionConnectionCgBuilder> selection) {
        return $_field("ciDownstreamProjectSubscriptions", new CiProjectSubscriptionConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline subscriptions where this project is the upstream project.When this project's pipeline completes, a pipeline is triggered in the downstream project. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciDownstreamProjectSubscriptions(CiProjectSubscriptionConnectionCgBuilder selection) {
        return $_field("ciDownstreamProjectSubscriptions", selection);
    }

    /**
     * Pipeline subscriptions where this project is the upstream project.When this project's pipeline completes, a pipeline is triggered in the downstream project. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciDownstreamProjectSubscriptions(Consumer<CiProjectSubscriptionConnectionCgBuilder> selection, Consumer<CiDownstreamProjectSubscriptionsArgs> options) {
        return $_field("ciDownstreamProjectSubscriptions", new CiProjectSubscriptionConnectionCgBuilder(), selection, new CiDownstreamProjectSubscriptionsArgs(), options);
    }

    /**
     * Pipeline subscriptions where this project is the upstream project.When this project's pipeline completes, a pipeline is triggered in the downstream project. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciDownstreamProjectSubscriptions(CiProjectSubscriptionConnectionCgBuilder selection, Consumer<CiDownstreamProjectSubscriptionsArgs> options) {
        return $_field("ciDownstreamProjectSubscriptions", selection, new CiDownstreamProjectSubscriptionsArgs(), options);
    }

    /**
     * The CI Job Tokens authorization logs. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciJobTokenAuthLogs(Consumer<CiJobTokenAuthLogConnectionCgBuilder> selection) {
        return $_field("ciJobTokenAuthLogs", new CiJobTokenAuthLogConnectionCgBuilder(), selection);
    }

    /**
     * The CI Job Tokens authorization logs. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciJobTokenAuthLogs(CiJobTokenAuthLogConnectionCgBuilder selection) {
        return $_field("ciJobTokenAuthLogs", selection);
    }

    /**
     * The CI Job Tokens authorization logs. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciJobTokenAuthLogs(Consumer<CiJobTokenAuthLogConnectionCgBuilder> selection, Consumer<CiJobTokenAuthLogsArgs> options) {
        return $_field("ciJobTokenAuthLogs", new CiJobTokenAuthLogConnectionCgBuilder(), selection, new CiJobTokenAuthLogsArgs(), options);
    }

    /**
     * The CI Job Tokens authorization logs. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciJobTokenAuthLogs(CiJobTokenAuthLogConnectionCgBuilder selection, Consumer<CiJobTokenAuthLogsArgs> options) {
        return $_field("ciJobTokenAuthLogs", selection, new CiJobTokenAuthLogsArgs(), options);
    }

    /**
     * The CI Job Tokens scope of access.
     */
    public ProjectCgBuilder ciJobTokenScope(Consumer<CiJobTokenScopeTypeCgBuilder> selection) {
        return $_field("ciJobTokenScope", new CiJobTokenScopeTypeCgBuilder(), selection);
    }

    /**
     * The CI Job Tokens scope of access.
     */
    public ProjectCgBuilder ciJobTokenScope(CiJobTokenScopeTypeCgBuilder selection) {
        return $_field("ciJobTokenScope", selection);
    }

    /**
     * The CI Job Tokens scope of access.
     */
    public ProjectCgBuilder ciJobTokenScope(Consumer<CiJobTokenScopeTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciJobTokenScope", new CiJobTokenScopeTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The CI Job Tokens scope of access.
     */
    public ProjectCgBuilder ciJobTokenScope(CiJobTokenScopeTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciJobTokenScope", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of CI job token scopes where the project is the source. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciJobTokenScopeAllowlist(Consumer<CiJobTokenScopeAllowlistCgBuilder> selection) {
        return $_field("ciJobTokenScopeAllowlist", new CiJobTokenScopeAllowlistCgBuilder(), selection);
    }

    /**
     * List of CI job token scopes where the project is the source. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciJobTokenScopeAllowlist(CiJobTokenScopeAllowlistCgBuilder selection) {
        return $_field("ciJobTokenScopeAllowlist", selection);
    }

    /**
     * List of CI job token scopes where the project is the source. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciJobTokenScopeAllowlist(Consumer<CiJobTokenScopeAllowlistCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciJobTokenScopeAllowlist", new CiJobTokenScopeAllowlistCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of CI job token scopes where the project is the source. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciJobTokenScopeAllowlist(CiJobTokenScopeAllowlistCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciJobTokenScopeAllowlist", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inputs to create a pipeline. Introduced in GitLab 17.10: Status: Experiment.
     */
    public ProjectCgBuilder ciPipelineCreationInputs(Consumer<CiInputsSpecCgBuilder> selection) {
        return $_field("ciPipelineCreationInputs", new CiInputsSpecCgBuilder(), selection);
    }

    /**
     * Inputs to create a pipeline. Introduced in GitLab 17.10: Status: Experiment.
     */
    public ProjectCgBuilder ciPipelineCreationInputs(CiInputsSpecCgBuilder selection) {
        return $_field("ciPipelineCreationInputs", selection);
    }

    /**
     * Inputs to create a pipeline. Introduced in GitLab 17.10: Status: Experiment.
     */
    public ProjectCgBuilder ciPipelineCreationInputs(Consumer<CiInputsSpecCgBuilder> selection, Consumer<CiPipelineCreationInputsArgs> options) {
        return $_field("ciPipelineCreationInputs", new CiInputsSpecCgBuilder(), selection, new CiPipelineCreationInputsArgs(), options);
    }

    /**
     * Inputs to create a pipeline. Introduced in GitLab 17.10: Status: Experiment.
     */
    public ProjectCgBuilder ciPipelineCreationInputs(CiInputsSpecCgBuilder selection, Consumer<CiPipelineCreationInputsArgs> options) {
        return $_field("ciPipelineCreationInputs", selection, new CiPipelineCreationInputsArgs(), options);
    }

    /**
     * Get information about an asynchronous pipeline creation request. Introduced in GitLab 17.9: Status: Experiment.
     */
    public ProjectCgBuilder ciPipelineCreationRequest(Consumer<CiPipelineCreationRequestCgBuilder> selection) {
        return $_field("ciPipelineCreationRequest", new CiPipelineCreationRequestCgBuilder(), selection);
    }

    /**
     * Get information about an asynchronous pipeline creation request. Introduced in GitLab 17.9: Status: Experiment.
     */
    public ProjectCgBuilder ciPipelineCreationRequest(CiPipelineCreationRequestCgBuilder selection) {
        return $_field("ciPipelineCreationRequest", selection);
    }

    /**
     * Get information about an asynchronous pipeline creation request. Introduced in GitLab 17.9: Status: Experiment.
     */
    public ProjectCgBuilder ciPipelineCreationRequest(Consumer<CiPipelineCreationRequestCgBuilder> selection, Consumer<CiPipelineCreationRequestArgs> options) {
        return $_field("ciPipelineCreationRequest", new CiPipelineCreationRequestCgBuilder(), selection, new CiPipelineCreationRequestArgs(), options);
    }

    /**
     * Get information about an asynchronous pipeline creation request. Introduced in GitLab 17.9: Status: Experiment.
     */
    public ProjectCgBuilder ciPipelineCreationRequest(CiPipelineCreationRequestCgBuilder selection, Consumer<CiPipelineCreationRequestArgs> options) {
        return $_field("ciPipelineCreationRequest", selection, new CiPipelineCreationRequestArgs(), options);
    }

    /**
     * Pipeline subscriptions for projects subscribed to the project. Deprecated in GitLab 17.6: Use `ciDownstreamProjectSubscriptions`.
     *
     * @deprecated Use `ciDownstreamProjectSubscriptions`. Deprecated in GitLab 17.6.
     */
    @Deprecated
    public ProjectCgBuilder ciSubscribedProjects(Consumer<CiSubscriptionsProjectConnectionCgBuilder> selection) {
        return $_field("ciSubscribedProjects", new CiSubscriptionsProjectConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline subscriptions for projects subscribed to the project. Deprecated in GitLab 17.6: Use `ciDownstreamProjectSubscriptions`.
     *
     * @deprecated Use `ciDownstreamProjectSubscriptions`. Deprecated in GitLab 17.6.
     */
    @Deprecated
    public ProjectCgBuilder ciSubscribedProjects(CiSubscriptionsProjectConnectionCgBuilder selection) {
        return $_field("ciSubscribedProjects", selection);
    }

    /**
     * Pipeline subscriptions for projects subscribed to the project. Deprecated in GitLab 17.6: Use `ciDownstreamProjectSubscriptions`.
     *
     * @deprecated Use `ciDownstreamProjectSubscriptions`. Deprecated in GitLab 17.6.
     */
    @Deprecated
    public ProjectCgBuilder ciSubscribedProjects(Consumer<CiSubscriptionsProjectConnectionCgBuilder> selection, Consumer<CiSubscribedProjectsArgs> options) {
        return $_field("ciSubscribedProjects", new CiSubscriptionsProjectConnectionCgBuilder(), selection, new CiSubscribedProjectsArgs(), options);
    }

    /**
     * Pipeline subscriptions for projects subscribed to the project. Deprecated in GitLab 17.6: Use `ciDownstreamProjectSubscriptions`.
     *
     * @deprecated Use `ciDownstreamProjectSubscriptions`. Deprecated in GitLab 17.6.
     */
    @Deprecated
    public ProjectCgBuilder ciSubscribedProjects(CiSubscriptionsProjectConnectionCgBuilder selection, Consumer<CiSubscribedProjectsArgs> options) {
        return $_field("ciSubscribedProjects", selection, new CiSubscribedProjectsArgs(), options);
    }

    /**
     * Pipeline subscriptions for the project. Deprecated in GitLab 17.6: Use `ciUpstreamProjectSubscriptions`.
     *
     * @deprecated Use `ciUpstreamProjectSubscriptions`. Deprecated in GitLab 17.6.
     */
    @Deprecated
    public ProjectCgBuilder ciSubscriptionsProjects(Consumer<CiSubscriptionsProjectConnectionCgBuilder> selection) {
        return $_field("ciSubscriptionsProjects", new CiSubscriptionsProjectConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline subscriptions for the project. Deprecated in GitLab 17.6: Use `ciUpstreamProjectSubscriptions`.
     *
     * @deprecated Use `ciUpstreamProjectSubscriptions`. Deprecated in GitLab 17.6.
     */
    @Deprecated
    public ProjectCgBuilder ciSubscriptionsProjects(CiSubscriptionsProjectConnectionCgBuilder selection) {
        return $_field("ciSubscriptionsProjects", selection);
    }

    /**
     * Pipeline subscriptions for the project. Deprecated in GitLab 17.6: Use `ciUpstreamProjectSubscriptions`.
     *
     * @deprecated Use `ciUpstreamProjectSubscriptions`. Deprecated in GitLab 17.6.
     */
    @Deprecated
    public ProjectCgBuilder ciSubscriptionsProjects(Consumer<CiSubscriptionsProjectConnectionCgBuilder> selection, Consumer<CiSubscriptionsProjectsArgs> options) {
        return $_field("ciSubscriptionsProjects", new CiSubscriptionsProjectConnectionCgBuilder(), selection, new CiSubscriptionsProjectsArgs(), options);
    }

    /**
     * Pipeline subscriptions for the project. Deprecated in GitLab 17.6: Use `ciUpstreamProjectSubscriptions`.
     *
     * @deprecated Use `ciUpstreamProjectSubscriptions`. Deprecated in GitLab 17.6.
     */
    @Deprecated
    public ProjectCgBuilder ciSubscriptionsProjects(CiSubscriptionsProjectConnectionCgBuilder selection, Consumer<CiSubscriptionsProjectsArgs> options) {
        return $_field("ciSubscriptionsProjects", selection, new CiSubscriptionsProjectsArgs(), options);
    }

    /**
     * Find a single CI/CD template by name.
     */
    public ProjectCgBuilder ciTemplate(Consumer<CiTemplateCgBuilder> selection) {
        return $_field("ciTemplate", new CiTemplateCgBuilder(), selection);
    }

    /**
     * Find a single CI/CD template by name.
     */
    public ProjectCgBuilder ciTemplate(CiTemplateCgBuilder selection) {
        return $_field("ciTemplate", selection);
    }

    /**
     * Find a single CI/CD template by name.
     */
    public ProjectCgBuilder ciTemplate(Consumer<CiTemplateCgBuilder> selection, Consumer<CiTemplateArgs> options) {
        return $_field("ciTemplate", new CiTemplateCgBuilder(), selection, new CiTemplateArgs(), options);
    }

    /**
     * Find a single CI/CD template by name.
     */
    public ProjectCgBuilder ciTemplate(CiTemplateCgBuilder selection, Consumer<CiTemplateArgs> options) {
        return $_field("ciTemplate", selection, new CiTemplateArgs(), options);
    }

    /**
     * Pipeline subscriptions where this project is the downstream project.When an upstream project's pipeline completes, a pipeline is triggered in the downstream project (this project). Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciUpstreamProjectSubscriptions(Consumer<CiProjectSubscriptionConnectionCgBuilder> selection) {
        return $_field("ciUpstreamProjectSubscriptions", new CiProjectSubscriptionConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline subscriptions where this project is the downstream project.When an upstream project's pipeline completes, a pipeline is triggered in the downstream project (this project). Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciUpstreamProjectSubscriptions(CiProjectSubscriptionConnectionCgBuilder selection) {
        return $_field("ciUpstreamProjectSubscriptions", selection);
    }

    /**
     * Pipeline subscriptions where this project is the downstream project.When an upstream project's pipeline completes, a pipeline is triggered in the downstream project (this project). Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciUpstreamProjectSubscriptions(Consumer<CiProjectSubscriptionConnectionCgBuilder> selection, Consumer<CiUpstreamProjectSubscriptionsArgs> options) {
        return $_field("ciUpstreamProjectSubscriptions", new CiProjectSubscriptionConnectionCgBuilder(), selection, new CiUpstreamProjectSubscriptionsArgs(), options);
    }

    /**
     * Pipeline subscriptions where this project is the downstream project.When an upstream project's pipeline completes, a pipeline is triggered in the downstream project (this project). Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder ciUpstreamProjectSubscriptions(CiProjectSubscriptionConnectionCgBuilder selection, Consumer<CiUpstreamProjectSubscriptionsArgs> options) {
        return $_field("ciUpstreamProjectSubscriptions", selection, new CiUpstreamProjectSubscriptionsArgs(), options);
    }

    /**
     * List of the project's CI/CD variables.
     */
    public ProjectCgBuilder ciVariables(Consumer<CiProjectVariableConnectionCgBuilder> selection) {
        return $_field("ciVariables", new CiProjectVariableConnectionCgBuilder(), selection);
    }

    /**
     * List of the project's CI/CD variables.
     */
    public ProjectCgBuilder ciVariables(CiProjectVariableConnectionCgBuilder selection) {
        return $_field("ciVariables", selection);
    }

    /**
     * List of the project's CI/CD variables.
     */
    public ProjectCgBuilder ciVariables(Consumer<CiProjectVariableConnectionCgBuilder> selection, Consumer<CiVariablesArgs> options) {
        return $_field("ciVariables", new CiProjectVariableConnectionCgBuilder(), selection, new CiVariablesArgs(), options);
    }

    /**
     * List of the project's CI/CD variables.
     */
    public ProjectCgBuilder ciVariables(CiProjectVariableConnectionCgBuilder selection, Consumer<CiVariablesArgs> options) {
        return $_field("ciVariables", selection, new CiVariablesArgs(), options);
    }

    /**
     * Find a single cluster agent by name.
     */
    public ProjectCgBuilder clusterAgent(Consumer<ClusterAgentCgBuilder> selection) {
        return $_field("clusterAgent", new ClusterAgentCgBuilder(), selection);
    }

    /**
     * Find a single cluster agent by name.
     */
    public ProjectCgBuilder clusterAgent(ClusterAgentCgBuilder selection) {
        return $_field("clusterAgent", selection);
    }

    /**
     * Find a single cluster agent by name.
     */
    public ProjectCgBuilder clusterAgent(Consumer<ClusterAgentCgBuilder> selection, Consumer<ClusterAgentArgs> options) {
        return $_field("clusterAgent", new ClusterAgentCgBuilder(), selection, new ClusterAgentArgs(), options);
    }

    /**
     * Find a single cluster agent by name.
     */
    public ProjectCgBuilder clusterAgent(ClusterAgentCgBuilder selection, Consumer<ClusterAgentArgs> options) {
        return $_field("clusterAgent", selection, new ClusterAgentArgs(), options);
    }

    /**
     * Cluster agents associated with the project.
     */
    public ProjectCgBuilder clusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection) {
        return $_field("clusterAgents", new ClusterAgentConnectionCgBuilder(), selection);
    }

    /**
     * Cluster agents associated with the project.
     */
    public ProjectCgBuilder clusterAgents(ClusterAgentConnectionCgBuilder selection) {
        return $_field("clusterAgents", selection);
    }

    /**
     * Cluster agents associated with the project.
     */
    public ProjectCgBuilder clusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection, Consumer<ClusterAgentsArgs> options) {
        return $_field("clusterAgents", new ClusterAgentConnectionCgBuilder(), selection, new ClusterAgentsArgs(), options);
    }

    /**
     * Cluster agents associated with the project.
     */
    public ProjectCgBuilder clusterAgents(ClusterAgentConnectionCgBuilder selection, Consumer<ClusterAgentsArgs> options) {
        return $_field("clusterAgents", selection, new ClusterAgentsArgs(), options);
    }

    /**
     * Code coverage summary associated with the project.
     */
    public ProjectCgBuilder codeCoverageSummary(Consumer<CodeCoverageSummaryCgBuilder> selection) {
        return $_field("codeCoverageSummary", new CodeCoverageSummaryCgBuilder(), selection);
    }

    /**
     * Code coverage summary associated with the project.
     */
    public ProjectCgBuilder codeCoverageSummary(CodeCoverageSummaryCgBuilder selection) {
        return $_field("codeCoverageSummary", selection);
    }

    /**
     * Code coverage summary associated with the project.
     */
    public ProjectCgBuilder codeCoverageSummary(Consumer<CodeCoverageSummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeCoverageSummary", new CodeCoverageSummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code coverage summary associated with the project.
     */
    public ProjectCgBuilder codeCoverageSummary(CodeCoverageSummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeCoverageSummary", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Get tag names containing a given commit. Introduced in GitLab 16.0: Status: Experiment.
     */
    public ProjectCgBuilder commitReferences(Consumer<CommitReferencesCgBuilder> selection) {
        return $_field("commitReferences", new CommitReferencesCgBuilder(), selection);
    }

    /**
     * Get tag names containing a given commit. Introduced in GitLab 16.0: Status: Experiment.
     */
    public ProjectCgBuilder commitReferences(CommitReferencesCgBuilder selection) {
        return $_field("commitReferences", selection);
    }

    /**
     * Get tag names containing a given commit. Introduced in GitLab 16.0: Status: Experiment.
     */
    public ProjectCgBuilder commitReferences(Consumer<CommitReferencesCgBuilder> selection, Consumer<CommitReferencesArgs> options) {
        return $_field("commitReferences", new CommitReferencesCgBuilder(), selection, new CommitReferencesArgs(), options);
    }

    /**
     * Get tag names containing a given commit. Introduced in GitLab 16.0: Status: Experiment.
     */
    public ProjectCgBuilder commitReferences(CommitReferencesCgBuilder selection, Consumer<CommitReferencesArgs> options) {
        return $_field("commitReferences", selection, new CommitReferencesArgs(), options);
    }

    /**
     * Compliance control statuses for a project. Introduced in GitLab 17.11: Status: Experiment.
     */
    public ProjectCgBuilder complianceControlStatus(Consumer<ProjectComplianceControlStatusTypeConnectionCgBuilder> selection) {
        return $_field("complianceControlStatus", new ProjectComplianceControlStatusTypeConnectionCgBuilder(), selection);
    }

    /**
     * Compliance control statuses for a project. Introduced in GitLab 17.11: Status: Experiment.
     */
    public ProjectCgBuilder complianceControlStatus(ProjectComplianceControlStatusTypeConnectionCgBuilder selection) {
        return $_field("complianceControlStatus", selection);
    }

    /**
     * Compliance control statuses for a project. Introduced in GitLab 17.11: Status: Experiment.
     */
    public ProjectCgBuilder complianceControlStatus(Consumer<ProjectComplianceControlStatusTypeConnectionCgBuilder> selection, Consumer<ComplianceControlStatusArgs> options) {
        return $_field("complianceControlStatus", new ProjectComplianceControlStatusTypeConnectionCgBuilder(), selection, new ComplianceControlStatusArgs(), options);
    }

    /**
     * Compliance control statuses for a project. Introduced in GitLab 17.11: Status: Experiment.
     */
    public ProjectCgBuilder complianceControlStatus(ProjectComplianceControlStatusTypeConnectionCgBuilder selection, Consumer<ComplianceControlStatusArgs> options) {
        return $_field("complianceControlStatus", selection, new ComplianceControlStatusArgs(), options);
    }

    /**
     * Compliance frameworks associated with the project.
     */
    public ProjectCgBuilder complianceFrameworks(Consumer<ComplianceFrameworkConnectionCgBuilder> selection) {
        return $_field("complianceFrameworks", new ComplianceFrameworkConnectionCgBuilder(), selection);
    }

    /**
     * Compliance frameworks associated with the project.
     */
    public ProjectCgBuilder complianceFrameworks(ComplianceFrameworkConnectionCgBuilder selection) {
        return $_field("complianceFrameworks", selection);
    }

    /**
     * Compliance frameworks associated with the project.
     */
    public ProjectCgBuilder complianceFrameworks(Consumer<ComplianceFrameworkConnectionCgBuilder> selection, Consumer<ComplianceFrameworksArgs> options) {
        return $_field("complianceFrameworks", new ComplianceFrameworkConnectionCgBuilder(), selection, new ComplianceFrameworksArgs(), options);
    }

    /**
     * Compliance frameworks associated with the project.
     */
    public ProjectCgBuilder complianceFrameworks(ComplianceFrameworkConnectionCgBuilder selection, Consumer<ComplianceFrameworksArgs> options) {
        return $_field("complianceFrameworks", selection, new ComplianceFrameworksArgs(), options);
    }

    /**
     * Compliance requirement statuses for a project. Introduced in GitLab 18.0: Status: Experiment.
     */
    public ProjectCgBuilder complianceRequirementStatuses(Consumer<ProjectComplianceRequirementStatusConnectionCgBuilder> selection) {
        return $_field("complianceRequirementStatuses", new ProjectComplianceRequirementStatusConnectionCgBuilder(), selection);
    }

    /**
     * Compliance requirement statuses for a project. Introduced in GitLab 18.0: Status: Experiment.
     */
    public ProjectCgBuilder complianceRequirementStatuses(ProjectComplianceRequirementStatusConnectionCgBuilder selection) {
        return $_field("complianceRequirementStatuses", selection);
    }

    /**
     * Compliance requirement statuses for a project. Introduced in GitLab 18.0: Status: Experiment.
     */
    public ProjectCgBuilder complianceRequirementStatuses(Consumer<ProjectComplianceRequirementStatusConnectionCgBuilder> selection, Consumer<ComplianceRequirementStatusesArgs> options) {
        return $_field("complianceRequirementStatuses", new ProjectComplianceRequirementStatusConnectionCgBuilder(), selection, new ComplianceRequirementStatusesArgs(), options);
    }

    /**
     * Compliance requirement statuses for a project. Introduced in GitLab 18.0: Status: Experiment.
     */
    public ProjectCgBuilder complianceRequirementStatuses(ProjectComplianceRequirementStatusConnectionCgBuilder selection, Consumer<ComplianceRequirementStatusesArgs> options) {
        return $_field("complianceRequirementStatuses", selection, new ComplianceRequirementStatusesArgs(), options);
    }

    /**
     * Compliance standards adherence for the project.
     */
    public ProjectCgBuilder complianceStandardsAdherence(Consumer<ComplianceStandardsAdherenceConnectionCgBuilder> selection) {
        return $_field("complianceStandardsAdherence", new ComplianceStandardsAdherenceConnectionCgBuilder(), selection);
    }

    /**
     * Compliance standards adherence for the project.
     */
    public ProjectCgBuilder complianceStandardsAdherence(ComplianceStandardsAdherenceConnectionCgBuilder selection) {
        return $_field("complianceStandardsAdherence", selection);
    }

    /**
     * Compliance standards adherence for the project.
     */
    public ProjectCgBuilder complianceStandardsAdherence(Consumer<ComplianceStandardsAdherenceConnectionCgBuilder> selection, Consumer<ComplianceStandardsAdherenceArgs> options) {
        return $_field("complianceStandardsAdherence", new ComplianceStandardsAdherenceConnectionCgBuilder(), selection, new ComplianceStandardsAdherenceArgs(), options);
    }

    /**
     * Compliance standards adherence for the project.
     */
    public ProjectCgBuilder complianceStandardsAdherence(ComplianceStandardsAdherenceConnectionCgBuilder selection, Consumer<ComplianceStandardsAdherenceArgs> options) {
        return $_field("complianceStandardsAdherence", selection, new ComplianceStandardsAdherenceArgs(), options);
    }

    /**
     * Component(s) used by the project.
     */
    public ProjectCgBuilder componentUsages(Consumer<CiCatalogResourceComponentUsageConnectionCgBuilder> selection) {
        return $_field("componentUsages", new CiCatalogResourceComponentUsageConnectionCgBuilder(), selection);
    }

    /**
     * Component(s) used by the project.
     */
    public ProjectCgBuilder componentUsages(CiCatalogResourceComponentUsageConnectionCgBuilder selection) {
        return $_field("componentUsages", selection);
    }

    /**
     * Component(s) used by the project.
     */
    public ProjectCgBuilder componentUsages(Consumer<CiCatalogResourceComponentUsageConnectionCgBuilder> selection, Consumer<ComponentUsagesArgs> options) {
        return $_field("componentUsages", new CiCatalogResourceComponentUsageConnectionCgBuilder(), selection, new ComponentUsagesArgs(), options);
    }

    /**
     * Component(s) used by the project.
     */
    public ProjectCgBuilder componentUsages(CiCatalogResourceComponentUsageConnectionCgBuilder selection, Consumer<ComponentUsagesArgs> options) {
        return $_field("componentUsages", selection, new ComponentUsagesArgs(), options);
    }

    /**
     * Find software dependency versions by component name. Introduced in GitLab 17.10: Status: Experiment.
     */
    public ProjectCgBuilder componentVersions(Consumer<ComponentVersionConnectionCgBuilder> selection) {
        return $_field("componentVersions", new ComponentVersionConnectionCgBuilder(), selection);
    }

    /**
     * Find software dependency versions by component name. Introduced in GitLab 17.10: Status: Experiment.
     */
    public ProjectCgBuilder componentVersions(ComponentVersionConnectionCgBuilder selection) {
        return $_field("componentVersions", selection);
    }

    /**
     * Find software dependency versions by component name. Introduced in GitLab 17.10: Status: Experiment.
     */
    public ProjectCgBuilder componentVersions(Consumer<ComponentVersionConnectionCgBuilder> selection, Consumer<ComponentVersionsArgs> options) {
        return $_field("componentVersions", new ComponentVersionConnectionCgBuilder(), selection, new ComponentVersionsArgs(), options);
    }

    /**
     * Find software dependency versions by component name. Introduced in GitLab 17.10: Status: Experiment.
     */
    public ProjectCgBuilder componentVersions(ComponentVersionConnectionCgBuilder selection, Consumer<ComponentVersionsArgs> options) {
        return $_field("componentVersions", selection, new ComponentVersionsArgs(), options);
    }

    /**
     * Find software dependencies by name. Introduced in GitLab 17.9: Status: Experiment.
     */
    public ProjectCgBuilder components(Consumer<ComponentCgBuilder> selection) {
        return $_field("components", new ComponentCgBuilder(), selection);
    }

    /**
     * Find software dependencies by name. Introduced in GitLab 17.9: Status: Experiment.
     */
    public ProjectCgBuilder components(ComponentCgBuilder selection) {
        return $_field("components", selection);
    }

    /**
     * Find software dependencies by name. Introduced in GitLab 17.9: Status: Experiment.
     */
    public ProjectCgBuilder components(Consumer<ComponentCgBuilder> selection, Consumer<ComponentsArgs> options) {
        return $_field("components", new ComponentCgBuilder(), selection, new ComponentsArgs(), options);
    }

    /**
     * Find software dependencies by name. Introduced in GitLab 17.9: Status: Experiment.
     */
    public ProjectCgBuilder components(ComponentCgBuilder selection, Consumer<ComponentsArgs> options) {
        return $_field("components", selection, new ComponentsArgs(), options);
    }

    /**
     * Container expiration policy of the project. Deprecated in GitLab 17.5: Use `container_tags_expiration_policy`.
     *
     * @deprecated Use `container_tags_expiration_policy`. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public ProjectCgBuilder containerExpirationPolicy(Consumer<ContainerExpirationPolicyCgBuilder> selection) {
        return $_field("containerExpirationPolicy", new ContainerExpirationPolicyCgBuilder(), selection);
    }

    /**
     * Container expiration policy of the project. Deprecated in GitLab 17.5: Use `container_tags_expiration_policy`.
     *
     * @deprecated Use `container_tags_expiration_policy`. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public ProjectCgBuilder containerExpirationPolicy(ContainerExpirationPolicyCgBuilder selection) {
        return $_field("containerExpirationPolicy", selection);
    }

    /**
     * Container expiration policy of the project. Deprecated in GitLab 17.5: Use `container_tags_expiration_policy`.
     *
     * @deprecated Use `container_tags_expiration_policy`. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public ProjectCgBuilder containerExpirationPolicy(Consumer<ContainerExpirationPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerExpirationPolicy", new ContainerExpirationPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container expiration policy of the project. Deprecated in GitLab 17.5: Use `container_tags_expiration_policy`.
     *
     * @deprecated Use `container_tags_expiration_policy`. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public ProjectCgBuilder containerExpirationPolicy(ContainerExpirationPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerExpirationPolicy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container protection rules for the project.
     */
    public ProjectCgBuilder containerProtectionRepositoryRules(Consumer<ContainerProtectionRepositoryRuleConnectionCgBuilder> selection) {
        return $_field("containerProtectionRepositoryRules", new ContainerProtectionRepositoryRuleConnectionCgBuilder(), selection);
    }

    /**
     * Container protection rules for the project.
     */
    public ProjectCgBuilder containerProtectionRepositoryRules(ContainerProtectionRepositoryRuleConnectionCgBuilder selection) {
        return $_field("containerProtectionRepositoryRules", selection);
    }

    /**
     * Container protection rules for the project.
     */
    public ProjectCgBuilder containerProtectionRepositoryRules(Consumer<ContainerProtectionRepositoryRuleConnectionCgBuilder> selection, Consumer<ContainerProtectionRepositoryRulesArgs> options) {
        return $_field("containerProtectionRepositoryRules", new ContainerProtectionRepositoryRuleConnectionCgBuilder(), selection, new ContainerProtectionRepositoryRulesArgs(), options);
    }

    /**
     * Container protection rules for the project.
     */
    public ProjectCgBuilder containerProtectionRepositoryRules(ContainerProtectionRepositoryRuleConnectionCgBuilder selection, Consumer<ContainerProtectionRepositoryRulesArgs> options) {
        return $_field("containerProtectionRepositoryRules", selection, new ContainerProtectionRepositoryRulesArgs(), options);
    }

    /**
     * Container repository tag protection rules for the project.
     */
    public ProjectCgBuilder containerProtectionTagRules(Consumer<ContainerProtectionTagRuleConnectionCgBuilder> selection) {
        return $_field("containerProtectionTagRules", new ContainerProtectionTagRuleConnectionCgBuilder(), selection);
    }

    /**
     * Container repository tag protection rules for the project.
     */
    public ProjectCgBuilder containerProtectionTagRules(ContainerProtectionTagRuleConnectionCgBuilder selection) {
        return $_field("containerProtectionTagRules", selection);
    }

    /**
     * Container repository tag protection rules for the project.
     */
    public ProjectCgBuilder containerProtectionTagRules(Consumer<ContainerProtectionTagRuleConnectionCgBuilder> selection, Consumer<ContainerProtectionTagRulesArgs> options) {
        return $_field("containerProtectionTagRules", new ContainerProtectionTagRuleConnectionCgBuilder(), selection, new ContainerProtectionTagRulesArgs(), options);
    }

    /**
     * Container repository tag protection rules for the project.
     */
    public ProjectCgBuilder containerProtectionTagRules(ContainerProtectionTagRuleConnectionCgBuilder selection, Consumer<ContainerProtectionTagRulesArgs> options) {
        return $_field("containerProtectionTagRules", selection, new ContainerProtectionTagRulesArgs(), options);
    }

    /**
     * Indicates if Container registry is enabled for the current user
     */
    public ProjectCgBuilder containerRegistryEnabled() {
        return $_field("containerRegistryEnabled");
    }

    /**
     * Indicates if Container registry is enabled for the current user
     */
    public ProjectCgBuilder containerRegistryEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerRegistryEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container repositories of the project.
     */
    public ProjectCgBuilder containerRepositories(Consumer<ContainerRepositoryConnectionCgBuilder> selection) {
        return $_field("containerRepositories", new ContainerRepositoryConnectionCgBuilder(), selection);
    }

    /**
     * Container repositories of the project.
     */
    public ProjectCgBuilder containerRepositories(ContainerRepositoryConnectionCgBuilder selection) {
        return $_field("containerRepositories", selection);
    }

    /**
     * Container repositories of the project.
     */
    public ProjectCgBuilder containerRepositories(Consumer<ContainerRepositoryConnectionCgBuilder> selection, Consumer<ContainerRepositoriesArgs> options) {
        return $_field("containerRepositories", new ContainerRepositoryConnectionCgBuilder(), selection, new ContainerRepositoriesArgs(), options);
    }

    /**
     * Container repositories of the project.
     */
    public ProjectCgBuilder containerRepositories(ContainerRepositoryConnectionCgBuilder selection, Consumer<ContainerRepositoriesArgs> options) {
        return $_field("containerRepositories", selection, new ContainerRepositoriesArgs(), options);
    }

    /**
     * Number of container repositories in the project.
     */
    public ProjectCgBuilder containerRepositoriesCount() {
        return $_field("containerRepositoriesCount");
    }

    /**
     * Number of container repositories in the project.
     */
    public ProjectCgBuilder containerRepositoriesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerRepositoriesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether container scanning for registry is enabled or not for the project. Returns `null` if unauthorized.
     */
    public ProjectCgBuilder containerScanningForRegistryEnabled() {
        return $_field("containerScanningForRegistryEnabled");
    }

    /**
     * Indicates whether container scanning for registry is enabled or not for the project. Returns `null` if unauthorized.
     */
    public ProjectCgBuilder containerScanningForRegistryEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerScanningForRegistryEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container tags expiration policy of the project.
     */
    public ProjectCgBuilder containerTagsExpirationPolicy(Consumer<ContainerTagsExpirationPolicyCgBuilder> selection) {
        return $_field("containerTagsExpirationPolicy", new ContainerTagsExpirationPolicyCgBuilder(), selection);
    }

    /**
     * Container tags expiration policy of the project.
     */
    public ProjectCgBuilder containerTagsExpirationPolicy(ContainerTagsExpirationPolicyCgBuilder selection) {
        return $_field("containerTagsExpirationPolicy", selection);
    }

    /**
     * Container tags expiration policy of the project.
     */
    public ProjectCgBuilder containerTagsExpirationPolicy(Consumer<ContainerTagsExpirationPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerTagsExpirationPolicy", new ContainerTagsExpirationPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container tags expiration policy of the project.
     */
    public ProjectCgBuilder containerTagsExpirationPolicy(ContainerTagsExpirationPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerTagsExpirationPolicy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find corpuses of the project.
     */
    public ProjectCgBuilder corpuses(Consumer<CoverageFuzzingCorpusConnectionCgBuilder> selection) {
        return $_field("corpuses", new CoverageFuzzingCorpusConnectionCgBuilder(), selection);
    }

    /**
     * Find corpuses of the project.
     */
    public ProjectCgBuilder corpuses(CoverageFuzzingCorpusConnectionCgBuilder selection) {
        return $_field("corpuses", selection);
    }

    /**
     * Find corpuses of the project.
     */
    public ProjectCgBuilder corpuses(Consumer<CoverageFuzzingCorpusConnectionCgBuilder> selection, Consumer<CorpusesArgs> options) {
        return $_field("corpuses", new CoverageFuzzingCorpusConnectionCgBuilder(), selection, new CorpusesArgs(), options);
    }

    /**
     * Find corpuses of the project.
     */
    public ProjectCgBuilder corpuses(CoverageFuzzingCorpusConnectionCgBuilder selection, Consumer<CorpusesArgs> options) {
        return $_field("corpuses", selection, new CorpusesArgs(), options);
    }

    /**
     * Timestamp of the project creation.
     */
    public ProjectCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of the project creation.
     */
    public ProjectCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom attributes of the project. Only available to admins.
     */
    public ProjectCgBuilder customAttributes(Consumer<CustomAttributeCgBuilder> selection) {
        return $_field("customAttributes", new CustomAttributeCgBuilder(), selection);
    }

    /**
     * Custom attributes of the project. Only available to admins.
     */
    public ProjectCgBuilder customAttributes(CustomAttributeCgBuilder selection) {
        return $_field("customAttributes", selection);
    }

    /**
     * Custom attributes of the project. Only available to admins.
     */
    public ProjectCgBuilder customAttributes(Consumer<CustomAttributeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customAttributes", new CustomAttributeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom attributes of the project. Only available to admins.
     */
    public ProjectCgBuilder customAttributes(CustomAttributeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customAttributes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visualizations of the project or associated configuration project. Introduced in GitLab 16.1: Status: Experiment.
     */
    public ProjectCgBuilder customizableDashboardVisualizations(Consumer<CustomizableDashboardVisualizationConnectionCgBuilder> selection) {
        return $_field("customizableDashboardVisualizations", new CustomizableDashboardVisualizationConnectionCgBuilder(), selection);
    }

    /**
     * Visualizations of the project or associated configuration project. Introduced in GitLab 16.1: Status: Experiment.
     */
    public ProjectCgBuilder customizableDashboardVisualizations(CustomizableDashboardVisualizationConnectionCgBuilder selection) {
        return $_field("customizableDashboardVisualizations", selection);
    }

    /**
     * Visualizations of the project or associated configuration project. Introduced in GitLab 16.1: Status: Experiment.
     */
    public ProjectCgBuilder customizableDashboardVisualizations(Consumer<CustomizableDashboardVisualizationConnectionCgBuilder> selection, Consumer<CustomizableDashboardVisualizationsArgs> options) {
        return $_field("customizableDashboardVisualizations", new CustomizableDashboardVisualizationConnectionCgBuilder(), selection, new CustomizableDashboardVisualizationsArgs(), options);
    }

    /**
     * Visualizations of the project or associated configuration project. Introduced in GitLab 16.1: Status: Experiment.
     */
    public ProjectCgBuilder customizableDashboardVisualizations(CustomizableDashboardVisualizationConnectionCgBuilder selection, Consumer<CustomizableDashboardVisualizationsArgs> options) {
        return $_field("customizableDashboardVisualizations", selection, new CustomizableDashboardVisualizationsArgs(), options);
    }

    /**
     * Customizable dashboards for the project. Introduced in GitLab 15.6: Status: Experiment.
     */
    public ProjectCgBuilder customizableDashboards(Consumer<CustomizableDashboardConnectionCgBuilder> selection) {
        return $_field("customizableDashboards", new CustomizableDashboardConnectionCgBuilder(), selection);
    }

    /**
     * Customizable dashboards for the project. Introduced in GitLab 15.6: Status: Experiment.
     */
    public ProjectCgBuilder customizableDashboards(CustomizableDashboardConnectionCgBuilder selection) {
        return $_field("customizableDashboards", selection);
    }

    /**
     * Customizable dashboards for the project. Introduced in GitLab 15.6: Status: Experiment.
     */
    public ProjectCgBuilder customizableDashboards(Consumer<CustomizableDashboardConnectionCgBuilder> selection, Consumer<CustomizableDashboardsArgs> options) {
        return $_field("customizableDashboards", new CustomizableDashboardConnectionCgBuilder(), selection, new CustomizableDashboardsArgs(), options);
    }

    /**
     * Customizable dashboards for the project. Introduced in GitLab 15.6: Status: Experiment.
     */
    public ProjectCgBuilder customizableDashboards(CustomizableDashboardConnectionCgBuilder selection, Consumer<CustomizableDashboardsArgs> options) {
        return $_field("customizableDashboards", selection, new CustomizableDashboardsArgs(), options);
    }

    /**
     * DAST Profile associated with the project.
     */
    public ProjectCgBuilder dastProfile(Consumer<DastProfileCgBuilder> selection) {
        return $_field("dastProfile", new DastProfileCgBuilder(), selection);
    }

    /**
     * DAST Profile associated with the project.
     */
    public ProjectCgBuilder dastProfile(DastProfileCgBuilder selection) {
        return $_field("dastProfile", selection);
    }

    /**
     * DAST Profile associated with the project.
     */
    public ProjectCgBuilder dastProfile(Consumer<DastProfileCgBuilder> selection, Consumer<DastProfileArgs> options) {
        return $_field("dastProfile", new DastProfileCgBuilder(), selection, new DastProfileArgs(), options);
    }

    /**
     * DAST Profile associated with the project.
     */
    public ProjectCgBuilder dastProfile(DastProfileCgBuilder selection, Consumer<DastProfileArgs> options) {
        return $_field("dastProfile", selection, new DastProfileArgs(), options);
    }

    /**
     * DAST Profiles associated with the project.
     */
    public ProjectCgBuilder dastProfiles(Consumer<DastProfileConnectionCgBuilder> selection) {
        return $_field("dastProfiles", new DastProfileConnectionCgBuilder(), selection);
    }

    /**
     * DAST Profiles associated with the project.
     */
    public ProjectCgBuilder dastProfiles(DastProfileConnectionCgBuilder selection) {
        return $_field("dastProfiles", selection);
    }

    /**
     * DAST Profiles associated with the project.
     */
    public ProjectCgBuilder dastProfiles(Consumer<DastProfileConnectionCgBuilder> selection, Consumer<DastProfilesArgs> options) {
        return $_field("dastProfiles", new DastProfileConnectionCgBuilder(), selection, new DastProfilesArgs(), options);
    }

    /**
     * DAST Profiles associated with the project.
     */
    public ProjectCgBuilder dastProfiles(DastProfileConnectionCgBuilder selection, Consumer<DastProfilesArgs> options) {
        return $_field("dastProfiles", selection, new DastProfilesArgs(), options);
    }

    /**
     * DAST scanner profiles associated with the project.
     */
    public ProjectCgBuilder dastScannerProfiles(Consumer<DastScannerProfileConnectionCgBuilder> selection) {
        return $_field("dastScannerProfiles", new DastScannerProfileConnectionCgBuilder(), selection);
    }

    /**
     * DAST scanner profiles associated with the project.
     */
    public ProjectCgBuilder dastScannerProfiles(DastScannerProfileConnectionCgBuilder selection) {
        return $_field("dastScannerProfiles", selection);
    }

    /**
     * DAST scanner profiles associated with the project.
     */
    public ProjectCgBuilder dastScannerProfiles(Consumer<DastScannerProfileConnectionCgBuilder> selection, Consumer<DastScannerProfilesArgs> options) {
        return $_field("dastScannerProfiles", new DastScannerProfileConnectionCgBuilder(), selection, new DastScannerProfilesArgs(), options);
    }

    /**
     * DAST scanner profiles associated with the project.
     */
    public ProjectCgBuilder dastScannerProfiles(DastScannerProfileConnectionCgBuilder selection, Consumer<DastScannerProfilesArgs> options) {
        return $_field("dastScannerProfiles", selection, new DastScannerProfilesArgs(), options);
    }

    /**
     * DAST Site Profile associated with the project.
     */
    public ProjectCgBuilder dastSiteProfile(Consumer<DastSiteProfileCgBuilder> selection) {
        return $_field("dastSiteProfile", new DastSiteProfileCgBuilder(), selection);
    }

    /**
     * DAST Site Profile associated with the project.
     */
    public ProjectCgBuilder dastSiteProfile(DastSiteProfileCgBuilder selection) {
        return $_field("dastSiteProfile", selection);
    }

    /**
     * DAST Site Profile associated with the project.
     */
    public ProjectCgBuilder dastSiteProfile(Consumer<DastSiteProfileCgBuilder> selection, Consumer<DastSiteProfileArgs> options) {
        return $_field("dastSiteProfile", new DastSiteProfileCgBuilder(), selection, new DastSiteProfileArgs(), options);
    }

    /**
     * DAST Site Profile associated with the project.
     */
    public ProjectCgBuilder dastSiteProfile(DastSiteProfileCgBuilder selection, Consumer<DastSiteProfileArgs> options) {
        return $_field("dastSiteProfile", selection, new DastSiteProfileArgs(), options);
    }

    /**
     * DAST Site Profiles associated with the project.
     */
    public ProjectCgBuilder dastSiteProfiles(Consumer<DastSiteProfileConnectionCgBuilder> selection) {
        return $_field("dastSiteProfiles", new DastSiteProfileConnectionCgBuilder(), selection);
    }

    /**
     * DAST Site Profiles associated with the project.
     */
    public ProjectCgBuilder dastSiteProfiles(DastSiteProfileConnectionCgBuilder selection) {
        return $_field("dastSiteProfiles", selection);
    }

    /**
     * DAST Site Profiles associated with the project.
     */
    public ProjectCgBuilder dastSiteProfiles(Consumer<DastSiteProfileConnectionCgBuilder> selection, Consumer<DastSiteProfilesArgs> options) {
        return $_field("dastSiteProfiles", new DastSiteProfileConnectionCgBuilder(), selection, new DastSiteProfilesArgs(), options);
    }

    /**
     * DAST Site Profiles associated with the project.
     */
    public ProjectCgBuilder dastSiteProfiles(DastSiteProfileConnectionCgBuilder selection, Consumer<DastSiteProfilesArgs> options) {
        return $_field("dastSiteProfiles", selection, new DastSiteProfilesArgs(), options);
    }

    /**
     * DAST Site Validations associated with the project.
     */
    public ProjectCgBuilder dastSiteValidations(Consumer<DastSiteValidationConnectionCgBuilder> selection) {
        return $_field("dastSiteValidations", new DastSiteValidationConnectionCgBuilder(), selection);
    }

    /**
     * DAST Site Validations associated with the project.
     */
    public ProjectCgBuilder dastSiteValidations(DastSiteValidationConnectionCgBuilder selection) {
        return $_field("dastSiteValidations", selection);
    }

    /**
     * DAST Site Validations associated with the project.
     */
    public ProjectCgBuilder dastSiteValidations(Consumer<DastSiteValidationConnectionCgBuilder> selection, Consumer<DastSiteValidationsArgs> options) {
        return $_field("dastSiteValidations", new DastSiteValidationConnectionCgBuilder(), selection, new DastSiteValidationsArgs(), options);
    }

    /**
     * DAST Site Validations associated with the project.
     */
    public ProjectCgBuilder dastSiteValidations(DastSiteValidationConnectionCgBuilder selection, Consumer<DastSiteValidationsArgs> options) {
        return $_field("dastSiteValidations", selection, new DastSiteValidationsArgs(), options);
    }

    /**
     * Data transfer data point for a specific period. This is mocked data under a development feature flag.
     */
    public ProjectCgBuilder dataTransfer(Consumer<ProjectDataTransferCgBuilder> selection) {
        return $_field("dataTransfer", new ProjectDataTransferCgBuilder(), selection);
    }

    /**
     * Data transfer data point for a specific period. This is mocked data under a development feature flag.
     */
    public ProjectCgBuilder dataTransfer(ProjectDataTransferCgBuilder selection) {
        return $_field("dataTransfer", selection);
    }

    /**
     * Data transfer data point for a specific period. This is mocked data under a development feature flag.
     */
    public ProjectCgBuilder dataTransfer(Consumer<ProjectDataTransferCgBuilder> selection, Consumer<DataTransferArgs> options) {
        return $_field("dataTransfer", new ProjectDataTransferCgBuilder(), selection, new DataTransferArgs(), options);
    }

    /**
     * Data transfer data point for a specific period. This is mocked data under a development feature flag.
     */
    public ProjectCgBuilder dataTransfer(ProjectDataTransferCgBuilder selection, Consumer<DataTransferArgs> options) {
        return $_field("dataTransfer", selection, new DataTransferArgs(), options);
    }

    /**
     * Default target project of merge requests created from the project. For a fork, this is the upstream project when the fork can target it, and the fork itself otherwise. Returns `null` when the target project is not visible to the current user.
     */
    public ProjectCgBuilder defaultMergeRequestTarget(Consumer<ProjectCgBuilder> selection) {
        return $_field("defaultMergeRequestTarget", new ProjectCgBuilder(), selection);
    }

    /**
     * Default target project of merge requests created from the project. For a fork, this is the upstream project when the fork can target it, and the fork itself otherwise. Returns `null` when the target project is not visible to the current user.
     */
    public ProjectCgBuilder defaultMergeRequestTarget(ProjectCgBuilder selection) {
        return $_field("defaultMergeRequestTarget", selection);
    }

    /**
     * Default target project of merge requests created from the project. For a fork, this is the upstream project when the fork can target it, and the fork itself otherwise. Returns `null` when the target project is not visible to the current user.
     */
    public ProjectCgBuilder defaultMergeRequestTarget(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultMergeRequestTarget", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default target project of merge requests created from the project. For a fork, this is the upstream project when the fork can target it, and the fork itself otherwise. Returns `null` when the target project is not visible to the current user.
     */
    public ProjectCgBuilder defaultMergeRequestTarget(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultMergeRequestTarget", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Software dependencies used by the project.
     */
    public ProjectCgBuilder dependencies(Consumer<DependencyConnectionCgBuilder> selection) {
        return $_field("dependencies", new DependencyConnectionCgBuilder(), selection);
    }

    /**
     * Software dependencies used by the project.
     */
    public ProjectCgBuilder dependencies(DependencyConnectionCgBuilder selection) {
        return $_field("dependencies", selection);
    }

    /**
     * Software dependencies used by the project.
     */
    public ProjectCgBuilder dependencies(Consumer<DependencyConnectionCgBuilder> selection, Consumer<DependenciesArgs> options) {
        return $_field("dependencies", new DependencyConnectionCgBuilder(), selection, new DependenciesArgs(), options);
    }

    /**
     * Software dependencies used by the project.
     */
    public ProjectCgBuilder dependencies(DependencyConnectionCgBuilder selection, Consumer<DependenciesArgs> options) {
        return $_field("dependencies", selection, new DependenciesArgs(), options);
    }

    /**
     * Aggregate dependency firewall activity totals for the project. Available behind the `dependency_firewall_phase1` feature flag. This field can be resolved for only one project in any single request. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder dependencyFirewallActivitySummary(Consumer<DependencyFirewallActivitySummaryCgBuilder> selection) {
        return $_field("dependencyFirewallActivitySummary", new DependencyFirewallActivitySummaryCgBuilder(), selection);
    }

    /**
     * Aggregate dependency firewall activity totals for the project. Available behind the `dependency_firewall_phase1` feature flag. This field can be resolved for only one project in any single request. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder dependencyFirewallActivitySummary(DependencyFirewallActivitySummaryCgBuilder selection) {
        return $_field("dependencyFirewallActivitySummary", selection);
    }

    /**
     * Aggregate dependency firewall activity totals for the project. Available behind the `dependency_firewall_phase1` feature flag. This field can be resolved for only one project in any single request. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder dependencyFirewallActivitySummary(Consumer<DependencyFirewallActivitySummaryCgBuilder> selection, Consumer<DependencyFirewallActivitySummaryArgs> options) {
        return $_field("dependencyFirewallActivitySummary", new DependencyFirewallActivitySummaryCgBuilder(), selection, new DependencyFirewallActivitySummaryArgs(), options);
    }

    /**
     * Aggregate dependency firewall activity totals for the project. Available behind the `dependency_firewall_phase1` feature flag. This field can be resolved for only one project in any single request. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder dependencyFirewallActivitySummary(DependencyFirewallActivitySummaryCgBuilder selection, Consumer<DependencyFirewallActivitySummaryArgs> options) {
        return $_field("dependencyFirewallActivitySummary", selection, new DependencyFirewallActivitySummaryArgs(), options);
    }

    /**
     * Dependency firewall per-rule block and warn activity for the project. Available behind the `dependency_firewall_phase1` feature flag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder dependencyFirewallRuleActivity(Consumer<DependencyFirewallRuleActivityCgBuilder> selection) {
        return $_field("dependencyFirewallRuleActivity", new DependencyFirewallRuleActivityCgBuilder(), selection);
    }

    /**
     * Dependency firewall per-rule block and warn activity for the project. Available behind the `dependency_firewall_phase1` feature flag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder dependencyFirewallRuleActivity(DependencyFirewallRuleActivityCgBuilder selection) {
        return $_field("dependencyFirewallRuleActivity", selection);
    }

    /**
     * Dependency firewall per-rule block and warn activity for the project. Available behind the `dependency_firewall_phase1` feature flag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder dependencyFirewallRuleActivity(Consumer<DependencyFirewallRuleActivityCgBuilder> selection, Consumer<DependencyFirewallRuleActivityArgs> options) {
        return $_field("dependencyFirewallRuleActivity", new DependencyFirewallRuleActivityCgBuilder(), selection, new DependencyFirewallRuleActivityArgs(), options);
    }

    /**
     * Dependency firewall per-rule block and warn activity for the project. Available behind the `dependency_firewall_phase1` feature flag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder dependencyFirewallRuleActivity(DependencyFirewallRuleActivityCgBuilder selection, Consumer<DependencyFirewallRuleActivityArgs> options) {
        return $_field("dependencyFirewallRuleActivity", selection, new DependencyFirewallRuleActivityArgs(), options);
    }

    /**
     * Ancestor dependency paths for a dependency used by the project. Returns `null` if `dependency_graph_graphql` feature flag is disabled. Introduced in GitLab 17.10: Status: Experiment.
     */
    public ProjectCgBuilder dependencyPaths(Consumer<DependencyPathPageCgBuilder> selection) {
        return $_field("dependencyPaths", new DependencyPathPageCgBuilder(), selection);
    }

    /**
     * Ancestor dependency paths for a dependency used by the project. Returns `null` if `dependency_graph_graphql` feature flag is disabled. Introduced in GitLab 17.10: Status: Experiment.
     */
    public ProjectCgBuilder dependencyPaths(DependencyPathPageCgBuilder selection) {
        return $_field("dependencyPaths", selection);
    }

    /**
     * Ancestor dependency paths for a dependency used by the project. Returns `null` if `dependency_graph_graphql` feature flag is disabled. Introduced in GitLab 17.10: Status: Experiment.
     */
    public ProjectCgBuilder dependencyPaths(Consumer<DependencyPathPageCgBuilder> selection, Consumer<DependencyPathsArgs> options) {
        return $_field("dependencyPaths", new DependencyPathPageCgBuilder(), selection, new DependencyPathsArgs(), options);
    }

    /**
     * Ancestor dependency paths for a dependency used by the project. Returns `null` if `dependency_graph_graphql` feature flag is disabled. Introduced in GitLab 17.10: Status: Experiment.
     */
    public ProjectCgBuilder dependencyPaths(DependencyPathPageCgBuilder selection, Consumer<DependencyPathsArgs> options) {
        return $_field("dependencyPaths", selection, new DependencyPathsArgs(), options);
    }

    /**
     * Packages Dependency Proxy settings for the project. Requires the packages and dependency proxy to be enabled in the config. Requires the packages feature to be enabled at the project level.
     */
    public ProjectCgBuilder dependencyProxyPackagesSetting(Consumer<DependencyProxyPackagesSettingCgBuilder> selection) {
        return $_field("dependencyProxyPackagesSetting", new DependencyProxyPackagesSettingCgBuilder(), selection);
    }

    /**
     * Packages Dependency Proxy settings for the project. Requires the packages and dependency proxy to be enabled in the config. Requires the packages feature to be enabled at the project level.
     */
    public ProjectCgBuilder dependencyProxyPackagesSetting(DependencyProxyPackagesSettingCgBuilder selection) {
        return $_field("dependencyProxyPackagesSetting", selection);
    }

    /**
     * Packages Dependency Proxy settings for the project. Requires the packages and dependency proxy to be enabled in the config. Requires the packages feature to be enabled at the project level.
     */
    public ProjectCgBuilder dependencyProxyPackagesSetting(Consumer<DependencyProxyPackagesSettingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxyPackagesSetting", new DependencyProxyPackagesSettingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Packages Dependency Proxy settings for the project. Requires the packages and dependency proxy to be enabled in the config. Requires the packages feature to be enabled at the project level.
     */
    public ProjectCgBuilder dependencyProxyPackagesSetting(DependencyProxyPackagesSettingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxyPackagesSetting", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Refs (branches or tags) where a software dependency appears. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder dependencyTrackedRefs(Consumer<DependencyTrackedRefConnectionCgBuilder> selection) {
        return $_field("dependencyTrackedRefs", new DependencyTrackedRefConnectionCgBuilder(), selection);
    }

    /**
     * Refs (branches or tags) where a software dependency appears. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder dependencyTrackedRefs(DependencyTrackedRefConnectionCgBuilder selection) {
        return $_field("dependencyTrackedRefs", selection);
    }

    /**
     * Refs (branches or tags) where a software dependency appears. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder dependencyTrackedRefs(Consumer<DependencyTrackedRefConnectionCgBuilder> selection, Consumer<DependencyTrackedRefsArgs> options) {
        return $_field("dependencyTrackedRefs", new DependencyTrackedRefConnectionCgBuilder(), selection, new DependencyTrackedRefsArgs(), options);
    }

    /**
     * Refs (branches or tags) where a software dependency appears. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder dependencyTrackedRefs(DependencyTrackedRefConnectionCgBuilder selection, Consumer<DependencyTrackedRefsArgs> options) {
        return $_field("dependencyTrackedRefs", selection, new DependencyTrackedRefsArgs(), options);
    }

    /**
     * Details of the deployment of the project.
     */
    public ProjectCgBuilder deployment(Consumer<DeploymentCgBuilder> selection) {
        return $_field("deployment", new DeploymentCgBuilder(), selection);
    }

    /**
     * Details of the deployment of the project.
     */
    public ProjectCgBuilder deployment(DeploymentCgBuilder selection) {
        return $_field("deployment", selection);
    }

    /**
     * Details of the deployment of the project.
     */
    public ProjectCgBuilder deployment(Consumer<DeploymentCgBuilder> selection, Consumer<DeploymentArgs> options) {
        return $_field("deployment", new DeploymentCgBuilder(), selection, new DeploymentArgs(), options);
    }

    /**
     * Details of the deployment of the project.
     */
    public ProjectCgBuilder deployment(DeploymentCgBuilder selection, Consumer<DeploymentArgs> options) {
        return $_field("deployment", selection, new DeploymentArgs(), options);
    }

    /**
     * Short description of the project.
     */
    public ProjectCgBuilder description() {
        return $_field("description");
    }

    /**
     * Short description of the project.
     */
    public ProjectCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public ProjectCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public ProjectCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Detailed import status of the project.
     */
    public ProjectCgBuilder detailedImportStatus(Consumer<DetailedImportStatusCgBuilder> selection) {
        return $_field("detailedImportStatus", new DetailedImportStatusCgBuilder(), selection);
    }

    /**
     * Detailed import status of the project.
     */
    public ProjectCgBuilder detailedImportStatus(DetailedImportStatusCgBuilder selection) {
        return $_field("detailedImportStatus", selection);
    }

    /**
     * Detailed import status of the project.
     */
    public ProjectCgBuilder detailedImportStatus(Consumer<DetailedImportStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailedImportStatus", new DetailedImportStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Detailed import status of the project.
     */
    public ProjectCgBuilder detailedImportStatus(DetailedImportStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailedImportStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project's DORA metrics.
     */
    public ProjectCgBuilder dora(Consumer<DoraCgBuilder> selection) {
        return $_field("dora", new DoraCgBuilder(), selection);
    }

    /**
     * Project's DORA metrics.
     */
    public ProjectCgBuilder dora(DoraCgBuilder selection) {
        return $_field("dora", selection);
    }

    /**
     * Project's DORA metrics.
     */
    public ProjectCgBuilder dora(Consumer<DoraCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dora", new DoraCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project's DORA metrics.
     */
    public ProjectCgBuilder dora(DoraCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dora", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User access to Duo agentic Chat feature. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ProjectCgBuilder duoAgenticChatAvailable() {
        return $_field("duoAgenticChatAvailable");
    }

    /**
     * User access to Duo agentic Chat feature. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ProjectCgBuilder duoAgenticChatAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoAgenticChatAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Settings for excluding files from Duo context. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ProjectCgBuilder duoContextExclusionSettings(Consumer<DuoContextExclusionSettingsCgBuilder> selection) {
        return $_field("duoContextExclusionSettings", new DuoContextExclusionSettingsCgBuilder(), selection);
    }

    /**
     * Settings for excluding files from Duo context. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ProjectCgBuilder duoContextExclusionSettings(DuoContextExclusionSettingsCgBuilder selection) {
        return $_field("duoContextExclusionSettings", selection);
    }

    /**
     * Settings for excluding files from Duo context. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ProjectCgBuilder duoContextExclusionSettings(Consumer<DuoContextExclusionSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoContextExclusionSettings", new DuoContextExclusionSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Settings for excluding files from Duo context. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ProjectCgBuilder duoContextExclusionSettings(DuoContextExclusionSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoContextExclusionSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the GitLab Duo resolve dependency bump breaking changes flow can be triggered for the project. Introduced in GitLab 19.2: Status: Experiment.
     */
    public ProjectCgBuilder duoDependencyBumpBreakingChangesAvailable() {
        return $_field("duoDependencyBumpBreakingChangesAvailable");
    }

    /**
     * Indicates whether the GitLab Duo resolve dependency bump breaking changes flow can be triggered for the project. Introduced in GitLab 19.2: Status: Experiment.
     */
    public ProjectCgBuilder duoDependencyBumpBreakingChangesAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoDependencyBumpBreakingChangesAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether GitLab Duo features are enabled for the project. Introduced in GitLab 16.9: Status: Experiment.
     */
    public ProjectCgBuilder duoFeaturesEnabled() {
        return $_field("duoFeaturesEnabled");
    }

    /**
     * Indicates whether GitLab Duo features are enabled for the project. Introduced in GitLab 16.9: Status: Experiment.
     */
    public ProjectCgBuilder duoFeaturesEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoFeaturesEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of distinct MCP servers used by the project's configured agents. Resolved on request only, because it reads the configured agents and their versions. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ProjectCgBuilder duoMcpServersCount() {
        return $_field("duoMcpServersCount");
    }

    /**
     * Number of distinct MCP servers used by the project's configured agents. Resolved on request only, because it reads the configured agents and their versions. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ProjectCgBuilder duoMcpServersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoMcpServersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Checkpoints for GitLab Duo Agent Platform flows, for all users (remote flows only). Returns only the latest checkpoint by default. Use `first` and `after` to page through history.
     */
    public ProjectCgBuilder duoWorkflowEvents(Consumer<DuoWorkflowEventConnectionCgBuilder> selection) {
        return $_field("duoWorkflowEvents", new DuoWorkflowEventConnectionCgBuilder(), selection);
    }

    /**
     * Checkpoints for GitLab Duo Agent Platform flows, for all users (remote flows only). Returns only the latest checkpoint by default. Use `first` and `after` to page through history.
     */
    public ProjectCgBuilder duoWorkflowEvents(DuoWorkflowEventConnectionCgBuilder selection) {
        return $_field("duoWorkflowEvents", selection);
    }

    /**
     * Checkpoints for GitLab Duo Agent Platform flows, for all users (remote flows only). Returns only the latest checkpoint by default. Use `first` and `after` to page through history.
     */
    public ProjectCgBuilder duoWorkflowEvents(Consumer<DuoWorkflowEventConnectionCgBuilder> selection, Consumer<DuoWorkflowEventsArgs> options) {
        return $_field("duoWorkflowEvents", new DuoWorkflowEventConnectionCgBuilder(), selection, new DuoWorkflowEventsArgs(), options);
    }

    /**
     * Checkpoints for GitLab Duo Agent Platform flows, for all users (remote flows only). Returns only the latest checkpoint by default. Use `first` and `after` to page through history.
     */
    public ProjectCgBuilder duoWorkflowEvents(DuoWorkflowEventConnectionCgBuilder selection, Consumer<DuoWorkflowEventsArgs> options) {
        return $_field("duoWorkflowEvents", selection, new DuoWorkflowEventsArgs(), options);
    }

    /**
     * Indicates whether the project has a runner that can pick up GitLab Duo Agent Platform workloads. Resolved on request only, because it queries the project's runners and their managers. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder duoWorkflowRunnerAvailable() {
        return $_field("duoWorkflowRunnerAvailable");
    }

    /**
     * Indicates whether the project has a runner that can pick up GitLab Duo Agent Platform workloads. Resolved on request only, because it queries the project's runners and their managers. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder duoWorkflowRunnerAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoWorkflowRunnerAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo Agent Platform session artifacts for the project. Introduced in GitLab 19.1: Status: Experiment.
     */
    public ProjectCgBuilder duoWorkflowSessionArtifacts(Consumer<DuoWorkflowSessionArtifactConnectionCgBuilder> selection) {
        return $_field("duoWorkflowSessionArtifacts", new DuoWorkflowSessionArtifactConnectionCgBuilder(), selection);
    }

    /**
     * Duo Agent Platform session artifacts for the project. Introduced in GitLab 19.1: Status: Experiment.
     */
    public ProjectCgBuilder duoWorkflowSessionArtifacts(DuoWorkflowSessionArtifactConnectionCgBuilder selection) {
        return $_field("duoWorkflowSessionArtifacts", selection);
    }

    /**
     * Duo Agent Platform session artifacts for the project. Introduced in GitLab 19.1: Status: Experiment.
     */
    public ProjectCgBuilder duoWorkflowSessionArtifacts(Consumer<DuoWorkflowSessionArtifactConnectionCgBuilder> selection, Consumer<DuoWorkflowSessionArtifactsArgs> options) {
        return $_field("duoWorkflowSessionArtifacts", new DuoWorkflowSessionArtifactConnectionCgBuilder(), selection, new DuoWorkflowSessionArtifactsArgs(), options);
    }

    /**
     * Duo Agent Platform session artifacts for the project. Introduced in GitLab 19.1: Status: Experiment.
     */
    public ProjectCgBuilder duoWorkflowSessionArtifacts(DuoWorkflowSessionArtifactConnectionCgBuilder selection, Consumer<DuoWorkflowSessionArtifactsArgs> options) {
        return $_field("duoWorkflowSessionArtifacts", selection, new DuoWorkflowSessionArtifactsArgs(), options);
    }

    /**
     * Indicates whether Duo Agent Platform is enabled for the project. Introduced in GitLab 17.7: Status: Experiment.
     */
    public ProjectCgBuilder duoWorkflowStatusCheck(Consumer<DuoWorkflowEnablementCgBuilder> selection) {
        return $_field("duoWorkflowStatusCheck", new DuoWorkflowEnablementCgBuilder(), selection);
    }

    /**
     * Indicates whether Duo Agent Platform is enabled for the project. Introduced in GitLab 17.7: Status: Experiment.
     */
    public ProjectCgBuilder duoWorkflowStatusCheck(DuoWorkflowEnablementCgBuilder selection) {
        return $_field("duoWorkflowStatusCheck", selection);
    }

    /**
     * Indicates whether Duo Agent Platform is enabled for the project. Introduced in GitLab 17.7: Status: Experiment.
     */
    public ProjectCgBuilder duoWorkflowStatusCheck(Consumer<DuoWorkflowEnablementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoWorkflowStatusCheck", new DuoWorkflowEnablementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether Duo Agent Platform is enabled for the project. Introduced in GitLab 17.7: Status: Experiment.
     */
    public ProjectCgBuilder duoWorkflowStatusCheck(DuoWorkflowEnablementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoWorkflowStatusCheck", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runner type (instance_type, group_type, or project_type) of the runner that can pick up GitLab Duo Agent Platform workloads, or null when none can. Shares its runner scan with duoWorkflowRunnerAvailable when both are requested. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder duoWorkflowUsableRunnerType() {
        return $_field("duoWorkflowUsableRunnerType");
    }

    /**
     * Runner type (instance_type, group_type, or project_type) of the runner that can pick up GitLab Duo Agent Platform workloads, or null when none can. Shares its runner scan with duoWorkflowRunnerAvailable when both are requested. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder duoWorkflowUsableRunnerType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoWorkflowUsableRunnerType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform flows for a project, for all users (remote flows only).
     */
    public ProjectCgBuilder duoWorkflowWorkflows(Consumer<DuoWorkflowConnectionCgBuilder> selection) {
        return $_field("duoWorkflowWorkflows", new DuoWorkflowConnectionCgBuilder(), selection);
    }

    /**
     * GitLab Duo Agent Platform flows for a project, for all users (remote flows only).
     */
    public ProjectCgBuilder duoWorkflowWorkflows(DuoWorkflowConnectionCgBuilder selection) {
        return $_field("duoWorkflowWorkflows", selection);
    }

    /**
     * GitLab Duo Agent Platform flows for a project, for all users (remote flows only).
     */
    public ProjectCgBuilder duoWorkflowWorkflows(Consumer<DuoWorkflowConnectionCgBuilder> selection, Consumer<DuoWorkflowWorkflowsArgs> options) {
        return $_field("duoWorkflowWorkflows", new DuoWorkflowConnectionCgBuilder(), selection, new DuoWorkflowWorkflowsArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform flows for a project, for all users (remote flows only).
     */
    public ProjectCgBuilder duoWorkflowWorkflows(DuoWorkflowConnectionCgBuilder selection, Consumer<DuoWorkflowWorkflowsArgs> options) {
        return $_field("duoWorkflowWorkflows", selection, new DuoWorkflowWorkflowsArgs(), options);
    }

    /**
     * Path for editing project.
     */
    public ProjectCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * Path for editing project.
     */
    public ProjectCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A single environment of the project.
     */
    public ProjectCgBuilder environment(Consumer<EnvironmentCgBuilder> selection) {
        return $_field("environment", new EnvironmentCgBuilder(), selection);
    }

    /**
     * A single environment of the project.
     */
    public ProjectCgBuilder environment(EnvironmentCgBuilder selection) {
        return $_field("environment", selection);
    }

    /**
     * A single environment of the project.
     */
    public ProjectCgBuilder environment(Consumer<EnvironmentCgBuilder> selection, Consumer<EnvironmentArgs> options) {
        return $_field("environment", new EnvironmentCgBuilder(), selection, new EnvironmentArgs(), options);
    }

    /**
     * A single environment of the project.
     */
    public ProjectCgBuilder environment(EnvironmentCgBuilder selection, Consumer<EnvironmentArgs> options) {
        return $_field("environment", selection, new EnvironmentArgs(), options);
    }

    /**
     * Environments of the project. This field can only be resolved for one project in any single request.
     */
    public ProjectCgBuilder environments(Consumer<EnvironmentConnectionCgBuilder> selection) {
        return $_field("environments", new EnvironmentConnectionCgBuilder(), selection);
    }

    /**
     * Environments of the project. This field can only be resolved for one project in any single request.
     */
    public ProjectCgBuilder environments(EnvironmentConnectionCgBuilder selection) {
        return $_field("environments", selection);
    }

    /**
     * Environments of the project. This field can only be resolved for one project in any single request.
     */
    public ProjectCgBuilder environments(Consumer<EnvironmentConnectionCgBuilder> selection, Consumer<EnvironmentsArgs> options) {
        return $_field("environments", new EnvironmentConnectionCgBuilder(), selection, new EnvironmentsArgs(), options);
    }

    /**
     * Environments of the project. This field can only be resolved for one project in any single request.
     */
    public ProjectCgBuilder environments(EnvironmentConnectionCgBuilder selection, Consumer<EnvironmentsArgs> options) {
        return $_field("environments", selection, new EnvironmentsArgs(), options);
    }

    /**
     * Path to the project catalog resource. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder exploreCatalogPath() {
        return $_field("exploreCatalogPath");
    }

    /**
     * Path to the project catalog resource. Introduced in GitLab 17.6: Status: Experiment.
     */
    public ProjectCgBuilder exploreCatalogPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("exploreCatalogPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow metrics for value stream analytics. Introduced in GitLab 15.10: Status: Experiment.
     */
    public ProjectCgBuilder flowMetrics(Consumer<ProjectValueStreamAnalyticsFlowMetricsCgBuilder> selection) {
        return $_field("flowMetrics", new ProjectValueStreamAnalyticsFlowMetricsCgBuilder(), selection);
    }

    /**
     * Flow metrics for value stream analytics. Introduced in GitLab 15.10: Status: Experiment.
     */
    public ProjectCgBuilder flowMetrics(ProjectValueStreamAnalyticsFlowMetricsCgBuilder selection) {
        return $_field("flowMetrics", selection);
    }

    /**
     * Flow metrics for value stream analytics. Introduced in GitLab 15.10: Status: Experiment.
     */
    public ProjectCgBuilder flowMetrics(Consumer<ProjectValueStreamAnalyticsFlowMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowMetrics", new ProjectValueStreamAnalyticsFlowMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow metrics for value stream analytics. Introduced in GitLab 15.10: Status: Experiment.
     */
    public ProjectCgBuilder flowMetrics(ProjectValueStreamAnalyticsFlowMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowMetrics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details of the fork project compared to its upstream project. Introduced in GitLab 15.7: Status: Experiment.
     */
    public ProjectCgBuilder forkDetails(Consumer<ForkDetailsCgBuilder> selection) {
        return $_field("forkDetails", new ForkDetailsCgBuilder(), selection);
    }

    /**
     * Details of the fork project compared to its upstream project. Introduced in GitLab 15.7: Status: Experiment.
     */
    public ProjectCgBuilder forkDetails(ForkDetailsCgBuilder selection) {
        return $_field("forkDetails", selection);
    }

    /**
     * Details of the fork project compared to its upstream project. Introduced in GitLab 15.7: Status: Experiment.
     */
    public ProjectCgBuilder forkDetails(Consumer<ForkDetailsCgBuilder> selection, Consumer<ForkDetailsArgs> options) {
        return $_field("forkDetails", new ForkDetailsCgBuilder(), selection, new ForkDetailsArgs(), options);
    }

    /**
     * Details of the fork project compared to its upstream project. Introduced in GitLab 15.7: Status: Experiment.
     */
    public ProjectCgBuilder forkDetails(ForkDetailsCgBuilder selection, Consumer<ForkDetailsArgs> options) {
        return $_field("forkDetails", selection, new ForkDetailsArgs(), options);
    }

    /**
     * Namespaces in which the current user can fork the project into.
     */
    public ProjectCgBuilder forkTargets(Consumer<NamespaceConnectionCgBuilder> selection) {
        return $_field("forkTargets", new NamespaceConnectionCgBuilder(), selection);
    }

    /**
     * Namespaces in which the current user can fork the project into.
     */
    public ProjectCgBuilder forkTargets(NamespaceConnectionCgBuilder selection) {
        return $_field("forkTargets", selection);
    }

    /**
     * Namespaces in which the current user can fork the project into.
     */
    public ProjectCgBuilder forkTargets(Consumer<NamespaceConnectionCgBuilder> selection, Consumer<ForkTargetsArgs> options) {
        return $_field("forkTargets", new NamespaceConnectionCgBuilder(), selection, new ForkTargetsArgs(), options);
    }

    /**
     * Namespaces in which the current user can fork the project into.
     */
    public ProjectCgBuilder forkTargets(NamespaceConnectionCgBuilder selection, Consumer<ForkTargetsArgs> options) {
        return $_field("forkTargets", selection, new ForkTargetsArgs(), options);
    }

    /**
     * Project the project was forked from.
     */
    public ProjectCgBuilder forkedFrom(Consumer<ProjectCgBuilder> selection) {
        return $_field("forkedFrom", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the project was forked from.
     */
    public ProjectCgBuilder forkedFrom(ProjectCgBuilder selection) {
        return $_field("forkedFrom", selection);
    }

    /**
     * Project the project was forked from.
     */
    public ProjectCgBuilder forkedFrom(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forkedFrom", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the project was forked from.
     */
    public ProjectCgBuilder forkedFrom(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forkedFrom", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Access level required for forking access.
     */
    public ProjectCgBuilder forkingAccessLevel(Consumer<ProjectFeatureAccessCgBuilder> selection) {
        return $_field("forkingAccessLevel", new ProjectFeatureAccessCgBuilder(), selection);
    }

    /**
     * Access level required for forking access.
     */
    public ProjectCgBuilder forkingAccessLevel(ProjectFeatureAccessCgBuilder selection) {
        return $_field("forkingAccessLevel", selection);
    }

    /**
     * Access level required for forking access.
     */
    public ProjectCgBuilder forkingAccessLevel(Consumer<ProjectFeatureAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forkingAccessLevel", new ProjectFeatureAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Access level required for forking access.
     */
    public ProjectCgBuilder forkingAccessLevel(ProjectFeatureAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forkingAccessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of times the project has been forked.
     */
    public ProjectCgBuilder forksCount() {
        return $_field("forksCount");
    }

    /**
     * Number of times the project has been forked.
     */
    public ProjectCgBuilder forksCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forksCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the project.
     */
    public ProjectCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the project.
     */
    public ProjectCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Preview Billable User Changes
     */
    public ProjectCgBuilder gitlabSubscriptionsPreviewBillableUserChange(Consumer<PreviewBillableUserChangeCgBuilder> selection) {
        return $_field("gitlabSubscriptionsPreviewBillableUserChange", new PreviewBillableUserChangeCgBuilder(), selection);
    }

    /**
     * Preview Billable User Changes
     */
    public ProjectCgBuilder gitlabSubscriptionsPreviewBillableUserChange(PreviewBillableUserChangeCgBuilder selection) {
        return $_field("gitlabSubscriptionsPreviewBillableUserChange", selection);
    }

    /**
     * Preview Billable User Changes
     */
    public ProjectCgBuilder gitlabSubscriptionsPreviewBillableUserChange(Consumer<PreviewBillableUserChangeCgBuilder> selection, Consumer<GitlabSubscriptionsPreviewBillableUserChangeArgs> options) {
        return $_field("gitlabSubscriptionsPreviewBillableUserChange", new PreviewBillableUserChangeCgBuilder(), selection, new GitlabSubscriptionsPreviewBillableUserChangeArgs(), options);
    }

    /**
     * Preview Billable User Changes
     */
    public ProjectCgBuilder gitlabSubscriptionsPreviewBillableUserChange(PreviewBillableUserChangeCgBuilder selection, Consumer<GitlabSubscriptionsPreviewBillableUserChangeArgs> options) {
        return $_field("gitlabSubscriptionsPreviewBillableUserChange", selection, new GitlabSubscriptionsPreviewBillableUserChangeArgs(), options);
    }

    /**
     * Google Artifact Registry repository. Returns `null` if the GitLab instance is not a SaaS instance. Introduced in GitLab 16.10: Status: Experiment.
     */
    public ProjectCgBuilder googleCloudArtifactRegistryRepository(Consumer<GoogleCloudArtifactRegistryRepositoryCgBuilder> selection) {
        return $_field("googleCloudArtifactRegistryRepository", new GoogleCloudArtifactRegistryRepositoryCgBuilder(), selection);
    }

    /**
     * Google Artifact Registry repository. Returns `null` if the GitLab instance is not a SaaS instance. Introduced in GitLab 16.10: Status: Experiment.
     */
    public ProjectCgBuilder googleCloudArtifactRegistryRepository(GoogleCloudArtifactRegistryRepositoryCgBuilder selection) {
        return $_field("googleCloudArtifactRegistryRepository", selection);
    }

    /**
     * Google Artifact Registry repository. Returns `null` if the GitLab instance is not a SaaS instance. Introduced in GitLab 16.10: Status: Experiment.
     */
    public ProjectCgBuilder googleCloudArtifactRegistryRepository(Consumer<GoogleCloudArtifactRegistryRepositoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("googleCloudArtifactRegistryRepository", new GoogleCloudArtifactRegistryRepositoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Google Artifact Registry repository. Returns `null` if the GitLab instance is not a SaaS instance. Introduced in GitLab 16.10: Status: Experiment.
     */
    public ProjectCgBuilder googleCloudArtifactRegistryRepository(GoogleCloudArtifactRegistryRepositoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("googleCloudArtifactRegistryRepository", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Grafana integration details for the project. Deprecated in GitLab 18.3: Feature was removed in 16.0. Always returns null.
     *
     * @deprecated Feature was removed in 16.0. Always returns null. Deprecated in GitLab 18.3.
     */
    @Deprecated
    public ProjectCgBuilder grafanaIntegration(Consumer<GrafanaIntegrationCgBuilder> selection) {
        return $_field("grafanaIntegration", new GrafanaIntegrationCgBuilder(), selection);
    }

    /**
     * Grafana integration details for the project. Deprecated in GitLab 18.3: Feature was removed in 16.0. Always returns null.
     *
     * @deprecated Feature was removed in 16.0. Always returns null. Deprecated in GitLab 18.3.
     */
    @Deprecated
    public ProjectCgBuilder grafanaIntegration(GrafanaIntegrationCgBuilder selection) {
        return $_field("grafanaIntegration", selection);
    }

    /**
     * Grafana integration details for the project. Deprecated in GitLab 18.3: Feature was removed in 16.0. Always returns null.
     *
     * @deprecated Feature was removed in 16.0. Always returns null. Deprecated in GitLab 18.3.
     */
    @Deprecated
    public ProjectCgBuilder grafanaIntegration(Consumer<GrafanaIntegrationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("grafanaIntegration", new GrafanaIntegrationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Grafana integration details for the project. Deprecated in GitLab 18.3: Feature was removed in 16.0. Always returns null.
     *
     * @deprecated Feature was removed in 16.0. Always returns null. Deprecated in GitLab 18.3.
     */
    @Deprecated
    public ProjectCgBuilder grafanaIntegration(GrafanaIntegrationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("grafanaIntegration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group of the project.
     */
    public ProjectCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group of the project.
     */
    public ProjectCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group of the project.
     */
    public ProjectCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group of the project.
     */
    public ProjectCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether Jira issue creation from vulnerabilities is enabled.
     */
    public ProjectCgBuilder hasJiraVulnerabilityIssueCreationEnabled() {
        return $_field("hasJiraVulnerabilityIssueCreationEnabled");
    }

    /**
     * Indicates whether Jira issue creation from vulnerabilities is enabled.
     */
    public ProjectCgBuilder hasJiraVulnerabilityIssueCreationEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasJiraVulnerabilityIssueCreationEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to connect to the project via HTTPS.
     */
    public ProjectCgBuilder httpUrlToRepo() {
        return $_field("httpUrlToRepo");
    }

    /**
     * URL to connect to the project via HTTPS.
     */
    public ProjectCgBuilder httpUrlToRepo(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("httpUrlToRepo", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the project.
     */
    public ProjectCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the project.
     */
    public ProjectCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of import background job of the project.
     */
    public ProjectCgBuilder importStatus() {
        return $_field("importStatus");
    }

    /**
     * Status of import background job of the project.
     */
    public ProjectCgBuilder importStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("importStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Incident Management escalation policies of the project.
     */
    public ProjectCgBuilder incidentManagementEscalationPolicies(Consumer<EscalationPolicyTypeConnectionCgBuilder> selection) {
        return $_field("incidentManagementEscalationPolicies", new EscalationPolicyTypeConnectionCgBuilder(), selection);
    }

    /**
     * Incident Management escalation policies of the project.
     */
    public ProjectCgBuilder incidentManagementEscalationPolicies(EscalationPolicyTypeConnectionCgBuilder selection) {
        return $_field("incidentManagementEscalationPolicies", selection);
    }

    /**
     * Incident Management escalation policies of the project.
     */
    public ProjectCgBuilder incidentManagementEscalationPolicies(Consumer<EscalationPolicyTypeConnectionCgBuilder> selection, Consumer<IncidentManagementEscalationPoliciesArgs> options) {
        return $_field("incidentManagementEscalationPolicies", new EscalationPolicyTypeConnectionCgBuilder(), selection, new IncidentManagementEscalationPoliciesArgs(), options);
    }

    /**
     * Incident Management escalation policies of the project.
     */
    public ProjectCgBuilder incidentManagementEscalationPolicies(EscalationPolicyTypeConnectionCgBuilder selection, Consumer<IncidentManagementEscalationPoliciesArgs> options) {
        return $_field("incidentManagementEscalationPolicies", selection, new IncidentManagementEscalationPoliciesArgs(), options);
    }

    /**
     * Incident Management escalation policy of the project.
     */
    public ProjectCgBuilder incidentManagementEscalationPolicy(Consumer<EscalationPolicyTypeCgBuilder> selection) {
        return $_field("incidentManagementEscalationPolicy", new EscalationPolicyTypeCgBuilder(), selection);
    }

    /**
     * Incident Management escalation policy of the project.
     */
    public ProjectCgBuilder incidentManagementEscalationPolicy(EscalationPolicyTypeCgBuilder selection) {
        return $_field("incidentManagementEscalationPolicy", selection);
    }

    /**
     * Incident Management escalation policy of the project.
     */
    public ProjectCgBuilder incidentManagementEscalationPolicy(Consumer<EscalationPolicyTypeCgBuilder> selection, Consumer<IncidentManagementEscalationPolicyArgs> options) {
        return $_field("incidentManagementEscalationPolicy", new EscalationPolicyTypeCgBuilder(), selection, new IncidentManagementEscalationPolicyArgs(), options);
    }

    /**
     * Incident Management escalation policy of the project.
     */
    public ProjectCgBuilder incidentManagementEscalationPolicy(EscalationPolicyTypeCgBuilder selection, Consumer<IncidentManagementEscalationPolicyArgs> options) {
        return $_field("incidentManagementEscalationPolicy", selection, new IncidentManagementEscalationPolicyArgs(), options);
    }

    /**
     * Incident Management On-call schedules of the project.
     */
    public ProjectCgBuilder incidentManagementOncallSchedules(Consumer<IncidentManagementOncallScheduleConnectionCgBuilder> selection) {
        return $_field("incidentManagementOncallSchedules", new IncidentManagementOncallScheduleConnectionCgBuilder(), selection);
    }

    /**
     * Incident Management On-call schedules of the project.
     */
    public ProjectCgBuilder incidentManagementOncallSchedules(IncidentManagementOncallScheduleConnectionCgBuilder selection) {
        return $_field("incidentManagementOncallSchedules", selection);
    }

    /**
     * Incident Management On-call schedules of the project.
     */
    public ProjectCgBuilder incidentManagementOncallSchedules(Consumer<IncidentManagementOncallScheduleConnectionCgBuilder> selection, Consumer<IncidentManagementOncallSchedulesArgs> options) {
        return $_field("incidentManagementOncallSchedules", new IncidentManagementOncallScheduleConnectionCgBuilder(), selection, new IncidentManagementOncallSchedulesArgs(), options);
    }

    /**
     * Incident Management On-call schedules of the project.
     */
    public ProjectCgBuilder incidentManagementOncallSchedules(IncidentManagementOncallScheduleConnectionCgBuilder selection, Consumer<IncidentManagementOncallSchedulesArgs> options) {
        return $_field("incidentManagementOncallSchedules", selection, new IncidentManagementOncallSchedulesArgs(), options);
    }

    /**
     * Incident Management Timeline event associated with the incident.
     */
    public ProjectCgBuilder incidentManagementTimelineEvent(Consumer<TimelineEventTypeCgBuilder> selection) {
        return $_field("incidentManagementTimelineEvent", new TimelineEventTypeCgBuilder(), selection);
    }

    /**
     * Incident Management Timeline event associated with the incident.
     */
    public ProjectCgBuilder incidentManagementTimelineEvent(TimelineEventTypeCgBuilder selection) {
        return $_field("incidentManagementTimelineEvent", selection);
    }

    /**
     * Incident Management Timeline event associated with the incident.
     */
    public ProjectCgBuilder incidentManagementTimelineEvent(Consumer<TimelineEventTypeCgBuilder> selection, Consumer<IncidentManagementTimelineEventArgs> options) {
        return $_field("incidentManagementTimelineEvent", new TimelineEventTypeCgBuilder(), selection, new IncidentManagementTimelineEventArgs(), options);
    }

    /**
     * Incident Management Timeline event associated with the incident.
     */
    public ProjectCgBuilder incidentManagementTimelineEvent(TimelineEventTypeCgBuilder selection, Consumer<IncidentManagementTimelineEventArgs> options) {
        return $_field("incidentManagementTimelineEvent", selection, new IncidentManagementTimelineEventArgs(), options);
    }

    /**
     * Timeline event tags for the project.
     */
    public ProjectCgBuilder incidentManagementTimelineEventTags(Consumer<TimelineEventTagTypeCgBuilder> selection) {
        return $_field("incidentManagementTimelineEventTags", new TimelineEventTagTypeCgBuilder(), selection);
    }

    /**
     * Timeline event tags for the project.
     */
    public ProjectCgBuilder incidentManagementTimelineEventTags(TimelineEventTagTypeCgBuilder selection) {
        return $_field("incidentManagementTimelineEventTags", selection);
    }

    /**
     * Timeline event tags for the project.
     */
    public ProjectCgBuilder incidentManagementTimelineEventTags(Consumer<TimelineEventTagTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("incidentManagementTimelineEventTags", new TimelineEventTagTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timeline event tags for the project.
     */
    public ProjectCgBuilder incidentManagementTimelineEventTags(TimelineEventTagTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("incidentManagementTimelineEventTags", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Incident Management Timeline events associated with the incident.
     */
    public ProjectCgBuilder incidentManagementTimelineEvents(Consumer<TimelineEventTypeConnectionCgBuilder> selection) {
        return $_field("incidentManagementTimelineEvents", new TimelineEventTypeConnectionCgBuilder(), selection);
    }

    /**
     * Incident Management Timeline events associated with the incident.
     */
    public ProjectCgBuilder incidentManagementTimelineEvents(TimelineEventTypeConnectionCgBuilder selection) {
        return $_field("incidentManagementTimelineEvents", selection);
    }

    /**
     * Incident Management Timeline events associated with the incident.
     */
    public ProjectCgBuilder incidentManagementTimelineEvents(Consumer<TimelineEventTypeConnectionCgBuilder> selection, Consumer<IncidentManagementTimelineEventsArgs> options) {
        return $_field("incidentManagementTimelineEvents", new TimelineEventTypeConnectionCgBuilder(), selection, new IncidentManagementTimelineEventsArgs(), options);
    }

    /**
     * Incident Management Timeline events associated with the incident.
     */
    public ProjectCgBuilder incidentManagementTimelineEvents(TimelineEventTypeConnectionCgBuilder selection, Consumer<IncidentManagementTimelineEventsArgs> options) {
        return $_field("incidentManagementTimelineEvents", selection, new IncidentManagementTimelineEventsArgs(), options);
    }

    /**
     * List of CI/CD variables the project inherited from its parent group and ancestors.
     */
    public ProjectCgBuilder inheritedCiVariables(Consumer<InheritedCiVariableConnectionCgBuilder> selection) {
        return $_field("inheritedCiVariables", new InheritedCiVariableConnectionCgBuilder(), selection);
    }

    /**
     * List of CI/CD variables the project inherited from its parent group and ancestors.
     */
    public ProjectCgBuilder inheritedCiVariables(InheritedCiVariableConnectionCgBuilder selection) {
        return $_field("inheritedCiVariables", selection);
    }

    /**
     * List of CI/CD variables the project inherited from its parent group and ancestors.
     */
    public ProjectCgBuilder inheritedCiVariables(Consumer<InheritedCiVariableConnectionCgBuilder> selection, Consumer<InheritedCiVariablesArgs> options) {
        return $_field("inheritedCiVariables", new InheritedCiVariableConnectionCgBuilder(), selection, new InheritedCiVariablesArgs(), options);
    }

    /**
     * List of CI/CD variables the project inherited from its parent group and ancestors.
     */
    public ProjectCgBuilder inheritedCiVariables(InheritedCiVariableConnectionCgBuilder selection, Consumer<InheritedCiVariablesArgs> options) {
        return $_field("inheritedCiVariables", selection, new InheritedCiVariablesArgs(), options);
    }

    /**
     * Indicates if a project is a catalog resource. Introduced in GitLab 15.11: Status: Experiment.
     */
    public ProjectCgBuilder isCatalogResource() {
        return $_field("isCatalogResource");
    }

    /**
     * Indicates if a project is a catalog resource. Introduced in GitLab 15.11: Status: Experiment.
     */
    public ProjectCgBuilder isCatalogResource(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isCatalogResource", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project is forked.
     */
    public ProjectCgBuilder isForked() {
        return $_field("isForked");
    }

    /**
     * Project is forked.
     */
    public ProjectCgBuilder isForked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isForked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if a project's catalog resource is published. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectCgBuilder isPublished() {
        return $_field("isPublished");
    }

    /**
     * Indicates if a project's catalog resource is published. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectCgBuilder isPublished(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isPublished", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the project is archived. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectCgBuilder isSelfArchived() {
        return $_field("isSelfArchived");
    }

    /**
     * Indicates if the project is archived. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectCgBuilder isSelfArchived(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isSelfArchived", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if project deletion is in progress. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectCgBuilder isSelfDeletionInProgress() {
        return $_field("isSelfDeletionInProgress");
    }

    /**
     * Indicates if project deletion is in progress. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectCgBuilder isSelfDeletionInProgress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isSelfDeletionInProgress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if project deletion is scheduled. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectCgBuilder isSelfDeletionScheduled() {
        return $_field("isSelfDeletionScheduled");
    }

    /**
     * Indicates if project deletion is scheduled. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectCgBuilder isSelfDeletionScheduled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isSelfDeletionScheduled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A single issue of the project.
     */
    public ProjectCgBuilder issue(Consumer<IssueCgBuilder> selection) {
        return $_field("issue", new IssueCgBuilder(), selection);
    }

    /**
     * A single issue of the project.
     */
    public ProjectCgBuilder issue(IssueCgBuilder selection) {
        return $_field("issue", selection);
    }

    /**
     * A single issue of the project.
     */
    public ProjectCgBuilder issue(Consumer<IssueCgBuilder> selection, Consumer<IssueArgs> options) {
        return $_field("issue", new IssueCgBuilder(), selection, new IssueArgs(), options);
    }

    /**
     * A single issue of the project.
     */
    public ProjectCgBuilder issue(IssueCgBuilder selection, Consumer<IssueArgs> options) {
        return $_field("issue", selection, new IssueArgs(), options);
    }

    /**
     * Counts of issues by status for the project.
     */
    public ProjectCgBuilder issueStatusCounts(Consumer<IssueStatusCountsTypeCgBuilder> selection) {
        return $_field("issueStatusCounts", new IssueStatusCountsTypeCgBuilder(), selection);
    }

    /**
     * Counts of issues by status for the project.
     */
    public ProjectCgBuilder issueStatusCounts(IssueStatusCountsTypeCgBuilder selection) {
        return $_field("issueStatusCounts", selection);
    }

    /**
     * Counts of issues by status for the project.
     */
    public ProjectCgBuilder issueStatusCounts(Consumer<IssueStatusCountsTypeCgBuilder> selection, Consumer<IssueStatusCountsArgs> options) {
        return $_field("issueStatusCounts", new IssueStatusCountsTypeCgBuilder(), selection, new IssueStatusCountsArgs(), options);
    }

    /**
     * Counts of issues by status for the project.
     */
    public ProjectCgBuilder issueStatusCounts(IssueStatusCountsTypeCgBuilder selection, Consumer<IssueStatusCountsArgs> options) {
        return $_field("issueStatusCounts", selection, new IssueStatusCountsArgs(), options);
    }

    /**
     * Issues of the project.
     */
    public ProjectCgBuilder issues(Consumer<IssueConnectionCgBuilder> selection) {
        return $_field("issues", new IssueConnectionCgBuilder(), selection);
    }

    /**
     * Issues of the project.
     */
    public ProjectCgBuilder issues(IssueConnectionCgBuilder selection) {
        return $_field("issues", selection);
    }

    /**
     * Issues of the project.
     */
    public ProjectCgBuilder issues(Consumer<IssueConnectionCgBuilder> selection, Consumer<IssuesArgs> options) {
        return $_field("issues", new IssueConnectionCgBuilder(), selection, new IssuesArgs(), options);
    }

    /**
     * Issues of the project.
     */
    public ProjectCgBuilder issues(IssueConnectionCgBuilder selection, Consumer<IssuesArgs> options) {
        return $_field("issues", selection, new IssuesArgs(), options);
    }

    /**
     * Access level required for issues access.
     */
    public ProjectCgBuilder issuesAccessLevel(Consumer<ProjectFeatureAccessCgBuilder> selection) {
        return $_field("issuesAccessLevel", new ProjectFeatureAccessCgBuilder(), selection);
    }

    /**
     * Access level required for issues access.
     */
    public ProjectCgBuilder issuesAccessLevel(ProjectFeatureAccessCgBuilder selection) {
        return $_field("issuesAccessLevel", selection);
    }

    /**
     * Access level required for issues access.
     */
    public ProjectCgBuilder issuesAccessLevel(Consumer<ProjectFeatureAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesAccessLevel", new ProjectFeatureAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Access level required for issues access.
     */
    public ProjectCgBuilder issuesAccessLevel(ProjectFeatureAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesAccessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if Issues are enabled for the current user
     */
    public ProjectCgBuilder issuesEnabled() {
        return $_field("issuesEnabled");
    }

    /**
     * Indicates if Issues are enabled for the current user
     */
    public ProjectCgBuilder issuesEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find iteration cadences.
     */
    public ProjectCgBuilder iterationCadences(Consumer<IterationCadenceConnectionCgBuilder> selection) {
        return $_field("iterationCadences", new IterationCadenceConnectionCgBuilder(), selection);
    }

    /**
     * Find iteration cadences.
     */
    public ProjectCgBuilder iterationCadences(IterationCadenceConnectionCgBuilder selection) {
        return $_field("iterationCadences", selection);
    }

    /**
     * Find iteration cadences.
     */
    public ProjectCgBuilder iterationCadences(Consumer<IterationCadenceConnectionCgBuilder> selection, Consumer<IterationCadencesArgs> options) {
        return $_field("iterationCadences", new IterationCadenceConnectionCgBuilder(), selection, new IterationCadencesArgs(), options);
    }

    /**
     * Find iteration cadences.
     */
    public ProjectCgBuilder iterationCadences(IterationCadenceConnectionCgBuilder selection, Consumer<IterationCadencesArgs> options) {
        return $_field("iterationCadences", selection, new IterationCadencesArgs(), options);
    }

    /**
     * Find iterations.
     */
    public ProjectCgBuilder iterations(Consumer<IterationConnectionCgBuilder> selection) {
        return $_field("iterations", new IterationConnectionCgBuilder(), selection);
    }

    /**
     * Find iterations.
     */
    public ProjectCgBuilder iterations(IterationConnectionCgBuilder selection) {
        return $_field("iterations", selection);
    }

    /**
     * Find iterations.
     */
    public ProjectCgBuilder iterations(Consumer<IterationConnectionCgBuilder> selection, Consumer<IterationsArgs> options) {
        return $_field("iterations", new IterationConnectionCgBuilder(), selection, new IterationsArgs(), options);
    }

    /**
     * Find iterations.
     */
    public ProjectCgBuilder iterations(IterationConnectionCgBuilder selection, Consumer<IterationsArgs> options) {
        return $_field("iterations", selection, new IterationsArgs(), options);
    }

    /**
     * Status of Jira import background job of the project.
     */
    public ProjectCgBuilder jiraImportStatus() {
        return $_field("jiraImportStatus");
    }

    /**
     * Status of Jira import background job of the project.
     */
    public ProjectCgBuilder jiraImportStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jiraImportStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Jira imports into the project.
     */
    public ProjectCgBuilder jiraImports(Consumer<JiraImportConnectionCgBuilder> selection) {
        return $_field("jiraImports", new JiraImportConnectionCgBuilder(), selection);
    }

    /**
     * Jira imports into the project.
     */
    public ProjectCgBuilder jiraImports(JiraImportConnectionCgBuilder selection) {
        return $_field("jiraImports", selection);
    }

    /**
     * Jira imports into the project.
     */
    public ProjectCgBuilder jiraImports(Consumer<JiraImportConnectionCgBuilder> selection, Consumer<JiraImportsArgs> options) {
        return $_field("jiraImports", new JiraImportConnectionCgBuilder(), selection, new JiraImportsArgs(), options);
    }

    /**
     * Jira imports into the project.
     */
    public ProjectCgBuilder jiraImports(JiraImportConnectionCgBuilder selection, Consumer<JiraImportsArgs> options) {
        return $_field("jiraImports", selection, new JiraImportsArgs(), options);
    }

    /**
     * One job belonging to the project, selected by ID.
     */
    public ProjectCgBuilder job(Consumer<CiJobCgBuilder> selection) {
        return $_field("job", new CiJobCgBuilder(), selection);
    }

    /**
     * One job belonging to the project, selected by ID.
     */
    public ProjectCgBuilder job(CiJobCgBuilder selection) {
        return $_field("job", selection);
    }

    /**
     * One job belonging to the project, selected by ID.
     */
    public ProjectCgBuilder job(Consumer<CiJobCgBuilder> selection, Consumer<JobArgs> options) {
        return $_field("job", new CiJobCgBuilder(), selection, new JobArgs(), options);
    }

    /**
     * One job belonging to the project, selected by ID.
     */
    public ProjectCgBuilder job(CiJobCgBuilder selection, Consumer<JobArgs> options) {
        return $_field("job", selection, new JobArgs(), options);
    }

    /**
     * CI/CD job analytics for the project. Returns an error if ClickHouse is not configured. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder jobAnalytics(Consumer<CiJobAnalyticsConnectionCgBuilder> selection) {
        return $_field("jobAnalytics", new CiJobAnalyticsConnectionCgBuilder(), selection);
    }

    /**
     * CI/CD job analytics for the project. Returns an error if ClickHouse is not configured. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder jobAnalytics(CiJobAnalyticsConnectionCgBuilder selection) {
        return $_field("jobAnalytics", selection);
    }

    /**
     * CI/CD job analytics for the project. Returns an error if ClickHouse is not configured. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder jobAnalytics(Consumer<CiJobAnalyticsConnectionCgBuilder> selection, Consumer<JobAnalyticsArgs> options) {
        return $_field("jobAnalytics", new CiJobAnalyticsConnectionCgBuilder(), selection, new JobAnalyticsArgs(), options);
    }

    /**
     * CI/CD job analytics for the project. Returns an error if ClickHouse is not configured. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder jobAnalytics(CiJobAnalyticsConnectionCgBuilder selection, Consumer<JobAnalyticsArgs> options) {
        return $_field("jobAnalytics", selection, new JobAnalyticsArgs(), options);
    }

    /**
     * Jobs of a project. This field can only be resolved for one project in any single request.
     */
    public ProjectCgBuilder jobs(Consumer<CiJobConnectionCgBuilder> selection) {
        return $_field("jobs", new CiJobConnectionCgBuilder(), selection);
    }

    /**
     * Jobs of a project. This field can only be resolved for one project in any single request.
     */
    public ProjectCgBuilder jobs(CiJobConnectionCgBuilder selection) {
        return $_field("jobs", selection);
    }

    /**
     * Jobs of a project. This field can only be resolved for one project in any single request.
     */
    public ProjectCgBuilder jobs(Consumer<CiJobConnectionCgBuilder> selection, Consumer<JobsArgs> options) {
        return $_field("jobs", new CiJobConnectionCgBuilder(), selection, new JobsArgs(), options);
    }

    /**
     * Jobs of a project. This field can only be resolved for one project in any single request.
     */
    public ProjectCgBuilder jobs(CiJobConnectionCgBuilder selection, Consumer<JobsArgs> options) {
        return $_field("jobs", selection, new JobsArgs(), options);
    }

    /**
     * Indicates if CI/CD pipeline jobs are enabled for the current user.
     */
    public ProjectCgBuilder jobsEnabled() {
        return $_field("jobsEnabled");
    }

    /**
     * Indicates if CI/CD pipeline jobs are enabled for the current user.
     */
    public ProjectCgBuilder jobsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label available on the project.
     */
    public ProjectCgBuilder label(Consumer<LabelCgBuilder> selection) {
        return $_field("label", new LabelCgBuilder(), selection);
    }

    /**
     * Label available on the project.
     */
    public ProjectCgBuilder label(LabelCgBuilder selection) {
        return $_field("label", selection);
    }

    /**
     * Label available on the project.
     */
    public ProjectCgBuilder label(Consumer<LabelCgBuilder> selection, Consumer<LabelArgs> options) {
        return $_field("label", new LabelCgBuilder(), selection, new LabelArgs(), options);
    }

    /**
     * Label available on the project.
     */
    public ProjectCgBuilder label(LabelCgBuilder selection, Consumer<LabelArgs> options) {
        return $_field("label", selection, new LabelArgs(), options);
    }

    /**
     * Labels available on this project.
     */
    public ProjectCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection);
    }

    /**
     * Labels available on this project.
     */
    public ProjectCgBuilder labels(LabelConnectionCgBuilder selection) {
        return $_field("labels", selection);
    }

    /**
     * Labels available on this project.
     */
    public ProjectCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection, Consumer<LabelsArgs> options) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection, new LabelsArgs(), options);
    }

    /**
     * Labels available on this project.
     */
    public ProjectCgBuilder labels(LabelConnectionCgBuilder selection, Consumer<LabelsArgs> options) {
        return $_field("labels", selection, new LabelsArgs(), options);
    }

    /**
     * Programming languages used in the project.
     */
    public ProjectCgBuilder languages(Consumer<RepositoryLanguageCgBuilder> selection) {
        return $_field("languages", new RepositoryLanguageCgBuilder(), selection);
    }

    /**
     * Programming languages used in the project.
     */
    public ProjectCgBuilder languages(RepositoryLanguageCgBuilder selection) {
        return $_field("languages", selection);
    }

    /**
     * Programming languages used in the project.
     */
    public ProjectCgBuilder languages(Consumer<RepositoryLanguageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("languages", new RepositoryLanguageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Programming languages used in the project.
     */
    public ProjectCgBuilder languages(RepositoryLanguageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("languages", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the project last activity.
     */
    public ProjectCgBuilder lastActivityAt() {
        return $_field("lastActivityAt");
    }

    /**
     * Timestamp of the project last activity.
     */
    public ProjectCgBuilder lastActivityAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastActivityAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the project has Large File Storage (LFS) enabled.
     */
    public ProjectCgBuilder lfsEnabled() {
        return $_field("lfsEnabled");
    }

    /**
     * Indicates if the project has Large File Storage (LFS) enabled.
     */
    public ProjectCgBuilder lfsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lfsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Check whether a licensed feature is available. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder licensedFeatureAvailability(Consumer<LicensedFeatureAvailabilityCgBuilder> selection) {
        return $_field("licensedFeatureAvailability", new LicensedFeatureAvailabilityCgBuilder(), selection);
    }

    /**
     * Check whether a licensed feature is available. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder licensedFeatureAvailability(LicensedFeatureAvailabilityCgBuilder selection) {
        return $_field("licensedFeatureAvailability", selection);
    }

    /**
     * Check whether a licensed feature is available. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder licensedFeatureAvailability(Consumer<LicensedFeatureAvailabilityCgBuilder> selection, Consumer<LicensedFeatureAvailabilityArgs> options) {
        return $_field("licensedFeatureAvailability", new LicensedFeatureAvailabilityCgBuilder(), selection, new LicensedFeatureAvailabilityArgs(), options);
    }

    /**
     * Check whether a licensed feature is available. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder licensedFeatureAvailability(LicensedFeatureAvailabilityCgBuilder selection, Consumer<LicensedFeatureAvailabilityArgs> options) {
        return $_field("licensedFeatureAvailability", selection, new LicensedFeatureAvailabilityArgs(), options);
    }

    /**
     * Indicates if the project or any ancestor is scheduled for deletion. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ProjectCgBuilder markedForDeletion() {
        return $_field("markedForDeletion");
    }

    /**
     * Indicates if the project or any ancestor is scheduled for deletion. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ProjectCgBuilder markedForDeletion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("markedForDeletion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when project was scheduled to be deleted. Introduced in GitLab 16.10: Status: Experiment.
     */
    public ProjectCgBuilder markedForDeletionOn() {
        return $_field("markedForDeletionOn");
    }

    /**
     * Date when project was scheduled to be deleted. Introduced in GitLab 16.10: Status: Experiment.
     */
    public ProjectCgBuilder markedForDeletionOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("markedForDeletionOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum access level of the current user in the project.
     */
    public ProjectCgBuilder maxAccessLevel(Consumer<AccessLevelCgBuilder> selection) {
        return $_field("maxAccessLevel", new AccessLevelCgBuilder(), selection);
    }

    /**
     * Maximum access level of the current user in the project.
     */
    public ProjectCgBuilder maxAccessLevel(AccessLevelCgBuilder selection) {
        return $_field("maxAccessLevel", selection);
    }

    /**
     * Maximum access level of the current user in the project.
     */
    public ProjectCgBuilder maxAccessLevel(Consumer<AccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxAccessLevel", new AccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum access level of the current user in the project.
     */
    public ProjectCgBuilder maxAccessLevel(AccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxAccessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Member roles available for the group. Introduced in GitLab 16.5: Status: Experiment.
     */
    public ProjectCgBuilder memberRoles(Consumer<MemberRoleConnectionCgBuilder> selection) {
        return $_field("memberRoles", new MemberRoleConnectionCgBuilder(), selection);
    }

    /**
     * Member roles available for the group. Introduced in GitLab 16.5: Status: Experiment.
     */
    public ProjectCgBuilder memberRoles(MemberRoleConnectionCgBuilder selection) {
        return $_field("memberRoles", selection);
    }

    /**
     * Member roles available for the group. Introduced in GitLab 16.5: Status: Experiment.
     */
    public ProjectCgBuilder memberRoles(Consumer<MemberRoleConnectionCgBuilder> selection, Consumer<MemberRolesArgs> options) {
        return $_field("memberRoles", new MemberRoleConnectionCgBuilder(), selection, new MemberRolesArgs(), options);
    }

    /**
     * Member roles available for the group. Introduced in GitLab 16.5: Status: Experiment.
     */
    public ProjectCgBuilder memberRoles(MemberRoleConnectionCgBuilder selection, Consumer<MemberRolesArgs> options) {
        return $_field("memberRoles", selection, new MemberRolesArgs(), options);
    }

    /**
     * Template used to create merge commit message in merge requests.
     */
    public ProjectCgBuilder mergeCommitTemplate() {
        return $_field("mergeCommitTemplate");
    }

    /**
     * Template used to create merge commit message in merge requests.
     */
    public ProjectCgBuilder mergeCommitTemplate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeCommitTemplate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A single merge request of the project.
     */
    public ProjectCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection);
    }

    /**
     * A single merge request of the project.
     */
    public ProjectCgBuilder mergeRequest(MergeRequestCgBuilder selection) {
        return $_field("mergeRequest", selection);
    }

    /**
     * A single merge request of the project.
     */
    public ProjectCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection, Consumer<MergeRequestArgs> options) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection, new MergeRequestArgs(), options);
    }

    /**
     * A single merge request of the project.
     */
    public ProjectCgBuilder mergeRequest(MergeRequestCgBuilder selection, Consumer<MergeRequestArgs> options) {
        return $_field("mergeRequest", selection, new MergeRequestArgs(), options);
    }

    /**
     * Regex used to validate the title of merge requests.
     */
    public ProjectCgBuilder mergeRequestTitleRegex() {
        return $_field("mergeRequestTitleRegex");
    }

    /**
     * Regex used to validate the title of merge requests.
     */
    public ProjectCgBuilder mergeRequestTitleRegex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestTitleRegex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the regex used to validate the title of merge requests.
     */
    public ProjectCgBuilder mergeRequestTitleRegexDescription() {
        return $_field("mergeRequestTitleRegexDescription");
    }

    /**
     * Description of the regex used to validate the title of merge requests.
     */
    public ProjectCgBuilder mergeRequestTitleRegexDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestTitleRegexDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance violations reported on merge requests merged within the project.
     */
    public ProjectCgBuilder mergeRequestViolations(Consumer<ComplianceViolationConnectionCgBuilder> selection) {
        return $_field("mergeRequestViolations", new ComplianceViolationConnectionCgBuilder(), selection);
    }

    /**
     * Compliance violations reported on merge requests merged within the project.
     */
    public ProjectCgBuilder mergeRequestViolations(ComplianceViolationConnectionCgBuilder selection) {
        return $_field("mergeRequestViolations", selection);
    }

    /**
     * Compliance violations reported on merge requests merged within the project.
     */
    public ProjectCgBuilder mergeRequestViolations(Consumer<ComplianceViolationConnectionCgBuilder> selection, Consumer<MergeRequestViolationsArgs> options) {
        return $_field("mergeRequestViolations", new ComplianceViolationConnectionCgBuilder(), selection, new MergeRequestViolationsArgs(), options);
    }

    /**
     * Compliance violations reported on merge requests merged within the project.
     */
    public ProjectCgBuilder mergeRequestViolations(ComplianceViolationConnectionCgBuilder selection, Consumer<MergeRequestViolationsArgs> options) {
        return $_field("mergeRequestViolations", selection, new MergeRequestViolationsArgs(), options);
    }

    /**
     * Merge requests of the project.
     */
    public ProjectCgBuilder mergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("mergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests of the project.
     */
    public ProjectCgBuilder mergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("mergeRequests", selection);
    }

    /**
     * Merge requests of the project.
     */
    public ProjectCgBuilder mergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<MergeRequestsArgs> options) {
        return $_field("mergeRequests", new MergeRequestConnectionCgBuilder(), selection, new MergeRequestsArgs(), options);
    }

    /**
     * Merge requests of the project.
     */
    public ProjectCgBuilder mergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<MergeRequestsArgs> options) {
        return $_field("mergeRequests", selection, new MergeRequestsArgs(), options);
    }

    /**
     * Access level required for merge requests access.
     */
    public ProjectCgBuilder mergeRequestsAccessLevel(Consumer<ProjectFeatureAccessCgBuilder> selection) {
        return $_field("mergeRequestsAccessLevel", new ProjectFeatureAccessCgBuilder(), selection);
    }

    /**
     * Access level required for merge requests access.
     */
    public ProjectCgBuilder mergeRequestsAccessLevel(ProjectFeatureAccessCgBuilder selection) {
        return $_field("mergeRequestsAccessLevel", selection);
    }

    /**
     * Access level required for merge requests access.
     */
    public ProjectCgBuilder mergeRequestsAccessLevel(Consumer<ProjectFeatureAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsAccessLevel", new ProjectFeatureAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Access level required for merge requests access.
     */
    public ProjectCgBuilder mergeRequestsAccessLevel(ProjectFeatureAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsAccessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if merge requests of a forked project target the fork itself by default instead of the upstream project.
     */
    public ProjectCgBuilder mergeRequestsDefaultTargetSelf() {
        return $_field("mergeRequestsDefaultTargetSelf");
    }

    /**
     * Indicates if merge requests of a forked project target the fork itself by default instead of the upstream project.
     */
    public ProjectCgBuilder mergeRequestsDefaultTargetSelf(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsDefaultTargetSelf", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates that committers of the given merge request cannot approve.
     */
    public ProjectCgBuilder mergeRequestsDisableCommittersApproval() {
        return $_field("mergeRequestsDisableCommittersApproval");
    }

    /**
     * Indicates that committers of the given merge request cannot approve.
     */
    public ProjectCgBuilder mergeRequestsDisableCommittersApproval(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsDisableCommittersApproval", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if Merge requests are enabled for the current user
     */
    public ProjectCgBuilder mergeRequestsEnabled() {
        return $_field("mergeRequestsEnabled");
    }

    /**
     * Indicates if Merge requests are enabled for the current user
     */
    public ProjectCgBuilder mergeRequestsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if no merge commits should be created and all merges should instead be fast-forwarded, which means that merging is only allowed if the branch could be fast-forwarded.
     */
    public ProjectCgBuilder mergeRequestsFfOnlyEnabled() {
        return $_field("mergeRequestsFfOnlyEnabled");
    }

    /**
     * Indicates if no merge commits should be created and all merges should instead be fast-forwarded, which means that merging is only allowed if the branch could be fast-forwarded.
     */
    public ProjectCgBuilder mergeRequestsFfOnlyEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsFfOnlyEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge trains available to the project. Introduced in GitLab 17.1: Status: Experiment.
     */
    public ProjectCgBuilder mergeTrains(Consumer<MergeTrainConnectionCgBuilder> selection) {
        return $_field("mergeTrains", new MergeTrainConnectionCgBuilder(), selection);
    }

    /**
     * Merge trains available to the project. Introduced in GitLab 17.1: Status: Experiment.
     */
    public ProjectCgBuilder mergeTrains(MergeTrainConnectionCgBuilder selection) {
        return $_field("mergeTrains", selection);
    }

    /**
     * Merge trains available to the project. Introduced in GitLab 17.1: Status: Experiment.
     */
    public ProjectCgBuilder mergeTrains(Consumer<MergeTrainConnectionCgBuilder> selection, Consumer<MergeTrainsArgs> options) {
        return $_field("mergeTrains", new MergeTrainConnectionCgBuilder(), selection, new MergeTrainsArgs(), options);
    }

    /**
     * Merge trains available to the project. Introduced in GitLab 17.1: Status: Experiment.
     */
    public ProjectCgBuilder mergeTrains(MergeTrainConnectionCgBuilder selection, Consumer<MergeTrainsArgs> options) {
        return $_field("mergeTrains", selection, new MergeTrainsArgs(), options);
    }

    /**
     * Milestones of the project.
     */
    public ProjectCgBuilder milestones(Consumer<MilestoneConnectionCgBuilder> selection) {
        return $_field("milestones", new MilestoneConnectionCgBuilder(), selection);
    }

    /**
     * Milestones of the project.
     */
    public ProjectCgBuilder milestones(MilestoneConnectionCgBuilder selection) {
        return $_field("milestones", selection);
    }

    /**
     * Milestones of the project.
     */
    public ProjectCgBuilder milestones(Consumer<MilestoneConnectionCgBuilder> selection, Consumer<MilestonesArgs> options) {
        return $_field("milestones", new MilestoneConnectionCgBuilder(), selection, new MilestonesArgs(), options);
    }

    /**
     * Milestones of the project.
     */
    public ProjectCgBuilder milestones(MilestoneConnectionCgBuilder selection, Consumer<MilestonesArgs> options) {
        return $_field("milestones", selection, new MilestonesArgs(), options);
    }

    /**
     * Find machine learning experiments
     */
    public ProjectCgBuilder mlExperiments(Consumer<MlExperimentConnectionCgBuilder> selection) {
        return $_field("mlExperiments", new MlExperimentConnectionCgBuilder(), selection);
    }

    /**
     * Find machine learning experiments
     */
    public ProjectCgBuilder mlExperiments(MlExperimentConnectionCgBuilder selection) {
        return $_field("mlExperiments", selection);
    }

    /**
     * Find machine learning experiments
     */
    public ProjectCgBuilder mlExperiments(Consumer<MlExperimentConnectionCgBuilder> selection, Consumer<MlExperimentsArgs> options) {
        return $_field("mlExperiments", new MlExperimentConnectionCgBuilder(), selection, new MlExperimentsArgs(), options);
    }

    /**
     * Find machine learning experiments
     */
    public ProjectCgBuilder mlExperiments(MlExperimentConnectionCgBuilder selection, Consumer<MlExperimentsArgs> options) {
        return $_field("mlExperiments", selection, new MlExperimentsArgs(), options);
    }

    /**
     * Finds machine learning models Introduced in GitLab 16.8: Status: Experiment.
     */
    public ProjectCgBuilder mlModels(Consumer<MlModelConnectionCgBuilder> selection) {
        return $_field("mlModels", new MlModelConnectionCgBuilder(), selection);
    }

    /**
     * Finds machine learning models Introduced in GitLab 16.8: Status: Experiment.
     */
    public ProjectCgBuilder mlModels(MlModelConnectionCgBuilder selection) {
        return $_field("mlModels", selection);
    }

    /**
     * Finds machine learning models Introduced in GitLab 16.8: Status: Experiment.
     */
    public ProjectCgBuilder mlModels(Consumer<MlModelConnectionCgBuilder> selection, Consumer<MlModelsArgs> options) {
        return $_field("mlModels", new MlModelConnectionCgBuilder(), selection, new MlModelsArgs(), options);
    }

    /**
     * Finds machine learning models Introduced in GitLab 16.8: Status: Experiment.
     */
    public ProjectCgBuilder mlModels(MlModelConnectionCgBuilder selection, Consumer<MlModelsArgs> options) {
        return $_field("mlModels", selection, new MlModelsArgs(), options);
    }

    /**
     * Name of the project without the namespace.
     */
    public ProjectCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the project without the namespace.
     */
    public ProjectCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the project including the namespace.
     */
    public ProjectCgBuilder nameWithNamespace() {
        return $_field("nameWithNamespace");
    }

    /**
     * Name of the project including the namespace.
     */
    public ProjectCgBuilder nameWithNamespace(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nameWithNamespace", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace of the project.
     */
    public ProjectCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace of the project.
     */
    public ProjectCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace of the project.
     */
    public ProjectCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace of the project.
     */
    public ProjectCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environments for this project with nested folders, can only be resolved for one project in any single request
     */
    public ProjectCgBuilder nestedEnvironments(Consumer<NestedEnvironmentConnectionCgBuilder> selection) {
        return $_field("nestedEnvironments", new NestedEnvironmentConnectionCgBuilder(), selection);
    }

    /**
     * Environments for this project with nested folders, can only be resolved for one project in any single request
     */
    public ProjectCgBuilder nestedEnvironments(NestedEnvironmentConnectionCgBuilder selection) {
        return $_field("nestedEnvironments", selection);
    }

    /**
     * Environments for this project with nested folders, can only be resolved for one project in any single request
     */
    public ProjectCgBuilder nestedEnvironments(Consumer<NestedEnvironmentConnectionCgBuilder> selection, Consumer<NestedEnvironmentsArgs> options) {
        return $_field("nestedEnvironments", new NestedEnvironmentConnectionCgBuilder(), selection, new NestedEnvironmentsArgs(), options);
    }

    /**
     * Environments for this project with nested folders, can only be resolved for one project in any single request
     */
    public ProjectCgBuilder nestedEnvironments(NestedEnvironmentConnectionCgBuilder selection, Consumer<NestedEnvironmentsArgs> options) {
        return $_field("nestedEnvironments", selection, new NestedEnvironmentsArgs(), options);
    }

    /**
     * Logs attached to the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder observabilityLogsLinks(Consumer<ObservabilityLogConnectionCgBuilder> selection) {
        return $_field("observabilityLogsLinks", new ObservabilityLogConnectionCgBuilder(), selection);
    }

    /**
     * Logs attached to the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder observabilityLogsLinks(ObservabilityLogConnectionCgBuilder selection) {
        return $_field("observabilityLogsLinks", selection);
    }

    /**
     * Logs attached to the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder observabilityLogsLinks(Consumer<ObservabilityLogConnectionCgBuilder> selection, Consumer<ObservabilityLogsLinksArgs> options) {
        return $_field("observabilityLogsLinks", new ObservabilityLogConnectionCgBuilder(), selection, new ObservabilityLogsLinksArgs(), options);
    }

    /**
     * Logs attached to the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder observabilityLogsLinks(ObservabilityLogConnectionCgBuilder selection, Consumer<ObservabilityLogsLinksArgs> options) {
        return $_field("observabilityLogsLinks", selection, new ObservabilityLogsLinksArgs(), options);
    }

    /**
     * Metrics attached to the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder observabilityMetricsLinks(Consumer<ObservabilityMetricConnectionCgBuilder> selection) {
        return $_field("observabilityMetricsLinks", new ObservabilityMetricConnectionCgBuilder(), selection);
    }

    /**
     * Metrics attached to the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder observabilityMetricsLinks(ObservabilityMetricConnectionCgBuilder selection) {
        return $_field("observabilityMetricsLinks", selection);
    }

    /**
     * Metrics attached to the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder observabilityMetricsLinks(Consumer<ObservabilityMetricConnectionCgBuilder> selection, Consumer<ObservabilityMetricsLinksArgs> options) {
        return $_field("observabilityMetricsLinks", new ObservabilityMetricConnectionCgBuilder(), selection, new ObservabilityMetricsLinksArgs(), options);
    }

    /**
     * Metrics attached to the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder observabilityMetricsLinks(ObservabilityMetricConnectionCgBuilder selection, Consumer<ObservabilityMetricsLinksArgs> options) {
        return $_field("observabilityMetricsLinks", selection, new ObservabilityMetricsLinksArgs(), options);
    }

    /**
     * Traces attached to the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder observabilityTracesLinks(Consumer<ObservabilityTraceConnectionCgBuilder> selection) {
        return $_field("observabilityTracesLinks", new ObservabilityTraceConnectionCgBuilder(), selection);
    }

    /**
     * Traces attached to the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder observabilityTracesLinks(ObservabilityTraceConnectionCgBuilder selection) {
        return $_field("observabilityTracesLinks", selection);
    }

    /**
     * Traces attached to the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder observabilityTracesLinks(Consumer<ObservabilityTraceConnectionCgBuilder> selection, Consumer<ObservabilityTracesLinksArgs> options) {
        return $_field("observabilityTracesLinks", new ObservabilityTraceConnectionCgBuilder(), selection, new ObservabilityTracesLinksArgs(), options);
    }

    /**
     * Traces attached to the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder observabilityTracesLinks(ObservabilityTraceConnectionCgBuilder selection, Consumer<ObservabilityTracesLinksArgs> options) {
        return $_field("observabilityTracesLinks", selection, new ObservabilityTracesLinksArgs(), options);
    }

    /**
     * Indicates if merge requests of the project can only be merged when all the discussions are resolved.
     */
    public ProjectCgBuilder onlyAllowMergeIfAllDiscussionsAreResolved() {
        return $_field("onlyAllowMergeIfAllDiscussionsAreResolved");
    }

    /**
     * Indicates if merge requests of the project can only be merged when all the discussions are resolved.
     */
    public ProjectCgBuilder onlyAllowMergeIfAllDiscussionsAreResolved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("onlyAllowMergeIfAllDiscussionsAreResolved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates that merges of merge requests should be blocked unless all status checks have passed.
     */
    public ProjectCgBuilder onlyAllowMergeIfAllStatusChecksPassed() {
        return $_field("onlyAllowMergeIfAllStatusChecksPassed");
    }

    /**
     * Indicates that merges of merge requests should be blocked unless all status checks have passed.
     */
    public ProjectCgBuilder onlyAllowMergeIfAllStatusChecksPassed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("onlyAllowMergeIfAllStatusChecksPassed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if merge requests of the project can only be merged with successful jobs.
     */
    public ProjectCgBuilder onlyAllowMergeIfPipelineSucceeds() {
        return $_field("onlyAllowMergeIfPipelineSucceeds");
    }

    /**
     * Indicates if merge requests of the project can only be merged with successful jobs.
     */
    public ProjectCgBuilder onlyAllowMergeIfPipelineSucceeds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("onlyAllowMergeIfPipelineSucceeds", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of open issues for the project.
     */
    public ProjectCgBuilder openIssuesCount() {
        return $_field("openIssuesCount");
    }

    /**
     * Number of open issues for the project.
     */
    public ProjectCgBuilder openIssuesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openIssuesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of open merge requests for the project.
     */
    public ProjectCgBuilder openMergeRequestsCount() {
        return $_field("openMergeRequestsCount");
    }

    /**
     * Number of open merge requests for the project.
     */
    public ProjectCgBuilder openMergeRequestsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openMergeRequestsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit data of the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder orbit(Consumer<OrbitNamespaceCgBuilder> selection) {
        return $_field("orbit", new OrbitNamespaceCgBuilder(), selection);
    }

    /**
     * Orbit data of the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder orbit(OrbitNamespaceCgBuilder selection) {
        return $_field("orbit", selection);
    }

    /**
     * Orbit data of the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder orbit(Consumer<OrbitNamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("orbit", new OrbitNamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit data of the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder orbit(OrbitNamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("orbit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path for editing project at the organization level. Introduced in GitLab 16.11: Status: Experiment.
     */
    public ProjectCgBuilder organizationEditPath() {
        return $_field("organizationEditPath");
    }

    /**
     * Path for editing project at the organization level. Introduced in GitLab 16.11: Status: Experiment.
     */
    public ProjectCgBuilder organizationEditPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organizationEditPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Packages of the project.
     */
    public ProjectCgBuilder packages(Consumer<PackageConnectionCgBuilder> selection) {
        return $_field("packages", new PackageConnectionCgBuilder(), selection);
    }

    /**
     * Packages of the project.
     */
    public ProjectCgBuilder packages(PackageConnectionCgBuilder selection) {
        return $_field("packages", selection);
    }

    /**
     * Packages of the project.
     */
    public ProjectCgBuilder packages(Consumer<PackageConnectionCgBuilder> selection, Consumer<PackagesArgs> options) {
        return $_field("packages", new PackageConnectionCgBuilder(), selection, new PackagesArgs(), options);
    }

    /**
     * Packages of the project.
     */
    public ProjectCgBuilder packages(PackageConnectionCgBuilder selection, Consumer<PackagesArgs> options) {
        return $_field("packages", selection, new PackagesArgs(), options);
    }

    /**
     * Packages cleanup policy for the project.
     */
    public ProjectCgBuilder packagesCleanupPolicy(Consumer<PackagesCleanupPolicyCgBuilder> selection) {
        return $_field("packagesCleanupPolicy", new PackagesCleanupPolicyCgBuilder(), selection);
    }

    /**
     * Packages cleanup policy for the project.
     */
    public ProjectCgBuilder packagesCleanupPolicy(PackagesCleanupPolicyCgBuilder selection) {
        return $_field("packagesCleanupPolicy", selection);
    }

    /**
     * Packages cleanup policy for the project.
     */
    public ProjectCgBuilder packagesCleanupPolicy(Consumer<PackagesCleanupPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packagesCleanupPolicy", new PackagesCleanupPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Packages cleanup policy for the project.
     */
    public ProjectCgBuilder packagesCleanupPolicy(PackagesCleanupPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packagesCleanupPolicy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Packages protection rules for the project. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectCgBuilder packagesProtectionRules(Consumer<PackagesProtectionRuleConnectionCgBuilder> selection) {
        return $_field("packagesProtectionRules", new PackagesProtectionRuleConnectionCgBuilder(), selection);
    }

    /**
     * Packages protection rules for the project. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectCgBuilder packagesProtectionRules(PackagesProtectionRuleConnectionCgBuilder selection) {
        return $_field("packagesProtectionRules", selection);
    }

    /**
     * Packages protection rules for the project. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectCgBuilder packagesProtectionRules(Consumer<PackagesProtectionRuleConnectionCgBuilder> selection, Consumer<PackagesProtectionRulesArgs> options) {
        return $_field("packagesProtectionRules", new PackagesProtectionRuleConnectionCgBuilder(), selection, new PackagesProtectionRulesArgs(), options);
    }

    /**
     * Packages protection rules for the project. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectCgBuilder packagesProtectionRules(PackagesProtectionRuleConnectionCgBuilder selection, Consumer<PackagesProtectionRulesArgs> options) {
        return $_field("packagesProtectionRules", selection, new PackagesProtectionRulesArgs(), options);
    }

    /**
     * List of the project's Pages Deployments.
     */
    public ProjectCgBuilder pagesDeployments(Consumer<PagesDeploymentConnectionCgBuilder> selection) {
        return $_field("pagesDeployments", new PagesDeploymentConnectionCgBuilder(), selection);
    }

    /**
     * List of the project's Pages Deployments.
     */
    public ProjectCgBuilder pagesDeployments(PagesDeploymentConnectionCgBuilder selection) {
        return $_field("pagesDeployments", selection);
    }

    /**
     * List of the project's Pages Deployments.
     */
    public ProjectCgBuilder pagesDeployments(Consumer<PagesDeploymentConnectionCgBuilder> selection, Consumer<PagesDeploymentsArgs> options) {
        return $_field("pagesDeployments", new PagesDeploymentConnectionCgBuilder(), selection, new PagesDeploymentsArgs(), options);
    }

    /**
     * List of the project's Pages Deployments.
     */
    public ProjectCgBuilder pagesDeployments(PagesDeploymentConnectionCgBuilder selection, Consumer<PagesDeploymentsArgs> options) {
        return $_field("pagesDeployments", selection, new PagesDeploymentsArgs(), options);
    }

    /**
     * Project's Pages site redirects unsecured connections to HTTPS.
     */
    public ProjectCgBuilder pagesForceHttps() {
        return $_field("pagesForceHttps");
    }

    /**
     * Project's Pages site redirects unsecured connections to HTTPS.
     */
    public ProjectCgBuilder pagesForceHttps(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pagesForceHttps", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project's Pages site uses a unique subdomain.
     */
    public ProjectCgBuilder pagesUseUniqueDomain() {
        return $_field("pagesUseUniqueDomain");
    }

    /**
     * Project's Pages site uses a unique subdomain.
     */
    public ProjectCgBuilder pagesUseUniqueDomain(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pagesUseUniqueDomain", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the project.
     */
    public ProjectCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the project.
     */
    public ProjectCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The project's path locks.
     */
    public ProjectCgBuilder pathLocks(Consumer<PathLockConnectionCgBuilder> selection) {
        return $_field("pathLocks", new PathLockConnectionCgBuilder(), selection);
    }

    /**
     * The project's path locks.
     */
    public ProjectCgBuilder pathLocks(PathLockConnectionCgBuilder selection) {
        return $_field("pathLocks", selection);
    }

    /**
     * The project's path locks.
     */
    public ProjectCgBuilder pathLocks(Consumer<PathLockConnectionCgBuilder> selection, Consumer<PathLocksArgs> options) {
        return $_field("pathLocks", new PathLockConnectionCgBuilder(), selection, new PathLocksArgs(), options);
    }

    /**
     * The project's path locks.
     */
    public ProjectCgBuilder pathLocks(PathLockConnectionCgBuilder selection, Consumer<PathLocksArgs> options) {
        return $_field("pathLocks", selection, new PathLocksArgs(), options);
    }

    /**
     * Pending member promotions of the project.
     */
    public ProjectCgBuilder pendingMemberApprovals(Consumer<MemberApprovalConnectionCgBuilder> selection) {
        return $_field("pendingMemberApprovals", new MemberApprovalConnectionCgBuilder(), selection);
    }

    /**
     * Pending member promotions of the project.
     */
    public ProjectCgBuilder pendingMemberApprovals(MemberApprovalConnectionCgBuilder selection) {
        return $_field("pendingMemberApprovals", selection);
    }

    /**
     * Pending member promotions of the project.
     */
    public ProjectCgBuilder pendingMemberApprovals(Consumer<MemberApprovalConnectionCgBuilder> selection, Consumer<PendingMemberApprovalsArgs> options) {
        return $_field("pendingMemberApprovals", new MemberApprovalConnectionCgBuilder(), selection, new PendingMemberApprovalsArgs(), options);
    }

    /**
     * Pending member promotions of the project.
     */
    public ProjectCgBuilder pendingMemberApprovals(MemberApprovalConnectionCgBuilder selection, Consumer<PendingMemberApprovalsArgs> options) {
        return $_field("pendingMemberApprovals", selection, new PendingMemberApprovalsArgs(), options);
    }

    /**
     * For projects pending deletion, returns the project's scheduled deletion date. For projects not pending deletion, returns a theoretical date based on current settings if marked for deletion today. Introduced in GitLab 16.11: Status: Experiment.
     */
    public ProjectCgBuilder permanentDeletionDate() {
        return $_field("permanentDeletionDate");
    }

    /**
     * For projects pending deletion, returns the project's scheduled deletion date. For projects not pending deletion, returns a theoretical date based on current settings if marked for deletion today. Introduced in GitLab 16.11: Status: Experiment.
     */
    public ProjectCgBuilder permanentDeletionDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("permanentDeletionDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline of the project. If no arguments are provided, returns the latest pipeline for the head commit on the default branch
     */
    public ProjectCgBuilder pipeline(Consumer<PipelineCgBuilder> selection) {
        return $_field("pipeline", new PipelineCgBuilder(), selection);
    }

    /**
     * Pipeline of the project. If no arguments are provided, returns the latest pipeline for the head commit on the default branch
     */
    public ProjectCgBuilder pipeline(PipelineCgBuilder selection) {
        return $_field("pipeline", selection);
    }

    /**
     * Pipeline of the project. If no arguments are provided, returns the latest pipeline for the head commit on the default branch
     */
    public ProjectCgBuilder pipeline(Consumer<PipelineCgBuilder> selection, Consumer<PipelineArgs> options) {
        return $_field("pipeline", new PipelineCgBuilder(), selection, new PipelineArgs(), options);
    }

    /**
     * Pipeline of the project. If no arguments are provided, returns the latest pipeline for the head commit on the default branch
     */
    public ProjectCgBuilder pipeline(PipelineCgBuilder selection, Consumer<PipelineArgs> options) {
        return $_field("pipeline", selection, new PipelineArgs(), options);
    }

    /**
     * Pipeline analytics.
     */
    public ProjectCgBuilder pipelineAnalytics(Consumer<PipelineAnalyticsCgBuilder> selection) {
        return $_field("pipelineAnalytics", new PipelineAnalyticsCgBuilder(), selection);
    }

    /**
     * Pipeline analytics.
     */
    public ProjectCgBuilder pipelineAnalytics(PipelineAnalyticsCgBuilder selection) {
        return $_field("pipelineAnalytics", selection);
    }

    /**
     * Pipeline analytics.
     */
    public ProjectCgBuilder pipelineAnalytics(Consumer<PipelineAnalyticsCgBuilder> selection, Consumer<PipelineAnalyticsArgs> options) {
        return $_field("pipelineAnalytics", new PipelineAnalyticsCgBuilder(), selection, new PipelineAnalyticsArgs(), options);
    }

    /**
     * Pipeline analytics.
     */
    public ProjectCgBuilder pipelineAnalytics(PipelineAnalyticsCgBuilder selection, Consumer<PipelineAnalyticsArgs> options) {
        return $_field("pipelineAnalytics", selection, new PipelineAnalyticsArgs(), options);
    }

    /**
     * Pipeline counts of the project.
     */
    public ProjectCgBuilder pipelineCounts(Consumer<PipelineCountsCgBuilder> selection) {
        return $_field("pipelineCounts", new PipelineCountsCgBuilder(), selection);
    }

    /**
     * Pipeline counts of the project.
     */
    public ProjectCgBuilder pipelineCounts(PipelineCountsCgBuilder selection) {
        return $_field("pipelineCounts", selection);
    }

    /**
     * Pipeline counts of the project.
     */
    public ProjectCgBuilder pipelineCounts(Consumer<PipelineCountsCgBuilder> selection, Consumer<PipelineCountsArgs> options) {
        return $_field("pipelineCounts", new PipelineCountsCgBuilder(), selection, new PipelineCountsArgs(), options);
    }

    /**
     * Pipeline counts of the project.
     */
    public ProjectCgBuilder pipelineCounts(PipelineCountsCgBuilder selection, Consumer<PipelineCountsArgs> options) {
        return $_field("pipelineCounts", selection, new PipelineCountsArgs(), options);
    }

    /**
     * Pipeline Execution Policies of the project.
     */
    public ProjectCgBuilder pipelineExecutionPolicies(Consumer<PipelineExecutionPolicyConnectionCgBuilder> selection) {
        return $_field("pipelineExecutionPolicies", new PipelineExecutionPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline Execution Policies of the project.
     */
    public ProjectCgBuilder pipelineExecutionPolicies(PipelineExecutionPolicyConnectionCgBuilder selection) {
        return $_field("pipelineExecutionPolicies", selection);
    }

    /**
     * Pipeline Execution Policies of the project.
     */
    public ProjectCgBuilder pipelineExecutionPolicies(Consumer<PipelineExecutionPolicyConnectionCgBuilder> selection, Consumer<PipelineExecutionPoliciesArgs> options) {
        return $_field("pipelineExecutionPolicies", new PipelineExecutionPolicyConnectionCgBuilder(), selection, new PipelineExecutionPoliciesArgs(), options);
    }

    /**
     * Pipeline Execution Policies of the project.
     */
    public ProjectCgBuilder pipelineExecutionPolicies(PipelineExecutionPolicyConnectionCgBuilder selection, Consumer<PipelineExecutionPoliciesArgs> options) {
        return $_field("pipelineExecutionPolicies", selection, new PipelineExecutionPoliciesArgs(), options);
    }

    /**
     * Pipeline Execution Schedule Policies of the namespace.
     */
    public ProjectCgBuilder pipelineExecutionSchedulePolicies(Consumer<PipelineExecutionSchedulePolicyConnectionCgBuilder> selection) {
        return $_field("pipelineExecutionSchedulePolicies", new PipelineExecutionSchedulePolicyConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline Execution Schedule Policies of the namespace.
     */
    public ProjectCgBuilder pipelineExecutionSchedulePolicies(PipelineExecutionSchedulePolicyConnectionCgBuilder selection) {
        return $_field("pipelineExecutionSchedulePolicies", selection);
    }

    /**
     * Pipeline Execution Schedule Policies of the namespace.
     */
    public ProjectCgBuilder pipelineExecutionSchedulePolicies(Consumer<PipelineExecutionSchedulePolicyConnectionCgBuilder> selection, Consumer<PipelineExecutionSchedulePoliciesArgs> options) {
        return $_field("pipelineExecutionSchedulePolicies", new PipelineExecutionSchedulePolicyConnectionCgBuilder(), selection, new PipelineExecutionSchedulePoliciesArgs(), options);
    }

    /**
     * Pipeline Execution Schedule Policies of the namespace.
     */
    public ProjectCgBuilder pipelineExecutionSchedulePolicies(PipelineExecutionSchedulePolicyConnectionCgBuilder selection, Consumer<PipelineExecutionSchedulePoliciesArgs> options) {
        return $_field("pipelineExecutionSchedulePolicies", selection, new PipelineExecutionSchedulePoliciesArgs(), options);
    }

    /**
     * Counts of pipeline schedules by status.
     */
    public ProjectCgBuilder pipelineScheduleStatusCounts(Consumer<PipelineScheduleStatusCountCgBuilder> selection) {
        return $_field("pipelineScheduleStatusCounts", new PipelineScheduleStatusCountCgBuilder(), selection);
    }

    /**
     * Counts of pipeline schedules by status.
     */
    public ProjectCgBuilder pipelineScheduleStatusCounts(PipelineScheduleStatusCountCgBuilder selection) {
        return $_field("pipelineScheduleStatusCounts", selection);
    }

    /**
     * Counts of pipeline schedules by status.
     */
    public ProjectCgBuilder pipelineScheduleStatusCounts(Consumer<PipelineScheduleStatusCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineScheduleStatusCounts", new PipelineScheduleStatusCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Counts of pipeline schedules by status.
     */
    public ProjectCgBuilder pipelineScheduleStatusCounts(PipelineScheduleStatusCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineScheduleStatusCounts", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline schedules of the project. This field can only be resolved for one project per request.
     */
    public ProjectCgBuilder pipelineSchedules(Consumer<PipelineScheduleConnectionCgBuilder> selection) {
        return $_field("pipelineSchedules", new PipelineScheduleConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline schedules of the project. This field can only be resolved for one project per request.
     */
    public ProjectCgBuilder pipelineSchedules(PipelineScheduleConnectionCgBuilder selection) {
        return $_field("pipelineSchedules", selection);
    }

    /**
     * Pipeline schedules of the project. This field can only be resolved for one project per request.
     */
    public ProjectCgBuilder pipelineSchedules(Consumer<PipelineScheduleConnectionCgBuilder> selection, Consumer<PipelineSchedulesArgs> options) {
        return $_field("pipelineSchedules", new PipelineScheduleConnectionCgBuilder(), selection, new PipelineSchedulesArgs(), options);
    }

    /**
     * Pipeline schedules of the project. This field can only be resolved for one project per request.
     */
    public ProjectCgBuilder pipelineSchedules(PipelineScheduleConnectionCgBuilder selection, Consumer<PipelineSchedulesArgs> options) {
        return $_field("pipelineSchedules", selection, new PipelineSchedulesArgs(), options);
    }

    /**
     * List of pipeline trigger tokens. Introduced in GitLab 16.3: Status: Experiment.
     */
    public ProjectCgBuilder pipelineTriggers(Consumer<PipelineTriggerConnectionCgBuilder> selection) {
        return $_field("pipelineTriggers", new PipelineTriggerConnectionCgBuilder(), selection);
    }

    /**
     * List of pipeline trigger tokens. Introduced in GitLab 16.3: Status: Experiment.
     */
    public ProjectCgBuilder pipelineTriggers(PipelineTriggerConnectionCgBuilder selection) {
        return $_field("pipelineTriggers", selection);
    }

    /**
     * List of pipeline trigger tokens. Introduced in GitLab 16.3: Status: Experiment.
     */
    public ProjectCgBuilder pipelineTriggers(Consumer<PipelineTriggerConnectionCgBuilder> selection, Consumer<PipelineTriggersArgs> options) {
        return $_field("pipelineTriggers", new PipelineTriggerConnectionCgBuilder(), selection, new PipelineTriggersArgs(), options);
    }

    /**
     * List of pipeline trigger tokens. Introduced in GitLab 16.3: Status: Experiment.
     */
    public ProjectCgBuilder pipelineTriggers(PipelineTriggerConnectionCgBuilder selection, Consumer<PipelineTriggersArgs> options) {
        return $_field("pipelineTriggers", selection, new PipelineTriggersArgs(), options);
    }

    /**
     * Pipelines of the project.
     */
    public ProjectCgBuilder pipelines(Consumer<PipelineConnectionCgBuilder> selection) {
        return $_field("pipelines", new PipelineConnectionCgBuilder(), selection);
    }

    /**
     * Pipelines of the project.
     */
    public ProjectCgBuilder pipelines(PipelineConnectionCgBuilder selection) {
        return $_field("pipelines", selection);
    }

    /**
     * Pipelines of the project.
     */
    public ProjectCgBuilder pipelines(Consumer<PipelineConnectionCgBuilder> selection, Consumer<PipelinesArgs> options) {
        return $_field("pipelines", new PipelineConnectionCgBuilder(), selection, new PipelinesArgs(), options);
    }

    /**
     * Pipelines of the project.
     */
    public ProjectCgBuilder pipelines(PipelineConnectionCgBuilder selection, Consumer<PipelinesArgs> options) {
        return $_field("pipelines", selection, new PipelinesArgs(), options);
    }

    /**
     * Indicates whether secret push protection is on or not for the project.
     */
    public ProjectCgBuilder preReceiveSecretDetectionEnabled() {
        return $_field("preReceiveSecretDetectionEnabled");
    }

    /**
     * Indicates whether secret push protection is on or not for the project.
     */
    public ProjectCgBuilder preReceiveSecretDetectionEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("preReceiveSecretDetectionEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if an associated issue from Jira is required.
     */
    public ProjectCgBuilder preventMergeWithoutJiraIssueEnabled() {
        return $_field("preventMergeWithoutJiraIssueEnabled");
    }

    /**
     * Indicates if an associated issue from Jira is required.
     */
    public ProjectCgBuilder preventMergeWithoutJiraIssueEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("preventMergeWithoutJiraIssueEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if a link to create or view a merge request should display after a push to Git repositories of the project from the command line.
     */
    public ProjectCgBuilder printingMergeRequestLinkEnabled() {
        return $_field("printingMergeRequestLinkEnabled");
    }

    /**
     * Indicates if a link to create or view a merge request should display after a push to Git repositories of the project from the command line.
     */
    public ProjectCgBuilder printingMergeRequestLinkEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("printingMergeRequestLinkEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Members of the project.
     */
    public ProjectCgBuilder projectMembers(Consumer<MemberInterfaceConnectionCgBuilder> selection) {
        return $_field("projectMembers", new MemberInterfaceConnectionCgBuilder(), selection);
    }

    /**
     * Members of the project.
     */
    public ProjectCgBuilder projectMembers(MemberInterfaceConnectionCgBuilder selection) {
        return $_field("projectMembers", selection);
    }

    /**
     * Members of the project.
     */
    public ProjectCgBuilder projectMembers(Consumer<MemberInterfaceConnectionCgBuilder> selection, Consumer<ProjectMembersArgs> options) {
        return $_field("projectMembers", new MemberInterfaceConnectionCgBuilder(), selection, new ProjectMembersArgs(), options);
    }

    /**
     * Members of the project.
     */
    public ProjectCgBuilder projectMembers(MemberInterfaceConnectionCgBuilder selection, Consumer<ProjectMembersArgs> options) {
        return $_field("projectMembers", selection, new ProjectMembersArgs(), options);
    }

    /**
     * Plan limits for the current project. Introduced in GitLab 16.9: Status: Experiment.
     */
    public ProjectCgBuilder projectPlanLimits(Consumer<ProjectPlanLimitsCgBuilder> selection) {
        return $_field("projectPlanLimits", new ProjectPlanLimitsCgBuilder(), selection);
    }

    /**
     * Plan limits for the current project. Introduced in GitLab 16.9: Status: Experiment.
     */
    public ProjectCgBuilder projectPlanLimits(ProjectPlanLimitsCgBuilder selection) {
        return $_field("projectPlanLimits", selection);
    }

    /**
     * Plan limits for the current project. Introduced in GitLab 16.9: Status: Experiment.
     */
    public ProjectCgBuilder projectPlanLimits(Consumer<ProjectPlanLimitsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectPlanLimits", new ProjectPlanLimitsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Plan limits for the current project. Introduced in GitLab 16.9: Status: Experiment.
     */
    public ProjectCgBuilder projectPlanLimits(ProjectPlanLimitsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectPlanLimits", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of unprotected branches, ignoring any wildcard branch rules. Introduced in GitLab 16.9: Status: Experiment.
     */
    public ProjectCgBuilder protectableBranches() {
        return $_field("protectableBranches");
    }

    /**
     * List of unprotected branches, ignoring any wildcard branch rules. Introduced in GitLab 16.9: Status: Experiment.
     */
    public ProjectCgBuilder protectableBranches(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("protectableBranches", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if there is public access to pipelines and job details of the project, including output logs and artifacts.
     */
    public ProjectCgBuilder publicJobs() {
        return $_field("publicJobs");
    }

    /**
     * Indicates if there is public access to pipelines and job details of the project, including output logs and artifacts.
     */
    public ProjectCgBuilder publicJobs(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("publicJobs", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project's push rules settings.
     */
    public ProjectCgBuilder pushRules(Consumer<PushRulesCgBuilder> selection) {
        return $_field("pushRules", new PushRulesCgBuilder(), selection);
    }

    /**
     * Project's push rules settings.
     */
    public ProjectCgBuilder pushRules(PushRulesCgBuilder selection) {
        return $_field("pushRules", selection);
    }

    /**
     * Project's push rules settings.
     */
    public ProjectCgBuilder pushRules(Consumer<PushRulesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pushRules", new PushRulesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project's push rules settings.
     */
    public ProjectCgBuilder pushRules(PushRulesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pushRules", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of recently visited boards of the project. Maximum size is 4.
     */
    public ProjectCgBuilder recentIssueBoards(Consumer<BoardConnectionCgBuilder> selection) {
        return $_field("recentIssueBoards", new BoardConnectionCgBuilder(), selection);
    }

    /**
     * List of recently visited boards of the project. Maximum size is 4.
     */
    public ProjectCgBuilder recentIssueBoards(BoardConnectionCgBuilder selection) {
        return $_field("recentIssueBoards", selection);
    }

    /**
     * List of recently visited boards of the project. Maximum size is 4.
     */
    public ProjectCgBuilder recentIssueBoards(Consumer<BoardConnectionCgBuilder> selection, Consumer<RecentIssueBoardsArgs> options) {
        return $_field("recentIssueBoards", new BoardConnectionCgBuilder(), selection, new RecentIssueBoardsArgs(), options);
    }

    /**
     * List of recently visited boards of the project. Maximum size is 4.
     */
    public ProjectCgBuilder recentIssueBoards(BoardConnectionCgBuilder selection, Consumer<RecentIssueBoardsArgs> options) {
        return $_field("recentIssueBoards", selection, new RecentIssueBoardsArgs(), options);
    }

    /**
     * A single release of the project.
     */
    public ProjectCgBuilder release(Consumer<ReleaseCgBuilder> selection) {
        return $_field("release", new ReleaseCgBuilder(), selection);
    }

    /**
     * A single release of the project.
     */
    public ProjectCgBuilder release(ReleaseCgBuilder selection) {
        return $_field("release", selection);
    }

    /**
     * A single release of the project.
     */
    public ProjectCgBuilder release(Consumer<ReleaseCgBuilder> selection, Consumer<ReleaseArgs> options) {
        return $_field("release", new ReleaseCgBuilder(), selection, new ReleaseArgs(), options);
    }

    /**
     * A single release of the project.
     */
    public ProjectCgBuilder release(ReleaseCgBuilder selection, Consumer<ReleaseArgs> options) {
        return $_field("release", selection, new ReleaseArgs(), options);
    }

    /**
     * Releases of the project.
     */
    public ProjectCgBuilder releases(Consumer<ReleaseConnectionCgBuilder> selection) {
        return $_field("releases", new ReleaseConnectionCgBuilder(), selection);
    }

    /**
     * Releases of the project.
     */
    public ProjectCgBuilder releases(ReleaseConnectionCgBuilder selection) {
        return $_field("releases", selection);
    }

    /**
     * Releases of the project.
     */
    public ProjectCgBuilder releases(Consumer<ReleaseConnectionCgBuilder> selection, Consumer<ReleasesArgs> options) {
        return $_field("releases", new ReleaseConnectionCgBuilder(), selection, new ReleasesArgs(), options);
    }

    /**
     * Releases of the project.
     */
    public ProjectCgBuilder releases(ReleaseConnectionCgBuilder selection, Consumer<ReleasesArgs> options) {
        return $_field("releases", selection, new ReleasesArgs(), options);
    }

    /**
     * Indicates if `Delete source branch` option should be enabled by default for all new merge requests of the project.
     */
    public ProjectCgBuilder removeSourceBranchAfterMerge() {
        return $_field("removeSourceBranchAfterMerge");
    }

    /**
     * Indicates if `Delete source branch` option should be enabled by default for all new merge requests of the project.
     */
    public ProjectCgBuilder removeSourceBranchAfterMerge(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("removeSourceBranchAfterMerge", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git repository of the project.
     */
    public ProjectCgBuilder repository(Consumer<RepositoryCgBuilder> selection) {
        return $_field("repository", new RepositoryCgBuilder(), selection);
    }

    /**
     * Git repository of the project.
     */
    public ProjectCgBuilder repository(RepositoryCgBuilder selection) {
        return $_field("repository", selection);
    }

    /**
     * Git repository of the project.
     */
    public ProjectCgBuilder repository(Consumer<RepositoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repository", new RepositoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git repository of the project.
     */
    public ProjectCgBuilder repository(RepositoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repository", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of repository that exceeds the limit in bytes.
     */
    public ProjectCgBuilder repositorySizeExcess() {
        return $_field("repositorySizeExcess");
    }

    /**
     * Size of repository that exceeds the limit in bytes.
     */
    public ProjectCgBuilder repositorySizeExcess(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repositorySizeExcess", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if users can request member access to the project.
     */
    public ProjectCgBuilder requestAccessEnabled() {
        return $_field("requestAccessEnabled");
    }

    /**
     * Indicates if users can request member access to the project.
     */
    public ProjectCgBuilder requestAccessEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestAccessEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find a single requirement.
     */
    public ProjectCgBuilder requirement(Consumer<RequirementCgBuilder> selection) {
        return $_field("requirement", new RequirementCgBuilder(), selection);
    }

    /**
     * Find a single requirement.
     */
    public ProjectCgBuilder requirement(RequirementCgBuilder selection) {
        return $_field("requirement", selection);
    }

    /**
     * Find a single requirement.
     */
    public ProjectCgBuilder requirement(Consumer<RequirementCgBuilder> selection, Consumer<RequirementArgs> options) {
        return $_field("requirement", new RequirementCgBuilder(), selection, new RequirementArgs(), options);
    }

    /**
     * Find a single requirement.
     */
    public ProjectCgBuilder requirement(RequirementCgBuilder selection, Consumer<RequirementArgs> options) {
        return $_field("requirement", selection, new RequirementArgs(), options);
    }

    /**
     * Number of requirements for the project by their state.
     */
    public ProjectCgBuilder requirementStatesCount(Consumer<RequirementStatesCountCgBuilder> selection) {
        return $_field("requirementStatesCount", new RequirementStatesCountCgBuilder(), selection);
    }

    /**
     * Number of requirements for the project by their state.
     */
    public ProjectCgBuilder requirementStatesCount(RequirementStatesCountCgBuilder selection) {
        return $_field("requirementStatesCount", selection);
    }

    /**
     * Number of requirements for the project by their state.
     */
    public ProjectCgBuilder requirementStatesCount(Consumer<RequirementStatesCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requirementStatesCount", new RequirementStatesCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of requirements for the project by their state.
     */
    public ProjectCgBuilder requirementStatesCount(RequirementStatesCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requirementStatesCount", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find requirements.
     */
    public ProjectCgBuilder requirements(Consumer<RequirementConnectionCgBuilder> selection) {
        return $_field("requirements", new RequirementConnectionCgBuilder(), selection);
    }

    /**
     * Find requirements.
     */
    public ProjectCgBuilder requirements(RequirementConnectionCgBuilder selection) {
        return $_field("requirements", selection);
    }

    /**
     * Find requirements.
     */
    public ProjectCgBuilder requirements(Consumer<RequirementConnectionCgBuilder> selection, Consumer<RequirementsArgs> options) {
        return $_field("requirements", new RequirementConnectionCgBuilder(), selection, new RequirementsArgs(), options);
    }

    /**
     * Find requirements.
     */
    public ProjectCgBuilder requirements(RequirementConnectionCgBuilder selection, Consumer<RequirementsArgs> options) {
        return $_field("requirements", selection, new RequirementsArgs(), options);
    }

    /**
     * Top-level group of the project.
     */
    public ProjectCgBuilder rootGroup(Consumer<GroupCgBuilder> selection) {
        return $_field("rootGroup", new GroupCgBuilder(), selection);
    }

    /**
     * Top-level group of the project.
     */
    public ProjectCgBuilder rootGroup(GroupCgBuilder selection) {
        return $_field("rootGroup", selection);
    }

    /**
     * Top-level group of the project.
     */
    public ProjectCgBuilder rootGroup(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootGroup", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Top-level group of the project.
     */
    public ProjectCgBuilder rootGroup(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootGroup", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information used for provisioning the runner on a cloud provider. Returns `null` if the GitLab instance is not a SaaS instance. Introduced in GitLab 16.9: Status: Experiment.
     */
    public ProjectCgBuilder runnerCloudProvisioning(Consumer<CiRunnerCloudProvisioningCgBuilder> selection) {
        return $_field("runnerCloudProvisioning", new CiRunnerCloudProvisioningCgBuilder(), selection);
    }

    /**
     * Information used for provisioning the runner on a cloud provider. Returns `null` if the GitLab instance is not a SaaS instance. Introduced in GitLab 16.9: Status: Experiment.
     */
    public ProjectCgBuilder runnerCloudProvisioning(CiRunnerCloudProvisioningCgBuilder selection) {
        return $_field("runnerCloudProvisioning", selection);
    }

    /**
     * Information used for provisioning the runner on a cloud provider. Returns `null` if the GitLab instance is not a SaaS instance. Introduced in GitLab 16.9: Status: Experiment.
     */
    public ProjectCgBuilder runnerCloudProvisioning(Consumer<CiRunnerCloudProvisioningCgBuilder> selection, Consumer<RunnerCloudProvisioningArgs> options) {
        return $_field("runnerCloudProvisioning", new CiRunnerCloudProvisioningCgBuilder(), selection, new RunnerCloudProvisioningArgs(), options);
    }

    /**
     * Information used for provisioning the runner on a cloud provider. Returns `null` if the GitLab instance is not a SaaS instance. Introduced in GitLab 16.9: Status: Experiment.
     */
    public ProjectCgBuilder runnerCloudProvisioning(CiRunnerCloudProvisioningCgBuilder selection, Consumer<RunnerCloudProvisioningArgs> options) {
        return $_field("runnerCloudProvisioning", selection, new RunnerCloudProvisioningArgs(), options);
    }

    /**
     * Find runners visible to the current user.
     */
    public ProjectCgBuilder runners(Consumer<CiRunnerConnectionCgBuilder> selection) {
        return $_field("runners", new CiRunnerConnectionCgBuilder(), selection);
    }

    /**
     * Find runners visible to the current user.
     */
    public ProjectCgBuilder runners(CiRunnerConnectionCgBuilder selection) {
        return $_field("runners", selection);
    }

    /**
     * Find runners visible to the current user.
     */
    public ProjectCgBuilder runners(Consumer<CiRunnerConnectionCgBuilder> selection, Consumer<RunnersArgs> options) {
        return $_field("runners", new CiRunnerConnectionCgBuilder(), selection, new RunnersArgs(), options);
    }

    /**
     * Find runners visible to the current user.
     */
    public ProjectCgBuilder runners(CiRunnerConnectionCgBuilder selection, Consumer<RunnersArgs> options) {
        return $_field("runners", selection, new RunnersArgs(), options);
    }

    /**
     * SAST CI configuration for the project.
     */
    public ProjectCgBuilder sastCiConfiguration(Consumer<SastCiConfigurationCgBuilder> selection) {
        return $_field("sastCiConfiguration", new SastCiConfigurationCgBuilder(), selection);
    }

    /**
     * SAST CI configuration for the project.
     */
    public ProjectCgBuilder sastCiConfiguration(SastCiConfigurationCgBuilder selection) {
        return $_field("sastCiConfiguration", selection);
    }

    /**
     * SAST CI configuration for the project.
     */
    public ProjectCgBuilder sastCiConfiguration(Consumer<SastCiConfigurationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sastCiConfiguration", new SastCiConfigurationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SAST CI configuration for the project.
     */
    public ProjectCgBuilder sastCiConfiguration(SastCiConfigurationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sastCiConfiguration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Saved replies available to the project.
     */
    public ProjectCgBuilder savedReplies(Consumer<ProjectSavedReplyConnectionCgBuilder> selection) {
        return $_field("savedReplies", new ProjectSavedReplyConnectionCgBuilder(), selection);
    }

    /**
     * Saved replies available to the project.
     */
    public ProjectCgBuilder savedReplies(ProjectSavedReplyConnectionCgBuilder selection) {
        return $_field("savedReplies", selection);
    }

    /**
     * Saved replies available to the project.
     */
    public ProjectCgBuilder savedReplies(Consumer<ProjectSavedReplyConnectionCgBuilder> selection, Consumer<SavedRepliesArgs> options) {
        return $_field("savedReplies", new ProjectSavedReplyConnectionCgBuilder(), selection, new SavedRepliesArgs(), options);
    }

    /**
     * Saved replies available to the project.
     */
    public ProjectCgBuilder savedReplies(ProjectSavedReplyConnectionCgBuilder selection, Consumer<SavedRepliesArgs> options) {
        return $_field("savedReplies", selection, new SavedRepliesArgs(), options);
    }

    /**
     * Saved reply in the project.
     */
    public ProjectCgBuilder savedReply(Consumer<ProjectSavedReplyCgBuilder> selection) {
        return $_field("savedReply", new ProjectSavedReplyCgBuilder(), selection);
    }

    /**
     * Saved reply in the project.
     */
    public ProjectCgBuilder savedReply(ProjectSavedReplyCgBuilder selection) {
        return $_field("savedReply", selection);
    }

    /**
     * Saved reply in the project.
     */
    public ProjectCgBuilder savedReply(Consumer<ProjectSavedReplyCgBuilder> selection, Consumer<SavedReplyArgs> options) {
        return $_field("savedReply", new ProjectSavedReplyCgBuilder(), selection, new SavedReplyArgs(), options);
    }

    /**
     * Saved reply in the project.
     */
    public ProjectCgBuilder savedReply(ProjectSavedReplyCgBuilder selection, Consumer<SavedReplyArgs> options) {
        return $_field("savedReply", selection, new SavedReplyArgs(), options);
    }

    /**
     * Scan Execution Policies of the project
     */
    public ProjectCgBuilder scanExecutionPolicies(Consumer<ScanExecutionPolicyConnectionCgBuilder> selection) {
        return $_field("scanExecutionPolicies", new ScanExecutionPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Scan Execution Policies of the project
     */
    public ProjectCgBuilder scanExecutionPolicies(ScanExecutionPolicyConnectionCgBuilder selection) {
        return $_field("scanExecutionPolicies", selection);
    }

    /**
     * Scan Execution Policies of the project
     */
    public ProjectCgBuilder scanExecutionPolicies(Consumer<ScanExecutionPolicyConnectionCgBuilder> selection, Consumer<ScanExecutionPoliciesArgs> options) {
        return $_field("scanExecutionPolicies", new ScanExecutionPolicyConnectionCgBuilder(), selection, new ScanExecutionPoliciesArgs(), options);
    }

    /**
     * Scan Execution Policies of the project
     */
    public ProjectCgBuilder scanExecutionPolicies(ScanExecutionPolicyConnectionCgBuilder selection, Consumer<ScanExecutionPoliciesArgs> options) {
        return $_field("scanExecutionPolicies", selection, new ScanExecutionPoliciesArgs(), options);
    }

    /**
     * Scan profile statuses for the project. Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectCgBuilder scanProfileStatuses(Consumer<ScanProfileProjectStatusCgBuilder> selection) {
        return $_field("scanProfileStatuses", new ScanProfileProjectStatusCgBuilder(), selection);
    }

    /**
     * Scan profile statuses for the project. Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectCgBuilder scanProfileStatuses(ScanProfileProjectStatusCgBuilder selection) {
        return $_field("scanProfileStatuses", selection);
    }

    /**
     * Scan profile statuses for the project. Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectCgBuilder scanProfileStatuses(Consumer<ScanProfileProjectStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanProfileStatuses", new ScanProfileProjectStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scan profile statuses for the project. Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectCgBuilder scanProfileStatuses(ScanProfileProjectStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanProfileStatuses", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scan Result Policies of the project Deprecated in GitLab 16.9: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 16.9.
     */
    @Deprecated
    public ProjectCgBuilder scanResultPolicies(Consumer<ScanResultPolicyConnectionCgBuilder> selection) {
        return $_field("scanResultPolicies", new ScanResultPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Scan Result Policies of the project Deprecated in GitLab 16.9: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 16.9.
     */
    @Deprecated
    public ProjectCgBuilder scanResultPolicies(ScanResultPolicyConnectionCgBuilder selection) {
        return $_field("scanResultPolicies", selection);
    }

    /**
     * Scan Result Policies of the project Deprecated in GitLab 16.9: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 16.9.
     */
    @Deprecated
    public ProjectCgBuilder scanResultPolicies(Consumer<ScanResultPolicyConnectionCgBuilder> selection, Consumer<ScanResultPoliciesArgs> options) {
        return $_field("scanResultPolicies", new ScanResultPolicyConnectionCgBuilder(), selection, new ScanResultPoliciesArgs(), options);
    }

    /**
     * Scan Result Policies of the project Deprecated in GitLab 16.9: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 16.9.
     */
    @Deprecated
    public ProjectCgBuilder scanResultPolicies(ScanResultPolicyConnectionCgBuilder selection, Consumer<ScanResultPoliciesArgs> options) {
        return $_field("scanResultPolicies", selection, new ScanResultPoliciesArgs(), options);
    }

    /**
     * Indicates whether secret push protection is on or not for the project.
     */
    public ProjectCgBuilder secretPushProtectionEnabled() {
        return $_field("secretPushProtectionEnabled");
    }

    /**
     * Indicates whether secret push protection is on or not for the project.
     */
    public ProjectCgBuilder secretPushProtectionEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretPushProtectionEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security attributes linked to the project. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder securityAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection) {
        return $_field("securityAttributes", new SecurityAttributeConnectionCgBuilder(), selection);
    }

    /**
     * Security attributes linked to the project. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder securityAttributes(SecurityAttributeConnectionCgBuilder selection) {
        return $_field("securityAttributes", selection);
    }

    /**
     * Security attributes linked to the project. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder securityAttributes(Consumer<SecurityAttributeConnectionCgBuilder> selection, Consumer<SecurityAttributesArgs> options) {
        return $_field("securityAttributes", new SecurityAttributeConnectionCgBuilder(), selection, new SecurityAttributesArgs(), options);
    }

    /**
     * Security attributes linked to the project. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder securityAttributes(SecurityAttributeConnectionCgBuilder selection, Consumer<SecurityAttributesArgs> options) {
        return $_field("securityAttributes", selection, new SecurityAttributesArgs(), options);
    }

    /**
     * Path to project's security configuration.
     */
    public ProjectCgBuilder securityConfigurationPath() {
        return $_field("securityConfigurationPath");
    }

    /**
     * Path to project's security configuration.
     */
    public ProjectCgBuilder securityConfigurationPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityConfigurationPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to project's security dashboard.
     */
    public ProjectCgBuilder securityDashboardPath() {
        return $_field("securityDashboardPath");
    }

    /**
     * Path to project's security dashboard.
     */
    public ProjectCgBuilder securityDashboardPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityDashboardPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A single security exclusion of a project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder securityExclusion(Consumer<ProjectSecurityExclusionCgBuilder> selection) {
        return $_field("securityExclusion", new ProjectSecurityExclusionCgBuilder(), selection);
    }

    /**
     * A single security exclusion of a project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder securityExclusion(ProjectSecurityExclusionCgBuilder selection) {
        return $_field("securityExclusion", selection);
    }

    /**
     * A single security exclusion of a project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder securityExclusion(Consumer<ProjectSecurityExclusionCgBuilder> selection, Consumer<SecurityExclusionArgs> options) {
        return $_field("securityExclusion", new ProjectSecurityExclusionCgBuilder(), selection, new SecurityExclusionArgs(), options);
    }

    /**
     * A single security exclusion of a project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder securityExclusion(ProjectSecurityExclusionCgBuilder selection, Consumer<SecurityExclusionArgs> options) {
        return $_field("securityExclusion", selection, new SecurityExclusionArgs(), options);
    }

    /**
     * Security exclusions of the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder securityExclusions(Consumer<ProjectSecurityExclusionConnectionCgBuilder> selection) {
        return $_field("securityExclusions", new ProjectSecurityExclusionConnectionCgBuilder(), selection);
    }

    /**
     * Security exclusions of the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder securityExclusions(ProjectSecurityExclusionConnectionCgBuilder selection) {
        return $_field("securityExclusions", selection);
    }

    /**
     * Security exclusions of the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder securityExclusions(Consumer<ProjectSecurityExclusionConnectionCgBuilder> selection, Consumer<SecurityExclusionsArgs> options) {
        return $_field("securityExclusions", new ProjectSecurityExclusionConnectionCgBuilder(), selection, new SecurityExclusionsArgs(), options);
    }

    /**
     * Security exclusions of the project. Introduced in GitLab 17.4: Status: Experiment.
     */
    public ProjectCgBuilder securityExclusions(ProjectSecurityExclusionConnectionCgBuilder selection, Consumer<SecurityExclusionsArgs> options) {
        return $_field("securityExclusions", selection, new SecurityExclusionsArgs(), options);
    }

    /**
     * Security metrics.This feature is currently under development and not yet available for general use. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectCgBuilder securityMetrics(Consumer<SecurityMetricsCgBuilder> selection) {
        return $_field("securityMetrics", new SecurityMetricsCgBuilder(), selection);
    }

    /**
     * Security metrics.This feature is currently under development and not yet available for general use. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectCgBuilder securityMetrics(SecurityMetricsCgBuilder selection) {
        return $_field("securityMetrics", selection);
    }

    /**
     * Security metrics.This feature is currently under development and not yet available for general use. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectCgBuilder securityMetrics(Consumer<SecurityMetricsCgBuilder> selection, Consumer<SecurityMetricsArgs> options) {
        return $_field("securityMetrics", new SecurityMetricsCgBuilder(), selection, new SecurityMetricsArgs(), options);
    }

    /**
     * Security metrics.This feature is currently under development and not yet available for general use. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectCgBuilder securityMetrics(SecurityMetricsCgBuilder selection, Consumer<SecurityMetricsArgs> options) {
        return $_field("securityMetrics", selection, new SecurityMetricsArgs(), options);
    }

    /**
     * All security policies of the project. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ProjectCgBuilder securityPolicies(Consumer<SecurityPolicyTypeConnectionCgBuilder> selection) {
        return $_field("securityPolicies", new SecurityPolicyTypeConnectionCgBuilder(), selection);
    }

    /**
     * All security policies of the project. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ProjectCgBuilder securityPolicies(SecurityPolicyTypeConnectionCgBuilder selection) {
        return $_field("securityPolicies", selection);
    }

    /**
     * All security policies of the project. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ProjectCgBuilder securityPolicies(Consumer<SecurityPolicyTypeConnectionCgBuilder> selection, Consumer<SecurityPoliciesArgs> options) {
        return $_field("securityPolicies", new SecurityPolicyTypeConnectionCgBuilder(), selection, new SecurityPoliciesArgs(), options);
    }

    /**
     * All security policies of the project. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ProjectCgBuilder securityPolicies(SecurityPolicyTypeConnectionCgBuilder selection, Consumer<SecurityPoliciesArgs> options) {
        return $_field("securityPolicies", selection, new SecurityPoliciesArgs(), options);
    }

    /**
     * All projects eligible for policy scope selection when this project is used as a Security Policy Project. Includes projects from root ancestors of all linked groups. Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectCgBuilder securityPolicyEligibleProjects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("securityPolicyEligibleProjects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * All projects eligible for policy scope selection when this project is used as a Security Policy Project. Includes projects from root ancestors of all linked groups. Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectCgBuilder securityPolicyEligibleProjects(ProjectConnectionCgBuilder selection) {
        return $_field("securityPolicyEligibleProjects", selection);
    }

    /**
     * All projects eligible for policy scope selection when this project is used as a Security Policy Project. Includes projects from root ancestors of all linked groups. Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectCgBuilder securityPolicyEligibleProjects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<SecurityPolicyEligibleProjectsArgs> options) {
        return $_field("securityPolicyEligibleProjects", new ProjectConnectionCgBuilder(), selection, new SecurityPolicyEligibleProjectsArgs(), options);
    }

    /**
     * All projects eligible for policy scope selection when this project is used as a Security Policy Project. Includes projects from root ancestors of all linked groups. Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectCgBuilder securityPolicyEligibleProjects(ProjectConnectionCgBuilder selection, Consumer<SecurityPolicyEligibleProjectsArgs> options) {
        return $_field("securityPolicyEligibleProjects", selection, new SecurityPolicyEligibleProjectsArgs(), options);
    }

    /**
     * Indicates that all security policy pipelines must succeed before merge requests can be merged. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder securityPolicyPipelineMustSucceed() {
        return $_field("securityPolicyPipelineMustSucceed");
    }

    /**
     * Indicates that all security policy pipelines must succeed before merge requests can be merged. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder securityPolicyPipelineMustSucceed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityPolicyPipelineMustSucceed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security policy project assigned to the project, absent if assigned to a parent group.
     */
    public ProjectCgBuilder securityPolicyProject(Consumer<ProjectCgBuilder> selection) {
        return $_field("securityPolicyProject", new ProjectCgBuilder(), selection);
    }

    /**
     * Security policy project assigned to the project, absent if assigned to a parent group.
     */
    public ProjectCgBuilder securityPolicyProject(ProjectCgBuilder selection) {
        return $_field("securityPolicyProject", selection);
    }

    /**
     * Security policy project assigned to the project, absent if assigned to a parent group.
     */
    public ProjectCgBuilder securityPolicyProject(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityPolicyProject", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security policy project assigned to the project, absent if assigned to a parent group.
     */
    public ProjectCgBuilder securityPolicyProject(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityPolicyProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Groups linked to the project, when used as Security Policy Project.
     */
    public ProjectCgBuilder securityPolicyProjectLinkedGroups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("securityPolicyProjectLinkedGroups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * Groups linked to the project, when used as Security Policy Project.
     */
    public ProjectCgBuilder securityPolicyProjectLinkedGroups(GroupConnectionCgBuilder selection) {
        return $_field("securityPolicyProjectLinkedGroups", selection);
    }

    /**
     * Groups linked to the project, when used as Security Policy Project.
     */
    public ProjectCgBuilder securityPolicyProjectLinkedGroups(Consumer<GroupConnectionCgBuilder> selection, Consumer<SecurityPolicyProjectLinkedGroupsArgs> options) {
        return $_field("securityPolicyProjectLinkedGroups", new GroupConnectionCgBuilder(), selection, new SecurityPolicyProjectLinkedGroupsArgs(), options);
    }

    /**
     * Groups linked to the project, when used as Security Policy Project.
     */
    public ProjectCgBuilder securityPolicyProjectLinkedGroups(GroupConnectionCgBuilder selection, Consumer<SecurityPolicyProjectLinkedGroupsArgs> options) {
        return $_field("securityPolicyProjectLinkedGroups", selection, new SecurityPolicyProjectLinkedGroupsArgs(), options);
    }

    /**
     * Namespaces linked to the project, when used as Security Policy Project. Deprecated in GitLab 17.4: Renamed.
     *
     * @deprecated Renamed. Use `security_policy_project_linked_groups` instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public ProjectCgBuilder securityPolicyProjectLinkedNamespaces(Consumer<NamespaceConnectionCgBuilder> selection) {
        return $_field("securityPolicyProjectLinkedNamespaces", new NamespaceConnectionCgBuilder(), selection);
    }

    /**
     * Namespaces linked to the project, when used as Security Policy Project. Deprecated in GitLab 17.4: Renamed.
     *
     * @deprecated Renamed. Use `security_policy_project_linked_groups` instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public ProjectCgBuilder securityPolicyProjectLinkedNamespaces(NamespaceConnectionCgBuilder selection) {
        return $_field("securityPolicyProjectLinkedNamespaces", selection);
    }

    /**
     * Namespaces linked to the project, when used as Security Policy Project. Deprecated in GitLab 17.4: Renamed.
     *
     * @deprecated Renamed. Use `security_policy_project_linked_groups` instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public ProjectCgBuilder securityPolicyProjectLinkedNamespaces(Consumer<NamespaceConnectionCgBuilder> selection, Consumer<SecurityPolicyProjectLinkedNamespacesArgs> options) {
        return $_field("securityPolicyProjectLinkedNamespaces", new NamespaceConnectionCgBuilder(), selection, new SecurityPolicyProjectLinkedNamespacesArgs(), options);
    }

    /**
     * Namespaces linked to the project, when used as Security Policy Project. Deprecated in GitLab 17.4: Renamed.
     *
     * @deprecated Renamed. Use `security_policy_project_linked_groups` instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public ProjectCgBuilder securityPolicyProjectLinkedNamespaces(NamespaceConnectionCgBuilder selection, Consumer<SecurityPolicyProjectLinkedNamespacesArgs> options) {
        return $_field("securityPolicyProjectLinkedNamespaces", selection, new SecurityPolicyProjectLinkedNamespacesArgs(), options);
    }

    /**
     * Projects linked to the project, when used as Security Policy Project.
     */
    public ProjectCgBuilder securityPolicyProjectLinkedProjects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("securityPolicyProjectLinkedProjects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects linked to the project, when used as Security Policy Project.
     */
    public ProjectCgBuilder securityPolicyProjectLinkedProjects(ProjectConnectionCgBuilder selection) {
        return $_field("securityPolicyProjectLinkedProjects", selection);
    }

    /**
     * Projects linked to the project, when used as Security Policy Project.
     */
    public ProjectCgBuilder securityPolicyProjectLinkedProjects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<SecurityPolicyProjectLinkedProjectsArgs> options) {
        return $_field("securityPolicyProjectLinkedProjects", new ProjectConnectionCgBuilder(), selection, new SecurityPolicyProjectLinkedProjectsArgs(), options);
    }

    /**
     * Projects linked to the project, when used as Security Policy Project.
     */
    public ProjectCgBuilder securityPolicyProjectLinkedProjects(ProjectConnectionCgBuilder selection, Consumer<SecurityPolicyProjectLinkedProjectsArgs> options) {
        return $_field("securityPolicyProjectLinkedProjects", selection, new SecurityPolicyProjectLinkedProjectsArgs(), options);
    }

    /**
     * Security policy project suggestions
     */
    public ProjectCgBuilder securityPolicyProjectSuggestions(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("securityPolicyProjectSuggestions", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Security policy project suggestions
     */
    public ProjectCgBuilder securityPolicyProjectSuggestions(ProjectConnectionCgBuilder selection) {
        return $_field("securityPolicyProjectSuggestions", selection);
    }

    /**
     * Security policy project suggestions
     */
    public ProjectCgBuilder securityPolicyProjectSuggestions(Consumer<ProjectConnectionCgBuilder> selection, Consumer<SecurityPolicyProjectSuggestionsArgs> options) {
        return $_field("securityPolicyProjectSuggestions", new ProjectConnectionCgBuilder(), selection, new SecurityPolicyProjectSuggestionsArgs(), options);
    }

    /**
     * Security policy project suggestions
     */
    public ProjectCgBuilder securityPolicyProjectSuggestions(ProjectConnectionCgBuilder selection, Consumer<SecurityPolicyProjectSuggestionsArgs> options) {
        return $_field("securityPolicyProjectSuggestions", selection, new SecurityPolicyProjectSuggestionsArgs(), options);
    }

    /**
     * Security scan profiles attached to the project. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ProjectCgBuilder securityScanProfiles(Consumer<ScanProfileTypeCgBuilder> selection) {
        return $_field("securityScanProfiles", new ScanProfileTypeCgBuilder(), selection);
    }

    /**
     * Security scan profiles attached to the project. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ProjectCgBuilder securityScanProfiles(ScanProfileTypeCgBuilder selection) {
        return $_field("securityScanProfiles", selection);
    }

    /**
     * Security scan profiles attached to the project. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ProjectCgBuilder securityScanProfiles(Consumer<ScanProfileTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityScanProfiles", new ScanProfileTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security scan profiles attached to the project. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ProjectCgBuilder securityScanProfiles(ScanProfileTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityScanProfiles", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about security analyzers used in the project.
     */
    public ProjectCgBuilder securityScanners(Consumer<SecurityScannersCgBuilder> selection) {
        return $_field("securityScanners", new SecurityScannersCgBuilder(), selection);
    }

    /**
     * Information about security analyzers used in the project.
     */
    public ProjectCgBuilder securityScanners(SecurityScannersCgBuilder selection) {
        return $_field("securityScanners", selection);
    }

    /**
     * Information about security analyzers used in the project.
     */
    public ProjectCgBuilder securityScanners(Consumer<SecurityScannersCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityScanners", new SecurityScannersCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about security analyzers used in the project.
     */
    public ProjectCgBuilder securityScanners(SecurityScannersCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityScanners", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Refs tracked for security vulnerabilities. Introduced in GitLab 18.8: Status: Experiment.
     */
    public ProjectCgBuilder securityTrackedRefs(Consumer<SecurityTrackedRefConnectionCgBuilder> selection) {
        return $_field("securityTrackedRefs", new SecurityTrackedRefConnectionCgBuilder(), selection);
    }

    /**
     * Refs tracked for security vulnerabilities. Introduced in GitLab 18.8: Status: Experiment.
     */
    public ProjectCgBuilder securityTrackedRefs(SecurityTrackedRefConnectionCgBuilder selection) {
        return $_field("securityTrackedRefs", selection);
    }

    /**
     * Refs tracked for security vulnerabilities. Introduced in GitLab 18.8: Status: Experiment.
     */
    public ProjectCgBuilder securityTrackedRefs(Consumer<SecurityTrackedRefConnectionCgBuilder> selection, Consumer<SecurityTrackedRefsArgs> options) {
        return $_field("securityTrackedRefs", new SecurityTrackedRefConnectionCgBuilder(), selection, new SecurityTrackedRefsArgs(), options);
    }

    /**
     * Refs tracked for security vulnerabilities. Introduced in GitLab 18.8: Status: Experiment.
     */
    public ProjectCgBuilder securityTrackedRefs(SecurityTrackedRefConnectionCgBuilder selection, Consumer<SecurityTrackedRefsArgs> options) {
        return $_field("securityTrackedRefs", selection, new SecurityTrackedRefsArgs(), options);
    }

    /**
     * List of security training providers for the project
     */
    public ProjectCgBuilder securityTrainingProviders(Consumer<ProjectSecurityTrainingCgBuilder> selection) {
        return $_field("securityTrainingProviders", new ProjectSecurityTrainingCgBuilder(), selection);
    }

    /**
     * List of security training providers for the project
     */
    public ProjectCgBuilder securityTrainingProviders(ProjectSecurityTrainingCgBuilder selection) {
        return $_field("securityTrainingProviders", selection);
    }

    /**
     * List of security training providers for the project
     */
    public ProjectCgBuilder securityTrainingProviders(Consumer<ProjectSecurityTrainingCgBuilder> selection, Consumer<SecurityTrainingProvidersArgs> options) {
        return $_field("securityTrainingProviders", new ProjectSecurityTrainingCgBuilder(), selection, new SecurityTrainingProvidersArgs(), options);
    }

    /**
     * List of security training providers for the project
     */
    public ProjectCgBuilder securityTrainingProviders(ProjectSecurityTrainingCgBuilder selection, Consumer<SecurityTrainingProvidersArgs> options) {
        return $_field("securityTrainingProviders", selection, new SecurityTrainingProvidersArgs(), options);
    }

    /**
     * Security training URLs for the enabled training providers of the project.
     */
    public ProjectCgBuilder securityTrainingUrls(Consumer<SecurityTrainingUrlCgBuilder> selection) {
        return $_field("securityTrainingUrls", new SecurityTrainingUrlCgBuilder(), selection);
    }

    /**
     * Security training URLs for the enabled training providers of the project.
     */
    public ProjectCgBuilder securityTrainingUrls(SecurityTrainingUrlCgBuilder selection) {
        return $_field("securityTrainingUrls", selection);
    }

    /**
     * Security training URLs for the enabled training providers of the project.
     */
    public ProjectCgBuilder securityTrainingUrls(Consumer<SecurityTrainingUrlCgBuilder> selection, Consumer<SecurityTrainingUrlsArgs> options) {
        return $_field("securityTrainingUrls", new SecurityTrainingUrlCgBuilder(), selection, new SecurityTrainingUrlsArgs(), options);
    }

    /**
     * Security training URLs for the enabled training providers of the project.
     */
    public ProjectCgBuilder securityTrainingUrls(SecurityTrainingUrlCgBuilder selection, Consumer<SecurityTrainingUrlsArgs> options) {
        return $_field("securityTrainingUrls", selection, new SecurityTrainingUrlsArgs(), options);
    }

    /**
     * Detailed version of a Sentry error on the project.
     */
    public ProjectCgBuilder sentryDetailedError(Consumer<SentryDetailedErrorCgBuilder> selection) {
        return $_field("sentryDetailedError", new SentryDetailedErrorCgBuilder(), selection);
    }

    /**
     * Detailed version of a Sentry error on the project.
     */
    public ProjectCgBuilder sentryDetailedError(SentryDetailedErrorCgBuilder selection) {
        return $_field("sentryDetailedError", selection);
    }

    /**
     * Detailed version of a Sentry error on the project.
     */
    public ProjectCgBuilder sentryDetailedError(Consumer<SentryDetailedErrorCgBuilder> selection, Consumer<SentryDetailedErrorArgs> options) {
        return $_field("sentryDetailedError", new SentryDetailedErrorCgBuilder(), selection, new SentryDetailedErrorArgs(), options);
    }

    /**
     * Detailed version of a Sentry error on the project.
     */
    public ProjectCgBuilder sentryDetailedError(SentryDetailedErrorCgBuilder selection, Consumer<SentryDetailedErrorArgs> options) {
        return $_field("sentryDetailedError", selection, new SentryDetailedErrorArgs(), options);
    }

    /**
     * Paginated collection of Sentry errors on the project.
     */
    public ProjectCgBuilder sentryErrors(Consumer<SentryErrorCollectionCgBuilder> selection) {
        return $_field("sentryErrors", new SentryErrorCollectionCgBuilder(), selection);
    }

    /**
     * Paginated collection of Sentry errors on the project.
     */
    public ProjectCgBuilder sentryErrors(SentryErrorCollectionCgBuilder selection) {
        return $_field("sentryErrors", selection);
    }

    /**
     * Paginated collection of Sentry errors on the project.
     */
    public ProjectCgBuilder sentryErrors(Consumer<SentryErrorCollectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sentryErrors", new SentryErrorCollectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Paginated collection of Sentry errors on the project.
     */
    public ProjectCgBuilder sentryErrors(SentryErrorCollectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sentryErrors", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * E-mail address of the Service Desk.
     */
    public ProjectCgBuilder serviceDeskAddress() {
        return $_field("serviceDeskAddress");
    }

    /**
     * E-mail address of the Service Desk.
     */
    public ProjectCgBuilder serviceDeskAddress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serviceDeskAddress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the project has Service Desk enabled.
     */
    public ProjectCgBuilder serviceDeskEnabled() {
        return $_field("serviceDeskEnabled");
    }

    /**
     * Indicates if the project has Service Desk enabled.
     */
    public ProjectCgBuilder serviceDeskEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serviceDeskEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project services.
     */
    public ProjectCgBuilder services(Consumer<ServiceConnectionCgBuilder> selection) {
        return $_field("services", new ServiceConnectionCgBuilder(), selection);
    }

    /**
     * Project services.
     */
    public ProjectCgBuilder services(ServiceConnectionCgBuilder selection) {
        return $_field("services", selection);
    }

    /**
     * Project services.
     */
    public ProjectCgBuilder services(Consumer<ServiceConnectionCgBuilder> selection, Consumer<ServicesArgs> options) {
        return $_field("services", new ServiceConnectionCgBuilder(), selection, new ServicesArgs(), options);
    }

    /**
     * Project services.
     */
    public ProjectCgBuilder services(ServiceConnectionCgBuilder selection, Consumer<ServicesArgs> options) {
        return $_field("services", selection, new ServicesArgs(), options);
    }

    /**
     * Indicates if shared runners are enabled for the project.
     */
    public ProjectCgBuilder sharedRunnersEnabled() {
        return $_field("sharedRunnersEnabled");
    }

    /**
     * Indicates if shared runners are enabled for the project.
     */
    public ProjectCgBuilder sharedRunnersEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sharedRunnersEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Snippets of the project.
     */
    public ProjectCgBuilder snippets(Consumer<SnippetConnectionCgBuilder> selection) {
        return $_field("snippets", new SnippetConnectionCgBuilder(), selection);
    }

    /**
     * Snippets of the project.
     */
    public ProjectCgBuilder snippets(SnippetConnectionCgBuilder selection) {
        return $_field("snippets", selection);
    }

    /**
     * Snippets of the project.
     */
    public ProjectCgBuilder snippets(Consumer<SnippetConnectionCgBuilder> selection, Consumer<SnippetsArgs> options) {
        return $_field("snippets", new SnippetConnectionCgBuilder(), selection, new SnippetsArgs(), options);
    }

    /**
     * Snippets of the project.
     */
    public ProjectCgBuilder snippets(SnippetConnectionCgBuilder selection, Consumer<SnippetsArgs> options) {
        return $_field("snippets", selection, new SnippetsArgs(), options);
    }

    /**
     * Indicates if Snippets are enabled for the current user
     */
    public ProjectCgBuilder snippetsEnabled() {
        return $_field("snippetsEnabled");
    }

    /**
     * Indicates if Snippets are enabled for the current user
     */
    public ProjectCgBuilder snippetsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("snippetsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge requests that have this project as their source, including merge requests targeting other projects. Ordered by ID in descending order.
     */
    public ProjectCgBuilder sourcedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("sourcedMergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests that have this project as their source, including merge requests targeting other projects. Ordered by ID in descending order.
     */
    public ProjectCgBuilder sourcedMergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("sourcedMergeRequests", selection);
    }

    /**
     * Merge requests that have this project as their source, including merge requests targeting other projects. Ordered by ID in descending order.
     */
    public ProjectCgBuilder sourcedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<SourcedMergeRequestsArgs> options) {
        return $_field("sourcedMergeRequests", new MergeRequestConnectionCgBuilder(), selection, new SourcedMergeRequestsArgs(), options);
    }

    /**
     * Merge requests that have this project as their source, including merge requests targeting other projects. Ordered by ID in descending order.
     */
    public ProjectCgBuilder sourcedMergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<SourcedMergeRequestsArgs> options) {
        return $_field("sourcedMergeRequests", selection, new SourcedMergeRequestsArgs(), options);
    }

    /**
     * Template used to create squash commit message in merge requests.
     */
    public ProjectCgBuilder squashCommitTemplate() {
        return $_field("squashCommitTemplate");
    }

    /**
     * Template used to create squash commit message in merge requests.
     */
    public ProjectCgBuilder squashCommitTemplate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("squashCommitTemplate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if `squashReadOnly` is enabled.
     */
    public ProjectCgBuilder squashReadOnly() {
        return $_field("squashReadOnly");
    }

    /**
     * Indicates if `squashReadOnly` is enabled.
     */
    public ProjectCgBuilder squashReadOnly(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("squashReadOnly", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to connect to the project via SSH.
     */
    public ProjectCgBuilder sshUrlToRepo() {
        return $_field("sshUrlToRepo");
    }

    /**
     * URL to connect to the project via SSH.
     */
    public ProjectCgBuilder sshUrlToRepo(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sshUrlToRepo", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of times the project has been starred.
     */
    public ProjectCgBuilder starCount() {
        return $_field("starCount");
    }

    /**
     * Number of times the project has been starred.
     */
    public ProjectCgBuilder starCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("starCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Statistics of the project.
     */
    public ProjectCgBuilder statistics(Consumer<ProjectStatisticsCgBuilder> selection) {
        return $_field("statistics", new ProjectStatisticsCgBuilder(), selection);
    }

    /**
     * Statistics of the project.
     */
    public ProjectCgBuilder statistics(ProjectStatisticsCgBuilder selection) {
        return $_field("statistics", selection);
    }

    /**
     * Statistics of the project.
     */
    public ProjectCgBuilder statistics(Consumer<ProjectStatisticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statistics", new ProjectStatisticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Statistics of the project.
     */
    public ProjectCgBuilder statistics(ProjectStatisticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statistics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Redirects for Statistics of the project.
     */
    public ProjectCgBuilder statisticsDetailsPaths(Consumer<ProjectStatisticsRedirectCgBuilder> selection) {
        return $_field("statisticsDetailsPaths", new ProjectStatisticsRedirectCgBuilder(), selection);
    }

    /**
     * Redirects for Statistics of the project.
     */
    public ProjectCgBuilder statisticsDetailsPaths(ProjectStatisticsRedirectCgBuilder selection) {
        return $_field("statisticsDetailsPaths", selection);
    }

    /**
     * Redirects for Statistics of the project.
     */
    public ProjectCgBuilder statisticsDetailsPaths(Consumer<ProjectStatisticsRedirectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statisticsDetailsPaths", new ProjectStatisticsRedirectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Redirects for Statistics of the project.
     */
    public ProjectCgBuilder statisticsDetailsPaths(ProjectStatisticsRedirectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statisticsDetailsPaths", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit message used to apply merge request suggestions.
     */
    public ProjectCgBuilder suggestionCommitMessage() {
        return $_field("suggestionCommitMessage");
    }

    /**
     * Commit message used to apply merge request suggestions.
     */
    public ProjectCgBuilder suggestionCommitMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("suggestionCommitMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of project topics (not Git tags). Deprecated in GitLab 13.12: Use `topics`.
     *
     * @deprecated Use `topics`. Deprecated in GitLab 13.12.
     */
    @Deprecated
    public ProjectCgBuilder tagList() {
        return $_field("tagList");
    }

    /**
     * List of project topics (not Git tags). Deprecated in GitLab 13.12: Use `topics`.
     *
     * @deprecated Use `topics`. Deprecated in GitLab 13.12.
     */
    @Deprecated
    public ProjectCgBuilder tagList(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagList", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target branch rules of the project.
     */
    public ProjectCgBuilder targetBranchRules(Consumer<ProjectTargetBranchRuleConnectionCgBuilder> selection) {
        return $_field("targetBranchRules", new ProjectTargetBranchRuleConnectionCgBuilder(), selection);
    }

    /**
     * Target branch rules of the project.
     */
    public ProjectCgBuilder targetBranchRules(ProjectTargetBranchRuleConnectionCgBuilder selection) {
        return $_field("targetBranchRules", selection);
    }

    /**
     * Target branch rules of the project.
     */
    public ProjectCgBuilder targetBranchRules(Consumer<ProjectTargetBranchRuleConnectionCgBuilder> selection, Consumer<TargetBranchRulesArgs> options) {
        return $_field("targetBranchRules", new ProjectTargetBranchRuleConnectionCgBuilder(), selection, new TargetBranchRulesArgs(), options);
    }

    /**
     * Target branch rules of the project.
     */
    public ProjectCgBuilder targetBranchRules(ProjectTargetBranchRuleConnectionCgBuilder selection, Consumer<TargetBranchRulesArgs> options) {
        return $_field("targetBranchRules", selection, new TargetBranchRulesArgs(), options);
    }

    /**
     * Find a single Terraform state by name.
     */
    public ProjectCgBuilder terraformState(Consumer<TerraformStateCgBuilder> selection) {
        return $_field("terraformState", new TerraformStateCgBuilder(), selection);
    }

    /**
     * Find a single Terraform state by name.
     */
    public ProjectCgBuilder terraformState(TerraformStateCgBuilder selection) {
        return $_field("terraformState", selection);
    }

    /**
     * Find a single Terraform state by name.
     */
    public ProjectCgBuilder terraformState(Consumer<TerraformStateCgBuilder> selection, Consumer<TerraformStateArgs> options) {
        return $_field("terraformState", new TerraformStateCgBuilder(), selection, new TerraformStateArgs(), options);
    }

    /**
     * Find a single Terraform state by name.
     */
    public ProjectCgBuilder terraformState(TerraformStateCgBuilder selection, Consumer<TerraformStateArgs> options) {
        return $_field("terraformState", selection, new TerraformStateArgs(), options);
    }

    /**
     * Terraform state protection rules for the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder terraformStateProtectionRules(Consumer<TerraformStateProtectionRuleConnectionCgBuilder> selection) {
        return $_field("terraformStateProtectionRules", new TerraformStateProtectionRuleConnectionCgBuilder(), selection);
    }

    /**
     * Terraform state protection rules for the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder terraformStateProtectionRules(TerraformStateProtectionRuleConnectionCgBuilder selection) {
        return $_field("terraformStateProtectionRules", selection);
    }

    /**
     * Terraform state protection rules for the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder terraformStateProtectionRules(Consumer<TerraformStateProtectionRuleConnectionCgBuilder> selection, Consumer<TerraformStateProtectionRulesArgs> options) {
        return $_field("terraformStateProtectionRules", new TerraformStateProtectionRuleConnectionCgBuilder(), selection, new TerraformStateProtectionRulesArgs(), options);
    }

    /**
     * Terraform state protection rules for the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public ProjectCgBuilder terraformStateProtectionRules(TerraformStateProtectionRuleConnectionCgBuilder selection, Consumer<TerraformStateProtectionRulesArgs> options) {
        return $_field("terraformStateProtectionRules", selection, new TerraformStateProtectionRulesArgs(), options);
    }

    /**
     * Terraform states associated with the project.
     */
    public ProjectCgBuilder terraformStates(Consumer<TerraformStateConnectionCgBuilder> selection) {
        return $_field("terraformStates", new TerraformStateConnectionCgBuilder(), selection);
    }

    /**
     * Terraform states associated with the project.
     */
    public ProjectCgBuilder terraformStates(TerraformStateConnectionCgBuilder selection) {
        return $_field("terraformStates", selection);
    }

    /**
     * Terraform states associated with the project.
     */
    public ProjectCgBuilder terraformStates(Consumer<TerraformStateConnectionCgBuilder> selection, Consumer<TerraformStatesArgs> options) {
        return $_field("terraformStates", new TerraformStateConnectionCgBuilder(), selection, new TerraformStatesArgs(), options);
    }

    /**
     * Terraform states associated with the project.
     */
    public ProjectCgBuilder terraformStates(TerraformStateConnectionCgBuilder selection, Consumer<TerraformStatesArgs> options) {
        return $_field("terraformStates", selection, new TerraformStatesArgs(), options);
    }

    /**
     * Timelog categories for the project. Introduced in GitLab 15.3: Status: Experiment.
     */
    public ProjectCgBuilder timelogCategories(Consumer<TimeTrackingTimelogCategoryConnectionCgBuilder> selection) {
        return $_field("timelogCategories", new TimeTrackingTimelogCategoryConnectionCgBuilder(), selection);
    }

    /**
     * Timelog categories for the project. Introduced in GitLab 15.3: Status: Experiment.
     */
    public ProjectCgBuilder timelogCategories(TimeTrackingTimelogCategoryConnectionCgBuilder selection) {
        return $_field("timelogCategories", selection);
    }

    /**
     * Timelog categories for the project. Introduced in GitLab 15.3: Status: Experiment.
     */
    public ProjectCgBuilder timelogCategories(Consumer<TimeTrackingTimelogCategoryConnectionCgBuilder> selection, Consumer<TimelogCategoriesArgs> options) {
        return $_field("timelogCategories", new TimeTrackingTimelogCategoryConnectionCgBuilder(), selection, new TimelogCategoriesArgs(), options);
    }

    /**
     * Timelog categories for the project. Introduced in GitLab 15.3: Status: Experiment.
     */
    public ProjectCgBuilder timelogCategories(TimeTrackingTimelogCategoryConnectionCgBuilder selection, Consumer<TimelogCategoriesArgs> options) {
        return $_field("timelogCategories", selection, new TimelogCategoriesArgs(), options);
    }

    /**
     * Time logged on issues and merge requests in the project.
     */
    public ProjectCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection);
    }

    /**
     * Time logged on issues and merge requests in the project.
     */
    public ProjectCgBuilder timelogs(TimelogConnectionCgBuilder selection) {
        return $_field("timelogs", selection);
    }

    /**
     * Time logged on issues and merge requests in the project.
     */
    public ProjectCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection, new TimelogsArgs(), options);
    }

    /**
     * Time logged on issues and merge requests in the project.
     */
    public ProjectCgBuilder timelogs(TimelogConnectionCgBuilder selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", selection, new TimelogsArgs(), options);
    }

    /**
     * List of project topics.
     */
    public ProjectCgBuilder topics() {
        return $_field("topics");
    }

    /**
     * List of project topics.
     */
    public ProjectCgBuilder topics(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("topics", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tracking key assigned to the project. Introduced in GitLab 16.0: Status: Experiment.
     */
    public ProjectCgBuilder trackingKey() {
        return $_field("trackingKey");
    }

    /**
     * Tracking key assigned to the project. Introduced in GitLab 16.0: Status: Experiment.
     */
    public ProjectCgBuilder trackingKey(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trackingKey", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the project is currently being transferred. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder transferInProgress() {
        return $_field("transferInProgress");
    }

    /**
     * Indicates if the project is currently being transferred. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder transferInProgress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("transferInProgress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Triage and remediation capability coverage for the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder triageAndRemediationCoverage(Consumer<TriageAndRemediationCoverageCgBuilder> selection) {
        return $_field("triageAndRemediationCoverage", new TriageAndRemediationCoverageCgBuilder(), selection);
    }

    /**
     * Triage and remediation capability coverage for the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder triageAndRemediationCoverage(TriageAndRemediationCoverageCgBuilder selection) {
        return $_field("triageAndRemediationCoverage", selection);
    }

    /**
     * Triage and remediation capability coverage for the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder triageAndRemediationCoverage(Consumer<TriageAndRemediationCoverageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triageAndRemediationCoverage", new TriageAndRemediationCoverageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Triage and remediation capability coverage for the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectCgBuilder triageAndRemediationCoverage(TriageAndRemediationCoverageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triageAndRemediationCoverage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Paginated list of unprotected branches, ignoring any wildcard branch rules. Supports forward-only pagination with `first` and `after`. This field can only be resolved for one project in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ProjectCgBuilder unprotectedBranches(Consumer<StringConnectionCgBuilder> selection) {
        return $_field("unprotectedBranches", new StringConnectionCgBuilder(), selection);
    }

    /**
     * Paginated list of unprotected branches, ignoring any wildcard branch rules. Supports forward-only pagination with `first` and `after`. This field can only be resolved for one project in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ProjectCgBuilder unprotectedBranches(StringConnectionCgBuilder selection) {
        return $_field("unprotectedBranches", selection);
    }

    /**
     * Paginated list of unprotected branches, ignoring any wildcard branch rules. Supports forward-only pagination with `first` and `after`. This field can only be resolved for one project in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ProjectCgBuilder unprotectedBranches(Consumer<StringConnectionCgBuilder> selection, Consumer<UnprotectedBranchesArgs> options) {
        return $_field("unprotectedBranches", new StringConnectionCgBuilder(), selection, new UnprotectedBranchesArgs(), options);
    }

    /**
     * Paginated list of unprotected branches, ignoring any wildcard branch rules. Supports forward-only pagination with `first` and `after`. This field can only be resolved for one project in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public ProjectCgBuilder unprotectedBranches(StringConnectionCgBuilder selection, Consumer<UnprotectedBranchesArgs> options) {
        return $_field("unprotectedBranches", selection, new UnprotectedBranchesArgs(), options);
    }

    /**
     * Timestamp of when the project was last updated.
     */
    public ProjectCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the project was last updated.
     */
    public ProjectCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Authorized cluster agents for the project through user_access keyword.
     */
    public ProjectCgBuilder userAccessAuthorizedAgents(Consumer<ClusterAgentAuthorizationUserAccessConnectionCgBuilder> selection) {
        return $_field("userAccessAuthorizedAgents", new ClusterAgentAuthorizationUserAccessConnectionCgBuilder(), selection);
    }

    /**
     * Authorized cluster agents for the project through user_access keyword.
     */
    public ProjectCgBuilder userAccessAuthorizedAgents(ClusterAgentAuthorizationUserAccessConnectionCgBuilder selection) {
        return $_field("userAccessAuthorizedAgents", selection);
    }

    /**
     * Authorized cluster agents for the project through user_access keyword.
     */
    public ProjectCgBuilder userAccessAuthorizedAgents(Consumer<ClusterAgentAuthorizationUserAccessConnectionCgBuilder> selection, Consumer<UserAccessAuthorizedAgentsArgs> options) {
        return $_field("userAccessAuthorizedAgents", new ClusterAgentAuthorizationUserAccessConnectionCgBuilder(), selection, new UserAccessAuthorizedAgentsArgs(), options);
    }

    /**
     * Authorized cluster agents for the project through user_access keyword.
     */
    public ProjectCgBuilder userAccessAuthorizedAgents(ClusterAgentAuthorizationUserAccessConnectionCgBuilder selection, Consumer<UserAccessAuthorizedAgentsArgs> options) {
        return $_field("userAccessAuthorizedAgents", selection, new UserAccessAuthorizedAgentsArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ProjectCgBuilder userPermissions(Consumer<ProjectPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ProjectPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ProjectCgBuilder userPermissions(ProjectPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ProjectCgBuilder userPermissions(Consumer<ProjectPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ProjectPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public ProjectCgBuilder userPermissions(ProjectPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about Value Stream Analytics within the project.
     */
    public ProjectCgBuilder valueStreamAnalytics(Consumer<ValueStreamAnalyticsCgBuilder> selection) {
        return $_field("valueStreamAnalytics", new ValueStreamAnalyticsCgBuilder(), selection);
    }

    /**
     * Information about Value Stream Analytics within the project.
     */
    public ProjectCgBuilder valueStreamAnalytics(ValueStreamAnalyticsCgBuilder selection) {
        return $_field("valueStreamAnalytics", selection);
    }

    /**
     * Information about Value Stream Analytics within the project.
     */
    public ProjectCgBuilder valueStreamAnalytics(Consumer<ValueStreamAnalyticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("valueStreamAnalytics", new ValueStreamAnalyticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about Value Stream Analytics within the project.
     */
    public ProjectCgBuilder valueStreamAnalytics(ValueStreamAnalyticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("valueStreamAnalytics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated usage counts within the project Introduced in GitLab 17.2: Status: Experiment.
     */
    public ProjectCgBuilder valueStreamDashboardUsageOverview(Consumer<ValueStreamDashboardCountCgBuilder> selection) {
        return $_field("valueStreamDashboardUsageOverview", new ValueStreamDashboardCountCgBuilder(), selection);
    }

    /**
     * Aggregated usage counts within the project Introduced in GitLab 17.2: Status: Experiment.
     */
    public ProjectCgBuilder valueStreamDashboardUsageOverview(ValueStreamDashboardCountCgBuilder selection) {
        return $_field("valueStreamDashboardUsageOverview", selection);
    }

    /**
     * Aggregated usage counts within the project Introduced in GitLab 17.2: Status: Experiment.
     */
    public ProjectCgBuilder valueStreamDashboardUsageOverview(Consumer<ValueStreamDashboardCountCgBuilder> selection, Consumer<ValueStreamDashboardUsageOverviewArgs> options) {
        return $_field("valueStreamDashboardUsageOverview", new ValueStreamDashboardCountCgBuilder(), selection, new ValueStreamDashboardUsageOverviewArgs(), options);
    }

    /**
     * Aggregated usage counts within the project Introduced in GitLab 17.2: Status: Experiment.
     */
    public ProjectCgBuilder valueStreamDashboardUsageOverview(ValueStreamDashboardCountCgBuilder selection, Consumer<ValueStreamDashboardUsageOverviewArgs> options) {
        return $_field("valueStreamDashboardUsageOverview", selection, new ValueStreamDashboardUsageOverviewArgs(), options);
    }

    /**
     * Value streams available to the project.
     */
    public ProjectCgBuilder valueStreams(Consumer<ValueStreamConnectionCgBuilder> selection) {
        return $_field("valueStreams", new ValueStreamConnectionCgBuilder(), selection);
    }

    /**
     * Value streams available to the project.
     */
    public ProjectCgBuilder valueStreams(ValueStreamConnectionCgBuilder selection) {
        return $_field("valueStreams", selection);
    }

    /**
     * Value streams available to the project.
     */
    public ProjectCgBuilder valueStreams(Consumer<ValueStreamConnectionCgBuilder> selection, Consumer<ValueStreamsArgs> options) {
        return $_field("valueStreams", new ValueStreamConnectionCgBuilder(), selection, new ValueStreamsArgs(), options);
    }

    /**
     * Value streams available to the project.
     */
    public ProjectCgBuilder valueStreams(ValueStreamConnectionCgBuilder selection, Consumer<ValueStreamsArgs> options) {
        return $_field("valueStreams", selection, new ValueStreamsArgs(), options);
    }

    /**
     * Visibility of the project.
     */
    public ProjectCgBuilder visibility() {
        return $_field("visibility");
    }

    /**
     * Visibility of the project.
     */
    public ProjectCgBuilder visibility(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibility", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visible forks of the project. Introduced in GitLab 15.10: Status: Experiment.
     */
    public ProjectCgBuilder visibleForks(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("visibleForks", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Visible forks of the project. Introduced in GitLab 15.10: Status: Experiment.
     */
    public ProjectCgBuilder visibleForks(ProjectConnectionCgBuilder selection) {
        return $_field("visibleForks", selection);
    }

    /**
     * Visible forks of the project. Introduced in GitLab 15.10: Status: Experiment.
     */
    public ProjectCgBuilder visibleForks(Consumer<ProjectConnectionCgBuilder> selection, Consumer<VisibleForksArgs> options) {
        return $_field("visibleForks", new ProjectConnectionCgBuilder(), selection, new VisibleForksArgs(), options);
    }

    /**
     * Visible forks of the project. Introduced in GitLab 15.10: Status: Experiment.
     */
    public ProjectCgBuilder visibleForks(ProjectConnectionCgBuilder selection, Consumer<VisibleForksArgs> options) {
        return $_field("visibleForks", selection, new VisibleForksArgs(), options);
    }

    /**
     * Vulnerabilities reported on the project.
     */
    public ProjectCgBuilder vulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection) {
        return $_field("vulnerabilities", new VulnerabilityConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerabilities reported on the project.
     */
    public ProjectCgBuilder vulnerabilities(VulnerabilityConnectionCgBuilder selection) {
        return $_field("vulnerabilities", selection);
    }

    /**
     * Vulnerabilities reported on the project.
     */
    public ProjectCgBuilder vulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection, Consumer<VulnerabilitiesArgs> options) {
        return $_field("vulnerabilities", new VulnerabilityConnectionCgBuilder(), selection, new VulnerabilitiesArgs(), options);
    }

    /**
     * Vulnerabilities reported on the project.
     */
    public ProjectCgBuilder vulnerabilities(VulnerabilityConnectionCgBuilder selection, Consumer<VulnerabilitiesArgs> options) {
        return $_field("vulnerabilities", selection, new VulnerabilitiesArgs(), options);
    }

    /**
     * The historical number of vulnerabilities per day for the project.
     */
    public ProjectCgBuilder vulnerabilitiesCountByDay(Consumer<VulnerabilitiesCountByDayConnectionCgBuilder> selection) {
        return $_field("vulnerabilitiesCountByDay", new VulnerabilitiesCountByDayConnectionCgBuilder(), selection);
    }

    /**
     * The historical number of vulnerabilities per day for the project.
     */
    public ProjectCgBuilder vulnerabilitiesCountByDay(VulnerabilitiesCountByDayConnectionCgBuilder selection) {
        return $_field("vulnerabilitiesCountByDay", selection);
    }

    /**
     * The historical number of vulnerabilities per day for the project.
     */
    public ProjectCgBuilder vulnerabilitiesCountByDay(Consumer<VulnerabilitiesCountByDayConnectionCgBuilder> selection, Consumer<VulnerabilitiesCountByDayArgs> options) {
        return $_field("vulnerabilitiesCountByDay", new VulnerabilitiesCountByDayConnectionCgBuilder(), selection, new VulnerabilitiesCountByDayArgs(), options);
    }

    /**
     * The historical number of vulnerabilities per day for the project.
     */
    public ProjectCgBuilder vulnerabilitiesCountByDay(VulnerabilitiesCountByDayConnectionCgBuilder selection, Consumer<VulnerabilitiesCountByDayArgs> options) {
        return $_field("vulnerabilitiesCountByDay", selection, new VulnerabilitiesCountByDayArgs(), options);
    }

    /**
     * All vulnerability archives of the project. Introduced in GitLab 17.9: Status: Experiment.
     */
    public ProjectCgBuilder vulnerabilityArchives(Consumer<VulnerabilityArchiveCgBuilder> selection) {
        return $_field("vulnerabilityArchives", new VulnerabilityArchiveCgBuilder(), selection);
    }

    /**
     * All vulnerability archives of the project. Introduced in GitLab 17.9: Status: Experiment.
     */
    public ProjectCgBuilder vulnerabilityArchives(VulnerabilityArchiveCgBuilder selection) {
        return $_field("vulnerabilityArchives", selection);
    }

    /**
     * All vulnerability archives of the project. Introduced in GitLab 17.9: Status: Experiment.
     */
    public ProjectCgBuilder vulnerabilityArchives(Consumer<VulnerabilityArchiveCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilityArchives", new VulnerabilityArchiveCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All vulnerability archives of the project. Introduced in GitLab 17.9: Status: Experiment.
     */
    public ProjectCgBuilder vulnerabilityArchives(VulnerabilityArchiveCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilityArchives", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Search for vulnerabilities by identifier.
     */
    public ProjectCgBuilder vulnerabilityIdentifierSearch() {
        return $_field("vulnerabilityIdentifierSearch");
    }

    /**
     * Search for vulnerabilities by identifier.
     */
    public ProjectCgBuilder vulnerabilityIdentifierSearch(Consumer<VulnerabilityIdentifierSearchArgs> options) {
        return $_field("vulnerabilityIdentifierSearch", new VulnerabilityIdentifierSearchArgs(), options);
    }

    /**
     * Container images reported on the project vulnerabilities.
     */
    public ProjectCgBuilder vulnerabilityImages(Consumer<VulnerabilityContainerImageConnectionCgBuilder> selection) {
        return $_field("vulnerabilityImages", new VulnerabilityContainerImageConnectionCgBuilder(), selection);
    }

    /**
     * Container images reported on the project vulnerabilities.
     */
    public ProjectCgBuilder vulnerabilityImages(VulnerabilityContainerImageConnectionCgBuilder selection) {
        return $_field("vulnerabilityImages", selection);
    }

    /**
     * Container images reported on the project vulnerabilities.
     */
    public ProjectCgBuilder vulnerabilityImages(Consumer<VulnerabilityContainerImageConnectionCgBuilder> selection, Consumer<VulnerabilityImagesArgs> options) {
        return $_field("vulnerabilityImages", new VulnerabilityContainerImageConnectionCgBuilder(), selection, new VulnerabilityImagesArgs(), options);
    }

    /**
     * Container images reported on the project vulnerabilities.
     */
    public ProjectCgBuilder vulnerabilityImages(VulnerabilityContainerImageConnectionCgBuilder selection, Consumer<VulnerabilityImagesArgs> options) {
        return $_field("vulnerabilityImages", selection, new VulnerabilityImagesArgs(), options);
    }

    /**
     * Vulnerability Management Policies of the project. Introduced in GitLab 17.5: Status: Experiment.
     */
    public ProjectCgBuilder vulnerabilityManagementPolicies(Consumer<VulnerabilityManagementPolicyConnectionCgBuilder> selection) {
        return $_field("vulnerabilityManagementPolicies", new VulnerabilityManagementPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerability Management Policies of the project. Introduced in GitLab 17.5: Status: Experiment.
     */
    public ProjectCgBuilder vulnerabilityManagementPolicies(VulnerabilityManagementPolicyConnectionCgBuilder selection) {
        return $_field("vulnerabilityManagementPolicies", selection);
    }

    /**
     * Vulnerability Management Policies of the project. Introduced in GitLab 17.5: Status: Experiment.
     */
    public ProjectCgBuilder vulnerabilityManagementPolicies(Consumer<VulnerabilityManagementPolicyConnectionCgBuilder> selection, Consumer<VulnerabilityManagementPoliciesArgs> options) {
        return $_field("vulnerabilityManagementPolicies", new VulnerabilityManagementPolicyConnectionCgBuilder(), selection, new VulnerabilityManagementPoliciesArgs(), options);
    }

    /**
     * Vulnerability Management Policies of the project. Introduced in GitLab 17.5: Status: Experiment.
     */
    public ProjectCgBuilder vulnerabilityManagementPolicies(VulnerabilityManagementPolicyConnectionCgBuilder selection, Consumer<VulnerabilityManagementPoliciesArgs> options) {
        return $_field("vulnerabilityManagementPolicies", selection, new VulnerabilityManagementPoliciesArgs(), options);
    }

    /**
     * Vulnerability scanners reported on the project vulnerabilities.
     */
    public ProjectCgBuilder vulnerabilityScanners(Consumer<VulnerabilityScannerConnectionCgBuilder> selection) {
        return $_field("vulnerabilityScanners", new VulnerabilityScannerConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerability scanners reported on the project vulnerabilities.
     */
    public ProjectCgBuilder vulnerabilityScanners(VulnerabilityScannerConnectionCgBuilder selection) {
        return $_field("vulnerabilityScanners", selection);
    }

    /**
     * Vulnerability scanners reported on the project vulnerabilities.
     */
    public ProjectCgBuilder vulnerabilityScanners(Consumer<VulnerabilityScannerConnectionCgBuilder> selection, Consumer<VulnerabilityScannersArgs> options) {
        return $_field("vulnerabilityScanners", new VulnerabilityScannerConnectionCgBuilder(), selection, new VulnerabilityScannersArgs(), options);
    }

    /**
     * Vulnerability scanners reported on the project vulnerabilities.
     */
    public ProjectCgBuilder vulnerabilityScanners(VulnerabilityScannerConnectionCgBuilder selection, Consumer<VulnerabilityScannersArgs> options) {
        return $_field("vulnerabilityScanners", selection, new VulnerabilityScannersArgs(), options);
    }

    /**
     * Counts for each vulnerability severity in the project.
     */
    public ProjectCgBuilder vulnerabilitySeveritiesCount(Consumer<VulnerabilitySeveritiesCountCgBuilder> selection) {
        return $_field("vulnerabilitySeveritiesCount", new VulnerabilitySeveritiesCountCgBuilder(), selection);
    }

    /**
     * Counts for each vulnerability severity in the project.
     */
    public ProjectCgBuilder vulnerabilitySeveritiesCount(VulnerabilitySeveritiesCountCgBuilder selection) {
        return $_field("vulnerabilitySeveritiesCount", selection);
    }

    /**
     * Counts for each vulnerability severity in the project.
     */
    public ProjectCgBuilder vulnerabilitySeveritiesCount(Consumer<VulnerabilitySeveritiesCountCgBuilder> selection, Consumer<VulnerabilitySeveritiesCountArgs> options) {
        return $_field("vulnerabilitySeveritiesCount", new VulnerabilitySeveritiesCountCgBuilder(), selection, new VulnerabilitySeveritiesCountArgs(), options);
    }

    /**
     * Counts for each vulnerability severity in the project.
     */
    public ProjectCgBuilder vulnerabilitySeveritiesCount(VulnerabilitySeveritiesCountCgBuilder selection, Consumer<VulnerabilitySeveritiesCountArgs> options) {
        return $_field("vulnerabilitySeveritiesCount", selection, new VulnerabilitySeveritiesCountArgs(), options);
    }

    /**
     * Counts for each vulnerability severity in the project.
     */
    public ProjectCgBuilder vulnerabilityStatistic(Consumer<VulnerabilityStatisticTypeCgBuilder> selection) {
        return $_field("vulnerabilityStatistic", new VulnerabilityStatisticTypeCgBuilder(), selection);
    }

    /**
     * Counts for each vulnerability severity in the project.
     */
    public ProjectCgBuilder vulnerabilityStatistic(VulnerabilityStatisticTypeCgBuilder selection) {
        return $_field("vulnerabilityStatistic", selection);
    }

    /**
     * Counts for each vulnerability severity in the project.
     */
    public ProjectCgBuilder vulnerabilityStatistic(Consumer<VulnerabilityStatisticTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilityStatistic", new VulnerabilityStatisticTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Counts for each vulnerability severity in the project.
     */
    public ProjectCgBuilder vulnerabilityStatistic(VulnerabilityStatisticTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilityStatistic", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Returns a vulnerability workflow execution. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder vulnerabilityWorkflowExecution(Consumer<VulnerabilityWorkflowExecutionCgBuilder> selection) {
        return $_field("vulnerabilityWorkflowExecution", new VulnerabilityWorkflowExecutionCgBuilder(), selection);
    }

    /**
     * Returns a vulnerability workflow execution. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder vulnerabilityWorkflowExecution(VulnerabilityWorkflowExecutionCgBuilder selection) {
        return $_field("vulnerabilityWorkflowExecution", selection);
    }

    /**
     * Returns a vulnerability workflow execution. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder vulnerabilityWorkflowExecution(Consumer<VulnerabilityWorkflowExecutionCgBuilder> selection, Consumer<VulnerabilityWorkflowExecutionArgs> options) {
        return $_field("vulnerabilityWorkflowExecution", new VulnerabilityWorkflowExecutionCgBuilder(), selection, new VulnerabilityWorkflowExecutionArgs(), options);
    }

    /**
     * Returns a vulnerability workflow execution. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectCgBuilder vulnerabilityWorkflowExecution(VulnerabilityWorkflowExecutionCgBuilder selection, Consumer<VulnerabilityWorkflowExecutionArgs> options) {
        return $_field("vulnerabilityWorkflowExecution", selection, new VulnerabilityWorkflowExecutionArgs(), options);
    }

    /**
     * Indicates whether web-based commit signing is enabled for the project. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ProjectCgBuilder webBasedCommitSigningEnabled() {
        return $_field("webBasedCommitSigningEnabled");
    }

    /**
     * Indicates whether web-based commit signing is enabled for the project. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ProjectCgBuilder webBasedCommitSigningEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webBasedCommitSigningEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the project.
     */
    public ProjectCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the project.
     */
    public ProjectCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the project.
     */
    public ProjectCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the project.
     */
    public ProjectCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A single project webhook. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder webhook(Consumer<ProjectHookCgBuilder> selection) {
        return $_field("webhook", new ProjectHookCgBuilder(), selection);
    }

    /**
     * A single project webhook. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder webhook(ProjectHookCgBuilder selection) {
        return $_field("webhook", selection);
    }

    /**
     * A single project webhook. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder webhook(Consumer<ProjectHookCgBuilder> selection, Consumer<WebhookArgs> options) {
        return $_field("webhook", new ProjectHookCgBuilder(), selection, new WebhookArgs(), options);
    }

    /**
     * A single project webhook. Introduced in GitLab 18.5: Status: Experiment.
     */
    public ProjectCgBuilder webhook(ProjectHookCgBuilder selection, Consumer<WebhookArgs> options) {
        return $_field("webhook", selection, new WebhookArgs(), options);
    }

    /**
     * Indicates if Wikis are enabled for the current user
     */
    public ProjectCgBuilder wikiEnabled() {
        return $_field("wikiEnabled");
    }

    /**
     * Indicates if Wikis are enabled for the current user
     */
    public ProjectCgBuilder wikiEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("wikiEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Wiki pages of the project. Introduced in GitLab 19.2: Status: Experiment.
     */
    public ProjectCgBuilder wikiPages(Consumer<WikiPageConnectionCgBuilder> selection) {
        return $_field("wikiPages", new WikiPageConnectionCgBuilder(), selection);
    }

    /**
     * Wiki pages of the project. Introduced in GitLab 19.2: Status: Experiment.
     */
    public ProjectCgBuilder wikiPages(WikiPageConnectionCgBuilder selection) {
        return $_field("wikiPages", selection);
    }

    /**
     * Wiki pages of the project. Introduced in GitLab 19.2: Status: Experiment.
     */
    public ProjectCgBuilder wikiPages(Consumer<WikiPageConnectionCgBuilder> selection, Consumer<WikiPagesArgs> options) {
        return $_field("wikiPages", new WikiPageConnectionCgBuilder(), selection, new WikiPagesArgs(), options);
    }

    /**
     * Wiki pages of the project. Introduced in GitLab 19.2: Status: Experiment.
     */
    public ProjectCgBuilder wikiPages(WikiPageConnectionCgBuilder selection, Consumer<WikiPagesArgs> options) {
        return $_field("wikiPages", selection, new WikiPagesArgs(), options);
    }

    /**
     * Counts of work items by state for the project. Introduced in GitLab 16.7: Status: Experiment.
     */
    public ProjectCgBuilder workItemStateCounts(Consumer<WorkItemStateCountsTypeCgBuilder> selection) {
        return $_field("workItemStateCounts", new WorkItemStateCountsTypeCgBuilder(), selection);
    }

    /**
     * Counts of work items by state for the project. Introduced in GitLab 16.7: Status: Experiment.
     */
    public ProjectCgBuilder workItemStateCounts(WorkItemStateCountsTypeCgBuilder selection) {
        return $_field("workItemStateCounts", selection);
    }

    /**
     * Counts of work items by state for the project. Introduced in GitLab 16.7: Status: Experiment.
     */
    public ProjectCgBuilder workItemStateCounts(Consumer<WorkItemStateCountsTypeCgBuilder> selection, Consumer<WorkItemStateCountsArgs> options) {
        return $_field("workItemStateCounts", new WorkItemStateCountsTypeCgBuilder(), selection, new WorkItemStateCountsArgs(), options);
    }

    /**
     * Counts of work items by state for the project. Introduced in GitLab 16.7: Status: Experiment.
     */
    public ProjectCgBuilder workItemStateCounts(WorkItemStateCountsTypeCgBuilder selection, Consumer<WorkItemStateCountsArgs> options) {
        return $_field("workItemStateCounts", selection, new WorkItemStateCountsArgs(), options);
    }

    /**
     * Work item types available to the project.
     */
    public ProjectCgBuilder workItemTypes(Consumer<WorkItemTypeConnectionCgBuilder> selection) {
        return $_field("workItemTypes", new WorkItemTypeConnectionCgBuilder(), selection);
    }

    /**
     * Work item types available to the project.
     */
    public ProjectCgBuilder workItemTypes(WorkItemTypeConnectionCgBuilder selection) {
        return $_field("workItemTypes", selection);
    }

    /**
     * Work item types available to the project.
     */
    public ProjectCgBuilder workItemTypes(Consumer<WorkItemTypeConnectionCgBuilder> selection, Consumer<WorkItemTypesArgs> options) {
        return $_field("workItemTypes", new WorkItemTypeConnectionCgBuilder(), selection, new WorkItemTypesArgs(), options);
    }

    /**
     * Work item types available to the project.
     */
    public ProjectCgBuilder workItemTypes(WorkItemTypeConnectionCgBuilder selection, Consumer<WorkItemTypesArgs> options) {
        return $_field("workItemTypes", selection, new WorkItemTypesArgs(), options);
    }

    /**
     * Work items of the project. Introduced in GitLab 15.1: Status: Experiment.
     */
    public ProjectCgBuilder workItems(Consumer<WorkItemConnectionCgBuilder> selection) {
        return $_field("workItems", new WorkItemConnectionCgBuilder(), selection);
    }

    /**
     * Work items of the project. Introduced in GitLab 15.1: Status: Experiment.
     */
    public ProjectCgBuilder workItems(WorkItemConnectionCgBuilder selection) {
        return $_field("workItems", selection);
    }

    /**
     * Work items of the project. Introduced in GitLab 15.1: Status: Experiment.
     */
    public ProjectCgBuilder workItems(Consumer<WorkItemConnectionCgBuilder> selection, Consumer<WorkItemsArgs> options) {
        return $_field("workItems", new WorkItemConnectionCgBuilder(), selection, new WorkItemsArgs(), options);
    }

    /**
     * Work items of the project. Introduced in GitLab 15.1: Status: Experiment.
     */
    public ProjectCgBuilder workItems(WorkItemConnectionCgBuilder selection, Consumer<WorkItemsArgs> options) {
        return $_field("workItems", selection, new WorkItemsArgs(), options);
    }

    /**
     * Arguments of <code>agentConfigurations</code>. The required ones are always parameters of the method.
     */
    public static class AgentConfigurationsArgs extends CgFieldBuilder<AgentConfigurationsArgs> {

        public AgentConfigurationsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AgentConfigurationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AgentConfigurationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AgentConfigurationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AgentConfigurationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AgentConfigurationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AgentConfigurationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AgentConfigurationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AgentConfigurationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiCatalogItem</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogItemArgs extends CgFieldBuilder<AiCatalogItemArgs> {

        public AiCatalogItemArgs $_addAllArgs() {
            $_arg("id");
            $_arg("showSoftDeleted");
            return this;
        }

        /**
         * Global ID of the catalog item to find.
         */
        public AiCatalogItemArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the catalog item to find.
         */
        public AiCatalogItemArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Whether to show the item if it has been soft-deleted. Defaults to `false`.
         */
        public AiCatalogItemArgs showSoftDeleted() {
            return $_arg("showSoftDeleted");
        }

        /**
         * Whether to show the item if it has been soft-deleted. Defaults to `false`.
         */
        public AiCatalogItemArgs showSoftDeleted(Consumer<CgArgBuilder> options) {
            return $_arg("showSoftDeleted", options);
        }
    }

    /**
     * Arguments of <code>aiCatalogItemConsumerForItem</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogItemConsumerForItemArgs extends CgFieldBuilder<AiCatalogItemConsumerForItemArgs> {

        public AiCatalogItemConsumerForItemArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the catalog item to return the configuration of.
         */
        public AiCatalogItemConsumerForItemArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the catalog item to return the configuration of.
         */
        public AiCatalogItemConsumerForItemArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>aiCatalogItems</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogItemsArgs extends CgFieldBuilder<AiCatalogItemsArgs> {

        public AiCatalogItemsArgs $_addAllArgs() {
            $_arg("itemTypes");
            $_arg("enabled");
            $_arg("allAvailable");
            $_arg("search");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Types of items to retrieve.
         */
        public AiCatalogItemsArgs itemTypes() {
            return $_arg("itemTypes");
        }

        /**
         * Types of items to retrieve.
         */
        public AiCatalogItemsArgs itemTypes(Consumer<CgArgBuilder> options) {
            return $_arg("itemTypes", options);
        }

        /**
         * Include only items that are enabled or disabled in the project.
         */
        public AiCatalogItemsArgs enabled() {
            return $_arg("enabled");
        }

        /**
         * Include only items that are enabled or disabled in the project.
         */
        public AiCatalogItemsArgs enabled(Consumer<CgArgBuilder> options) {
            return $_arg("enabled", options);
        }

        /**
         * Include public items from the AI Catalog.
         */
        public AiCatalogItemsArgs allAvailable() {
            return $_arg("allAvailable");
        }

        /**
         * Include public items from the AI Catalog.
         */
        public AiCatalogItemsArgs allAvailable(Consumer<CgArgBuilder> options) {
            return $_arg("allAvailable", options);
        }

        /**
         * Search items by name and description.
         */
        public AiCatalogItemsArgs search() {
            return $_arg("search");
        }

        /**
         * Search items by name and description.
         */
        public AiCatalogItemsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort order of items.
         */
        public AiCatalogItemsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order of items.
         */
        public AiCatalogItemsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogItemsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogItemsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogItemsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogItemsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogItemsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogItemsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogItemsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogItemsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiFlowTriggers</code>. The required ones are always parameters of the method.
     */
    public static class AiFlowTriggersArgs extends CgFieldBuilder<AiFlowTriggersArgs> {

        public AiFlowTriggersArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter AI flow triggers by IDs.
         */
        public AiFlowTriggersArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter AI flow triggers by IDs.
         */
        public AiFlowTriggersArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiFlowTriggersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiFlowTriggersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiFlowTriggersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiFlowTriggersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiFlowTriggersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiFlowTriggersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiFlowTriggersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiFlowTriggersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiGovernanceMetrics</code>. The required ones are always parameters of the method.
     */
    public static class AiGovernanceMetricsArgs extends CgFieldBuilder<AiGovernanceMetricsArgs> {

        public AiGovernanceMetricsArgs $_addAllArgs() {
            $_arg("timeframe");
            $_arg("agentClass");
            return this;
        }

        /**
         * Time window for the metrics. Defaults to LAST_7_DAYS.
         */
        public AiGovernanceMetricsArgs timeframe() {
            return $_arg("timeframe");
        }

        /**
         * Time window for the metrics. Defaults to LAST_7_DAYS.
         */
        public AiGovernanceMetricsArgs timeframe(Consumer<CgArgBuilder> options) {
            return $_arg("timeframe", options);
        }

        /**
         * Agent class to segment the metrics by. Defaults to ALL.
         */
        public AiGovernanceMetricsArgs agentClass() {
            return $_arg("agentClass");
        }

        /**
         * Agent class to segment the metrics by. Defaults to ALL.
         */
        public AiGovernanceMetricsArgs agentClass(Consumer<CgArgBuilder> options) {
            return $_arg("agentClass", options);
        }
    }

    /**
     * Arguments of <code>aiGovernanceSessions</code>. The required ones are always parameters of the method.
     */
    public static class AiGovernanceSessionsArgs extends CgFieldBuilder<AiGovernanceSessionsArgs> {

        public AiGovernanceSessionsArgs $_addAllArgs() {
            $_arg("id");
            $_arg("flowType");
            $_arg("agentClass");
            $_arg("sessionStartedAfter");
            $_arg("sessionStartedBefore");
            $_arg("triggeredByUserId");
            $_arg("not");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Global ID of the session.
         */
        public AiGovernanceSessionsArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the session.
         */
        public AiGovernanceSessionsArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Filter by flow type.
         */
        public AiGovernanceSessionsArgs flowType() {
            return $_arg("flowType");
        }

        /**
         * Filter by flow type.
         */
        public AiGovernanceSessionsArgs flowType(Consumer<CgArgBuilder> options) {
            return $_arg("flowType", options);
        }

        /**
         * Filter sessions by agent class. Defaults to all agent classes.
         */
        public AiGovernanceSessionsArgs agentClass() {
            return $_arg("agentClass");
        }

        /**
         * Filter sessions by agent class. Defaults to all agent classes.
         */
        public AiGovernanceSessionsArgs agentClass(Consumer<CgArgBuilder> options) {
            return $_arg("agentClass", options);
        }

        /**
         * Return sessions started at or after the timestamp.
         */
        public AiGovernanceSessionsArgs sessionStartedAfter() {
            return $_arg("sessionStartedAfter");
        }

        /**
         * Return sessions started at or after the timestamp.
         */
        public AiGovernanceSessionsArgs sessionStartedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("sessionStartedAfter", options);
        }

        /**
         * Return sessions started at or before the timestamp.
         */
        public AiGovernanceSessionsArgs sessionStartedBefore() {
            return $_arg("sessionStartedBefore");
        }

        /**
         * Return sessions started at or before the timestamp.
         */
        public AiGovernanceSessionsArgs sessionStartedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("sessionStartedBefore", options);
        }

        /**
         * Filter to sessions triggered by the user with the given global ID.
         */
        public AiGovernanceSessionsArgs triggeredByUserId() {
            return $_arg("triggeredByUserId");
        }

        /**
         * Filter to sessions triggered by the user with the given global ID.
         */
        public AiGovernanceSessionsArgs triggeredByUserId(Consumer<CgArgBuilder> options) {
            return $_arg("triggeredByUserId", options);
        }

        /**
         * Negated filter conditions.
         */
        public AiGovernanceSessionsArgs not() {
            return $_arg("not");
        }

        /**
         * Negated filter conditions.
         */
        public AiGovernanceSessionsArgs not(Consumer<AiGovernanceSessionNegatedFilterInputCgBuilder> selection) {
            return $_arg("not", new AiGovernanceSessionNegatedFilterInputCgBuilder(), selection);
        }

        /**
         * Negated filter conditions.
         */
        public AiGovernanceSessionsArgs not(Consumer<AiGovernanceSessionNegatedFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new AiGovernanceSessionNegatedFilterInputCgBuilder(), selection, options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiGovernanceSessionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiGovernanceSessionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiGovernanceSessionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiGovernanceSessionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiGovernanceSessionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiGovernanceSessionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiGovernanceSessionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiGovernanceSessionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiGovernanceToolCalls</code>. The required ones are always parameters of the method.
     */
    public static class AiGovernanceToolCallsArgs extends CgFieldBuilder<AiGovernanceToolCallsArgs> {

        public AiGovernanceToolCallsArgs $_addAllArgs() {
            $_arg("timeframe");
            $_arg("agentClass");
            return this;
        }

        /**
         * Time window for the tool calls. Defaults to LAST_7_DAYS.
         */
        public AiGovernanceToolCallsArgs timeframe() {
            return $_arg("timeframe");
        }

        /**
         * Time window for the tool calls. Defaults to LAST_7_DAYS.
         */
        public AiGovernanceToolCallsArgs timeframe(Consumer<CgArgBuilder> options) {
            return $_arg("timeframe", options);
        }

        /**
         * Agent class to segment the tool calls by. Defaults to ALL.
         */
        public AiGovernanceToolCallsArgs agentClass() {
            return $_arg("agentClass");
        }

        /**
         * Agent class to segment the tool calls by. Defaults to ALL.
         */
        public AiGovernanceToolCallsArgs agentClass(Consumer<CgArgBuilder> options) {
            return $_arg("agentClass", options);
        }
    }

    /**
     * Arguments of <code>aiMetrics</code>. The required ones are always parameters of the method.
     */
    public static class AiMetricsArgs extends CgFieldBuilder<AiMetricsArgs> {

        public AiMetricsArgs $_addAllArgs() {
            $_arg("startDate");
            $_arg("endDate");
            return this;
        }

        /**
         * Date range to start from. Default is the beginning of current month.
         */
        public AiMetricsArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Date range to start from. Default is the beginning of current month.
         */
        public AiMetricsArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * Date range to end at. Default is the end of current month.
         */
        public AiMetricsArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * Date range to end at. Default is the end of current month.
         */
        public AiMetricsArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }
    }

    /**
     * Arguments of <code>aiUserMetrics</code>. The required ones are always parameters of the method.
     */
    public static class AiUserMetricsArgs extends CgFieldBuilder<AiUserMetricsArgs> {

        public AiUserMetricsArgs $_addAllArgs() {
            $_arg("startDate");
            $_arg("endDate");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Date range to start from. Default is the beginning of current month.<br>
         *            ClickHouse needs to be enabled when passing this param.
         */
        public AiUserMetricsArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Date range to start from. Default is the beginning of current month.<br>
         *            ClickHouse needs to be enabled when passing this param.
         */
        public AiUserMetricsArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * Date range to end at. Default is the end of current month.<br>
         *            ClickHouse needs to be enabled when passing this param.
         */
        public AiUserMetricsArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * Date range to end at. Default is the end of current month.<br>
         *            ClickHouse needs to be enabled when passing this param.
         */
        public AiUserMetricsArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * Sort AI user metrics.
         */
        public AiUserMetricsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort AI user metrics.
         */
        public AiUserMetricsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiUserMetricsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiUserMetricsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiUserMetricsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiUserMetricsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiUserMetricsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiUserMetricsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiUserMetricsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiUserMetricsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiXrayReports</code>. The required ones are always parameters of the method.
     */
    public static class AiXrayReportsArgs extends CgFieldBuilder<AiXrayReportsArgs> {

        public AiXrayReportsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiXrayReportsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiXrayReportsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiXrayReportsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiXrayReportsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiXrayReportsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiXrayReportsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiXrayReportsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiXrayReportsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>alertManagementAlert</code>. The required ones are always parameters of the method.
     */
    public static class AlertManagementAlertArgs extends CgFieldBuilder<AlertManagementAlertArgs> {

        public AlertManagementAlertArgs $_addAllArgs() {
            $_arg("iid");
            $_arg("statuses");
            $_arg("sort");
            $_arg("domain");
            $_arg("search");
            $_arg("assigneeUsername");
            return this;
        }

        /**
         * IID of the alert. For example, "1".
         */
        public AlertManagementAlertArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the alert. For example, "1".
         */
        public AlertManagementAlertArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * Alerts with the specified statues. For example, `[TRIGGERED]`.
         */
        public AlertManagementAlertArgs statuses() {
            return $_arg("statuses");
        }

        /**
         * Alerts with the specified statues. For example, `[TRIGGERED]`.
         */
        public AlertManagementAlertArgs statuses(Consumer<CgArgBuilder> options) {
            return $_arg("statuses", options);
        }

        /**
         * Sort alerts by the criteria.
         */
        public AlertManagementAlertArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort alerts by the criteria.
         */
        public AlertManagementAlertArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter query for given domain.
         */
        public AlertManagementAlertArgs domain() {
            return $_arg("domain");
        }

        /**
         * Filter query for given domain.
         */
        public AlertManagementAlertArgs domain(Consumer<CgArgBuilder> options) {
            return $_arg("domain", options);
        }

        /**
         * Search query for title, description, service, or monitoring_tool.
         */
        public AlertManagementAlertArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title, description, service, or monitoring_tool.
         */
        public AlertManagementAlertArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Username of a user assigned to the issue.
         */
        public AlertManagementAlertArgs assigneeUsername() {
            return $_arg("assigneeUsername");
        }

        /**
         * Username of a user assigned to the issue.
         */
        public AlertManagementAlertArgs assigneeUsername(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsername", options);
        }
    }

    /**
     * Arguments of <code>alertManagementAlertStatusCounts</code>. The required ones are always parameters of the method.
     */
    public static class AlertManagementAlertStatusCountsArgs extends CgFieldBuilder<AlertManagementAlertStatusCountsArgs> {

        public AlertManagementAlertStatusCountsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("assigneeUsername");
            return this;
        }

        /**
         * Search query for title, description, service, or monitoring_tool.
         */
        public AlertManagementAlertStatusCountsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title, description, service, or monitoring_tool.
         */
        public AlertManagementAlertStatusCountsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Username of a user assigned to the issue.
         */
        public AlertManagementAlertStatusCountsArgs assigneeUsername() {
            return $_arg("assigneeUsername");
        }

        /**
         * Username of a user assigned to the issue.
         */
        public AlertManagementAlertStatusCountsArgs assigneeUsername(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsername", options);
        }
    }

    /**
     * Arguments of <code>alertManagementAlerts</code>. The required ones are always parameters of the method.
     */
    public static class AlertManagementAlertsArgs extends CgFieldBuilder<AlertManagementAlertsArgs> {

        public AlertManagementAlertsArgs $_addAllArgs() {
            $_arg("iid");
            $_arg("statuses");
            $_arg("sort");
            $_arg("domain");
            $_arg("search");
            $_arg("assigneeUsername");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * IID of the alert. For example, "1".
         */
        public AlertManagementAlertsArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the alert. For example, "1".
         */
        public AlertManagementAlertsArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * Alerts with the specified statues. For example, `[TRIGGERED]`.
         */
        public AlertManagementAlertsArgs statuses() {
            return $_arg("statuses");
        }

        /**
         * Alerts with the specified statues. For example, `[TRIGGERED]`.
         */
        public AlertManagementAlertsArgs statuses(Consumer<CgArgBuilder> options) {
            return $_arg("statuses", options);
        }

        /**
         * Sort alerts by the criteria.
         */
        public AlertManagementAlertsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort alerts by the criteria.
         */
        public AlertManagementAlertsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter query for given domain.
         */
        public AlertManagementAlertsArgs domain() {
            return $_arg("domain");
        }

        /**
         * Filter query for given domain.
         */
        public AlertManagementAlertsArgs domain(Consumer<CgArgBuilder> options) {
            return $_arg("domain", options);
        }

        /**
         * Search query for title, description, service, or monitoring_tool.
         */
        public AlertManagementAlertsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title, description, service, or monitoring_tool.
         */
        public AlertManagementAlertsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Username of a user assigned to the issue.
         */
        public AlertManagementAlertsArgs assigneeUsername() {
            return $_arg("assigneeUsername");
        }

        /**
         * Username of a user assigned to the issue.
         */
        public AlertManagementAlertsArgs assigneeUsername(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsername", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AlertManagementAlertsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AlertManagementAlertsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AlertManagementAlertsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AlertManagementAlertsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AlertManagementAlertsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AlertManagementAlertsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AlertManagementAlertsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AlertManagementAlertsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>alertManagementHttpIntegrations</code>. The required ones are always parameters of the method.
     */
    public static class AlertManagementHttpIntegrationsArgs extends CgFieldBuilder<AlertManagementHttpIntegrationsArgs> {

        public AlertManagementHttpIntegrationsArgs $_addAllArgs() {
            $_arg("id");
            $_arg("types");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * ID of the integration.
         */
        public AlertManagementHttpIntegrationsArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the integration.
         */
        public AlertManagementHttpIntegrationsArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Types of integrations to return. Default is `[HTTP]`.
         */
        public AlertManagementHttpIntegrationsArgs types() {
            return $_arg("types");
        }

        /**
         * Types of integrations to return. Default is `[HTTP]`.
         */
        public AlertManagementHttpIntegrationsArgs types(Consumer<CgArgBuilder> options) {
            return $_arg("types", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AlertManagementHttpIntegrationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AlertManagementHttpIntegrationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AlertManagementHttpIntegrationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AlertManagementHttpIntegrationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AlertManagementHttpIntegrationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AlertManagementHttpIntegrationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AlertManagementHttpIntegrationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AlertManagementHttpIntegrationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>alertManagementIntegrations</code>. The required ones are always parameters of the method.
     */
    public static class AlertManagementIntegrationsArgs extends CgFieldBuilder<AlertManagementIntegrationsArgs> {

        public AlertManagementIntegrationsArgs $_addAllArgs() {
            $_arg("id");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * ID of the integration.
         */
        public AlertManagementIntegrationsArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the integration.
         */
        public AlertManagementIntegrationsArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AlertManagementIntegrationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AlertManagementIntegrationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AlertManagementIntegrationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AlertManagementIntegrationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AlertManagementIntegrationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AlertManagementIntegrationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AlertManagementIntegrationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AlertManagementIntegrationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>alertManagementPayloadFields</code>. The required ones are always parameters of the method.
     */
    public static class AlertManagementPayloadFieldsArgs extends CgFieldBuilder<AlertManagementPayloadFieldsArgs> {

        public AlertManagementPayloadFieldsArgs $_addAllArgs() {
            $_arg("payloadExample");
            return this;
        }

        /**
         * Sample payload for extracting alert fields for custom mappings.
         */
        public AlertManagementPayloadFieldsArgs payloadExample() {
            return $_arg("payloadExample");
        }

        /**
         * Sample payload for extracting alert fields for custom mappings.
         */
        public AlertManagementPayloadFieldsArgs payloadExample(Consumer<CgArgBuilder> options) {
            return $_arg("payloadExample", options);
        }
    }

    /**
     * Arguments of <code>approvalPolicies</code>. The required ones are always parameters of the method.
     */
    public static class ApprovalPoliciesArgs extends CgFieldBuilder<ApprovalPoliciesArgs> {

        public ApprovalPoliciesArgs $_addAllArgs() {
            $_arg("relationship");
            $_arg("includeUnscoped");
            $_arg("deduplicatePolicies");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter policies by the given policy relationship. Default is DIRECT.
         */
        public ApprovalPoliciesArgs relationship() {
            return $_arg("relationship");
        }

        /**
         * Filter policies by the given policy relationship. Default is DIRECT.
         */
        public ApprovalPoliciesArgs relationship(Consumer<CgArgBuilder> options) {
            return $_arg("relationship", options);
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public ApprovalPoliciesArgs includeUnscoped() {
            return $_arg("includeUnscoped");
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public ApprovalPoliciesArgs includeUnscoped(Consumer<CgArgBuilder> options) {
            return $_arg("includeUnscoped", options);
        }

        /**
         * Remove duplicate policies when the same policy is applied via multiple routes.
         */
        public ApprovalPoliciesArgs deduplicatePolicies() {
            return $_arg("deduplicatePolicies");
        }

        /**
         * Remove duplicate policies when the same policy is applied via multiple routes.
         */
        public ApprovalPoliciesArgs deduplicatePolicies(Consumer<CgArgBuilder> options) {
            return $_arg("deduplicatePolicies", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApprovalPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApprovalPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApprovalPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApprovalPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApprovalPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApprovalPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApprovalPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApprovalPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ascpComponents</code>. The required ones are always parameters of the method.
     */
    public static class AscpComponentsArgs extends CgFieldBuilder<AscpComponentsArgs> {

        public AscpComponentsArgs $_addAllArgs() {
            $_arg("title");
            $_arg("subDirectory");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter by component title (case-insensitive partial match).
         */
        public AscpComponentsArgs title() {
            return $_arg("title");
        }

        /**
         * Filter by component title (case-insensitive partial match).
         */
        public AscpComponentsArgs title(Consumer<CgArgBuilder> options) {
            return $_arg("title", options);
        }

        /**
         * Filter by exact sub-directory path.
         */
        public AscpComponentsArgs subDirectory() {
            return $_arg("subDirectory");
        }

        /**
         * Filter by exact sub-directory path.
         */
        public AscpComponentsArgs subDirectory(Consumer<CgArgBuilder> options) {
            return $_arg("subDirectory", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AscpComponentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AscpComponentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AscpComponentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AscpComponentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AscpComponentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AscpComponentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AscpComponentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AscpComponentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ascpScans</code>. The required ones are always parameters of the method.
     */
    public static class AscpScansArgs extends CgFieldBuilder<AscpScansArgs> {

        public AscpScansArgs $_addAllArgs() {
            $_arg("scanType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter by scan type.
         */
        public AscpScansArgs scanType() {
            return $_arg("scanType");
        }

        /**
         * Filter by scan type.
         */
        public AscpScansArgs scanType(Consumer<CgArgBuilder> options) {
            return $_arg("scanType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AscpScansArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AscpScansArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AscpScansArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AscpScansArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AscpScansArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AscpScansArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AscpScansArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AscpScansArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>autocompleteUsers</code>. The required ones are always parameters of the method.
     */
    public static class AutocompleteUsersArgs extends CgFieldBuilder<AutocompleteUsersArgs> {

        public AutocompleteUsersArgs $_addAllArgs() {
            $_arg("search");
            return this;
        }

        /**
         * Query to search users by name, username, or public email.
         */
        public AutocompleteUsersArgs search() {
            return $_arg("search");
        }

        /**
         * Query to search users by name, username, or public email.
         */
        public AutocompleteUsersArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }
    }

    /**
     * Arguments of <code>availableDeployKeys</code>. The required ones are always parameters of the method.
     */
    public static class AvailableDeployKeysArgs extends CgFieldBuilder<AvailableDeployKeysArgs> {

        public AvailableDeployKeysArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("titleQuery");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AvailableDeployKeysArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AvailableDeployKeysArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AvailableDeployKeysArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AvailableDeployKeysArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AvailableDeployKeysArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AvailableDeployKeysArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AvailableDeployKeysArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AvailableDeployKeysArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * Term by which to search deploy key titles.
         */
        public AvailableDeployKeysArgs titleQuery() {
            return $_arg("titleQuery");
        }

        /**
         * Term by which to search deploy key titles.
         */
        public AvailableDeployKeysArgs titleQuery(Consumer<CgArgBuilder> options) {
            return $_arg("titleQuery", options);
        }
    }

    /**
     * Arguments of <code>board</code>. The required ones are always parameters of the method.
     */
    public static class BoardArgs extends CgFieldBuilder<BoardArgs> {

        public BoardArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the board.
         */
        public BoardArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the board.
         */
        public BoardArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>boards</code>. The required ones are always parameters of the method.
     */
    public static class BoardsArgs extends CgFieldBuilder<BoardsArgs> {

        public BoardsArgs $_addAllArgs() {
            $_arg("id");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Find a board by its ID.
         */
        public BoardsArgs id() {
            return $_arg("id");
        }

        /**
         * Find a board by its ID.
         */
        public BoardsArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public BoardsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public BoardsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public BoardsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public BoardsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public BoardsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public BoardsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public BoardsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public BoardsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>branchRules</code>. The required ones are always parameters of the method.
     */
    public static class BranchRulesArgs extends CgFieldBuilder<BranchRulesArgs> {

        public BranchRulesArgs $_addAllArgs() {
            $_arg("buildMissing");
            $_arg("after");
            $_arg("first");
            return this;
        }

        /**
         * Return unpersisted custom branch rules.
         */
        public BranchRulesArgs buildMissing() {
            return $_arg("buildMissing");
        }

        /**
         * Return unpersisted custom branch rules.
         */
        public BranchRulesArgs buildMissing(Consumer<CgArgBuilder> options) {
            return $_arg("buildMissing", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public BranchRulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public BranchRulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public BranchRulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public BranchRulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }
    }

    /**
     * Arguments of <code>ciAccessAuthorizedAgents</code>. The required ones are always parameters of the method.
     */
    public static class CiAccessAuthorizedAgentsArgs extends CgFieldBuilder<CiAccessAuthorizedAgentsArgs> {

        public CiAccessAuthorizedAgentsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiAccessAuthorizedAgentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiAccessAuthorizedAgentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiAccessAuthorizedAgentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiAccessAuthorizedAgentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiAccessAuthorizedAgentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiAccessAuthorizedAgentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiAccessAuthorizedAgentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiAccessAuthorizedAgentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ciConfigVariables</code>. The required ones are always parameters of the method.
     */
    public static class CiConfigVariablesArgs extends CgFieldBuilder<CiConfigVariablesArgs> {

        public CiConfigVariablesArgs $_addAllArgs() {
            $_arg("failOnCacheMiss");
            $_arg("ref");
            return this;
        }

        /**
         * Whether to throw an error if cache is not ready.
         */
        public CiConfigVariablesArgs failOnCacheMiss() {
            return $_arg("failOnCacheMiss");
        }

        /**
         * Whether to throw an error if cache is not ready.
         */
        public CiConfigVariablesArgs failOnCacheMiss(Consumer<CgArgBuilder> options) {
            return $_arg("failOnCacheMiss", options);
        }

        /**
         * Ref.
         */
        public CiConfigVariablesArgs ref() {
            return $_arg("ref");
        }

        /**
         * Ref.
         */
        public CiConfigVariablesArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }
    }

    /**
     * Arguments of <code>ciDownstreamProjectSubscriptions</code>. The required ones are always parameters of the method.
     */
    public static class CiDownstreamProjectSubscriptionsArgs extends CgFieldBuilder<CiDownstreamProjectSubscriptionsArgs> {

        public CiDownstreamProjectSubscriptionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiDownstreamProjectSubscriptionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiDownstreamProjectSubscriptionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiDownstreamProjectSubscriptionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiDownstreamProjectSubscriptionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiDownstreamProjectSubscriptionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiDownstreamProjectSubscriptionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiDownstreamProjectSubscriptionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiDownstreamProjectSubscriptionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ciJobTokenAuthLogs</code>. The required ones are always parameters of the method.
     */
    public static class CiJobTokenAuthLogsArgs extends CgFieldBuilder<CiJobTokenAuthLogsArgs> {

        public CiJobTokenAuthLogsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiJobTokenAuthLogsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiJobTokenAuthLogsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiJobTokenAuthLogsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiJobTokenAuthLogsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiJobTokenAuthLogsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiJobTokenAuthLogsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiJobTokenAuthLogsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiJobTokenAuthLogsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ciPipelineCreationInputs</code>. The required ones are always parameters of the method.
     */
    public static class CiPipelineCreationInputsArgs extends CgFieldBuilder<CiPipelineCreationInputsArgs> {

        public CiPipelineCreationInputsArgs $_addAllArgs() {
            $_arg("failOnCacheMiss");
            $_arg("ref");
            return this;
        }

        /**
         * Whether to throw an error for a cache miss.
         */
        public CiPipelineCreationInputsArgs failOnCacheMiss() {
            return $_arg("failOnCacheMiss");
        }

        /**
         * Whether to throw an error for a cache miss.
         */
        public CiPipelineCreationInputsArgs failOnCacheMiss(Consumer<CgArgBuilder> options) {
            return $_arg("failOnCacheMiss", options);
        }

        /**
         * Ref where to create the pipeline.
         */
        public CiPipelineCreationInputsArgs ref() {
            return $_arg("ref");
        }

        /**
         * Ref where to create the pipeline.
         */
        public CiPipelineCreationInputsArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }
    }

    /**
     * Arguments of <code>ciPipelineCreationRequest</code>. The required ones are always parameters of the method.
     */
    public static class CiPipelineCreationRequestArgs extends CgFieldBuilder<CiPipelineCreationRequestArgs> {

        public CiPipelineCreationRequestArgs $_addAllArgs() {
            $_arg("requestId");
            return this;
        }

        /**
         * ID of the pipeline creation request.
         */
        public CiPipelineCreationRequestArgs requestId() {
            return $_arg("requestId");
        }

        /**
         * ID of the pipeline creation request.
         */
        public CiPipelineCreationRequestArgs requestId(Consumer<CgArgBuilder> options) {
            return $_arg("requestId", options);
        }
    }

    /**
     * Arguments of <code>ciSubscribedProjects</code>. The required ones are always parameters of the method.
     */
    public static class CiSubscribedProjectsArgs extends CgFieldBuilder<CiSubscribedProjectsArgs> {

        public CiSubscribedProjectsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiSubscribedProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiSubscribedProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiSubscribedProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiSubscribedProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiSubscribedProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiSubscribedProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiSubscribedProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiSubscribedProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ciSubscriptionsProjects</code>. The required ones are always parameters of the method.
     */
    public static class CiSubscriptionsProjectsArgs extends CgFieldBuilder<CiSubscriptionsProjectsArgs> {

        public CiSubscriptionsProjectsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiSubscriptionsProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiSubscriptionsProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiSubscriptionsProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiSubscriptionsProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiSubscriptionsProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiSubscriptionsProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiSubscriptionsProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiSubscriptionsProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ciTemplate</code>. The required ones are always parameters of the method.
     */
    public static class CiTemplateArgs extends CgFieldBuilder<CiTemplateArgs> {

        public CiTemplateArgs $_addAllArgs() {
            $_arg("name");
            return this;
        }

        /**
         * Name of the CI/CD template to search for. Template must be formatted as `Name.gitlab-ci.yml`.
         */
        public CiTemplateArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the CI/CD template to search for. Template must be formatted as `Name.gitlab-ci.yml`.
         */
        public CiTemplateArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>ciUpstreamProjectSubscriptions</code>. The required ones are always parameters of the method.
     */
    public static class CiUpstreamProjectSubscriptionsArgs extends CgFieldBuilder<CiUpstreamProjectSubscriptionsArgs> {

        public CiUpstreamProjectSubscriptionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiUpstreamProjectSubscriptionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiUpstreamProjectSubscriptionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiUpstreamProjectSubscriptionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiUpstreamProjectSubscriptionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiUpstreamProjectSubscriptionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiUpstreamProjectSubscriptionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiUpstreamProjectSubscriptionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiUpstreamProjectSubscriptionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ciVariables</code>. The required ones are always parameters of the method.
     */
    public static class CiVariablesArgs extends CgFieldBuilder<CiVariablesArgs> {

        public CiVariablesArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Sort order of results.
         */
        public CiVariablesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order of results.
         */
        public CiVariablesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiVariablesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiVariablesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiVariablesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiVariablesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiVariablesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiVariablesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiVariablesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiVariablesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>clusterAgent</code>. The required ones are always parameters of the method.
     */
    public static class ClusterAgentArgs extends CgFieldBuilder<ClusterAgentArgs> {

        public ClusterAgentArgs $_addAllArgs() {
            $_arg("hasVulnerabilities");
            $_arg("hasRemoteDevelopmentAgentConfig");
            $_arg("hasWorkspacesAgentConfig");
            $_arg("hasRemoteDevelopmentEnabled");
            $_arg("name");
            return this;
        }

        /**
         * Returns only cluster agents which have vulnerabilities.
         */
        public ClusterAgentArgs hasVulnerabilities() {
            return $_arg("hasVulnerabilities");
        }

        /**
         * Returns only cluster agents which have vulnerabilities.
         */
        public ClusterAgentArgs hasVulnerabilities(Consumer<CgArgBuilder> options) {
            return $_arg("hasVulnerabilities", options);
        }

        /**
         * Returns only cluster agents which have an associated remote development agent config. Deprecated in GitLab 17.10: Use has_workspaces_agent_config filter instead.
         *
         * @deprecated Use has_workspaces_agent_config filter instead. Deprecated in GitLab 17.10.
         */
        @Deprecated
        public ClusterAgentArgs hasRemoteDevelopmentAgentConfig() {
            return $_arg("hasRemoteDevelopmentAgentConfig");
        }

        /**
         * Returns only cluster agents which have an associated remote development agent config. Deprecated in GitLab 17.10: Use has_workspaces_agent_config filter instead.
         *
         * @deprecated Use has_workspaces_agent_config filter instead. Deprecated in GitLab 17.10.
         */
        @Deprecated
        public ClusterAgentArgs hasRemoteDevelopmentAgentConfig(Consumer<CgArgBuilder> options) {
            return $_arg("hasRemoteDevelopmentAgentConfig", options);
        }

        /**
         * Returns only cluster agents which have an associated workspaces agent config.
         */
        public ClusterAgentArgs hasWorkspacesAgentConfig() {
            return $_arg("hasWorkspacesAgentConfig");
        }

        /**
         * Returns only cluster agents which have an associated workspaces agent config.
         */
        public ClusterAgentArgs hasWorkspacesAgentConfig(Consumer<CgArgBuilder> options) {
            return $_arg("hasWorkspacesAgentConfig", options);
        }

        /**
         * Returns only cluster agents which have been enabled with the remote development feature.
         */
        public ClusterAgentArgs hasRemoteDevelopmentEnabled() {
            return $_arg("hasRemoteDevelopmentEnabled");
        }

        /**
         * Returns only cluster agents which have been enabled with the remote development feature.
         */
        public ClusterAgentArgs hasRemoteDevelopmentEnabled(Consumer<CgArgBuilder> options) {
            return $_arg("hasRemoteDevelopmentEnabled", options);
        }

        /**
         * Name of the cluster agent.
         */
        public ClusterAgentArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the cluster agent.
         */
        public ClusterAgentArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>clusterAgents</code>. The required ones are always parameters of the method.
     */
    public static class ClusterAgentsArgs extends CgFieldBuilder<ClusterAgentsArgs> {

        public ClusterAgentsArgs $_addAllArgs() {
            $_arg("hasVulnerabilities");
            $_arg("hasRemoteDevelopmentAgentConfig");
            $_arg("hasWorkspacesAgentConfig");
            $_arg("hasRemoteDevelopmentEnabled");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns only cluster agents which have vulnerabilities.
         */
        public ClusterAgentsArgs hasVulnerabilities() {
            return $_arg("hasVulnerabilities");
        }

        /**
         * Returns only cluster agents which have vulnerabilities.
         */
        public ClusterAgentsArgs hasVulnerabilities(Consumer<CgArgBuilder> options) {
            return $_arg("hasVulnerabilities", options);
        }

        /**
         * Returns only cluster agents which have an associated remote development agent config. Deprecated in GitLab 17.10: Use has_workspaces_agent_config filter instead.
         *
         * @deprecated Use has_workspaces_agent_config filter instead. Deprecated in GitLab 17.10.
         */
        @Deprecated
        public ClusterAgentsArgs hasRemoteDevelopmentAgentConfig() {
            return $_arg("hasRemoteDevelopmentAgentConfig");
        }

        /**
         * Returns only cluster agents which have an associated remote development agent config. Deprecated in GitLab 17.10: Use has_workspaces_agent_config filter instead.
         *
         * @deprecated Use has_workspaces_agent_config filter instead. Deprecated in GitLab 17.10.
         */
        @Deprecated
        public ClusterAgentsArgs hasRemoteDevelopmentAgentConfig(Consumer<CgArgBuilder> options) {
            return $_arg("hasRemoteDevelopmentAgentConfig", options);
        }

        /**
         * Returns only cluster agents which have an associated workspaces agent config.
         */
        public ClusterAgentsArgs hasWorkspacesAgentConfig() {
            return $_arg("hasWorkspacesAgentConfig");
        }

        /**
         * Returns only cluster agents which have an associated workspaces agent config.
         */
        public ClusterAgentsArgs hasWorkspacesAgentConfig(Consumer<CgArgBuilder> options) {
            return $_arg("hasWorkspacesAgentConfig", options);
        }

        /**
         * Returns only cluster agents which have been enabled with the remote development feature.
         */
        public ClusterAgentsArgs hasRemoteDevelopmentEnabled() {
            return $_arg("hasRemoteDevelopmentEnabled");
        }

        /**
         * Returns only cluster agents which have been enabled with the remote development feature.
         */
        public ClusterAgentsArgs hasRemoteDevelopmentEnabled(Consumer<CgArgBuilder> options) {
            return $_arg("hasRemoteDevelopmentEnabled", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ClusterAgentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ClusterAgentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ClusterAgentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ClusterAgentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ClusterAgentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ClusterAgentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ClusterAgentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ClusterAgentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>commitReferences</code>. The required ones are always parameters of the method.
     */
    public static class CommitReferencesArgs extends CgFieldBuilder<CommitReferencesArgs> {

        public CommitReferencesArgs $_addAllArgs() {
            $_arg("commitSha");
            return this;
        }

        /**
         * Project commit SHA identifier. For example, `287774414568010855642518513f085491644061`.
         */
        public CommitReferencesArgs commitSha() {
            return $_arg("commitSha");
        }

        /**
         * Project commit SHA identifier. For example, `287774414568010855642518513f085491644061`.
         */
        public CommitReferencesArgs commitSha(Consumer<CgArgBuilder> options) {
            return $_arg("commitSha", options);
        }
    }

    /**
     * Arguments of <code>complianceControlStatus</code>. The required ones are always parameters of the method.
     */
    public static class ComplianceControlStatusArgs extends CgFieldBuilder<ComplianceControlStatusArgs> {

        public ComplianceControlStatusArgs $_addAllArgs() {
            $_arg("filters");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters applied when retrieving compliance control statuses for the project.
         */
        public ComplianceControlStatusArgs filters() {
            return $_arg("filters");
        }

        /**
         * Filters applied when retrieving compliance control statuses for the project.
         */
        public ComplianceControlStatusArgs filters(Consumer<ProjectComplianceControlStatusInputCgBuilder> selection) {
            return $_arg("filters", new ProjectComplianceControlStatusInputCgBuilder(), selection);
        }

        /**
         * Filters applied when retrieving compliance control statuses for the project.
         */
        public ComplianceControlStatusArgs filters(Consumer<ProjectComplianceControlStatusInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filters", new ProjectComplianceControlStatusInputCgBuilder(), selection, options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceControlStatusArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceControlStatusArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceControlStatusArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceControlStatusArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceControlStatusArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceControlStatusArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceControlStatusArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceControlStatusArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>complianceFrameworks</code>. The required ones are always parameters of the method.
     */
    public static class ComplianceFrameworksArgs extends CgFieldBuilder<ComplianceFrameworksArgs> {

        public ComplianceFrameworksArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("sort");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceFrameworksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceFrameworksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceFrameworksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceFrameworksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceFrameworksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceFrameworksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceFrameworksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceFrameworksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * Sort compliance frameworks by the criteria.
         */
        public ComplianceFrameworksArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort compliance frameworks by the criteria.
         */
        public ComplianceFrameworksArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }
    }

    /**
     * Arguments of <code>complianceRequirementStatuses</code>. The required ones are always parameters of the method.
     */
    public static class ComplianceRequirementStatusesArgs extends CgFieldBuilder<ComplianceRequirementStatusesArgs> {

        public ComplianceRequirementStatusesArgs $_addAllArgs() {
            $_arg("filters");
            $_arg("orderBy");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters applied when retrieving compliance requirement statuses.
         */
        public ComplianceRequirementStatusesArgs filters() {
            return $_arg("filters");
        }

        /**
         * Filters applied when retrieving compliance requirement statuses.
         */
        public ComplianceRequirementStatusesArgs filters(Consumer<ProjectRequirementComplianceStatusInputCgBuilder> selection) {
            return $_arg("filters", new ProjectRequirementComplianceStatusInputCgBuilder(), selection);
        }

        /**
         * Filters applied when retrieving compliance requirement statuses.
         */
        public ComplianceRequirementStatusesArgs filters(Consumer<ProjectRequirementComplianceStatusInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filters", new ProjectRequirementComplianceStatusInputCgBuilder(), selection, options);
        }

        /**
         * Field used to sort compliance requirement statuses.
         */
        public ComplianceRequirementStatusesArgs orderBy() {
            return $_arg("orderBy");
        }

        /**
         * Field used to sort compliance requirement statuses.
         */
        public ComplianceRequirementStatusesArgs orderBy(Consumer<CgArgBuilder> options) {
            return $_arg("orderBy", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceRequirementStatusesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceRequirementStatusesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceRequirementStatusesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceRequirementStatusesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceRequirementStatusesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceRequirementStatusesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceRequirementStatusesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceRequirementStatusesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>complianceStandardsAdherence</code>. The required ones are always parameters of the method.
     */
    public static class ComplianceStandardsAdherenceArgs extends CgFieldBuilder<ComplianceStandardsAdherenceArgs> {

        public ComplianceStandardsAdherenceArgs $_addAllArgs() {
            $_arg("filters");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters applied when retrieving compliance standards adherence.
         */
        public ComplianceStandardsAdherenceArgs filters() {
            return $_arg("filters");
        }

        /**
         * Filters applied when retrieving compliance standards adherence.
         */
        public ComplianceStandardsAdherenceArgs filters(Consumer<ComplianceStandardsProjectAdherenceInputCgBuilder> selection) {
            return $_arg("filters", new ComplianceStandardsProjectAdherenceInputCgBuilder(), selection);
        }

        /**
         * Filters applied when retrieving compliance standards adherence.
         */
        public ComplianceStandardsAdherenceArgs filters(Consumer<ComplianceStandardsProjectAdherenceInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filters", new ComplianceStandardsProjectAdherenceInputCgBuilder(), selection, options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceStandardsAdherenceArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceStandardsAdherenceArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceStandardsAdherenceArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceStandardsAdherenceArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceStandardsAdherenceArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceStandardsAdherenceArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceStandardsAdherenceArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceStandardsAdherenceArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>componentUsages</code>. The required ones are always parameters of the method.
     */
    public static class ComponentUsagesArgs extends CgFieldBuilder<ComponentUsagesArgs> {

        public ComponentUsagesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComponentUsagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComponentUsagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComponentUsagesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComponentUsagesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComponentUsagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComponentUsagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComponentUsagesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComponentUsagesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>componentVersions</code>. The required ones are always parameters of the method.
     */
    public static class ComponentVersionsArgs extends CgFieldBuilder<ComponentVersionsArgs> {

        public ComponentVersionsArgs $_addAllArgs() {
            $_arg("componentName");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Name of the SBoM component.
         */
        public ComponentVersionsArgs componentName() {
            return $_arg("componentName");
        }

        /**
         * Name of the SBoM component.
         */
        public ComponentVersionsArgs componentName(Consumer<CgArgBuilder> options) {
            return $_arg("componentName", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComponentVersionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComponentVersionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComponentVersionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComponentVersionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComponentVersionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComponentVersionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComponentVersionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComponentVersionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>components</code>. The required ones are always parameters of the method.
     */
    public static class ComponentsArgs extends CgFieldBuilder<ComponentsArgs> {

        public ComponentsArgs $_addAllArgs() {
            $_arg("name");
            return this;
        }

        /**
         * Entire name or part of the name.
         */
        public ComponentsArgs name() {
            return $_arg("name");
        }

        /**
         * Entire name or part of the name.
         */
        public ComponentsArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>containerProtectionRepositoryRules</code>. The required ones are always parameters of the method.
     */
    public static class ContainerProtectionRepositoryRulesArgs extends CgFieldBuilder<ContainerProtectionRepositoryRulesArgs> {

        public ContainerProtectionRepositoryRulesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContainerProtectionRepositoryRulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContainerProtectionRepositoryRulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContainerProtectionRepositoryRulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContainerProtectionRepositoryRulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContainerProtectionRepositoryRulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContainerProtectionRepositoryRulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContainerProtectionRepositoryRulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContainerProtectionRepositoryRulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>containerProtectionTagRules</code>. The required ones are always parameters of the method.
     */
    public static class ContainerProtectionTagRulesArgs extends CgFieldBuilder<ContainerProtectionTagRulesArgs> {

        public ContainerProtectionTagRulesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContainerProtectionTagRulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContainerProtectionTagRulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContainerProtectionTagRulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContainerProtectionTagRulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContainerProtectionTagRulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContainerProtectionTagRulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContainerProtectionTagRulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContainerProtectionTagRulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>containerRepositories</code>. The required ones are always parameters of the method.
     */
    public static class ContainerRepositoriesArgs extends CgFieldBuilder<ContainerRepositoriesArgs> {

        public ContainerRepositoriesArgs $_addAllArgs() {
            $_arg("name");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter the container repositories by their name.
         */
        public ContainerRepositoriesArgs name() {
            return $_arg("name");
        }

        /**
         * Filter the container repositories by their name.
         */
        public ContainerRepositoriesArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Sort container repositories by the criteria.
         */
        public ContainerRepositoriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort container repositories by the criteria.
         */
        public ContainerRepositoriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContainerRepositoriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContainerRepositoriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContainerRepositoriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContainerRepositoriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContainerRepositoriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContainerRepositoriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContainerRepositoriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContainerRepositoriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>corpuses</code>. The required ones are always parameters of the method.
     */
    public static class CorpusesArgs extends CgFieldBuilder<CorpusesArgs> {

        public CorpusesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CorpusesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CorpusesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CorpusesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CorpusesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CorpusesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CorpusesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CorpusesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CorpusesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>customizableDashboardVisualizations</code>. The required ones are always parameters of the method.
     */
    public static class CustomizableDashboardVisualizationsArgs extends CgFieldBuilder<CustomizableDashboardVisualizationsArgs> {

        public CustomizableDashboardVisualizationsArgs $_addAllArgs() {
            $_arg("slug");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Slug of the visualization to return.
         */
        public CustomizableDashboardVisualizationsArgs slug() {
            return $_arg("slug");
        }

        /**
         * Slug of the visualization to return.
         */
        public CustomizableDashboardVisualizationsArgs slug(Consumer<CgArgBuilder> options) {
            return $_arg("slug", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CustomizableDashboardVisualizationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CustomizableDashboardVisualizationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CustomizableDashboardVisualizationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CustomizableDashboardVisualizationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CustomizableDashboardVisualizationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CustomizableDashboardVisualizationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CustomizableDashboardVisualizationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CustomizableDashboardVisualizationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>customizableDashboards</code>. The required ones are always parameters of the method.
     */
    public static class CustomizableDashboardsArgs extends CgFieldBuilder<CustomizableDashboardsArgs> {

        public CustomizableDashboardsArgs $_addAllArgs() {
            $_arg("slug");
            $_arg("category");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Find by dashboard slug.
         */
        public CustomizableDashboardsArgs slug() {
            return $_arg("slug");
        }

        /**
         * Find by dashboard slug.
         */
        public CustomizableDashboardsArgs slug(Consumer<CgArgBuilder> options) {
            return $_arg("slug", options);
        }

        /**
         * Find by dashboard type.
         */
        public CustomizableDashboardsArgs category() {
            return $_arg("category");
        }

        /**
         * Find by dashboard type.
         */
        public CustomizableDashboardsArgs category(Consumer<CgArgBuilder> options) {
            return $_arg("category", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CustomizableDashboardsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CustomizableDashboardsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CustomizableDashboardsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CustomizableDashboardsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CustomizableDashboardsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CustomizableDashboardsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CustomizableDashboardsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CustomizableDashboardsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>dastProfile</code>. The required ones are always parameters of the method.
     */
    public static class DastProfileArgs extends CgFieldBuilder<DastProfileArgs> {

        public DastProfileArgs $_addAllArgs() {
            $_arg("hasDastProfileSchedule");
            $_arg("id");
            return this;
        }

        /**
         * Filter DAST Profiles by whether or not they have a schedule.
         */
        public DastProfileArgs hasDastProfileSchedule() {
            return $_arg("hasDastProfileSchedule");
        }

        /**
         * Filter DAST Profiles by whether or not they have a schedule.
         */
        public DastProfileArgs hasDastProfileSchedule(Consumer<CgArgBuilder> options) {
            return $_arg("hasDastProfileSchedule", options);
        }

        /**
         * ID of the DAST Profile.
         */
        public DastProfileArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the DAST Profile.
         */
        public DastProfileArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>dastProfiles</code>. The required ones are always parameters of the method.
     */
    public static class DastProfilesArgs extends CgFieldBuilder<DastProfilesArgs> {

        public DastProfilesArgs $_addAllArgs() {
            $_arg("hasDastProfileSchedule");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter DAST Profiles by whether or not they have a schedule.
         */
        public DastProfilesArgs hasDastProfileSchedule() {
            return $_arg("hasDastProfileSchedule");
        }

        /**
         * Filter DAST Profiles by whether or not they have a schedule.
         */
        public DastProfilesArgs hasDastProfileSchedule(Consumer<CgArgBuilder> options) {
            return $_arg("hasDastProfileSchedule", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DastProfilesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DastProfilesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DastProfilesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DastProfilesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DastProfilesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DastProfilesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DastProfilesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DastProfilesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>dastScannerProfiles</code>. The required ones are always parameters of the method.
     */
    public static class DastScannerProfilesArgs extends CgFieldBuilder<DastScannerProfilesArgs> {

        public DastScannerProfilesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DastScannerProfilesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DastScannerProfilesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DastScannerProfilesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DastScannerProfilesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DastScannerProfilesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DastScannerProfilesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DastScannerProfilesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DastScannerProfilesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>dastSiteProfile</code>. The required ones are always parameters of the method.
     */
    public static class DastSiteProfileArgs extends CgFieldBuilder<DastSiteProfileArgs> {

        public DastSiteProfileArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the site profile.
         */
        public DastSiteProfileArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the site profile.
         */
        public DastSiteProfileArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>dastSiteProfiles</code>. The required ones are always parameters of the method.
     */
    public static class DastSiteProfilesArgs extends CgFieldBuilder<DastSiteProfilesArgs> {

        public DastSiteProfilesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DastSiteProfilesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DastSiteProfilesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DastSiteProfilesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DastSiteProfilesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DastSiteProfilesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DastSiteProfilesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DastSiteProfilesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DastSiteProfilesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>dastSiteValidations</code>. The required ones are always parameters of the method.
     */
    public static class DastSiteValidationsArgs extends CgFieldBuilder<DastSiteValidationsArgs> {

        public DastSiteValidationsArgs $_addAllArgs() {
            $_arg("normalizedTargetUrls");
            $_arg("status");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Normalized URL of the target to be scanned.
         */
        public DastSiteValidationsArgs normalizedTargetUrls() {
            return $_arg("normalizedTargetUrls");
        }

        /**
         * Normalized URL of the target to be scanned.
         */
        public DastSiteValidationsArgs normalizedTargetUrls(Consumer<CgArgBuilder> options) {
            return $_arg("normalizedTargetUrls", options);
        }

        /**
         * Status of the site validation.
         */
        public DastSiteValidationsArgs status() {
            return $_arg("status");
        }

        /**
         * Status of the site validation.
         */
        public DastSiteValidationsArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DastSiteValidationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DastSiteValidationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DastSiteValidationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DastSiteValidationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DastSiteValidationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DastSiteValidationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DastSiteValidationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DastSiteValidationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>dataTransfer</code>. The required ones are always parameters of the method.
     */
    public static class DataTransferArgs extends CgFieldBuilder<DataTransferArgs> {

        public DataTransferArgs $_addAllArgs() {
            $_arg("from");
            $_arg("to");
            return this;
        }

        /**
         * Retain egress data for one year. Data for the current month will increase dynamically as egress occurs.
         */
        public DataTransferArgs from() {
            return $_arg("from");
        }

        /**
         * Retain egress data for one year. Data for the current month will increase dynamically as egress occurs.
         */
        public DataTransferArgs from(Consumer<CgArgBuilder> options) {
            return $_arg("from", options);
        }

        /**
         * End date for the data.
         */
        public DataTransferArgs to() {
            return $_arg("to");
        }

        /**
         * End date for the data.
         */
        public DataTransferArgs to(Consumer<CgArgBuilder> options) {
            return $_arg("to", options);
        }
    }

    /**
     * Arguments of <code>dependencies</code>. The required ones are always parameters of the method.
     */
    public static class DependenciesArgs extends CgFieldBuilder<DependenciesArgs> {

        public DependenciesArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("packageManagers");
            $_arg("componentNames");
            $_arg("componentIds");
            $_arg("sourceTypes");
            $_arg("componentVersions");
            $_arg("licenses");
            $_arg("notComponentVersions");
            $_arg("policyViolations");
            $_arg("trackedRefIds");
            $_arg("trackedRefsScope");
            $_arg("malware");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Sort dependencies by given criteria.
         */
        public DependenciesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort dependencies by given criteria.
         */
        public DependenciesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter dependencies by package managers.
         */
        public DependenciesArgs packageManagers() {
            return $_arg("packageManagers");
        }

        /**
         * Filter dependencies by package managers.
         */
        public DependenciesArgs packageManagers(Consumer<CgArgBuilder> options) {
            return $_arg("packageManagers", options);
        }

        /**
         * Filter dependencies by component names.
         */
        public DependenciesArgs componentNames() {
            return $_arg("componentNames");
        }

        /**
         * Filter dependencies by component names.
         */
        public DependenciesArgs componentNames(Consumer<CgArgBuilder> options) {
            return $_arg("componentNames", options);
        }

        /**
         * Filter dependencies by component IDs.
         */
        public DependenciesArgs componentIds() {
            return $_arg("componentIds");
        }

        /**
         * Filter dependencies by component IDs.
         */
        public DependenciesArgs componentIds(Consumer<CgArgBuilder> options) {
            return $_arg("componentIds", options);
        }

        /**
         * Filter dependencies by source type.
         */
        public DependenciesArgs sourceTypes() {
            return $_arg("sourceTypes");
        }

        /**
         * Filter dependencies by source type.
         */
        public DependenciesArgs sourceTypes(Consumer<CgArgBuilder> options) {
            return $_arg("sourceTypes", options);
        }

        /**
         * Filter dependencies by component versions.
         */
        public DependenciesArgs componentVersions() {
            return $_arg("componentVersions");
        }

        /**
         * Filter dependencies by component versions.
         */
        public DependenciesArgs componentVersions(Consumer<CgArgBuilder> options) {
            return $_arg("componentVersions", options);
        }

        /**
         * Filter dependencies by SPDX license identifiers. Introduced in GitLab 19.2: Status: Experiment.
         */
        public DependenciesArgs licenses() {
            return $_arg("licenses");
        }

        /**
         * Filter dependencies by SPDX license identifiers. Introduced in GitLab 19.2: Status: Experiment.
         */
        public DependenciesArgs licenses(Consumer<CgArgBuilder> options) {
            return $_arg("licenses", options);
        }

        /**
         * Filter dependencies to exclude the specified component versions. Introduced in GitLab 18.1: Status: Experiment.
         */
        public DependenciesArgs notComponentVersions() {
            return $_arg("notComponentVersions");
        }

        /**
         * Filter dependencies to exclude the specified component versions. Introduced in GitLab 18.1: Status: Experiment.
         */
        public DependenciesArgs notComponentVersions(Consumer<CgArgBuilder> options) {
            return $_arg("notComponentVersions", options);
        }

        /**
         * Filter by security policy violations. Cannot be combined with the `malware` argument. Introduced in GitLab 18.7: Status: Experiment.
         */
        public DependenciesArgs policyViolations() {
            return $_arg("policyViolations");
        }

        /**
         * Filter by security policy violations. Cannot be combined with the `malware` argument. Introduced in GitLab 18.7: Status: Experiment.
         */
        public DependenciesArgs policyViolations(Consumer<CgArgBuilder> options) {
            return $_arg("policyViolations", options);
        }

        /**
         * Filter dependencies by tracked ref IDs. Only available when the vulnerabilities_across_contexts feature flag is enabled. Introduced in GitLab 19.0: Status: Experiment.
         */
        public DependenciesArgs trackedRefIds() {
            return $_arg("trackedRefIds");
        }

        /**
         * Filter dependencies by tracked ref IDs. Only available when the vulnerabilities_across_contexts feature flag is enabled. Introduced in GitLab 19.0: Status: Experiment.
         */
        public DependenciesArgs trackedRefIds(Consumer<CgArgBuilder> options) {
            return $_arg("trackedRefIds", options);
        }

        /**
         * Filter dependencies by tracked ref scope. Only available when the vulnerabilities_across_contexts feature flag is enabled. Introduced in GitLab 19.0: Status: Experiment.
         */
        public DependenciesArgs trackedRefsScope() {
            return $_arg("trackedRefsScope");
        }

        /**
         * Filter dependencies by tracked ref scope. Only available when the vulnerabilities_across_contexts feature flag is enabled. Introduced in GitLab 19.0: Status: Experiment.
         */
        public DependenciesArgs trackedRefsScope(Consumer<CgArgBuilder> options) {
            return $_arg("trackedRefsScope", options);
        }

        /**
         * Filter dependencies by malware status. Cannot be combined with `trackedRefsScope: ALL_REFS` or with `trackedRefIds` referring to a non-default-branch ref.
         */
        public DependenciesArgs malware() {
            return $_arg("malware");
        }

        /**
         * Filter dependencies by malware status. Cannot be combined with `trackedRefsScope: ALL_REFS` or with `trackedRefIds` referring to a non-default-branch ref.
         */
        public DependenciesArgs malware(Consumer<CgArgBuilder> options) {
            return $_arg("malware", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependenciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependenciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependenciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependenciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependenciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependenciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependenciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependenciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>dependencyFirewallActivitySummary</code>. The required ones are always parameters of the method.
     */
    public static class DependencyFirewallActivitySummaryArgs extends CgFieldBuilder<DependencyFirewallActivitySummaryArgs> {

        public DependencyFirewallActivitySummaryArgs $_addAllArgs() {
            $_arg("from");
            $_arg("to");
            return this;
        }

        /**
         * Start date (inclusive) of the activity window. Defaults to 7 days ago.
         */
        public DependencyFirewallActivitySummaryArgs from() {
            return $_arg("from");
        }

        /**
         * Start date (inclusive) of the activity window. Defaults to 7 days ago.
         */
        public DependencyFirewallActivitySummaryArgs from(Consumer<CgArgBuilder> options) {
            return $_arg("from", options);
        }

        /**
         * End date (inclusive) of the activity window. Defaults to the current date.
         */
        public DependencyFirewallActivitySummaryArgs to() {
            return $_arg("to");
        }

        /**
         * End date (inclusive) of the activity window. Defaults to the current date.
         */
        public DependencyFirewallActivitySummaryArgs to(Consumer<CgArgBuilder> options) {
            return $_arg("to", options);
        }
    }

    /**
     * Arguments of <code>dependencyFirewallRuleActivity</code>. The required ones are always parameters of the method.
     */
    public static class DependencyFirewallRuleActivityArgs extends CgFieldBuilder<DependencyFirewallRuleActivityArgs> {

        public DependencyFirewallRuleActivityArgs $_addAllArgs() {
            $_arg("from");
            $_arg("to");
            return this;
        }

        /**
         * Start date (inclusive) of the activity window. Defaults to 7 days ago.
         */
        public DependencyFirewallRuleActivityArgs from() {
            return $_arg("from");
        }

        /**
         * Start date (inclusive) of the activity window. Defaults to 7 days ago.
         */
        public DependencyFirewallRuleActivityArgs from(Consumer<CgArgBuilder> options) {
            return $_arg("from", options);
        }

        /**
         * End date (inclusive) of the activity window. Defaults to the current date.
         */
        public DependencyFirewallRuleActivityArgs to() {
            return $_arg("to");
        }

        /**
         * End date (inclusive) of the activity window. Defaults to the current date.
         */
        public DependencyFirewallRuleActivityArgs to(Consumer<CgArgBuilder> options) {
            return $_arg("to", options);
        }
    }

    /**
     * Arguments of <code>dependencyPaths</code>. The required ones are always parameters of the method.
     */
    public static class DependencyPathsArgs extends CgFieldBuilder<DependencyPathsArgs> {

        public DependencyPathsArgs $_addAllArgs() {
            $_arg("occurrence");
            $_arg("after");
            $_arg("before");
            $_arg("limit");
            return this;
        }

        /**
         * Dependency path for occurrence.
         */
        public DependencyPathsArgs occurrence() {
            return $_arg("occurrence");
        }

        /**
         * Dependency path for occurrence.
         */
        public DependencyPathsArgs occurrence(Consumer<CgArgBuilder> options) {
            return $_arg("occurrence", options);
        }

        /**
         * Fetch paths after the cursor.
         */
        public DependencyPathsArgs after() {
            return $_arg("after");
        }

        /**
         * Fetch paths after the cursor.
         */
        public DependencyPathsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Fetch paths before the cursor.
         */
        public DependencyPathsArgs before() {
            return $_arg("before");
        }

        /**
         * Fetch paths before the cursor.
         */
        public DependencyPathsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Number of paths to fetch.
         */
        public DependencyPathsArgs limit() {
            return $_arg("limit");
        }

        /**
         * Number of paths to fetch.
         */
        public DependencyPathsArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }

    /**
     * Arguments of <code>dependencyTrackedRefs</code>. The required ones are always parameters of the method.
     */
    public static class DependencyTrackedRefsArgs extends CgFieldBuilder<DependencyTrackedRefsArgs> {

        public DependencyTrackedRefsArgs $_addAllArgs() {
            $_arg("componentVersionId");
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Global ID of the component version to find refs for.
         */
        public DependencyTrackedRefsArgs componentVersionId() {
            return $_arg("componentVersionId");
        }

        /**
         * Global ID of the component version to find refs for.
         */
        public DependencyTrackedRefsArgs componentVersionId(Consumer<CgArgBuilder> options) {
            return $_arg("componentVersionId", options);
        }

        /**
         * Filter refs by name.
         */
        public DependencyTrackedRefsArgs search() {
            return $_arg("search");
        }

        /**
         * Filter refs by name.
         */
        public DependencyTrackedRefsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyTrackedRefsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyTrackedRefsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyTrackedRefsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyTrackedRefsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyTrackedRefsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyTrackedRefsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyTrackedRefsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyTrackedRefsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>deployment</code>. The required ones are always parameters of the method.
     */
    public static class DeploymentArgs extends CgFieldBuilder<DeploymentArgs> {

        public DeploymentArgs $_addAllArgs() {
            $_arg("iid");
            return this;
        }

        /**
         * Project-level internal ID of the Deployment.
         */
        public DeploymentArgs iid() {
            return $_arg("iid");
        }

        /**
         * Project-level internal ID of the Deployment.
         */
        public DeploymentArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }
    }

    /**
     * Arguments of <code>duoWorkflowEvents</code>. The required ones are always parameters of the method.
     */
    public static class DuoWorkflowEventsArgs extends CgFieldBuilder<DuoWorkflowEventsArgs> {

        public DuoWorkflowEventsArgs $_addAllArgs() {
            $_arg("workflowId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Array of request IDs to fetch.
         */
        public DuoWorkflowEventsArgs workflowId() {
            return $_arg("workflowId");
        }

        /**
         * Array of request IDs to fetch.
         */
        public DuoWorkflowEventsArgs workflowId(Consumer<CgArgBuilder> options) {
            return $_arg("workflowId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowEventsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowEventsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowEventsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowEventsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowEventsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowEventsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowEventsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowEventsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>duoWorkflowSessionArtifacts</code>. The required ones are always parameters of the method.
     */
    public static class DuoWorkflowSessionArtifactsArgs extends CgFieldBuilder<DuoWorkflowSessionArtifactsArgs> {

        public DuoWorkflowSessionArtifactsArgs $_addAllArgs() {
            $_arg("workflowDefinition");
            $_arg("agentClass");
            $_arg("workflowCreatedAfter");
            $_arg("workflowCreatedBefore");
            $_arg("not");
            $_arg("workflowId");
            $_arg("triggeredByUserId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter by workflow definition.
         */
        public DuoWorkflowSessionArtifactsArgs workflowDefinition() {
            return $_arg("workflowDefinition");
        }

        /**
         * Filter by workflow definition.
         */
        public DuoWorkflowSessionArtifactsArgs workflowDefinition(Consumer<CgArgBuilder> options) {
            return $_arg("workflowDefinition", options);
        }

        /**
         * Filter sessions by agent class. Defaults to all agent classes.
         */
        public DuoWorkflowSessionArtifactsArgs agentClass() {
            return $_arg("agentClass");
        }

        /**
         * Filter sessions by agent class. Defaults to all agent classes.
         */
        public DuoWorkflowSessionArtifactsArgs agentClass(Consumer<CgArgBuilder> options) {
            return $_arg("agentClass", options);
        }

        /**
         * Return sessions created after the timestamp.
         */
        public DuoWorkflowSessionArtifactsArgs workflowCreatedAfter() {
            return $_arg("workflowCreatedAfter");
        }

        /**
         * Return sessions created after the timestamp.
         */
        public DuoWorkflowSessionArtifactsArgs workflowCreatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("workflowCreatedAfter", options);
        }

        /**
         * Return sessions created before the timestamp.
         */
        public DuoWorkflowSessionArtifactsArgs workflowCreatedBefore() {
            return $_arg("workflowCreatedBefore");
        }

        /**
         * Return sessions created before the timestamp.
         */
        public DuoWorkflowSessionArtifactsArgs workflowCreatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("workflowCreatedBefore", options);
        }

        /**
         * Negated filter conditions.
         */
        public DuoWorkflowSessionArtifactsArgs not() {
            return $_arg("not");
        }

        /**
         * Negated filter conditions.
         */
        public DuoWorkflowSessionArtifactsArgs not(Consumer<DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder> selection) {
            return $_arg("not", new DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder(), selection);
        }

        /**
         * Negated filter conditions.
         */
        public DuoWorkflowSessionArtifactsArgs not(Consumer<DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new DuoWorkflowSessionArtifactNegatedFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter to a single session by its workflow (session) global ID.
         */
        public DuoWorkflowSessionArtifactsArgs workflowId() {
            return $_arg("workflowId");
        }

        /**
         * Filter to a single session by its workflow (session) global ID.
         */
        public DuoWorkflowSessionArtifactsArgs workflowId(Consumer<CgArgBuilder> options) {
            return $_arg("workflowId", options);
        }

        /**
         * Filter to sessions triggered by the user with the given global ID.
         */
        public DuoWorkflowSessionArtifactsArgs triggeredByUserId() {
            return $_arg("triggeredByUserId");
        }

        /**
         * Filter to sessions triggered by the user with the given global ID.
         */
        public DuoWorkflowSessionArtifactsArgs triggeredByUserId(Consumer<CgArgBuilder> options) {
            return $_arg("triggeredByUserId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowSessionArtifactsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowSessionArtifactsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowSessionArtifactsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowSessionArtifactsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowSessionArtifactsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowSessionArtifactsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowSessionArtifactsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowSessionArtifactsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>duoWorkflowWorkflows</code>. The required ones are always parameters of the method.
     */
    public static class DuoWorkflowWorkflowsArgs extends CgFieldBuilder<DuoWorkflowWorkflowsArgs> {

        public DuoWorkflowWorkflowsArgs $_addAllArgs() {
            $_arg("projectPath");
            $_arg("projectId");
            $_arg("type");
            $_arg("excludeTypes");
            $_arg("excludeSourceTypes");
            $_arg("sort");
            $_arg("environment");
            $_arg("workflowId");
            $_arg("ids");
            $_arg("search");
            $_arg("statusGroup");
            $_arg("statuses");
            $_arg("updatedAfter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Full path of the project that contains the flows.
         */
        public DuoWorkflowWorkflowsArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Full path of the project that contains the flows.
         */
        public DuoWorkflowWorkflowsArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }

        /**
         * Global ID of the project that contains the flows.
         */
        public DuoWorkflowWorkflowsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Global ID of the project that contains the flows.
         */
        public DuoWorkflowWorkflowsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Type of flow to filter by (for example, software_development or foundational_chat_agents).
         */
        public DuoWorkflowWorkflowsArgs type() {
            return $_arg("type");
        }

        /**
         * Type of flow to filter by (for example, software_development or foundational_chat_agents).
         */
        public DuoWorkflowWorkflowsArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Types of flows to exclude (for example, ["software_development", "chat"]).
         */
        public DuoWorkflowWorkflowsArgs excludeTypes() {
            return $_arg("excludeTypes");
        }

        /**
         * Types of flows to exclude (for example, ["software_development", "chat"]).
         */
        public DuoWorkflowWorkflowsArgs excludeTypes(Consumer<CgArgBuilder> options) {
            return $_arg("excludeTypes", options);
        }

        /**
         * Source types to exclude. Sessions with no recorded source type are never excluded. Introduced in GitLab 19.5: Status: Experiment.
         */
        public DuoWorkflowWorkflowsArgs excludeSourceTypes() {
            return $_arg("excludeSourceTypes");
        }

        /**
         * Source types to exclude. Sessions with no recorded source type are never excluded. Introduced in GitLab 19.5: Status: Experiment.
         */
        public DuoWorkflowWorkflowsArgs excludeSourceTypes(Consumer<CgArgBuilder> options) {
            return $_arg("excludeSourceTypes", options);
        }

        /**
         * Sort flows by the criteria.
         */
        public DuoWorkflowWorkflowsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort flows by the criteria.
         */
        public DuoWorkflowWorkflowsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Environment, for example, IDE or web.
         */
        public DuoWorkflowWorkflowsArgs environment() {
            return $_arg("environment");
        }

        /**
         * Environment, for example, IDE or web.
         */
        public DuoWorkflowWorkflowsArgs environment(Consumer<CgArgBuilder> options) {
            return $_arg("environment", options);
        }

        /**
         * Flow ID to filter by.
         */
        public DuoWorkflowWorkflowsArgs workflowId() {
            return $_arg("workflowId");
        }

        /**
         * Flow ID to filter by.
         */
        public DuoWorkflowWorkflowsArgs workflowId(Consumer<CgArgBuilder> options) {
            return $_arg("workflowId", options);
        }

        /**
         * Filter flows by a list of IDs.
         */
        public DuoWorkflowWorkflowsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter flows by a list of IDs.
         */
        public DuoWorkflowWorkflowsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Flow title or goal to search for.
         */
        public DuoWorkflowWorkflowsArgs search() {
            return $_arg("search");
        }

        /**
         * Flow title or goal to search for.
         */
        public DuoWorkflowWorkflowsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Status group to filter flow sessions by.
         */
        public DuoWorkflowWorkflowsArgs statusGroup() {
            return $_arg("statusGroup");
        }

        /**
         * Status group to filter flow sessions by.
         */
        public DuoWorkflowWorkflowsArgs statusGroup(Consumer<CgArgBuilder> options) {
            return $_arg("statusGroup", options);
        }

        /**
         * Exact statuses to filter flow sessions by. Cannot be combined with statusGroup.
         */
        public DuoWorkflowWorkflowsArgs statuses() {
            return $_arg("statuses");
        }

        /**
         * Exact statuses to filter flow sessions by. Cannot be combined with statusGroup.
         */
        public DuoWorkflowWorkflowsArgs statuses(Consumer<CgArgBuilder> options) {
            return $_arg("statuses", options);
        }

        /**
         * Filters flows updated after a given date.
         */
        public DuoWorkflowWorkflowsArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Filters flows updated after a given date.
         */
        public DuoWorkflowWorkflowsArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowWorkflowsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowWorkflowsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowWorkflowsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowWorkflowsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowWorkflowsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowWorkflowsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowWorkflowsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowWorkflowsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>environment</code>. The required ones are always parameters of the method.
     */
    public static class EnvironmentArgs extends CgFieldBuilder<EnvironmentArgs> {

        public EnvironmentArgs $_addAllArgs() {
            $_arg("name");
            $_arg("search");
            $_arg("states");
            $_arg("type");
            return this;
        }

        /**
         * Name of the environment.
         */
        public EnvironmentArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the environment.
         */
        public EnvironmentArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Search query for environment name.
         */
        public EnvironmentArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for environment name.
         */
        public EnvironmentArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * States of environments that should be included in result.
         */
        public EnvironmentArgs states() {
            return $_arg("states");
        }

        /**
         * States of environments that should be included in result.
         */
        public EnvironmentArgs states(Consumer<CgArgBuilder> options) {
            return $_arg("states", options);
        }

        /**
         * Search query for environment type.
         */
        public EnvironmentArgs type() {
            return $_arg("type");
        }

        /**
         * Search query for environment type.
         */
        public EnvironmentArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }
    }

    /**
     * Arguments of <code>environments</code>. The required ones are always parameters of the method.
     */
    public static class EnvironmentsArgs extends CgFieldBuilder<EnvironmentsArgs> {

        public EnvironmentsArgs $_addAllArgs() {
            $_arg("name");
            $_arg("search");
            $_arg("states");
            $_arg("type");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Name of the environment.
         */
        public EnvironmentsArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the environment.
         */
        public EnvironmentsArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Search query for environment name.
         */
        public EnvironmentsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for environment name.
         */
        public EnvironmentsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * States of environments that should be included in result.
         */
        public EnvironmentsArgs states() {
            return $_arg("states");
        }

        /**
         * States of environments that should be included in result.
         */
        public EnvironmentsArgs states(Consumer<CgArgBuilder> options) {
            return $_arg("states", options);
        }

        /**
         * Search query for environment type.
         */
        public EnvironmentsArgs type() {
            return $_arg("type");
        }

        /**
         * Search query for environment type.
         */
        public EnvironmentsArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EnvironmentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EnvironmentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EnvironmentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EnvironmentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EnvironmentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EnvironmentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EnvironmentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EnvironmentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>forkDetails</code>. The required ones are always parameters of the method.
     */
    public static class ForkDetailsArgs extends CgFieldBuilder<ForkDetailsArgs> {

        public ForkDetailsArgs $_addAllArgs() {
            $_arg("ref");
            return this;
        }

        /**
         * Ref of the fork. Default value is HEAD.
         */
        public ForkDetailsArgs ref() {
            return $_arg("ref");
        }

        /**
         * Ref of the fork. Default value is HEAD.
         */
        public ForkDetailsArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }
    }

    /**
     * Arguments of <code>forkTargets</code>. The required ones are always parameters of the method.
     */
    public static class ForkTargetsArgs extends CgFieldBuilder<ForkTargetsArgs> {

        public ForkTargetsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for path or name.
         */
        public ForkTargetsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for path or name.
         */
        public ForkTargetsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ForkTargetsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ForkTargetsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ForkTargetsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ForkTargetsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ForkTargetsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ForkTargetsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ForkTargetsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ForkTargetsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>gitlabSubscriptionsPreviewBillableUserChange</code>. The required ones are always parameters of the method.
     */
    public static class GitlabSubscriptionsPreviewBillableUserChangeArgs extends CgFieldBuilder<GitlabSubscriptionsPreviewBillableUserChangeArgs> {

        public GitlabSubscriptionsPreviewBillableUserChangeArgs $_addAllArgs() {
            $_arg("addGroupId");
            $_arg("addUserEmails");
            $_arg("addUserIds");
            $_arg("memberRoleId");
            $_arg("role");
            return this;
        }

        /**
         * Group ID to add.
         */
        public GitlabSubscriptionsPreviewBillableUserChangeArgs addGroupId() {
            return $_arg("addGroupId");
        }

        /**
         * Group ID to add.
         */
        public GitlabSubscriptionsPreviewBillableUserChangeArgs addGroupId(Consumer<CgArgBuilder> options) {
            return $_arg("addGroupId", options);
        }

        /**
         * User emails to add.
         */
        public GitlabSubscriptionsPreviewBillableUserChangeArgs addUserEmails() {
            return $_arg("addUserEmails");
        }

        /**
         * User emails to add.
         */
        public GitlabSubscriptionsPreviewBillableUserChangeArgs addUserEmails(Consumer<CgArgBuilder> options) {
            return $_arg("addUserEmails", options);
        }

        /**
         * User IDs to add.
         */
        public GitlabSubscriptionsPreviewBillableUserChangeArgs addUserIds() {
            return $_arg("addUserIds");
        }

        /**
         * User IDs to add.
         */
        public GitlabSubscriptionsPreviewBillableUserChangeArgs addUserIds(Consumer<CgArgBuilder> options) {
            return $_arg("addUserIds", options);
        }

        /**
         * Custom role assigned to the users.
         */
        public GitlabSubscriptionsPreviewBillableUserChangeArgs memberRoleId() {
            return $_arg("memberRoleId");
        }

        /**
         * Custom role assigned to the users.
         */
        public GitlabSubscriptionsPreviewBillableUserChangeArgs memberRoleId(Consumer<CgArgBuilder> options) {
            return $_arg("memberRoleId", options);
        }

        /**
         * Role of users being added to group.
         */
        public GitlabSubscriptionsPreviewBillableUserChangeArgs role() {
            return $_arg("role");
        }

        /**
         * Role of users being added to group.
         */
        public GitlabSubscriptionsPreviewBillableUserChangeArgs role(Consumer<CgArgBuilder> options) {
            return $_arg("role", options);
        }
    }

    /**
     * Arguments of <code>incidentManagementEscalationPolicies</code>. The required ones are always parameters of the method.
     */
    public static class IncidentManagementEscalationPoliciesArgs extends CgFieldBuilder<IncidentManagementEscalationPoliciesArgs> {

        public IncidentManagementEscalationPoliciesArgs $_addAllArgs() {
            $_arg("name");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Fuzzy search by escalation policy name.
         */
        public IncidentManagementEscalationPoliciesArgs name() {
            return $_arg("name");
        }

        /**
         * Fuzzy search by escalation policy name.
         */
        public IncidentManagementEscalationPoliciesArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncidentManagementEscalationPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncidentManagementEscalationPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncidentManagementEscalationPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncidentManagementEscalationPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncidentManagementEscalationPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncidentManagementEscalationPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncidentManagementEscalationPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncidentManagementEscalationPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>incidentManagementEscalationPolicy</code>. The required ones are always parameters of the method.
     */
    public static class IncidentManagementEscalationPolicyArgs extends CgFieldBuilder<IncidentManagementEscalationPolicyArgs> {

        public IncidentManagementEscalationPolicyArgs $_addAllArgs() {
            $_arg("name");
            $_arg("id");
            return this;
        }

        /**
         * Fuzzy search by escalation policy name.
         */
        public IncidentManagementEscalationPolicyArgs name() {
            return $_arg("name");
        }

        /**
         * Fuzzy search by escalation policy name.
         */
        public IncidentManagementEscalationPolicyArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * ID of the escalation policy.
         */
        public IncidentManagementEscalationPolicyArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the escalation policy.
         */
        public IncidentManagementEscalationPolicyArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>incidentManagementOncallSchedules</code>. The required ones are always parameters of the method.
     */
    public static class IncidentManagementOncallSchedulesArgs extends CgFieldBuilder<IncidentManagementOncallSchedulesArgs> {

        public IncidentManagementOncallSchedulesArgs $_addAllArgs() {
            $_arg("iids");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * IIDs of on-call schedules.
         */
        public IncidentManagementOncallSchedulesArgs iids() {
            return $_arg("iids");
        }

        /**
         * IIDs of on-call schedules.
         */
        public IncidentManagementOncallSchedulesArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncidentManagementOncallSchedulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncidentManagementOncallSchedulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncidentManagementOncallSchedulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncidentManagementOncallSchedulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncidentManagementOncallSchedulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncidentManagementOncallSchedulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncidentManagementOncallSchedulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncidentManagementOncallSchedulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>incidentManagementTimelineEvent</code>. The required ones are always parameters of the method.
     */
    public static class IncidentManagementTimelineEventArgs extends CgFieldBuilder<IncidentManagementTimelineEventArgs> {

        public IncidentManagementTimelineEventArgs $_addAllArgs() {
            $_arg("incidentId");
            $_arg("id");
            return this;
        }

        /**
         * ID of the incident.
         */
        public IncidentManagementTimelineEventArgs incidentId() {
            return $_arg("incidentId");
        }

        /**
         * ID of the incident.
         */
        public IncidentManagementTimelineEventArgs incidentId(Consumer<CgArgBuilder> options) {
            return $_arg("incidentId", options);
        }

        /**
         * ID of the timeline event.
         */
        public IncidentManagementTimelineEventArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the timeline event.
         */
        public IncidentManagementTimelineEventArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>incidentManagementTimelineEvents</code>. The required ones are always parameters of the method.
     */
    public static class IncidentManagementTimelineEventsArgs extends CgFieldBuilder<IncidentManagementTimelineEventsArgs> {

        public IncidentManagementTimelineEventsArgs $_addAllArgs() {
            $_arg("incidentId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * ID of the incident.
         */
        public IncidentManagementTimelineEventsArgs incidentId() {
            return $_arg("incidentId");
        }

        /**
         * ID of the incident.
         */
        public IncidentManagementTimelineEventsArgs incidentId(Consumer<CgArgBuilder> options) {
            return $_arg("incidentId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncidentManagementTimelineEventsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IncidentManagementTimelineEventsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncidentManagementTimelineEventsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IncidentManagementTimelineEventsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncidentManagementTimelineEventsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IncidentManagementTimelineEventsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncidentManagementTimelineEventsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IncidentManagementTimelineEventsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>inheritedCiVariables</code>. The required ones are always parameters of the method.
     */
    public static class InheritedCiVariablesArgs extends CgFieldBuilder<InheritedCiVariablesArgs> {

        public InheritedCiVariablesArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Sort variables by the criteria.
         */
        public InheritedCiVariablesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort variables by the criteria.
         */
        public InheritedCiVariablesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public InheritedCiVariablesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public InheritedCiVariablesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public InheritedCiVariablesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public InheritedCiVariablesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public InheritedCiVariablesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public InheritedCiVariablesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public InheritedCiVariablesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public InheritedCiVariablesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>issue</code>. The required ones are always parameters of the method.
     */
    public static class IssueArgs extends CgFieldBuilder<IssueArgs> {

        public IssueArgs $_addAllArgs() {
            $_arg("search");
            $_arg("in");
            $_arg("assigneeId");
            $_arg("assigneeUsername");
            $_arg("assigneeUsernames");
            $_arg("assigneeWildcardId");
            $_arg("authorUsername");
            $_arg("closedAfter");
            $_arg("closedBefore");
            $_arg("confidential");
            $_arg("createdAfter");
            $_arg("createdBefore");
            $_arg("crmContactId");
            $_arg("crmOrganizationId");
            $_arg("dueAfter");
            $_arg("dueBefore");
            $_arg("iid");
            $_arg("iids");
            $_arg("labelName");
            $_arg("milestoneTitle");
            $_arg("milestoneWildcardId");
            $_arg("myReactionEmoji");
            $_arg("not");
            $_arg("or");
            $_arg("subscribed");
            $_arg("types");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("workItemTypeIds");
            $_arg("customField");
            $_arg("epicId");
            $_arg("epicWildcardId");
            $_arg("includeSubepics");
            $_arg("iterationId");
            $_arg("iterationTitle");
            $_arg("iterationWildcardId");
            $_arg("iterationCadenceId");
            $_arg("weight");
            $_arg("weightWildcardId");
            $_arg("healthStatusFilter");
            $_arg("status");
            $_arg("sort");
            $_arg("state");
            $_arg("healthStatus");
            $_arg("releaseTag");
            $_arg("releaseTagWildcardId");
            return this;
        }

        /**
         * Search query for title or description.
         */
        public IssueArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public IssueArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public IssueArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public IssueArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * ID of a user assigned to the issues. Wildcard values "NONE" and "ANY" are supported.
         */
        public IssueArgs assigneeId() {
            return $_arg("assigneeId");
        }

        /**
         * ID of a user assigned to the issues. Wildcard values "NONE" and "ANY" are supported.
         */
        public IssueArgs assigneeId(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeId", options);
        }

        /**
         * Username of a user assigned to the issue. Deprecated in GitLab 13.11: Use `assigneeUsernames`.
         *
         * @deprecated Use `assigneeUsernames`. Deprecated in GitLab 13.11.
         */
        @Deprecated
        public IssueArgs assigneeUsername() {
            return $_arg("assigneeUsername");
        }

        /**
         * Username of a user assigned to the issue. Deprecated in GitLab 13.11: Use `assigneeUsernames`.
         *
         * @deprecated Use `assigneeUsernames`. Deprecated in GitLab 13.11.
         */
        @Deprecated
        public IssueArgs assigneeUsername(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsername", options);
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public IssueArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public IssueArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Filter by assignee wildcard. Incompatible with assigneeUsername and assigneeUsernames.
         */
        public IssueArgs assigneeWildcardId() {
            return $_arg("assigneeWildcardId");
        }

        /**
         * Filter by assignee wildcard. Incompatible with assigneeUsername and assigneeUsernames.
         */
        public IssueArgs assigneeWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeWildcardId", options);
        }

        /**
         * Username of the author of the issue.
         */
        public IssueArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Username of the author of the issue.
         */
        public IssueArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Issues closed after the date.
         */
        public IssueArgs closedAfter() {
            return $_arg("closedAfter");
        }

        /**
         * Issues closed after the date.
         */
        public IssueArgs closedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("closedAfter", options);
        }

        /**
         * Issues closed before the date.
         */
        public IssueArgs closedBefore() {
            return $_arg("closedBefore");
        }

        /**
         * Issues closed before the date.
         */
        public IssueArgs closedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("closedBefore", options);
        }

        /**
         * Filter for confidential issues. If "false", excludes confidential issues. If "true", returns only confidential issues.
         */
        public IssueArgs confidential() {
            return $_arg("confidential");
        }

        /**
         * Filter for confidential issues. If "false", excludes confidential issues. If "true", returns only confidential issues.
         */
        public IssueArgs confidential(Consumer<CgArgBuilder> options) {
            return $_arg("confidential", options);
        }

        /**
         * Issues created after the date.
         */
        public IssueArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Issues created after the date.
         */
        public IssueArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Issues created before the date.
         */
        public IssueArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Issues created before the date.
         */
        public IssueArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * ID of a contact assigned to the issues.
         */
        public IssueArgs crmContactId() {
            return $_arg("crmContactId");
        }

        /**
         * ID of a contact assigned to the issues.
         */
        public IssueArgs crmContactId(Consumer<CgArgBuilder> options) {
            return $_arg("crmContactId", options);
        }

        /**
         * ID of an organization assigned to the issues.
         */
        public IssueArgs crmOrganizationId() {
            return $_arg("crmOrganizationId");
        }

        /**
         * ID of an organization assigned to the issues.
         */
        public IssueArgs crmOrganizationId(Consumer<CgArgBuilder> options) {
            return $_arg("crmOrganizationId", options);
        }

        /**
         * Return issues due on or after the given time.
         */
        public IssueArgs dueAfter() {
            return $_arg("dueAfter");
        }

        /**
         * Return issues due on or after the given time.
         */
        public IssueArgs dueAfter(Consumer<CgArgBuilder> options) {
            return $_arg("dueAfter", options);
        }

        /**
         * Return issues due on or before the given time.
         */
        public IssueArgs dueBefore() {
            return $_arg("dueBefore");
        }

        /**
         * Return issues due on or before the given time.
         */
        public IssueArgs dueBefore(Consumer<CgArgBuilder> options) {
            return $_arg("dueBefore", options);
        }

        /**
         * IID of the issue. For example, "1".
         */
        public IssueArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the issue. For example, "1".
         */
        public IssueArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * List of IIDs of issues. For example, `["1", "2"]`.
         */
        public IssueArgs iids() {
            return $_arg("iids");
        }

        /**
         * List of IIDs of issues. For example, `["1", "2"]`.
         */
        public IssueArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Labels applied to the issue.
         */
        public IssueArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Labels applied to the issue.
         */
        public IssueArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Milestone applied to the issue.
         */
        public IssueArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Milestone applied to the issue.
         */
        public IssueArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter issues by milestone ID wildcard.
         */
        public IssueArgs milestoneWildcardId() {
            return $_arg("milestoneWildcardId");
        }

        /**
         * Filter issues by milestone ID wildcard.
         */
        public IssueArgs milestoneWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneWildcardId", options);
        }

        /**
         * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
         */
        public IssueArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
         */
        public IssueArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * Negated arguments.
         */
        public IssueArgs not() {
            return $_arg("not");
        }

        /**
         * Negated arguments.
         */
        public IssueArgs not(Consumer<NegatedIssueFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedIssueFilterInputCgBuilder(), selection);
        }

        /**
         * Negated arguments.
         */
        public IssueArgs not(Consumer<NegatedIssueFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedIssueFilterInputCgBuilder(), selection, options);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public IssueArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive OR.
         */
        public IssueArgs or(Consumer<UnionedIssueFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedIssueFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public IssueArgs or(Consumer<UnionedIssueFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedIssueFilterInputCgBuilder(), selection, options);
        }

        /**
         * Issues the current user is subscribed to.
         */
        public IssueArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Issues the current user is subscribed to.
         */
        public IssueArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * Filter issues by the given issue types.
         */
        public IssueArgs types() {
            return $_arg("types");
        }

        /**
         * Filter issues by the given issue types.
         */
        public IssueArgs types(Consumer<CgArgBuilder> options) {
            return $_arg("types", options);
        }

        /**
         * Issues updated after the date.
         */
        public IssueArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Issues updated after the date.
         */
        public IssueArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Issues updated before the date.
         */
        public IssueArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Issues updated before the date.
         */
        public IssueArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Filter issues by work item type global IDs.
         */
        public IssueArgs workItemTypeIds() {
            return $_arg("workItemTypeIds");
        }

        /**
         * Filter issues by work item type global IDs.
         */
        public IssueArgs workItemTypeIds(Consumer<CgArgBuilder> options) {
            return $_arg("workItemTypeIds", options);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public IssueArgs customField() {
            return $_arg("customField");
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public IssueArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public IssueArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
        }

        /**
         * ID of an epic associated with the issues, "none" and "any" values are supported.
         */
        public IssueArgs epicId() {
            return $_arg("epicId");
        }

        /**
         * ID of an epic associated with the issues, "none" and "any" values are supported.
         */
        public IssueArgs epicId(Consumer<CgArgBuilder> options) {
            return $_arg("epicId", options);
        }

        /**
         * Filter by epic ID wildcard. Incompatible with epicId.
         */
        public IssueArgs epicWildcardId() {
            return $_arg("epicWildcardId");
        }

        /**
         * Filter by epic ID wildcard. Incompatible with epicId.
         */
        public IssueArgs epicWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("epicWildcardId", options);
        }

        /**
         * Whether to include subepics when filtering issues by epicId.
         */
        public IssueArgs includeSubepics() {
            return $_arg("includeSubepics");
        }

        /**
         * Whether to include subepics when filtering issues by epicId.
         */
        public IssueArgs includeSubepics(Consumer<CgArgBuilder> options) {
            return $_arg("includeSubepics", options);
        }

        /**
         * List of iteration Global IDs applied to the issue.
         */
        public IssueArgs iterationId() {
            return $_arg("iterationId");
        }

        /**
         * List of iteration Global IDs applied to the issue.
         */
        public IssueArgs iterationId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationId", options);
        }

        /**
         * Filter by iteration title.
         */
        public IssueArgs iterationTitle() {
            return $_arg("iterationTitle");
        }

        /**
         * Filter by iteration title.
         */
        public IssueArgs iterationTitle(Consumer<CgArgBuilder> options) {
            return $_arg("iterationTitle", options);
        }

        /**
         * Filter by iteration ID wildcard.
         */
        public IssueArgs iterationWildcardId() {
            return $_arg("iterationWildcardId");
        }

        /**
         * Filter by iteration ID wildcard.
         */
        public IssueArgs iterationWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationWildcardId", options);
        }

        /**
         * Filter by a list of iteration cadence IDs.
         */
        public IssueArgs iterationCadenceId() {
            return $_arg("iterationCadenceId");
        }

        /**
         * Filter by a list of iteration cadence IDs.
         */
        public IssueArgs iterationCadenceId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationCadenceId", options);
        }

        /**
         * Weight applied to the issue, "none" and "any" values are supported.
         */
        public IssueArgs weight() {
            return $_arg("weight");
        }

        /**
         * Weight applied to the issue, "none" and "any" values are supported.
         */
        public IssueArgs weight(Consumer<CgArgBuilder> options) {
            return $_arg("weight", options);
        }

        /**
         * Filter by weight ID wildcard. Incompatible with weight.
         */
        public IssueArgs weightWildcardId() {
            return $_arg("weightWildcardId");
        }

        /**
         * Filter by weight ID wildcard. Incompatible with weight.
         */
        public IssueArgs weightWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("weightWildcardId", options);
        }

        /**
         * Health status of the issue, "none" and "any" values are supported.
         */
        public IssueArgs healthStatusFilter() {
            return $_arg("healthStatusFilter");
        }

        /**
         * Health status of the issue, "none" and "any" values are supported.
         */
        public IssueArgs healthStatusFilter(Consumer<CgArgBuilder> options) {
            return $_arg("healthStatusFilter", options);
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public IssueArgs status() {
            return $_arg("status");
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public IssueArgs status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection) {
            return $_arg("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection);
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public IssueArgs status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection, options);
        }

        /**
         * Sort issues by the criteria.
         */
        public IssueArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort issues by the criteria.
         */
        public IssueArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Current state of the issue.
         */
        public IssueArgs state() {
            return $_arg("state");
        }

        /**
         * Current state of the issue.
         */
        public IssueArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Health status of the issue. Deprecated in GitLab 15.4: Use `healthStatusFilter`.
         *
         * @deprecated Use `healthStatusFilter`. Deprecated in GitLab 15.4.
         */
        @Deprecated
        public IssueArgs healthStatus() {
            return $_arg("healthStatus");
        }

        /**
         * Health status of the issue. Deprecated in GitLab 15.4: Use `healthStatusFilter`.
         *
         * @deprecated Use `healthStatusFilter`. Deprecated in GitLab 15.4.
         */
        @Deprecated
        public IssueArgs healthStatus(Consumer<CgArgBuilder> options) {
            return $_arg("healthStatus", options);
        }

        /**
         * Release tag associated with the issue's milestone.
         */
        public IssueArgs releaseTag() {
            return $_arg("releaseTag");
        }

        /**
         * Release tag associated with the issue's milestone.
         */
        public IssueArgs releaseTag(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTag", options);
        }

        /**
         * Filter issues by release tag ID wildcard.
         */
        public IssueArgs releaseTagWildcardId() {
            return $_arg("releaseTagWildcardId");
        }

        /**
         * Filter issues by release tag ID wildcard.
         */
        public IssueArgs releaseTagWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTagWildcardId", options);
        }
    }

    /**
     * Arguments of <code>issueStatusCounts</code>. The required ones are always parameters of the method.
     */
    public static class IssueStatusCountsArgs extends CgFieldBuilder<IssueStatusCountsArgs> {

        public IssueStatusCountsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("in");
            $_arg("assigneeId");
            $_arg("assigneeUsername");
            $_arg("assigneeUsernames");
            $_arg("assigneeWildcardId");
            $_arg("authorUsername");
            $_arg("closedAfter");
            $_arg("closedBefore");
            $_arg("confidential");
            $_arg("createdAfter");
            $_arg("createdBefore");
            $_arg("crmContactId");
            $_arg("crmOrganizationId");
            $_arg("dueAfter");
            $_arg("dueBefore");
            $_arg("iid");
            $_arg("iids");
            $_arg("labelName");
            $_arg("milestoneTitle");
            $_arg("milestoneWildcardId");
            $_arg("myReactionEmoji");
            $_arg("not");
            $_arg("or");
            $_arg("subscribed");
            $_arg("types");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("workItemTypeIds");
            $_arg("customField");
            $_arg("epicId");
            $_arg("epicWildcardId");
            $_arg("includeSubepics");
            $_arg("iterationId");
            $_arg("iterationTitle");
            $_arg("iterationWildcardId");
            $_arg("iterationCadenceId");
            $_arg("weight");
            $_arg("weightWildcardId");
            $_arg("healthStatusFilter");
            $_arg("status");
            $_arg("releaseTag");
            $_arg("releaseTagWildcardId");
            return this;
        }

        /**
         * Search query for title or description.
         */
        public IssueStatusCountsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public IssueStatusCountsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public IssueStatusCountsArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public IssueStatusCountsArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * ID of a user assigned to the issues. Wildcard values "NONE" and "ANY" are supported.
         */
        public IssueStatusCountsArgs assigneeId() {
            return $_arg("assigneeId");
        }

        /**
         * ID of a user assigned to the issues. Wildcard values "NONE" and "ANY" are supported.
         */
        public IssueStatusCountsArgs assigneeId(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeId", options);
        }

        /**
         * Username of a user assigned to the issue. Deprecated in GitLab 13.11: Use `assigneeUsernames`.
         *
         * @deprecated Use `assigneeUsernames`. Deprecated in GitLab 13.11.
         */
        @Deprecated
        public IssueStatusCountsArgs assigneeUsername() {
            return $_arg("assigneeUsername");
        }

        /**
         * Username of a user assigned to the issue. Deprecated in GitLab 13.11: Use `assigneeUsernames`.
         *
         * @deprecated Use `assigneeUsernames`. Deprecated in GitLab 13.11.
         */
        @Deprecated
        public IssueStatusCountsArgs assigneeUsername(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsername", options);
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public IssueStatusCountsArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public IssueStatusCountsArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Filter by assignee wildcard. Incompatible with assigneeUsername and assigneeUsernames.
         */
        public IssueStatusCountsArgs assigneeWildcardId() {
            return $_arg("assigneeWildcardId");
        }

        /**
         * Filter by assignee wildcard. Incompatible with assigneeUsername and assigneeUsernames.
         */
        public IssueStatusCountsArgs assigneeWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeWildcardId", options);
        }

        /**
         * Username of the author of the issue.
         */
        public IssueStatusCountsArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Username of the author of the issue.
         */
        public IssueStatusCountsArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Issues closed after the date.
         */
        public IssueStatusCountsArgs closedAfter() {
            return $_arg("closedAfter");
        }

        /**
         * Issues closed after the date.
         */
        public IssueStatusCountsArgs closedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("closedAfter", options);
        }

        /**
         * Issues closed before the date.
         */
        public IssueStatusCountsArgs closedBefore() {
            return $_arg("closedBefore");
        }

        /**
         * Issues closed before the date.
         */
        public IssueStatusCountsArgs closedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("closedBefore", options);
        }

        /**
         * Filter for confidential issues. If "false", excludes confidential issues. If "true", returns only confidential issues.
         */
        public IssueStatusCountsArgs confidential() {
            return $_arg("confidential");
        }

        /**
         * Filter for confidential issues. If "false", excludes confidential issues. If "true", returns only confidential issues.
         */
        public IssueStatusCountsArgs confidential(Consumer<CgArgBuilder> options) {
            return $_arg("confidential", options);
        }

        /**
         * Issues created after the date.
         */
        public IssueStatusCountsArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Issues created after the date.
         */
        public IssueStatusCountsArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Issues created before the date.
         */
        public IssueStatusCountsArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Issues created before the date.
         */
        public IssueStatusCountsArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * ID of a contact assigned to the issues.
         */
        public IssueStatusCountsArgs crmContactId() {
            return $_arg("crmContactId");
        }

        /**
         * ID of a contact assigned to the issues.
         */
        public IssueStatusCountsArgs crmContactId(Consumer<CgArgBuilder> options) {
            return $_arg("crmContactId", options);
        }

        /**
         * ID of an organization assigned to the issues.
         */
        public IssueStatusCountsArgs crmOrganizationId() {
            return $_arg("crmOrganizationId");
        }

        /**
         * ID of an organization assigned to the issues.
         */
        public IssueStatusCountsArgs crmOrganizationId(Consumer<CgArgBuilder> options) {
            return $_arg("crmOrganizationId", options);
        }

        /**
         * Return issues due on or after the given time.
         */
        public IssueStatusCountsArgs dueAfter() {
            return $_arg("dueAfter");
        }

        /**
         * Return issues due on or after the given time.
         */
        public IssueStatusCountsArgs dueAfter(Consumer<CgArgBuilder> options) {
            return $_arg("dueAfter", options);
        }

        /**
         * Return issues due on or before the given time.
         */
        public IssueStatusCountsArgs dueBefore() {
            return $_arg("dueBefore");
        }

        /**
         * Return issues due on or before the given time.
         */
        public IssueStatusCountsArgs dueBefore(Consumer<CgArgBuilder> options) {
            return $_arg("dueBefore", options);
        }

        /**
         * IID of the issue. For example, "1".
         */
        public IssueStatusCountsArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the issue. For example, "1".
         */
        public IssueStatusCountsArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * List of IIDs of issues. For example, `["1", "2"]`.
         */
        public IssueStatusCountsArgs iids() {
            return $_arg("iids");
        }

        /**
         * List of IIDs of issues. For example, `["1", "2"]`.
         */
        public IssueStatusCountsArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Labels applied to the issue.
         */
        public IssueStatusCountsArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Labels applied to the issue.
         */
        public IssueStatusCountsArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Milestone applied to the issue.
         */
        public IssueStatusCountsArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Milestone applied to the issue.
         */
        public IssueStatusCountsArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter issues by milestone ID wildcard.
         */
        public IssueStatusCountsArgs milestoneWildcardId() {
            return $_arg("milestoneWildcardId");
        }

        /**
         * Filter issues by milestone ID wildcard.
         */
        public IssueStatusCountsArgs milestoneWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneWildcardId", options);
        }

        /**
         * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
         */
        public IssueStatusCountsArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
         */
        public IssueStatusCountsArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * Negated arguments.
         */
        public IssueStatusCountsArgs not() {
            return $_arg("not");
        }

        /**
         * Negated arguments.
         */
        public IssueStatusCountsArgs not(Consumer<NegatedIssueFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedIssueFilterInputCgBuilder(), selection);
        }

        /**
         * Negated arguments.
         */
        public IssueStatusCountsArgs not(Consumer<NegatedIssueFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedIssueFilterInputCgBuilder(), selection, options);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public IssueStatusCountsArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive OR.
         */
        public IssueStatusCountsArgs or(Consumer<UnionedIssueFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedIssueFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public IssueStatusCountsArgs or(Consumer<UnionedIssueFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedIssueFilterInputCgBuilder(), selection, options);
        }

        /**
         * Issues the current user is subscribed to.
         */
        public IssueStatusCountsArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Issues the current user is subscribed to.
         */
        public IssueStatusCountsArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * Filter issues by the given issue types.
         */
        public IssueStatusCountsArgs types() {
            return $_arg("types");
        }

        /**
         * Filter issues by the given issue types.
         */
        public IssueStatusCountsArgs types(Consumer<CgArgBuilder> options) {
            return $_arg("types", options);
        }

        /**
         * Issues updated after the date.
         */
        public IssueStatusCountsArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Issues updated after the date.
         */
        public IssueStatusCountsArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Issues updated before the date.
         */
        public IssueStatusCountsArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Issues updated before the date.
         */
        public IssueStatusCountsArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Filter issues by work item type global IDs.
         */
        public IssueStatusCountsArgs workItemTypeIds() {
            return $_arg("workItemTypeIds");
        }

        /**
         * Filter issues by work item type global IDs.
         */
        public IssueStatusCountsArgs workItemTypeIds(Consumer<CgArgBuilder> options) {
            return $_arg("workItemTypeIds", options);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public IssueStatusCountsArgs customField() {
            return $_arg("customField");
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public IssueStatusCountsArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public IssueStatusCountsArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
        }

        /**
         * ID of an epic associated with the issues, "none" and "any" values are supported.
         */
        public IssueStatusCountsArgs epicId() {
            return $_arg("epicId");
        }

        /**
         * ID of an epic associated with the issues, "none" and "any" values are supported.
         */
        public IssueStatusCountsArgs epicId(Consumer<CgArgBuilder> options) {
            return $_arg("epicId", options);
        }

        /**
         * Filter by epic ID wildcard. Incompatible with epicId.
         */
        public IssueStatusCountsArgs epicWildcardId() {
            return $_arg("epicWildcardId");
        }

        /**
         * Filter by epic ID wildcard. Incompatible with epicId.
         */
        public IssueStatusCountsArgs epicWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("epicWildcardId", options);
        }

        /**
         * Whether to include subepics when filtering issues by epicId.
         */
        public IssueStatusCountsArgs includeSubepics() {
            return $_arg("includeSubepics");
        }

        /**
         * Whether to include subepics when filtering issues by epicId.
         */
        public IssueStatusCountsArgs includeSubepics(Consumer<CgArgBuilder> options) {
            return $_arg("includeSubepics", options);
        }

        /**
         * List of iteration Global IDs applied to the issue.
         */
        public IssueStatusCountsArgs iterationId() {
            return $_arg("iterationId");
        }

        /**
         * List of iteration Global IDs applied to the issue.
         */
        public IssueStatusCountsArgs iterationId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationId", options);
        }

        /**
         * Filter by iteration title.
         */
        public IssueStatusCountsArgs iterationTitle() {
            return $_arg("iterationTitle");
        }

        /**
         * Filter by iteration title.
         */
        public IssueStatusCountsArgs iterationTitle(Consumer<CgArgBuilder> options) {
            return $_arg("iterationTitle", options);
        }

        /**
         * Filter by iteration ID wildcard.
         */
        public IssueStatusCountsArgs iterationWildcardId() {
            return $_arg("iterationWildcardId");
        }

        /**
         * Filter by iteration ID wildcard.
         */
        public IssueStatusCountsArgs iterationWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationWildcardId", options);
        }

        /**
         * Filter by a list of iteration cadence IDs.
         */
        public IssueStatusCountsArgs iterationCadenceId() {
            return $_arg("iterationCadenceId");
        }

        /**
         * Filter by a list of iteration cadence IDs.
         */
        public IssueStatusCountsArgs iterationCadenceId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationCadenceId", options);
        }

        /**
         * Weight applied to the issue, "none" and "any" values are supported.
         */
        public IssueStatusCountsArgs weight() {
            return $_arg("weight");
        }

        /**
         * Weight applied to the issue, "none" and "any" values are supported.
         */
        public IssueStatusCountsArgs weight(Consumer<CgArgBuilder> options) {
            return $_arg("weight", options);
        }

        /**
         * Filter by weight ID wildcard. Incompatible with weight.
         */
        public IssueStatusCountsArgs weightWildcardId() {
            return $_arg("weightWildcardId");
        }

        /**
         * Filter by weight ID wildcard. Incompatible with weight.
         */
        public IssueStatusCountsArgs weightWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("weightWildcardId", options);
        }

        /**
         * Health status of the issue, "none" and "any" values are supported.
         */
        public IssueStatusCountsArgs healthStatusFilter() {
            return $_arg("healthStatusFilter");
        }

        /**
         * Health status of the issue, "none" and "any" values are supported.
         */
        public IssueStatusCountsArgs healthStatusFilter(Consumer<CgArgBuilder> options) {
            return $_arg("healthStatusFilter", options);
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public IssueStatusCountsArgs status() {
            return $_arg("status");
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public IssueStatusCountsArgs status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection) {
            return $_arg("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection);
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public IssueStatusCountsArgs status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection, options);
        }

        /**
         * Release tag associated with the issue's milestone.
         */
        public IssueStatusCountsArgs releaseTag() {
            return $_arg("releaseTag");
        }

        /**
         * Release tag associated with the issue's milestone.
         */
        public IssueStatusCountsArgs releaseTag(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTag", options);
        }

        /**
         * Filter issues by release tag ID wildcard.
         */
        public IssueStatusCountsArgs releaseTagWildcardId() {
            return $_arg("releaseTagWildcardId");
        }

        /**
         * Filter issues by release tag ID wildcard.
         */
        public IssueStatusCountsArgs releaseTagWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTagWildcardId", options);
        }
    }

    /**
     * Arguments of <code>issues</code>. The required ones are always parameters of the method.
     */
    public static class IssuesArgs extends CgFieldBuilder<IssuesArgs> {

        public IssuesArgs $_addAllArgs() {
            $_arg("search");
            $_arg("in");
            $_arg("assigneeId");
            $_arg("assigneeUsername");
            $_arg("assigneeUsernames");
            $_arg("assigneeWildcardId");
            $_arg("authorUsername");
            $_arg("closedAfter");
            $_arg("closedBefore");
            $_arg("confidential");
            $_arg("createdAfter");
            $_arg("createdBefore");
            $_arg("crmContactId");
            $_arg("crmOrganizationId");
            $_arg("dueAfter");
            $_arg("dueBefore");
            $_arg("iid");
            $_arg("iids");
            $_arg("labelName");
            $_arg("milestoneTitle");
            $_arg("milestoneWildcardId");
            $_arg("myReactionEmoji");
            $_arg("not");
            $_arg("or");
            $_arg("subscribed");
            $_arg("types");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("workItemTypeIds");
            $_arg("customField");
            $_arg("epicId");
            $_arg("epicWildcardId");
            $_arg("includeSubepics");
            $_arg("iterationId");
            $_arg("iterationTitle");
            $_arg("iterationWildcardId");
            $_arg("iterationCadenceId");
            $_arg("weight");
            $_arg("weightWildcardId");
            $_arg("healthStatusFilter");
            $_arg("status");
            $_arg("sort");
            $_arg("state");
            $_arg("healthStatus");
            $_arg("releaseTag");
            $_arg("releaseTagWildcardId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for title or description.
         */
        public IssuesArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public IssuesArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public IssuesArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public IssuesArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * ID of a user assigned to the issues. Wildcard values "NONE" and "ANY" are supported.
         */
        public IssuesArgs assigneeId() {
            return $_arg("assigneeId");
        }

        /**
         * ID of a user assigned to the issues. Wildcard values "NONE" and "ANY" are supported.
         */
        public IssuesArgs assigneeId(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeId", options);
        }

        /**
         * Username of a user assigned to the issue. Deprecated in GitLab 13.11: Use `assigneeUsernames`.
         *
         * @deprecated Use `assigneeUsernames`. Deprecated in GitLab 13.11.
         */
        @Deprecated
        public IssuesArgs assigneeUsername() {
            return $_arg("assigneeUsername");
        }

        /**
         * Username of a user assigned to the issue. Deprecated in GitLab 13.11: Use `assigneeUsernames`.
         *
         * @deprecated Use `assigneeUsernames`. Deprecated in GitLab 13.11.
         */
        @Deprecated
        public IssuesArgs assigneeUsername(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsername", options);
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public IssuesArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the issue.
         */
        public IssuesArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Filter by assignee wildcard. Incompatible with assigneeUsername and assigneeUsernames.
         */
        public IssuesArgs assigneeWildcardId() {
            return $_arg("assigneeWildcardId");
        }

        /**
         * Filter by assignee wildcard. Incompatible with assigneeUsername and assigneeUsernames.
         */
        public IssuesArgs assigneeWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeWildcardId", options);
        }

        /**
         * Username of the author of the issue.
         */
        public IssuesArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Username of the author of the issue.
         */
        public IssuesArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Issues closed after the date.
         */
        public IssuesArgs closedAfter() {
            return $_arg("closedAfter");
        }

        /**
         * Issues closed after the date.
         */
        public IssuesArgs closedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("closedAfter", options);
        }

        /**
         * Issues closed before the date.
         */
        public IssuesArgs closedBefore() {
            return $_arg("closedBefore");
        }

        /**
         * Issues closed before the date.
         */
        public IssuesArgs closedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("closedBefore", options);
        }

        /**
         * Filter for confidential issues. If "false", excludes confidential issues. If "true", returns only confidential issues.
         */
        public IssuesArgs confidential() {
            return $_arg("confidential");
        }

        /**
         * Filter for confidential issues. If "false", excludes confidential issues. If "true", returns only confidential issues.
         */
        public IssuesArgs confidential(Consumer<CgArgBuilder> options) {
            return $_arg("confidential", options);
        }

        /**
         * Issues created after the date.
         */
        public IssuesArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Issues created after the date.
         */
        public IssuesArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Issues created before the date.
         */
        public IssuesArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Issues created before the date.
         */
        public IssuesArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * ID of a contact assigned to the issues.
         */
        public IssuesArgs crmContactId() {
            return $_arg("crmContactId");
        }

        /**
         * ID of a contact assigned to the issues.
         */
        public IssuesArgs crmContactId(Consumer<CgArgBuilder> options) {
            return $_arg("crmContactId", options);
        }

        /**
         * ID of an organization assigned to the issues.
         */
        public IssuesArgs crmOrganizationId() {
            return $_arg("crmOrganizationId");
        }

        /**
         * ID of an organization assigned to the issues.
         */
        public IssuesArgs crmOrganizationId(Consumer<CgArgBuilder> options) {
            return $_arg("crmOrganizationId", options);
        }

        /**
         * Return issues due on or after the given time.
         */
        public IssuesArgs dueAfter() {
            return $_arg("dueAfter");
        }

        /**
         * Return issues due on or after the given time.
         */
        public IssuesArgs dueAfter(Consumer<CgArgBuilder> options) {
            return $_arg("dueAfter", options);
        }

        /**
         * Return issues due on or before the given time.
         */
        public IssuesArgs dueBefore() {
            return $_arg("dueBefore");
        }

        /**
         * Return issues due on or before the given time.
         */
        public IssuesArgs dueBefore(Consumer<CgArgBuilder> options) {
            return $_arg("dueBefore", options);
        }

        /**
         * IID of the issue. For example, "1".
         */
        public IssuesArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the issue. For example, "1".
         */
        public IssuesArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * List of IIDs of issues. For example, `["1", "2"]`.
         */
        public IssuesArgs iids() {
            return $_arg("iids");
        }

        /**
         * List of IIDs of issues. For example, `["1", "2"]`.
         */
        public IssuesArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Labels applied to the issue.
         */
        public IssuesArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Labels applied to the issue.
         */
        public IssuesArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Milestone applied to the issue.
         */
        public IssuesArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Milestone applied to the issue.
         */
        public IssuesArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter issues by milestone ID wildcard.
         */
        public IssuesArgs milestoneWildcardId() {
            return $_arg("milestoneWildcardId");
        }

        /**
         * Filter issues by milestone ID wildcard.
         */
        public IssuesArgs milestoneWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneWildcardId", options);
        }

        /**
         * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
         */
        public IssuesArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user. Wildcard values "NONE" and "ANY" are supported.
         */
        public IssuesArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * Negated arguments.
         */
        public IssuesArgs not() {
            return $_arg("not");
        }

        /**
         * Negated arguments.
         */
        public IssuesArgs not(Consumer<NegatedIssueFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedIssueFilterInputCgBuilder(), selection);
        }

        /**
         * Negated arguments.
         */
        public IssuesArgs not(Consumer<NegatedIssueFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedIssueFilterInputCgBuilder(), selection, options);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public IssuesArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive OR.
         */
        public IssuesArgs or(Consumer<UnionedIssueFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedIssueFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public IssuesArgs or(Consumer<UnionedIssueFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedIssueFilterInputCgBuilder(), selection, options);
        }

        /**
         * Issues the current user is subscribed to.
         */
        public IssuesArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Issues the current user is subscribed to.
         */
        public IssuesArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * Filter issues by the given issue types.
         */
        public IssuesArgs types() {
            return $_arg("types");
        }

        /**
         * Filter issues by the given issue types.
         */
        public IssuesArgs types(Consumer<CgArgBuilder> options) {
            return $_arg("types", options);
        }

        /**
         * Issues updated after the date.
         */
        public IssuesArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Issues updated after the date.
         */
        public IssuesArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Issues updated before the date.
         */
        public IssuesArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Issues updated before the date.
         */
        public IssuesArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Filter issues by work item type global IDs.
         */
        public IssuesArgs workItemTypeIds() {
            return $_arg("workItemTypeIds");
        }

        /**
         * Filter issues by work item type global IDs.
         */
        public IssuesArgs workItemTypeIds(Consumer<CgArgBuilder> options) {
            return $_arg("workItemTypeIds", options);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public IssuesArgs customField() {
            return $_arg("customField");
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public IssuesArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public IssuesArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
        }

        /**
         * ID of an epic associated with the issues, "none" and "any" values are supported.
         */
        public IssuesArgs epicId() {
            return $_arg("epicId");
        }

        /**
         * ID of an epic associated with the issues, "none" and "any" values are supported.
         */
        public IssuesArgs epicId(Consumer<CgArgBuilder> options) {
            return $_arg("epicId", options);
        }

        /**
         * Filter by epic ID wildcard. Incompatible with epicId.
         */
        public IssuesArgs epicWildcardId() {
            return $_arg("epicWildcardId");
        }

        /**
         * Filter by epic ID wildcard. Incompatible with epicId.
         */
        public IssuesArgs epicWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("epicWildcardId", options);
        }

        /**
         * Whether to include subepics when filtering issues by epicId.
         */
        public IssuesArgs includeSubepics() {
            return $_arg("includeSubepics");
        }

        /**
         * Whether to include subepics when filtering issues by epicId.
         */
        public IssuesArgs includeSubepics(Consumer<CgArgBuilder> options) {
            return $_arg("includeSubepics", options);
        }

        /**
         * List of iteration Global IDs applied to the issue.
         */
        public IssuesArgs iterationId() {
            return $_arg("iterationId");
        }

        /**
         * List of iteration Global IDs applied to the issue.
         */
        public IssuesArgs iterationId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationId", options);
        }

        /**
         * Filter by iteration title.
         */
        public IssuesArgs iterationTitle() {
            return $_arg("iterationTitle");
        }

        /**
         * Filter by iteration title.
         */
        public IssuesArgs iterationTitle(Consumer<CgArgBuilder> options) {
            return $_arg("iterationTitle", options);
        }

        /**
         * Filter by iteration ID wildcard.
         */
        public IssuesArgs iterationWildcardId() {
            return $_arg("iterationWildcardId");
        }

        /**
         * Filter by iteration ID wildcard.
         */
        public IssuesArgs iterationWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationWildcardId", options);
        }

        /**
         * Filter by a list of iteration cadence IDs.
         */
        public IssuesArgs iterationCadenceId() {
            return $_arg("iterationCadenceId");
        }

        /**
         * Filter by a list of iteration cadence IDs.
         */
        public IssuesArgs iterationCadenceId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationCadenceId", options);
        }

        /**
         * Weight applied to the issue, "none" and "any" values are supported.
         */
        public IssuesArgs weight() {
            return $_arg("weight");
        }

        /**
         * Weight applied to the issue, "none" and "any" values are supported.
         */
        public IssuesArgs weight(Consumer<CgArgBuilder> options) {
            return $_arg("weight", options);
        }

        /**
         * Filter by weight ID wildcard. Incompatible with weight.
         */
        public IssuesArgs weightWildcardId() {
            return $_arg("weightWildcardId");
        }

        /**
         * Filter by weight ID wildcard. Incompatible with weight.
         */
        public IssuesArgs weightWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("weightWildcardId", options);
        }

        /**
         * Health status of the issue, "none" and "any" values are supported.
         */
        public IssuesArgs healthStatusFilter() {
            return $_arg("healthStatusFilter");
        }

        /**
         * Health status of the issue, "none" and "any" values are supported.
         */
        public IssuesArgs healthStatusFilter(Consumer<CgArgBuilder> options) {
            return $_arg("healthStatusFilter", options);
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public IssuesArgs status() {
            return $_arg("status");
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public IssuesArgs status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection) {
            return $_arg("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection);
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public IssuesArgs status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection, options);
        }

        /**
         * Sort issues by the criteria.
         */
        public IssuesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort issues by the criteria.
         */
        public IssuesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Current state of the issue.
         */
        public IssuesArgs state() {
            return $_arg("state");
        }

        /**
         * Current state of the issue.
         */
        public IssuesArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Health status of the issue. Deprecated in GitLab 15.4: Use `healthStatusFilter`.
         *
         * @deprecated Use `healthStatusFilter`. Deprecated in GitLab 15.4.
         */
        @Deprecated
        public IssuesArgs healthStatus() {
            return $_arg("healthStatus");
        }

        /**
         * Health status of the issue. Deprecated in GitLab 15.4: Use `healthStatusFilter`.
         *
         * @deprecated Use `healthStatusFilter`. Deprecated in GitLab 15.4.
         */
        @Deprecated
        public IssuesArgs healthStatus(Consumer<CgArgBuilder> options) {
            return $_arg("healthStatus", options);
        }

        /**
         * Release tag associated with the issue's milestone.
         */
        public IssuesArgs releaseTag() {
            return $_arg("releaseTag");
        }

        /**
         * Release tag associated with the issue's milestone.
         */
        public IssuesArgs releaseTag(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTag", options);
        }

        /**
         * Filter issues by release tag ID wildcard.
         */
        public IssuesArgs releaseTagWildcardId() {
            return $_arg("releaseTagWildcardId");
        }

        /**
         * Filter issues by release tag ID wildcard.
         */
        public IssuesArgs releaseTagWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTagWildcardId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IssuesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IssuesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IssuesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IssuesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IssuesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IssuesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IssuesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IssuesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>iterationCadences</code>. The required ones are always parameters of the method.
     */
    public static class IterationCadencesArgs extends CgFieldBuilder<IterationCadencesArgs> {

        public IterationCadencesArgs $_addAllArgs() {
            $_arg("id");
            $_arg("title");
            $_arg("durationInWeeks");
            $_arg("automatic");
            $_arg("active");
            $_arg("includeAncestorGroups");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Global ID of the iteration cadence to look up.
         */
        public IterationCadencesArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the iteration cadence to look up.
         */
        public IterationCadencesArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Fuzzy search by title.
         */
        public IterationCadencesArgs title() {
            return $_arg("title");
        }

        /**
         * Fuzzy search by title.
         */
        public IterationCadencesArgs title(Consumer<CgArgBuilder> options) {
            return $_arg("title", options);
        }

        /**
         * Duration in weeks of the iterations within the cadence.
         */
        public IterationCadencesArgs durationInWeeks() {
            return $_arg("durationInWeeks");
        }

        /**
         * Duration in weeks of the iterations within the cadence.
         */
        public IterationCadencesArgs durationInWeeks(Consumer<CgArgBuilder> options) {
            return $_arg("durationInWeeks", options);
        }

        /**
         * Whether the iteration cadence should automatically generate upcoming iterations.
         */
        public IterationCadencesArgs automatic() {
            return $_arg("automatic");
        }

        /**
         * Whether the iteration cadence should automatically generate upcoming iterations.
         */
        public IterationCadencesArgs automatic(Consumer<CgArgBuilder> options) {
            return $_arg("automatic", options);
        }

        /**
         * Whether the iteration cadence is active.
         */
        public IterationCadencesArgs active() {
            return $_arg("active");
        }

        /**
         * Whether the iteration cadence is active.
         */
        public IterationCadencesArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Whether to include ancestor groups to search iterations cadences in.
         */
        public IterationCadencesArgs includeAncestorGroups() {
            return $_arg("includeAncestorGroups");
        }

        /**
         * Whether to include ancestor groups to search iterations cadences in.
         */
        public IterationCadencesArgs includeAncestorGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestorGroups", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IterationCadencesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IterationCadencesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IterationCadencesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IterationCadencesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IterationCadencesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IterationCadencesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IterationCadencesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IterationCadencesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>iterations</code>. The required ones are always parameters of the method.
     */
    public static class IterationsArgs extends CgFieldBuilder<IterationsArgs> {

        public IterationsArgs $_addAllArgs() {
            $_arg("timeframe");
            $_arg("state");
            $_arg("title");
            $_arg("search");
            $_arg("in");
            $_arg("id");
            $_arg("iid");
            $_arg("includeAncestors");
            $_arg("includeDescendants");
            $_arg("iterationCadenceIds");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * List items overlapping the given timeframe.
         */
        public IterationsArgs timeframe() {
            return $_arg("timeframe");
        }

        /**
         * List items overlapping the given timeframe.
         */
        public IterationsArgs timeframe(Consumer<TimeframeCgBuilder> selection) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection);
        }

        /**
         * List items overlapping the given timeframe.
         */
        public IterationsArgs timeframe(Consumer<TimeframeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection, options);
        }

        /**
         * Filter iterations by state.
         */
        public IterationsArgs state() {
            return $_arg("state");
        }

        /**
         * Filter iterations by state.
         */
        public IterationsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Fuzzy search by title. Deprecated in GitLab 15.4: The argument will be removed in 15.4. Please use `search` and `in` fields instead.
         *
         * @deprecated The argument will be removed in 15.4. Please use `search` and `in` fields instead. Deprecated in GitLab 15.4.
         */
        @Deprecated
        public IterationsArgs title() {
            return $_arg("title");
        }

        /**
         * Fuzzy search by title. Deprecated in GitLab 15.4: The argument will be removed in 15.4. Please use `search` and `in` fields instead.
         *
         * @deprecated The argument will be removed in 15.4. Please use `search` and `in` fields instead. Deprecated in GitLab 15.4.
         */
        @Deprecated
        public IterationsArgs title(Consumer<CgArgBuilder> options) {
            return $_arg("title", options);
        }

        /**
         * Query used for fuzzy-searching in the fields selected in the argument `in`. Returns all iterations if empty.
         */
        public IterationsArgs search() {
            return $_arg("search");
        }

        /**
         * Query used for fuzzy-searching in the fields selected in the argument `in`. Returns all iterations if empty.
         */
        public IterationsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Fields in which the fuzzy-search should be performed with the query given in the argument `search`. Defaults to `[title]`.
         */
        public IterationsArgs in() {
            return $_arg("in");
        }

        /**
         * Fields in which the fuzzy-search should be performed with the query given in the argument `search`. Defaults to `[title]`.
         */
        public IterationsArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * Global ID of the Iteration to look up.
         */
        public IterationsArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the Iteration to look up.
         */
        public IterationsArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Internal ID of the Iteration to look up.
         */
        public IterationsArgs iid() {
            return $_arg("iid");
        }

        /**
         * Internal ID of the Iteration to look up.
         */
        public IterationsArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * Whether to include ancestor iterations. Defaults to true.
         */
        public IterationsArgs includeAncestors() {
            return $_arg("includeAncestors");
        }

        /**
         * Whether to include ancestor iterations. Defaults to true.
         */
        public IterationsArgs includeAncestors(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestors", options);
        }

        /**
         * Whether to include descendant iterations.
         */
        public IterationsArgs includeDescendants() {
            return $_arg("includeDescendants");
        }

        /**
         * Whether to include descendant iterations.
         */
        public IterationsArgs includeDescendants(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendants", options);
        }

        /**
         * Global iteration cadence IDs by which to look up the iterations.
         */
        public IterationsArgs iterationCadenceIds() {
            return $_arg("iterationCadenceIds");
        }

        /**
         * Global iteration cadence IDs by which to look up the iterations.
         */
        public IterationsArgs iterationCadenceIds(Consumer<CgArgBuilder> options) {
            return $_arg("iterationCadenceIds", options);
        }

        /**
         * List iterations by sort order. If unspecified, an arbitrary order (subject to change) is used.
         */
        public IterationsArgs sort() {
            return $_arg("sort");
        }

        /**
         * List iterations by sort order. If unspecified, an arbitrary order (subject to change) is used.
         */
        public IterationsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IterationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IterationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IterationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IterationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IterationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IterationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IterationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IterationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>jiraImports</code>. The required ones are always parameters of the method.
     */
    public static class JiraImportsArgs extends CgFieldBuilder<JiraImportsArgs> {

        public JiraImportsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public JiraImportsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public JiraImportsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public JiraImportsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public JiraImportsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public JiraImportsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public JiraImportsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public JiraImportsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public JiraImportsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>job</code>. The required ones are always parameters of the method.
     */
    public static class JobArgs extends CgFieldBuilder<JobArgs> {

        public JobArgs $_addAllArgs() {
            $_arg("id");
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
    }

    /**
     * Arguments of <code>jobAnalytics</code>. The required ones are always parameters of the method.
     */
    public static class JobAnalyticsArgs extends CgFieldBuilder<JobAnalyticsArgs> {

        public JobAnalyticsArgs $_addAllArgs() {
            $_arg("nameSearch");
            $_arg("sort");
            $_arg("source");
            $_arg("ref");
            $_arg("fromTime");
            $_arg("toTime");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search by name of the pipeline jobs. Supports partial matches.
         */
        public JobAnalyticsArgs nameSearch() {
            return $_arg("nameSearch");
        }

        /**
         * Search by name of the pipeline jobs. Supports partial matches.
         */
        public JobAnalyticsArgs nameSearch(Consumer<CgArgBuilder> options) {
            return $_arg("nameSearch", options);
        }

        /**
         * Sort order for the results.
         */
        public JobAnalyticsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order for the results.
         */
        public JobAnalyticsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Source of the pipeline.
         */
        public JobAnalyticsArgs source() {
            return $_arg("source");
        }

        /**
         * Source of the pipeline.
         */
        public JobAnalyticsArgs source(Consumer<CgArgBuilder> options) {
            return $_arg("source", options);
        }

        /**
         * Branch that triggered the pipeline.
         */
        public JobAnalyticsArgs ref() {
            return $_arg("ref");
        }

        /**
         * Branch that triggered the pipeline.
         */
        public JobAnalyticsArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Start of the requested time (in UTC). Defaults to the pipelines started in the past week. Cannot be earlier than 180 days ago.
         */
        public JobAnalyticsArgs fromTime() {
            return $_arg("fromTime");
        }

        /**
         * Start of the requested time (in UTC). Defaults to the pipelines started in the past week. Cannot be earlier than 180 days ago.
         */
        public JobAnalyticsArgs fromTime(Consumer<CgArgBuilder> options) {
            return $_arg("fromTime", options);
        }

        /**
         * End of the requested time (in UTC). Defaults to the pipelines started before the current date.
         */
        public JobAnalyticsArgs toTime() {
            return $_arg("toTime");
        }

        /**
         * End of the requested time (in UTC). Defaults to the pipelines started before the current date.
         */
        public JobAnalyticsArgs toTime(Consumer<CgArgBuilder> options) {
            return $_arg("toTime", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public JobAnalyticsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public JobAnalyticsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public JobAnalyticsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public JobAnalyticsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public JobAnalyticsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public JobAnalyticsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public JobAnalyticsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public JobAnalyticsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>jobs</code>. The required ones are always parameters of the method.
     */
    public static class JobsArgs extends CgFieldBuilder<JobsArgs> {

        public JobsArgs $_addAllArgs() {
            $_arg("statuses");
            $_arg("withArtifacts");
            $_arg("name");
            $_arg("sources");
            $_arg("kind");
            $_arg("pipelineIid");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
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
         * Filter by artifacts presence.
         */
        public JobsArgs withArtifacts() {
            return $_arg("withArtifacts");
        }

        /**
         * Filter by artifacts presence.
         */
        public JobsArgs withArtifacts(Consumer<CgArgBuilder> options) {
            return $_arg("withArtifacts", options);
        }

        /**
         * Filter jobs by name. Introduced in GitLab 17.11: Status: Experiment.
         */
        public JobsArgs name() {
            return $_arg("name");
        }

        /**
         * Filter jobs by name. Introduced in GitLab 17.11: Status: Experiment.
         */
        public JobsArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Filter jobs by source. Introduced in GitLab 17.7: Status: Experiment.
         */
        public JobsArgs sources() {
            return $_arg("sources");
        }

        /**
         * Filter jobs by source. Introduced in GitLab 17.7: Status: Experiment.
         */
        public JobsArgs sources(Consumer<CgArgBuilder> options) {
            return $_arg("sources", options);
        }

        /**
         * Filter jobs by kind.
         */
        public JobsArgs kind() {
            return $_arg("kind");
        }

        /**
         * Filter jobs by kind.
         */
        public JobsArgs kind(Consumer<CgArgBuilder> options) {
            return $_arg("kind", options);
        }

        /**
         * Filter jobs by the internal pipeline ID (iid).
         */
        public JobsArgs pipelineIid() {
            return $_arg("pipelineIid");
        }

        /**
         * Filter jobs by the internal pipeline ID (iid).
         */
        public JobsArgs pipelineIid(Consumer<CgArgBuilder> options) {
            return $_arg("pipelineIid", options);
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
     * Arguments of <code>label</code>. The required ones are always parameters of the method.
     */
    public static class LabelArgs extends CgFieldBuilder<LabelArgs> {

        public LabelArgs $_addAllArgs() {
            $_arg("title");
            return this;
        }

        /**
         * Title of the label.
         */
        public LabelArgs title() {
            return $_arg("title");
        }

        /**
         * Title of the label.
         */
        public LabelArgs title(Consumer<CgArgBuilder> options) {
            return $_arg("title", options);
        }
    }

    /**
     * Arguments of <code>labels</code>. The required ones are always parameters of the method.
     */
    public static class LabelsArgs extends CgFieldBuilder<LabelsArgs> {

        public LabelsArgs $_addAllArgs() {
            $_arg("title");
            $_arg("searchTerm");
            $_arg("fuzzySearch");
            $_arg("searchIn");
            $_arg("includeAncestorGroups");
            $_arg("archived");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Exact match on title. Cannot be used with `searchTerm`. `searchIn` will be ignored if `title` argument is provided.
         */
        public LabelsArgs title() {
            return $_arg("title");
        }

        /**
         * Exact match on title. Cannot be used with `searchTerm`. `searchIn` will be ignored if `title` argument is provided.
         */
        public LabelsArgs title(Consumer<CgArgBuilder> options) {
            return $_arg("title", options);
        }

        /**
         * Search term to find labels with.
         */
        public LabelsArgs searchTerm() {
            return $_arg("searchTerm");
        }

        /**
         * Search term to find labels with.
         */
        public LabelsArgs searchTerm(Consumer<CgArgBuilder> options) {
            return $_arg("searchTerm", options);
        }

        /**
         * Match `searchTerm` fuzzily: labels match when they contain the searched characters in order, but not necessarily contiguously (for example, `bugu` matches `bug::ux`). Ignored if using `title`, or if the `fuzzy_label_search` feature flag is disabled.
         */
        public LabelsArgs fuzzySearch() {
            return $_arg("fuzzySearch");
        }

        /**
         * Match `searchTerm` fuzzily: labels match when they contain the searched characters in order, but not necessarily contiguously (for example, `bugu` matches `bug::ux`). Ignored if using `title`, or if the `fuzzy_label_search` feature flag is disabled.
         */
        public LabelsArgs fuzzySearch(Consumer<CgArgBuilder> options) {
            return $_arg("fuzzySearch", options);
        }

        /**
         * Specify which fields to search in. Ignored if using `title`.
         */
        public LabelsArgs searchIn() {
            return $_arg("searchIn");
        }

        /**
         * Specify which fields to search in. Ignored if using `title`.
         */
        public LabelsArgs searchIn(Consumer<CgArgBuilder> options) {
            return $_arg("searchIn", options);
        }

        /**
         * Include labels from ancestor groups.
         */
        public LabelsArgs includeAncestorGroups() {
            return $_arg("includeAncestorGroups");
        }

        /**
         * Include labels from ancestor groups.
         */
        public LabelsArgs includeAncestorGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestorGroups", options);
        }

        /**
         * Filters archived labels. Defaults to false.
         */
        public LabelsArgs archived() {
            return $_arg("archived");
        }

        /**
         * Filters archived labels. Defaults to false.
         */
        public LabelsArgs archived(Consumer<CgArgBuilder> options) {
            return $_arg("archived", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LabelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LabelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LabelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LabelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LabelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LabelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LabelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LabelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>licensedFeatureAvailability</code>. The required ones are always parameters of the method.
     */
    public static class LicensedFeatureAvailabilityArgs extends CgFieldBuilder<LicensedFeatureAvailabilityArgs> {

        public LicensedFeatureAvailabilityArgs $_addAllArgs() {
            $_arg("feature");
            return this;
        }

        /**
         * Feature to check availability for (for example, SECURITY_DASHBOARD).
         */
        public LicensedFeatureAvailabilityArgs feature() {
            return $_arg("feature");
        }

        /**
         * Feature to check availability for (for example, SECURITY_DASHBOARD).
         */
        public LicensedFeatureAvailabilityArgs feature(Consumer<CgArgBuilder> options) {
            return $_arg("feature", options);
        }
    }

    /**
     * Arguments of <code>memberRoles</code>. The required ones are always parameters of the method.
     */
    public static class MemberRolesArgs extends CgFieldBuilder<MemberRolesArgs> {

        public MemberRolesArgs $_addAllArgs() {
            $_arg("assignable");
            $_arg("id");
            $_arg("ids");
            $_arg("orderBy");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter for member roles the current user can assign.
         */
        public MemberRolesArgs assignable() {
            return $_arg("assignable");
        }

        /**
         * Filter for member roles the current user can assign.
         */
        public MemberRolesArgs assignable(Consumer<CgArgBuilder> options) {
            return $_arg("assignable", options);
        }

        /**
         * Global ID of the member role to look up.
         */
        public MemberRolesArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the member role to look up.
         */
        public MemberRolesArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Global IDs of the member role to look up.
         */
        public MemberRolesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Global IDs of the member role to look up.
         */
        public MemberRolesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Ordering column. Default is NAME.
         */
        public MemberRolesArgs orderBy() {
            return $_arg("orderBy");
        }

        /**
         * Ordering column. Default is NAME.
         */
        public MemberRolesArgs orderBy(Consumer<CgArgBuilder> options) {
            return $_arg("orderBy", options);
        }

        /**
         * Ordering column. Default is ASC.
         */
        public MemberRolesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Ordering column. Default is ASC.
         */
        public MemberRolesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MemberRolesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MemberRolesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MemberRolesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MemberRolesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MemberRolesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MemberRolesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MemberRolesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MemberRolesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>mergeRequest</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestArgs extends CgFieldBuilder<MergeRequestArgs> {

        public MergeRequestArgs $_addAllArgs() {
            $_arg("iid");
            return this;
        }

        /**
         * IID of the merge request, for example `1`.
         */
        public MergeRequestArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the merge request, for example `1`.
         */
        public MergeRequestArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }
    }

    /**
     * Arguments of <code>mergeRequestViolations</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestViolationsArgs extends CgFieldBuilder<MergeRequestViolationsArgs> {

        public MergeRequestViolationsArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("filters");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * List compliance violations by sort order.
         */
        public MergeRequestViolationsArgs sort() {
            return $_arg("sort");
        }

        /**
         * List compliance violations by sort order.
         */
        public MergeRequestViolationsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filters applied when retrieving compliance violations.
         */
        public MergeRequestViolationsArgs filters() {
            return $_arg("filters");
        }

        /**
         * Filters applied when retrieving compliance violations.
         */
        public MergeRequestViolationsArgs filters(Consumer<ComplianceViolationProjectInputCgBuilder> selection) {
            return $_arg("filters", new ComplianceViolationProjectInputCgBuilder(), selection);
        }

        /**
         * Filters applied when retrieving compliance violations.
         */
        public MergeRequestViolationsArgs filters(Consumer<ComplianceViolationProjectInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filters", new ComplianceViolationProjectInputCgBuilder(), selection, options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeRequestViolationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeRequestViolationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeRequestViolationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeRequestViolationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeRequestViolationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeRequestViolationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeRequestViolationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeRequestViolationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>mergeRequests</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestsArgs extends CgFieldBuilder<MergeRequestsArgs> {

        public MergeRequestsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("in");
            $_arg("approvedBy");
            $_arg("releaseTag");
            $_arg("iids");
            $_arg("mergedBy");
            $_arg("myReactionEmoji");
            $_arg("or");
            $_arg("sourceBranches");
            $_arg("targetBranches");
            $_arg("state");
            $_arg("draft");
            $_arg("blobPath");
            $_arg("closedAfter");
            $_arg("closedBefore");
            $_arg("createdAfter");
            $_arg("createdBefore");
            $_arg("deployedAfter");
            $_arg("deployedBefore");
            $_arg("deploymentId");
            $_arg("environmentName");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("ignoredReviewerUsername");
            $_arg("labelName");
            $_arg("labels");
            $_arg("mergedAfter");
            $_arg("mergedBefore");
            $_arg("milestoneTitle");
            $_arg("milestoneWildcardId");
            $_arg("reviewState");
            $_arg("reviewStates");
            $_arg("sort");
            $_arg("subscribed");
            $_arg("not");
            $_arg("approver");
            $_arg("assigneeUsername");
            $_arg("assigneeUsernames");
            $_arg("assigneeWildcardId");
            $_arg("authorUsername");
            $_arg("reviewerUsername");
            $_arg("reviewerWildcardId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for title or description.
         */
        public MergeRequestsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public MergeRequestsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public MergeRequestsArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public MergeRequestsArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * Usernames of the approvers.
         */
        public MergeRequestsArgs approvedBy() {
            return $_arg("approvedBy");
        }

        /**
         * Usernames of the approvers.
         */
        public MergeRequestsArgs approvedBy(Consumer<CgArgBuilder> options) {
            return $_arg("approvedBy", options);
        }

        /**
         * Filter by release tag.
         */
        public MergeRequestsArgs releaseTag() {
            return $_arg("releaseTag");
        }

        /**
         * Filter by release tag.
         */
        public MergeRequestsArgs releaseTag(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTag", options);
        }

        /**
         * Array of IIDs of merge requests, for example `[1, 2]`.
         */
        public MergeRequestsArgs iids() {
            return $_arg("iids");
        }

        /**
         * Array of IIDs of merge requests, for example `[1, 2]`.
         */
        public MergeRequestsArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Username of the merger.
         */
        public MergeRequestsArgs mergedBy() {
            return $_arg("mergedBy");
        }

        /**
         * Username of the merger.
         */
        public MergeRequestsArgs mergedBy(Consumer<CgArgBuilder> options) {
            return $_arg("mergedBy", options);
        }

        /**
         * Filter by your reaction emoji.
         */
        public MergeRequestsArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by your reaction emoji.
         */
        public MergeRequestsArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public MergeRequestsArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive OR.
         */
        public MergeRequestsArgs or(Consumer<UnionedMergeRequestFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedMergeRequestFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public MergeRequestsArgs or(Consumer<UnionedMergeRequestFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedMergeRequestFilterInputCgBuilder(), selection, options);
        }

        /**
         * Array of source branch names.<br>
         * All resolved merge requests will have one of these branches as their source.
         */
        public MergeRequestsArgs sourceBranches() {
            return $_arg("sourceBranches");
        }

        /**
         * Array of source branch names.<br>
         * All resolved merge requests will have one of these branches as their source.
         */
        public MergeRequestsArgs sourceBranches(Consumer<CgArgBuilder> options) {
            return $_arg("sourceBranches", options);
        }

        /**
         * Array of target branch names.<br>
         * All resolved merge requests will have one of these branches as their target.
         */
        public MergeRequestsArgs targetBranches() {
            return $_arg("targetBranches");
        }

        /**
         * Array of target branch names.<br>
         * All resolved merge requests will have one of these branches as their target.
         */
        public MergeRequestsArgs targetBranches(Consumer<CgArgBuilder> options) {
            return $_arg("targetBranches", options);
        }

        /**
         * Merge request state. If provided, all resolved merge requests will have the state.
         */
        public MergeRequestsArgs state() {
            return $_arg("state");
        }

        /**
         * Merge request state. If provided, all resolved merge requests will have the state.
         */
        public MergeRequestsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Limit result to draft merge requests.
         */
        public MergeRequestsArgs draft() {
            return $_arg("draft");
        }

        /**
         * Limit result to draft merge requests.
         */
        public MergeRequestsArgs draft(Consumer<CgArgBuilder> options) {
            return $_arg("draft", options);
        }

        /**
         * Path of the blob changed in merge request.<br>
         * Requires state, targetBranches, and createdAfter arguments. Introduced in GitLab 17.7: Status: Experiment.
         */
        public MergeRequestsArgs blobPath() {
            return $_arg("blobPath");
        }

        /**
         * Path of the blob changed in merge request.<br>
         * Requires state, targetBranches, and createdAfter arguments. Introduced in GitLab 17.7: Status: Experiment.
         */
        public MergeRequestsArgs blobPath(Consumer<CgArgBuilder> options) {
            return $_arg("blobPath", options);
        }

        /**
         * Merge requests closed after the date.
         */
        public MergeRequestsArgs closedAfter() {
            return $_arg("closedAfter");
        }

        /**
         * Merge requests closed after the date.
         */
        public MergeRequestsArgs closedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("closedAfter", options);
        }

        /**
         * Merge requests closed before the date.
         */
        public MergeRequestsArgs closedBefore() {
            return $_arg("closedBefore");
        }

        /**
         * Merge requests closed before the date.
         */
        public MergeRequestsArgs closedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("closedBefore", options);
        }

        /**
         * Merge requests created after the timestamp.
         */
        public MergeRequestsArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Merge requests created after the timestamp.
         */
        public MergeRequestsArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Merge requests created before the timestamp.
         */
        public MergeRequestsArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Merge requests created before the timestamp.
         */
        public MergeRequestsArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Merge requests deployed after the timestamp.
         */
        public MergeRequestsArgs deployedAfter() {
            return $_arg("deployedAfter");
        }

        /**
         * Merge requests deployed after the timestamp.
         */
        public MergeRequestsArgs deployedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("deployedAfter", options);
        }

        /**
         * Merge requests deployed before the timestamp.
         */
        public MergeRequestsArgs deployedBefore() {
            return $_arg("deployedBefore");
        }

        /**
         * Merge requests deployed before the timestamp.
         */
        public MergeRequestsArgs deployedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("deployedBefore", options);
        }

        /**
         * ID of the deployment.
         */
        public MergeRequestsArgs deploymentId() {
            return $_arg("deploymentId");
        }

        /**
         * ID of the deployment.
         */
        public MergeRequestsArgs deploymentId(Consumer<CgArgBuilder> options) {
            return $_arg("deploymentId", options);
        }

        /**
         * Environment merge requests have been deployed to.
         */
        public MergeRequestsArgs environmentName() {
            return $_arg("environmentName");
        }

        /**
         * Environment merge requests have been deployed to.
         */
        public MergeRequestsArgs environmentName(Consumer<CgArgBuilder> options) {
            return $_arg("environmentName", options);
        }

        /**
         * Merge requests updated after the timestamp.
         */
        public MergeRequestsArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Merge requests updated after the timestamp.
         */
        public MergeRequestsArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Merge requests updated before the timestamp.
         */
        public MergeRequestsArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Merge requests updated before the timestamp.
         */
        public MergeRequestsArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Username of the reviewer to ignore when searching by reviewer state. Introduced in GitLab 18.0: Status: Experiment.
         */
        public MergeRequestsArgs ignoredReviewerUsername() {
            return $_arg("ignoredReviewerUsername");
        }

        /**
         * Username of the reviewer to ignore when searching by reviewer state. Introduced in GitLab 18.0: Status: Experiment.
         */
        public MergeRequestsArgs ignoredReviewerUsername(Consumer<CgArgBuilder> options) {
            return $_arg("ignoredReviewerUsername", options);
        }

        /**
         * Labels applied to the merge request.
         */
        public MergeRequestsArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Labels applied to the merge request.
         */
        public MergeRequestsArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Array of label names. All resolved merge requests will have all of these labels. Deprecated in GitLab 17.1: Use `labelName`.
         *
         * @deprecated Use `labelName`. Deprecated in GitLab 17.1.
         */
        @Deprecated
        public MergeRequestsArgs labels() {
            return $_arg("labels");
        }

        /**
         * Array of label names. All resolved merge requests will have all of these labels. Deprecated in GitLab 17.1: Use `labelName`.
         *
         * @deprecated Use `labelName`. Deprecated in GitLab 17.1.
         */
        @Deprecated
        public MergeRequestsArgs labels(Consumer<CgArgBuilder> options) {
            return $_arg("labels", options);
        }

        /**
         * Merge requests merged after the date.
         */
        public MergeRequestsArgs mergedAfter() {
            return $_arg("mergedAfter");
        }

        /**
         * Merge requests merged after the date.
         */
        public MergeRequestsArgs mergedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("mergedAfter", options);
        }

        /**
         * Merge requests merged before the date.
         */
        public MergeRequestsArgs mergedBefore() {
            return $_arg("mergedBefore");
        }

        /**
         * Merge requests merged before the date.
         */
        public MergeRequestsArgs mergedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("mergedBefore", options);
        }

        /**
         * Title of the milestone. Incompatible with milestoneWildcardId.
         */
        public MergeRequestsArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Title of the milestone. Incompatible with milestoneWildcardId.
         */
        public MergeRequestsArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter issues by milestone ID wildcard. Incompatible with milestoneTitle.
         */
        public MergeRequestsArgs milestoneWildcardId() {
            return $_arg("milestoneWildcardId");
        }

        /**
         * Filter issues by milestone ID wildcard. Incompatible with milestoneTitle.
         */
        public MergeRequestsArgs milestoneWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneWildcardId", options);
        }

        /**
         * Reviewer state of the merge request.
         */
        public MergeRequestsArgs reviewState() {
            return $_arg("reviewState");
        }

        /**
         * Reviewer state of the merge request.
         */
        public MergeRequestsArgs reviewState(Consumer<CgArgBuilder> options) {
            return $_arg("reviewState", options);
        }

        /**
         * Reviewer states of the merge request.
         */
        public MergeRequestsArgs reviewStates() {
            return $_arg("reviewStates");
        }

        /**
         * Reviewer states of the merge request.
         */
        public MergeRequestsArgs reviewStates(Consumer<CgArgBuilder> options) {
            return $_arg("reviewStates", options);
        }

        /**
         * Sort merge requests by the criteria.
         */
        public MergeRequestsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort merge requests by the criteria.
         */
        public MergeRequestsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Merge requests the current user is subscribed to.
         */
        public MergeRequestsArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Merge requests the current user is subscribed to.
         */
        public MergeRequestsArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public MergeRequestsArgs not() {
            return $_arg("not");
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public MergeRequestsArgs not(Consumer<MergeRequestsResolverNegatedParamsCgBuilder> selection) {
            return $_arg("not", new MergeRequestsResolverNegatedParamsCgBuilder(), selection);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public MergeRequestsArgs not(Consumer<MergeRequestsResolverNegatedParamsCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new MergeRequestsResolverNegatedParamsCgBuilder(), selection, options);
        }

        /**
         * Usernames of possible approvers.
         */
        public MergeRequestsArgs approver() {
            return $_arg("approver");
        }

        /**
         * Usernames of possible approvers.
         */
        public MergeRequestsArgs approver(Consumer<CgArgBuilder> options) {
            return $_arg("approver", options);
        }

        /**
         * Username of the assignee.
         */
        public MergeRequestsArgs assigneeUsername() {
            return $_arg("assigneeUsername");
        }

        /**
         * Username of the assignee.
         */
        public MergeRequestsArgs assigneeUsername(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsername", options);
        }

        /**
         * Usernames of users assigned to the merge request.
         */
        public MergeRequestsArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the merge request.
         */
        public MergeRequestsArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Filter by assignee presence. Incompatible with assigneeUsernames and assigneeUsername.
         */
        public MergeRequestsArgs assigneeWildcardId() {
            return $_arg("assigneeWildcardId");
        }

        /**
         * Filter by assignee presence. Incompatible with assigneeUsernames and assigneeUsername.
         */
        public MergeRequestsArgs assigneeWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeWildcardId", options);
        }

        /**
         * Username of the author.
         */
        public MergeRequestsArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Username of the author.
         */
        public MergeRequestsArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Username of the reviewer.
         */
        public MergeRequestsArgs reviewerUsername() {
            return $_arg("reviewerUsername");
        }

        /**
         * Username of the reviewer.
         */
        public MergeRequestsArgs reviewerUsername(Consumer<CgArgBuilder> options) {
            return $_arg("reviewerUsername", options);
        }

        /**
         * Filter by reviewer presence. Incompatible with reviewerUsername.
         */
        public MergeRequestsArgs reviewerWildcardId() {
            return $_arg("reviewerWildcardId");
        }

        /**
         * Filter by reviewer presence. Incompatible with reviewerUsername.
         */
        public MergeRequestsArgs reviewerWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("reviewerWildcardId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeRequestsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeRequestsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeRequestsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeRequestsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeRequestsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeRequestsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeRequestsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeRequestsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>mergeTrains</code>. The required ones are always parameters of the method.
     */
    public static class MergeTrainsArgs extends CgFieldBuilder<MergeTrainsArgs> {

        public MergeTrainsArgs $_addAllArgs() {
            $_arg("status");
            $_arg("targetBranches");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter merge trains by a specific status.
         */
        public MergeTrainsArgs status() {
            return $_arg("status");
        }

        /**
         * Filter merge trains by a specific status.
         */
        public MergeTrainsArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Filter merge trains by a list of target branches.
         */
        public MergeTrainsArgs targetBranches() {
            return $_arg("targetBranches");
        }

        /**
         * Filter merge trains by a list of target branches.
         */
        public MergeTrainsArgs targetBranches(Consumer<CgArgBuilder> options) {
            return $_arg("targetBranches", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeTrainsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeTrainsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeTrainsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeTrainsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeTrainsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeTrainsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeTrainsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeTrainsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>milestones</code>. The required ones are always parameters of the method.
     */
    public static class MilestonesArgs extends CgFieldBuilder<MilestonesArgs> {

        public MilestonesArgs $_addAllArgs() {
            $_arg("timeframe");
            $_arg("ids");
            $_arg("state");
            $_arg("title");
            $_arg("searchTitle");
            $_arg("containingDate");
            $_arg("sort");
            $_arg("includeAncestors");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * List items overlapping the given timeframe.
         */
        public MilestonesArgs timeframe() {
            return $_arg("timeframe");
        }

        /**
         * List items overlapping the given timeframe.
         */
        public MilestonesArgs timeframe(Consumer<TimeframeCgBuilder> selection) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection);
        }

        /**
         * List items overlapping the given timeframe.
         */
        public MilestonesArgs timeframe(Consumer<TimeframeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection, options);
        }

        /**
         * Array of global milestone IDs, e.g., `"gid://gitlab/Milestone/1"`.
         */
        public MilestonesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Array of global milestone IDs, e.g., `"gid://gitlab/Milestone/1"`.
         */
        public MilestonesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filter milestones by state.
         */
        public MilestonesArgs state() {
            return $_arg("state");
        }

        /**
         * Filter milestones by state.
         */
        public MilestonesArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Title of the milestone.
         */
        public MilestonesArgs title() {
            return $_arg("title");
        }

        /**
         * Title of the milestone.
         */
        public MilestonesArgs title(Consumer<CgArgBuilder> options) {
            return $_arg("title", options);
        }

        /**
         * Search string for the title.
         */
        public MilestonesArgs searchTitle() {
            return $_arg("searchTitle");
        }

        /**
         * Search string for the title.
         */
        public MilestonesArgs searchTitle(Consumer<CgArgBuilder> options) {
            return $_arg("searchTitle", options);
        }

        /**
         * Date the milestone contains.
         */
        public MilestonesArgs containingDate() {
            return $_arg("containingDate");
        }

        /**
         * Date the milestone contains.
         */
        public MilestonesArgs containingDate(Consumer<CgArgBuilder> options) {
            return $_arg("containingDate", options);
        }

        /**
         * Sort milestones by the criteria.
         */
        public MilestonesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort milestones by the criteria.
         */
        public MilestonesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Also return milestones in the project's parent group and its ancestors.
         */
        public MilestonesArgs includeAncestors() {
            return $_arg("includeAncestors");
        }

        /**
         * Also return milestones in the project's parent group and its ancestors.
         */
        public MilestonesArgs includeAncestors(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestors", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MilestonesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MilestonesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MilestonesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MilestonesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MilestonesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MilestonesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MilestonesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MilestonesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>mlExperiments</code>. The required ones are always parameters of the method.
     */
    public static class MlExperimentsArgs extends CgFieldBuilder<MlExperimentsArgs> {

        public MlExperimentsArgs $_addAllArgs() {
            $_arg("name");
            $_arg("orderBy");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search for names that include the string.
         */
        public MlExperimentsArgs name() {
            return $_arg("name");
        }

        /**
         * Search for names that include the string.
         */
        public MlExperimentsArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Ordering column. Default is created_at.
         */
        public MlExperimentsArgs orderBy() {
            return $_arg("orderBy");
        }

        /**
         * Ordering column. Default is created_at.
         */
        public MlExperimentsArgs orderBy(Consumer<CgArgBuilder> options) {
            return $_arg("orderBy", options);
        }

        /**
         * Ordering direction. Default is desc.
         */
        public MlExperimentsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Ordering direction. Default is desc.
         */
        public MlExperimentsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MlExperimentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MlExperimentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MlExperimentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MlExperimentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MlExperimentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MlExperimentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MlExperimentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MlExperimentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>mlModels</code>. The required ones are always parameters of the method.
     */
    public static class MlModelsArgs extends CgFieldBuilder<MlModelsArgs> {

        public MlModelsArgs $_addAllArgs() {
            $_arg("name");
            $_arg("orderBy");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search for names that include the string.
         */
        public MlModelsArgs name() {
            return $_arg("name");
        }

        /**
         * Search for names that include the string.
         */
        public MlModelsArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Ordering column. Default is created_at.
         */
        public MlModelsArgs orderBy() {
            return $_arg("orderBy");
        }

        /**
         * Ordering column. Default is created_at.
         */
        public MlModelsArgs orderBy(Consumer<CgArgBuilder> options) {
            return $_arg("orderBy", options);
        }

        /**
         * Ordering column. Default is desc.
         */
        public MlModelsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Ordering column. Default is desc.
         */
        public MlModelsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MlModelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MlModelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MlModelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MlModelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MlModelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MlModelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MlModelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MlModelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>nestedEnvironments</code>. The required ones are always parameters of the method.
     */
    public static class NestedEnvironmentsArgs extends CgFieldBuilder<NestedEnvironmentsArgs> {

        public NestedEnvironmentsArgs $_addAllArgs() {
            $_arg("name");
            $_arg("search");
            $_arg("states");
            $_arg("type");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Name of the environment.
         */
        public NestedEnvironmentsArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the environment.
         */
        public NestedEnvironmentsArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Search query for environment name.
         */
        public NestedEnvironmentsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for environment name.
         */
        public NestedEnvironmentsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * States of environments that should be included in result.
         */
        public NestedEnvironmentsArgs states() {
            return $_arg("states");
        }

        /**
         * States of environments that should be included in result.
         */
        public NestedEnvironmentsArgs states(Consumer<CgArgBuilder> options) {
            return $_arg("states", options);
        }

        /**
         * Search query for environment type.
         */
        public NestedEnvironmentsArgs type() {
            return $_arg("type");
        }

        /**
         * Search query for environment type.
         */
        public NestedEnvironmentsArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NestedEnvironmentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NestedEnvironmentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NestedEnvironmentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NestedEnvironmentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NestedEnvironmentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NestedEnvironmentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NestedEnvironmentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NestedEnvironmentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>observabilityLogsLinks</code>. The required ones are always parameters of the method.
     */
    public static class ObservabilityLogsLinksArgs extends CgFieldBuilder<ObservabilityLogsLinksArgs> {

        public ObservabilityLogsLinksArgs $_addAllArgs() {
            $_arg("serviceName");
            $_arg("severityNumber");
            $_arg("timestamp");
            $_arg("traceIdentifier");
            $_arg("fingerprint");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Service name of the log.
         */
        public ObservabilityLogsLinksArgs serviceName() {
            return $_arg("serviceName");
        }

        /**
         * Service name of the log.
         */
        public ObservabilityLogsLinksArgs serviceName(Consumer<CgArgBuilder> options) {
            return $_arg("serviceName", options);
        }

        /**
         * Severity number of the log.
         */
        public ObservabilityLogsLinksArgs severityNumber() {
            return $_arg("severityNumber");
        }

        /**
         * Severity number of the log.
         */
        public ObservabilityLogsLinksArgs severityNumber(Consumer<CgArgBuilder> options) {
            return $_arg("severityNumber", options);
        }

        /**
         * Log timestamp of the log.
         */
        public ObservabilityLogsLinksArgs timestamp() {
            return $_arg("timestamp");
        }

        /**
         * Log timestamp of the log.
         */
        public ObservabilityLogsLinksArgs timestamp(Consumer<CgArgBuilder> options) {
            return $_arg("timestamp", options);
        }

        /**
         * Trace id of the log.
         */
        public ObservabilityLogsLinksArgs traceIdentifier() {
            return $_arg("traceIdentifier");
        }

        /**
         * Trace id of the log.
         */
        public ObservabilityLogsLinksArgs traceIdentifier(Consumer<CgArgBuilder> options) {
            return $_arg("traceIdentifier", options);
        }

        /**
         * Fingerprint of the log.
         */
        public ObservabilityLogsLinksArgs fingerprint() {
            return $_arg("fingerprint");
        }

        /**
         * Fingerprint of the log.
         */
        public ObservabilityLogsLinksArgs fingerprint(Consumer<CgArgBuilder> options) {
            return $_arg("fingerprint", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ObservabilityLogsLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ObservabilityLogsLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ObservabilityLogsLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ObservabilityLogsLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ObservabilityLogsLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ObservabilityLogsLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ObservabilityLogsLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ObservabilityLogsLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>observabilityMetricsLinks</code>. The required ones are always parameters of the method.
     */
    public static class ObservabilityMetricsLinksArgs extends CgFieldBuilder<ObservabilityMetricsLinksArgs> {

        public ObservabilityMetricsLinksArgs $_addAllArgs() {
            $_arg("name");
            $_arg("type");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Name of the metric.
         */
        public ObservabilityMetricsLinksArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the metric.
         */
        public ObservabilityMetricsLinksArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Type of the metric.
         */
        public ObservabilityMetricsLinksArgs type() {
            return $_arg("type");
        }

        /**
         * Type of the metric.
         */
        public ObservabilityMetricsLinksArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ObservabilityMetricsLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ObservabilityMetricsLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ObservabilityMetricsLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ObservabilityMetricsLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ObservabilityMetricsLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ObservabilityMetricsLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ObservabilityMetricsLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ObservabilityMetricsLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>observabilityTracesLinks</code>. The required ones are always parameters of the method.
     */
    public static class ObservabilityTracesLinksArgs extends CgFieldBuilder<ObservabilityTracesLinksArgs> {

        public ObservabilityTracesLinksArgs $_addAllArgs() {
            $_arg("traceIdentifier");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Identifier of the trace.
         */
        public ObservabilityTracesLinksArgs traceIdentifier() {
            return $_arg("traceIdentifier");
        }

        /**
         * Identifier of the trace.
         */
        public ObservabilityTracesLinksArgs traceIdentifier(Consumer<CgArgBuilder> options) {
            return $_arg("traceIdentifier", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ObservabilityTracesLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ObservabilityTracesLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ObservabilityTracesLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ObservabilityTracesLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ObservabilityTracesLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ObservabilityTracesLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ObservabilityTracesLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ObservabilityTracesLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>packages</code>. The required ones are always parameters of the method.
     */
    public static class PackagesArgs extends CgFieldBuilder<PackagesArgs> {

        public PackagesArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("packageName");
            $_arg("packageType");
            $_arg("packageVersion");
            $_arg("status");
            $_arg("includeVersionless");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Sort packages by the criteria.
         */
        public PackagesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort packages by the criteria.
         */
        public PackagesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Search a package by name.
         */
        public PackagesArgs packageName() {
            return $_arg("packageName");
        }

        /**
         * Search a package by name.
         */
        public PackagesArgs packageName(Consumer<CgArgBuilder> options) {
            return $_arg("packageName", options);
        }

        /**
         * Filter a package by type.
         */
        public PackagesArgs packageType() {
            return $_arg("packageType");
        }

        /**
         * Filter a package by type.
         */
        public PackagesArgs packageType(Consumer<CgArgBuilder> options) {
            return $_arg("packageType", options);
        }

        /**
         * Filter a package by version. If used in combination with `include_versionless`,<br>
         *           then no versionless packages are returned.
         */
        public PackagesArgs packageVersion() {
            return $_arg("packageVersion");
        }

        /**
         * Filter a package by version. If used in combination with `include_versionless`,<br>
         *           then no versionless packages are returned.
         */
        public PackagesArgs packageVersion(Consumer<CgArgBuilder> options) {
            return $_arg("packageVersion", options);
        }

        /**
         * Filter a package by status.
         */
        public PackagesArgs status() {
            return $_arg("status");
        }

        /**
         * Filter a package by status.
         */
        public PackagesArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Include versionless packages.
         */
        public PackagesArgs includeVersionless() {
            return $_arg("includeVersionless");
        }

        /**
         * Include versionless packages.
         */
        public PackagesArgs includeVersionless(Consumer<CgArgBuilder> options) {
            return $_arg("includeVersionless", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackagesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackagesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackagesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackagesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>packagesProtectionRules</code>. The required ones are always parameters of the method.
     */
    public static class PackagesProtectionRulesArgs extends CgFieldBuilder<PackagesProtectionRulesArgs> {

        public PackagesProtectionRulesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackagesProtectionRulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackagesProtectionRulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackagesProtectionRulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackagesProtectionRulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackagesProtectionRulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackagesProtectionRulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackagesProtectionRulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackagesProtectionRulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pagesDeployments</code>. The required ones are always parameters of the method.
     */
    public static class PagesDeploymentsArgs extends CgFieldBuilder<PagesDeploymentsArgs> {

        public PagesDeploymentsArgs $_addAllArgs() {
            $_arg("active");
            $_arg("sort");
            $_arg("versioned");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter by active or inactive state.
         */
        public PagesDeploymentsArgs active() {
            return $_arg("active");
        }

        /**
         * Filter by active or inactive state.
         */
        public PagesDeploymentsArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Sort results.
         */
        public PagesDeploymentsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort results.
         */
        public PagesDeploymentsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter deployments that are<br>
         * versioned or unversioned.
         */
        public PagesDeploymentsArgs versioned() {
            return $_arg("versioned");
        }

        /**
         * Filter deployments that are<br>
         * versioned or unversioned.
         */
        public PagesDeploymentsArgs versioned(Consumer<CgArgBuilder> options) {
            return $_arg("versioned", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PagesDeploymentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PagesDeploymentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PagesDeploymentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PagesDeploymentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PagesDeploymentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PagesDeploymentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PagesDeploymentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PagesDeploymentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pathLocks</code>. The required ones are always parameters of the method.
     */
    public static class PathLocksArgs extends CgFieldBuilder<PathLocksArgs> {

        public PathLocksArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PathLocksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PathLocksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PathLocksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PathLocksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PathLocksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PathLocksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PathLocksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PathLocksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pendingMemberApprovals</code>. The required ones are always parameters of the method.
     */
    public static class PendingMemberApprovalsArgs extends CgFieldBuilder<PendingMemberApprovalsArgs> {

        public PendingMemberApprovalsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PendingMemberApprovalsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PendingMemberApprovalsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PendingMemberApprovalsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PendingMemberApprovalsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PendingMemberApprovalsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PendingMemberApprovalsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PendingMemberApprovalsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PendingMemberApprovalsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pipeline</code>. The required ones are always parameters of the method.
     */
    public static class PipelineArgs extends CgFieldBuilder<PipelineArgs> {

        public PipelineArgs $_addAllArgs() {
            $_arg("id");
            $_arg("iid");
            $_arg("sha");
            return this;
        }

        /**
         * Global ID of the Pipeline. For example, "gid://gitlab/Ci::Pipeline/314".
         */
        public PipelineArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the Pipeline. For example, "gid://gitlab/Ci::Pipeline/314".
         */
        public PipelineArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * IID of the Pipeline. For example, "1".
         */
        public PipelineArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the Pipeline. For example, "1".
         */
        public PipelineArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * SHA of the Pipeline. For example, "dyd0f15ay83993f5ab66k927w28673882x99100b".
         */
        public PipelineArgs sha() {
            return $_arg("sha");
        }

        /**
         * SHA of the Pipeline. For example, "dyd0f15ay83993f5ab66k927w28673882x99100b".
         */
        public PipelineArgs sha(Consumer<CgArgBuilder> options) {
            return $_arg("sha", options);
        }
    }

    /**
     * Arguments of <code>pipelineAnalytics</code>. The required ones are always parameters of the method.
     */
    public static class PipelineAnalyticsArgs extends CgFieldBuilder<PipelineAnalyticsArgs> {

        public PipelineAnalyticsArgs $_addAllArgs() {
            $_arg("source");
            $_arg("ref");
            $_arg("fromTime");
            $_arg("toTime");
            $_arg("subgroupFullPaths");
            return this;
        }

        /**
         * Source of the pipeline.
         */
        public PipelineAnalyticsArgs source() {
            return $_arg("source");
        }

        /**
         * Source of the pipeline.
         */
        public PipelineAnalyticsArgs source(Consumer<CgArgBuilder> options) {
            return $_arg("source", options);
        }

        /**
         * Branch that triggered the pipeline.
         */
        public PipelineAnalyticsArgs ref() {
            return $_arg("ref");
        }

        /**
         * Branch that triggered the pipeline.
         */
        public PipelineAnalyticsArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Start of the requested time (in UTC). Defaults to the pipelines started in the past week.
         */
        public PipelineAnalyticsArgs fromTime() {
            return $_arg("fromTime");
        }

        /**
         * Start of the requested time (in UTC). Defaults to the pipelines started in the past week.
         */
        public PipelineAnalyticsArgs fromTime(Consumer<CgArgBuilder> options) {
            return $_arg("fromTime", options);
        }

        /**
         * End of the requested time (in UTC). Defaults to the pipelines started before the current date.
         */
        public PipelineAnalyticsArgs toTime() {
            return $_arg("toTime");
        }

        /**
         * End of the requested time (in UTC). Defaults to the pipelines started before the current date.
         */
        public PipelineAnalyticsArgs toTime(Consumer<CgArgBuilder> options) {
            return $_arg("toTime", options);
        }

        /**
         * Full paths of subgroups to filter by. Only applies when querying pipeline analytics for a group (maximum is 10). Introduced in GitLab 18.11: Status: Experiment.
         */
        public PipelineAnalyticsArgs subgroupFullPaths() {
            return $_arg("subgroupFullPaths");
        }

        /**
         * Full paths of subgroups to filter by. Only applies when querying pipeline analytics for a group (maximum is 10). Introduced in GitLab 18.11: Status: Experiment.
         */
        public PipelineAnalyticsArgs subgroupFullPaths(Consumer<CgArgBuilder> options) {
            return $_arg("subgroupFullPaths", options);
        }
    }

    /**
     * Arguments of <code>pipelineCounts</code>. The required ones are always parameters of the method.
     */
    public static class PipelineCountsArgs extends CgFieldBuilder<PipelineCountsArgs> {

        public PipelineCountsArgs $_addAllArgs() {
            $_arg("ref");
            $_arg("sha");
            $_arg("source");
            return this;
        }

        /**
         * Filter pipelines by the ref they are run for.
         */
        public PipelineCountsArgs ref() {
            return $_arg("ref");
        }

        /**
         * Filter pipelines by the ref they are run for.
         */
        public PipelineCountsArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Filter pipelines by the SHA of the commit they are run for.
         */
        public PipelineCountsArgs sha() {
            return $_arg("sha");
        }

        /**
         * Filter pipelines by the SHA of the commit they are run for.
         */
        public PipelineCountsArgs sha(Consumer<CgArgBuilder> options) {
            return $_arg("sha", options);
        }

        /**
         * Filter pipelines by their source.
         */
        public PipelineCountsArgs source() {
            return $_arg("source");
        }

        /**
         * Filter pipelines by their source.
         */
        public PipelineCountsArgs source(Consumer<CgArgBuilder> options) {
            return $_arg("source", options);
        }
    }

    /**
     * Arguments of <code>pipelineExecutionPolicies</code>. The required ones are always parameters of the method.
     */
    public static class PipelineExecutionPoliciesArgs extends CgFieldBuilder<PipelineExecutionPoliciesArgs> {

        public PipelineExecutionPoliciesArgs $_addAllArgs() {
            $_arg("relationship");
            $_arg("includeUnscoped");
            $_arg("deduplicatePolicies");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter policies by the given policy relationship. Default is DIRECT.
         */
        public PipelineExecutionPoliciesArgs relationship() {
            return $_arg("relationship");
        }

        /**
         * Filter policies by the given policy relationship. Default is DIRECT.
         */
        public PipelineExecutionPoliciesArgs relationship(Consumer<CgArgBuilder> options) {
            return $_arg("relationship", options);
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public PipelineExecutionPoliciesArgs includeUnscoped() {
            return $_arg("includeUnscoped");
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public PipelineExecutionPoliciesArgs includeUnscoped(Consumer<CgArgBuilder> options) {
            return $_arg("includeUnscoped", options);
        }

        /**
         * Remove duplicate policies when the same policy is applied via multiple routes.
         */
        public PipelineExecutionPoliciesArgs deduplicatePolicies() {
            return $_arg("deduplicatePolicies");
        }

        /**
         * Remove duplicate policies when the same policy is applied via multiple routes.
         */
        public PipelineExecutionPoliciesArgs deduplicatePolicies(Consumer<CgArgBuilder> options) {
            return $_arg("deduplicatePolicies", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineExecutionPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineExecutionPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineExecutionPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineExecutionPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineExecutionPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineExecutionPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineExecutionPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineExecutionPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pipelineExecutionSchedulePolicies</code>. The required ones are always parameters of the method.
     */
    public static class PipelineExecutionSchedulePoliciesArgs extends CgFieldBuilder<PipelineExecutionSchedulePoliciesArgs> {

        public PipelineExecutionSchedulePoliciesArgs $_addAllArgs() {
            $_arg("relationship");
            $_arg("includeUnscoped");
            $_arg("deduplicatePolicies");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter policies by the given policy relationship. Default is DIRECT.
         */
        public PipelineExecutionSchedulePoliciesArgs relationship() {
            return $_arg("relationship");
        }

        /**
         * Filter policies by the given policy relationship. Default is DIRECT.
         */
        public PipelineExecutionSchedulePoliciesArgs relationship(Consumer<CgArgBuilder> options) {
            return $_arg("relationship", options);
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public PipelineExecutionSchedulePoliciesArgs includeUnscoped() {
            return $_arg("includeUnscoped");
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public PipelineExecutionSchedulePoliciesArgs includeUnscoped(Consumer<CgArgBuilder> options) {
            return $_arg("includeUnscoped", options);
        }

        /**
         * Remove duplicate policies when the same policy is applied via multiple routes.
         */
        public PipelineExecutionSchedulePoliciesArgs deduplicatePolicies() {
            return $_arg("deduplicatePolicies");
        }

        /**
         * Remove duplicate policies when the same policy is applied via multiple routes.
         */
        public PipelineExecutionSchedulePoliciesArgs deduplicatePolicies(Consumer<CgArgBuilder> options) {
            return $_arg("deduplicatePolicies", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineExecutionSchedulePoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineExecutionSchedulePoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineExecutionSchedulePoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineExecutionSchedulePoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineExecutionSchedulePoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineExecutionSchedulePoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineExecutionSchedulePoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineExecutionSchedulePoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pipelineSchedules</code>. The required ones are always parameters of the method.
     */
    public static class PipelineSchedulesArgs extends CgFieldBuilder<PipelineSchedulesArgs> {

        public PipelineSchedulesArgs $_addAllArgs() {
            $_arg("status");
            $_arg("ids");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter pipeline schedules by active status.
         */
        public PipelineSchedulesArgs status() {
            return $_arg("status");
        }

        /**
         * Filter pipeline schedules by active status.
         */
        public PipelineSchedulesArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Filter pipeline schedules by IDs.
         */
        public PipelineSchedulesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter pipeline schedules by IDs.
         */
        public PipelineSchedulesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * List pipeline schedules by sort order. Default is `id_desc`.
         */
        public PipelineSchedulesArgs sort() {
            return $_arg("sort");
        }

        /**
         * List pipeline schedules by sort order. Default is `id_desc`.
         */
        public PipelineSchedulesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineSchedulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineSchedulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineSchedulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineSchedulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineSchedulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineSchedulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineSchedulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineSchedulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pipelineTriggers</code>. The required ones are always parameters of the method.
     */
    public static class PipelineTriggersArgs extends CgFieldBuilder<PipelineTriggersArgs> {

        public PipelineTriggersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineTriggersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineTriggersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineTriggersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineTriggersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineTriggersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineTriggersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineTriggersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineTriggersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pipelines</code>. The required ones are always parameters of the method.
     */
    public static class PipelinesArgs extends CgFieldBuilder<PipelinesArgs> {

        public PipelinesArgs $_addAllArgs() {
            $_arg("status");
            $_arg("scope");
            $_arg("ref");
            $_arg("refType");
            $_arg("sha");
            $_arg("source");
            $_arg("ids");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("username");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter pipelines by their status.
         */
        public PipelinesArgs status() {
            return $_arg("status");
        }

        /**
         * Filter pipelines by their status.
         */
        public PipelinesArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Filter pipelines by scope.
         */
        public PipelinesArgs scope() {
            return $_arg("scope");
        }

        /**
         * Filter pipelines by scope.
         */
        public PipelinesArgs scope(Consumer<CgArgBuilder> options) {
            return $_arg("scope", options);
        }

        /**
         * Filter pipelines by the ref they are run for.
         */
        public PipelinesArgs ref() {
            return $_arg("ref");
        }

        /**
         * Filter pipelines by the ref they are run for.
         */
        public PipelinesArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Type of ref.
         */
        public PipelinesArgs refType() {
            return $_arg("refType");
        }

        /**
         * Type of ref.
         */
        public PipelinesArgs refType(Consumer<CgArgBuilder> options) {
            return $_arg("refType", options);
        }

        /**
         * Filter pipelines by the sha of the commit they are run for.
         */
        public PipelinesArgs sha() {
            return $_arg("sha");
        }

        /**
         * Filter pipelines by the sha of the commit they are run for.
         */
        public PipelinesArgs sha(Consumer<CgArgBuilder> options) {
            return $_arg("sha", options);
        }

        /**
         * Filter pipelines by their source.
         */
        public PipelinesArgs source() {
            return $_arg("source");
        }

        /**
         * Filter pipelines by their source.
         */
        public PipelinesArgs source(Consumer<CgArgBuilder> options) {
            return $_arg("source", options);
        }

        /**
         * Filter pipelines by their Global IDs. Maximum 20 IDs per request.
         */
        public PipelinesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter pipelines by their Global IDs. Maximum 20 IDs per request.
         */
        public PipelinesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Pipelines updated after the date.
         */
        public PipelinesArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Pipelines updated after the date.
         */
        public PipelinesArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Pipelines updated before the date.
         */
        public PipelinesArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Pipelines updated before the date.
         */
        public PipelinesArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Filter pipelines by the user that triggered the pipeline.
         */
        public PipelinesArgs username() {
            return $_arg("username");
        }

        /**
         * Filter pipelines by the user that triggered the pipeline.
         */
        public PipelinesArgs username(Consumer<CgArgBuilder> options) {
            return $_arg("username", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelinesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelinesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelinesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelinesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelinesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelinesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelinesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelinesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projectMembers</code>. The required ones are always parameters of the method.
     */
    public static class ProjectMembersArgs extends CgFieldBuilder<ProjectMembersArgs> {

        public ProjectMembersArgs $_addAllArgs() {
            $_arg("search");
            $_arg("sort");
            $_arg("relations");
            $_arg("accessLevels");
            $_arg("ids");
            $_arg("userTypes");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query.
         */
        public ProjectMembersArgs search() {
            return $_arg("search");
        }

        /**
         * Search query.
         */
        public ProjectMembersArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * sort query.
         */
        public ProjectMembersArgs sort() {
            return $_arg("sort");
        }

        /**
         * sort query.
         */
        public ProjectMembersArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter members by the given member relations.
         */
        public ProjectMembersArgs relations() {
            return $_arg("relations");
        }

        /**
         * Filter members by the given member relations.
         */
        public ProjectMembersArgs relations(Consumer<CgArgBuilder> options) {
            return $_arg("relations", options);
        }

        /**
         * Filter members by the given access levels.
         */
        public ProjectMembersArgs accessLevels() {
            return $_arg("accessLevels");
        }

        /**
         * Filter members by the given access levels.
         */
        public ProjectMembersArgs accessLevels(Consumer<CgArgBuilder> options) {
            return $_arg("accessLevels", options);
        }

        /**
         * List of project members IDs.
         */
        public ProjectMembersArgs ids() {
            return $_arg("ids");
        }

        /**
         * List of project members IDs.
         */
        public ProjectMembersArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filter by user type. Introduced in GitLab 18.3: Status: Experiment.
         */
        public ProjectMembersArgs userTypes() {
            return $_arg("userTypes");
        }

        /**
         * Filter by user type. Introduced in GitLab 18.3: Status: Experiment.
         */
        public ProjectMembersArgs userTypes(Consumer<CgArgBuilder> options) {
            return $_arg("userTypes", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectMembersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectMembersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectMembersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectMembersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectMembersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectMembersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectMembersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectMembersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>recentIssueBoards</code>. The required ones are always parameters of the method.
     */
    public static class RecentIssueBoardsArgs extends CgFieldBuilder<RecentIssueBoardsArgs> {

        public RecentIssueBoardsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RecentIssueBoardsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RecentIssueBoardsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RecentIssueBoardsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RecentIssueBoardsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RecentIssueBoardsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RecentIssueBoardsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RecentIssueBoardsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RecentIssueBoardsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>release</code>. The required ones are always parameters of the method.
     */
    public static class ReleaseArgs extends CgFieldBuilder<ReleaseArgs> {

        public ReleaseArgs $_addAllArgs() {
            $_arg("tagName");
            return this;
        }

        /**
         * Name of the tag associated to the release.
         */
        public ReleaseArgs tagName() {
            return $_arg("tagName");
        }

        /**
         * Name of the tag associated to the release.
         */
        public ReleaseArgs tagName(Consumer<CgArgBuilder> options) {
            return $_arg("tagName", options);
        }
    }

    /**
     * Arguments of <code>releases</code>. The required ones are always parameters of the method.
     */
    public static class ReleasesArgs extends CgFieldBuilder<ReleasesArgs> {

        public ReleasesArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Sort releases by given criteria.
         */
        public ReleasesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort releases by given criteria.
         */
        public ReleasesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ReleasesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ReleasesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ReleasesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ReleasesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ReleasesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ReleasesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ReleasesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ReleasesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>requirement</code>. The required ones are always parameters of the method.
     */
    public static class RequirementArgs extends CgFieldBuilder<RequirementArgs> {

        public RequirementArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("state");
            $_arg("search");
            $_arg("authorUsername");
            $_arg("iid");
            $_arg("iids");
            $_arg("workItemIid");
            $_arg("workItemIids");
            $_arg("lastTestReportState");
            return this;
        }

        /**
         * List requirements by sort order.
         */
        public RequirementArgs sort() {
            return $_arg("sort");
        }

        /**
         * List requirements by sort order.
         */
        public RequirementArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter requirements by state.
         */
        public RequirementArgs state() {
            return $_arg("state");
        }

        /**
         * Filter requirements by state.
         */
        public RequirementArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Search query for requirement title.
         */
        public RequirementArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for requirement title.
         */
        public RequirementArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Filter requirements by author username.
         */
        public RequirementArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Filter requirements by author username.
         */
        public RequirementArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * IID of the requirement, for example, "1". Deprecated in GitLab 15.8: Use work_item_iid instead.
         *
         * @deprecated Use work_item_iid instead. Deprecated in GitLab 15.8.
         */
        @Deprecated
        public RequirementArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the requirement, for example, "1". Deprecated in GitLab 15.8: Use work_item_iid instead.
         *
         * @deprecated Use work_item_iid instead. Deprecated in GitLab 15.8.
         */
        @Deprecated
        public RequirementArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * List of IIDs of requirements, for example, `[1, 2]`. Deprecated in GitLab 15.8: Use work_item_iids instead.
         *
         * @deprecated Use work_item_iids instead. Deprecated in GitLab 15.8.
         */
        @Deprecated
        public RequirementArgs iids() {
            return $_arg("iids");
        }

        /**
         * List of IIDs of requirements, for example, `[1, 2]`. Deprecated in GitLab 15.8: Use work_item_iids instead.
         *
         * @deprecated Use work_item_iids instead. Deprecated in GitLab 15.8.
         */
        @Deprecated
        public RequirementArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * IID of the requirement work item, for example, "1".
         */
        public RequirementArgs workItemIid() {
            return $_arg("workItemIid");
        }

        /**
         * IID of the requirement work item, for example, "1".
         */
        public RequirementArgs workItemIid(Consumer<CgArgBuilder> options) {
            return $_arg("workItemIid", options);
        }

        /**
         * List of IIDs of requirement work items, for example, `[1, 2]`.
         */
        public RequirementArgs workItemIids() {
            return $_arg("workItemIids");
        }

        /**
         * List of IIDs of requirement work items, for example, `[1, 2]`.
         */
        public RequirementArgs workItemIids(Consumer<CgArgBuilder> options) {
            return $_arg("workItemIids", options);
        }

        /**
         * State of latest requirement test report.
         */
        public RequirementArgs lastTestReportState() {
            return $_arg("lastTestReportState");
        }

        /**
         * State of latest requirement test report.
         */
        public RequirementArgs lastTestReportState(Consumer<CgArgBuilder> options) {
            return $_arg("lastTestReportState", options);
        }
    }

    /**
     * Arguments of <code>requirements</code>. The required ones are always parameters of the method.
     */
    public static class RequirementsArgs extends CgFieldBuilder<RequirementsArgs> {

        public RequirementsArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("state");
            $_arg("search");
            $_arg("authorUsername");
            $_arg("iid");
            $_arg("iids");
            $_arg("workItemIid");
            $_arg("workItemIids");
            $_arg("lastTestReportState");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * List requirements by sort order.
         */
        public RequirementsArgs sort() {
            return $_arg("sort");
        }

        /**
         * List requirements by sort order.
         */
        public RequirementsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter requirements by state.
         */
        public RequirementsArgs state() {
            return $_arg("state");
        }

        /**
         * Filter requirements by state.
         */
        public RequirementsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Search query for requirement title.
         */
        public RequirementsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for requirement title.
         */
        public RequirementsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Filter requirements by author username.
         */
        public RequirementsArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Filter requirements by author username.
         */
        public RequirementsArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * IID of the requirement, for example, "1". Deprecated in GitLab 15.8: Use work_item_iid instead.
         *
         * @deprecated Use work_item_iid instead. Deprecated in GitLab 15.8.
         */
        @Deprecated
        public RequirementsArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the requirement, for example, "1". Deprecated in GitLab 15.8: Use work_item_iid instead.
         *
         * @deprecated Use work_item_iid instead. Deprecated in GitLab 15.8.
         */
        @Deprecated
        public RequirementsArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * List of IIDs of requirements, for example, `[1, 2]`. Deprecated in GitLab 15.8: Use work_item_iids instead.
         *
         * @deprecated Use work_item_iids instead. Deprecated in GitLab 15.8.
         */
        @Deprecated
        public RequirementsArgs iids() {
            return $_arg("iids");
        }

        /**
         * List of IIDs of requirements, for example, `[1, 2]`. Deprecated in GitLab 15.8: Use work_item_iids instead.
         *
         * @deprecated Use work_item_iids instead. Deprecated in GitLab 15.8.
         */
        @Deprecated
        public RequirementsArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * IID of the requirement work item, for example, "1".
         */
        public RequirementsArgs workItemIid() {
            return $_arg("workItemIid");
        }

        /**
         * IID of the requirement work item, for example, "1".
         */
        public RequirementsArgs workItemIid(Consumer<CgArgBuilder> options) {
            return $_arg("workItemIid", options);
        }

        /**
         * List of IIDs of requirement work items, for example, `[1, 2]`.
         */
        public RequirementsArgs workItemIids() {
            return $_arg("workItemIids");
        }

        /**
         * List of IIDs of requirement work items, for example, `[1, 2]`.
         */
        public RequirementsArgs workItemIids(Consumer<CgArgBuilder> options) {
            return $_arg("workItemIids", options);
        }

        /**
         * State of latest requirement test report.
         */
        public RequirementsArgs lastTestReportState() {
            return $_arg("lastTestReportState");
        }

        /**
         * State of latest requirement test report.
         */
        public RequirementsArgs lastTestReportState(Consumer<CgArgBuilder> options) {
            return $_arg("lastTestReportState", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RequirementsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RequirementsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RequirementsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RequirementsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RequirementsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RequirementsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RequirementsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RequirementsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>runnerCloudProvisioning</code>. The required ones are always parameters of the method.
     */
    public static class RunnerCloudProvisioningArgs extends CgFieldBuilder<RunnerCloudProvisioningArgs> {

        public RunnerCloudProvisioningArgs $_addAllArgs() {
            $_arg("provider");
            $_arg("cloudProjectId");
            return this;
        }

        /**
         * Identifier of the cloud provider.
         */
        public RunnerCloudProvisioningArgs provider() {
            return $_arg("provider");
        }

        /**
         * Identifier of the cloud provider.
         */
        public RunnerCloudProvisioningArgs provider(Consumer<CgArgBuilder> options) {
            return $_arg("provider", options);
        }

        /**
         * Identifier of the cloud project.
         */
        public RunnerCloudProvisioningArgs cloudProjectId() {
            return $_arg("cloudProjectId");
        }

        /**
         * Identifier of the cloud project.
         */
        public RunnerCloudProvisioningArgs cloudProjectId(Consumer<CgArgBuilder> options) {
            return $_arg("cloudProjectId", options);
        }
    }

    /**
     * Arguments of <code>runners</code>. The required ones are always parameters of the method.
     */
    public static class RunnersArgs extends CgFieldBuilder<RunnersArgs> {

        public RunnersArgs $_addAllArgs() {
            $_arg("active");
            $_arg("paused");
            $_arg("status");
            $_arg("type");
            $_arg("tagList");
            $_arg("search");
            $_arg("sort");
            $_arg("upgradeStatus");
            $_arg("creatorId");
            $_arg("creatorUsername");
            $_arg("versionPrefix");
            $_arg("ownerFullPath");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter runners by `active` (true) or `paused` (false) status. Deprecated in GitLab 14.8: Renamed.
         *
         * @deprecated Renamed. Use `paused` instead. Deprecated in GitLab 14.8.
         */
        @Deprecated
        public RunnersArgs active() {
            return $_arg("active");
        }

        /**
         * Filter runners by `active` (true) or `paused` (false) status. Deprecated in GitLab 14.8: Renamed.
         *
         * @deprecated Renamed. Use `paused` instead. Deprecated in GitLab 14.8.
         */
        @Deprecated
        public RunnersArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Filter runners by `paused` (true) or `active` (false) status.
         */
        public RunnersArgs paused() {
            return $_arg("paused");
        }

        /**
         * Filter runners by `paused` (true) or `active` (false) status.
         */
        public RunnersArgs paused(Consumer<CgArgBuilder> options) {
            return $_arg("paused", options);
        }

        /**
         * Filter runners by status.
         */
        public RunnersArgs status() {
            return $_arg("status");
        }

        /**
         * Filter runners by status.
         */
        public RunnersArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Filter runners by type.
         */
        public RunnersArgs type() {
            return $_arg("type");
        }

        /**
         * Filter runners by type.
         */
        public RunnersArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Filter by tags associated with the runner (comma-separated or array).
         */
        public RunnersArgs tagList() {
            return $_arg("tagList");
        }

        /**
         * Filter by tags associated with the runner (comma-separated or array).
         */
        public RunnersArgs tagList(Consumer<CgArgBuilder> options) {
            return $_arg("tagList", options);
        }

        /**
         * Filter by full token or partial text in description field.
         */
        public RunnersArgs search() {
            return $_arg("search");
        }

        /**
         * Filter by full token or partial text in description field.
         */
        public RunnersArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort order of results.
         */
        public RunnersArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order of results.
         */
        public RunnersArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter by upgrade status.
         */
        public RunnersArgs upgradeStatus() {
            return $_arg("upgradeStatus");
        }

        /**
         * Filter by upgrade status.
         */
        public RunnersArgs upgradeStatus(Consumer<CgArgBuilder> options) {
            return $_arg("upgradeStatus", options);
        }

        /**
         * Filter runners by creator ID.
         */
        public RunnersArgs creatorId() {
            return $_arg("creatorId");
        }

        /**
         * Filter runners by creator ID.
         */
        public RunnersArgs creatorId(Consumer<CgArgBuilder> options) {
            return $_arg("creatorId", options);
        }

        /**
         * Filter runners by creator username.
         */
        public RunnersArgs creatorUsername() {
            return $_arg("creatorUsername");
        }

        /**
         * Filter runners by creator username.
         */
        public RunnersArgs creatorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("creatorUsername", options);
        }

        /**
         * Filter runners by version. Runners that contain runner managers with the version at the start of the search term are returned. For example, the search term '14.' returns runner managers with versions '14.11.1' and '14.2.3'.
         */
        public RunnersArgs versionPrefix() {
            return $_arg("versionPrefix");
        }

        /**
         * Filter runners by version. Runners that contain runner managers with the version at the start of the search term are returned. For example, the search term '14.' returns runner managers with versions '14.11.1' and '14.2.3'.
         */
        public RunnersArgs versionPrefix(Consumer<CgArgBuilder> options) {
            return $_arg("versionPrefix", options);
        }

        /**
         * Filter runners by owning project or group. Introduced in GitLab 17.8: Status: Experiment.
         */
        public RunnersArgs ownerFullPath() {
            return $_arg("ownerFullPath");
        }

        /**
         * Filter runners by owning project or group. Introduced in GitLab 17.8: Status: Experiment.
         */
        public RunnersArgs ownerFullPath(Consumer<CgArgBuilder> options) {
            return $_arg("ownerFullPath", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RunnersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RunnersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RunnersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RunnersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RunnersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RunnersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RunnersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RunnersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>savedReplies</code>. The required ones are always parameters of the method.
     */
    public static class SavedRepliesArgs extends CgFieldBuilder<SavedRepliesArgs> {

        public SavedRepliesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SavedRepliesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SavedRepliesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SavedRepliesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SavedRepliesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SavedRepliesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SavedRepliesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SavedRepliesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SavedRepliesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>savedReply</code>. The required ones are always parameters of the method.
     */
    public static class SavedReplyArgs extends CgFieldBuilder<SavedReplyArgs> {

        public SavedReplyArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of a saved reply.
         */
        public SavedReplyArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of a saved reply.
         */
        public SavedReplyArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>scanExecutionPolicies</code>. The required ones are always parameters of the method.
     */
    public static class ScanExecutionPoliciesArgs extends CgFieldBuilder<ScanExecutionPoliciesArgs> {

        public ScanExecutionPoliciesArgs $_addAllArgs() {
            $_arg("actionScanTypes");
            $_arg("relationship");
            $_arg("includeUnscoped");
            $_arg("deduplicatePolicies");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters policies by the action scan type. Only these scan types are supported: `dast`, `secret_detection`, `cluster_image_scanning`, `container_scanning`, `sast`, `sast_iac`, `dependency_scanning`.
         */
        public ScanExecutionPoliciesArgs actionScanTypes() {
            return $_arg("actionScanTypes");
        }

        /**
         * Filters policies by the action scan type. Only these scan types are supported: `dast`, `secret_detection`, `cluster_image_scanning`, `container_scanning`, `sast`, `sast_iac`, `dependency_scanning`.
         */
        public ScanExecutionPoliciesArgs actionScanTypes(Consumer<CgArgBuilder> options) {
            return $_arg("actionScanTypes", options);
        }

        /**
         * Filter policies by the given policy relationship. Default is DIRECT.
         */
        public ScanExecutionPoliciesArgs relationship() {
            return $_arg("relationship");
        }

        /**
         * Filter policies by the given policy relationship. Default is DIRECT.
         */
        public ScanExecutionPoliciesArgs relationship(Consumer<CgArgBuilder> options) {
            return $_arg("relationship", options);
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public ScanExecutionPoliciesArgs includeUnscoped() {
            return $_arg("includeUnscoped");
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public ScanExecutionPoliciesArgs includeUnscoped(Consumer<CgArgBuilder> options) {
            return $_arg("includeUnscoped", options);
        }

        /**
         * Remove duplicate policies when the same policy is applied via multiple routes.
         */
        public ScanExecutionPoliciesArgs deduplicatePolicies() {
            return $_arg("deduplicatePolicies");
        }

        /**
         * Remove duplicate policies when the same policy is applied via multiple routes.
         */
        public ScanExecutionPoliciesArgs deduplicatePolicies(Consumer<CgArgBuilder> options) {
            return $_arg("deduplicatePolicies", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ScanExecutionPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ScanExecutionPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ScanExecutionPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ScanExecutionPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ScanExecutionPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ScanExecutionPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ScanExecutionPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ScanExecutionPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>scanResultPolicies</code>. The required ones are always parameters of the method.
     */
    public static class ScanResultPoliciesArgs extends CgFieldBuilder<ScanResultPoliciesArgs> {

        public ScanResultPoliciesArgs $_addAllArgs() {
            $_arg("relationship");
            $_arg("includeUnscoped");
            $_arg("deduplicatePolicies");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter policies by the given policy relationship. Default is DIRECT.
         */
        public ScanResultPoliciesArgs relationship() {
            return $_arg("relationship");
        }

        /**
         * Filter policies by the given policy relationship. Default is DIRECT.
         */
        public ScanResultPoliciesArgs relationship(Consumer<CgArgBuilder> options) {
            return $_arg("relationship", options);
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public ScanResultPoliciesArgs includeUnscoped() {
            return $_arg("includeUnscoped");
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public ScanResultPoliciesArgs includeUnscoped(Consumer<CgArgBuilder> options) {
            return $_arg("includeUnscoped", options);
        }

        /**
         * Remove duplicate policies when the same policy is applied via multiple routes.
         */
        public ScanResultPoliciesArgs deduplicatePolicies() {
            return $_arg("deduplicatePolicies");
        }

        /**
         * Remove duplicate policies when the same policy is applied via multiple routes.
         */
        public ScanResultPoliciesArgs deduplicatePolicies(Consumer<CgArgBuilder> options) {
            return $_arg("deduplicatePolicies", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ScanResultPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ScanResultPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ScanResultPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ScanResultPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ScanResultPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ScanResultPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ScanResultPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ScanResultPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityAttributes</code>. The required ones are always parameters of the method.
     */
    public static class SecurityAttributesArgs extends CgFieldBuilder<SecurityAttributesArgs> {

        public SecurityAttributesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityAttributesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityAttributesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityAttributesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityAttributesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityAttributesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityAttributesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityAttributesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityAttributesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityExclusion</code>. The required ones are always parameters of the method.
     */
    public static class SecurityExclusionArgs extends CgFieldBuilder<SecurityExclusionArgs> {

        public SecurityExclusionArgs $_addAllArgs() {
            $_arg("scanner");
            $_arg("type");
            $_arg("active");
            $_arg("id");
            return this;
        }

        /**
         * Filter entries by scanner.
         */
        public SecurityExclusionArgs scanner() {
            return $_arg("scanner");
        }

        /**
         * Filter entries by scanner.
         */
        public SecurityExclusionArgs scanner(Consumer<CgArgBuilder> options) {
            return $_arg("scanner", options);
        }

        /**
         * Filter entries by exclusion type.
         */
        public SecurityExclusionArgs type() {
            return $_arg("type");
        }

        /**
         * Filter entries by exclusion type.
         */
        public SecurityExclusionArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Filter entries by active status.
         */
        public SecurityExclusionArgs active() {
            return $_arg("active");
        }

        /**
         * Filter entries by active status.
         */
        public SecurityExclusionArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * ID of the project security exclusion.
         */
        public SecurityExclusionArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the project security exclusion.
         */
        public SecurityExclusionArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>securityExclusions</code>. The required ones are always parameters of the method.
     */
    public static class SecurityExclusionsArgs extends CgFieldBuilder<SecurityExclusionsArgs> {

        public SecurityExclusionsArgs $_addAllArgs() {
            $_arg("scanner");
            $_arg("type");
            $_arg("active");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter entries by scanner.
         */
        public SecurityExclusionsArgs scanner() {
            return $_arg("scanner");
        }

        /**
         * Filter entries by scanner.
         */
        public SecurityExclusionsArgs scanner(Consumer<CgArgBuilder> options) {
            return $_arg("scanner", options);
        }

        /**
         * Filter entries by exclusion type.
         */
        public SecurityExclusionsArgs type() {
            return $_arg("type");
        }

        /**
         * Filter entries by exclusion type.
         */
        public SecurityExclusionsArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Filter entries by active status.
         */
        public SecurityExclusionsArgs active() {
            return $_arg("active");
        }

        /**
         * Filter entries by active status.
         */
        public SecurityExclusionsArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityExclusionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityExclusionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityExclusionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityExclusionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityExclusionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityExclusionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityExclusionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityExclusionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityMetrics</code>. The required ones are always parameters of the method.
     */
    public static class SecurityMetricsArgs extends CgFieldBuilder<SecurityMetricsArgs> {

        public SecurityMetricsArgs $_addAllArgs() {
            $_arg("projectId");
            $_arg("reportType");
            $_arg("securityAttributesFilters");
            $_arg("trackedRefIds");
            return this;
        }

        /**
         * Filter by project IDs in a group or an organization. This argument is ignored when we are querying for a project.
         */
        public SecurityMetricsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Filter by project IDs in a group or an organization. This argument is ignored when we are querying for a project.
         */
        public SecurityMetricsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Filter by report types.
         */
        public SecurityMetricsArgs reportType() {
            return $_arg("reportType");
        }

        /**
         * Filter by report types.
         */
        public SecurityMetricsArgs reportType(Consumer<CgArgBuilder> options) {
            return $_arg("reportType", options);
        }

        /**
         * Filter by security attributes. Up to 20 filters. Introduced in GitLab 18.8: Status: Experiment.
         */
        public SecurityMetricsArgs securityAttributesFilters() {
            return $_arg("securityAttributesFilters");
        }

        /**
         * Filter by security attributes. Up to 20 filters. Introduced in GitLab 18.8: Status: Experiment.
         */
        public SecurityMetricsArgs securityAttributesFilters(Consumer<AttributeFilterInputCgBuilder> selection) {
            return $_arg("securityAttributesFilters", new AttributeFilterInputCgBuilder(), selection);
        }

        /**
         * Filter by security attributes. Up to 20 filters. Introduced in GitLab 18.8: Status: Experiment.
         */
        public SecurityMetricsArgs securityAttributesFilters(Consumer<AttributeFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("securityAttributesFilters", new AttributeFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter by tracked ref IDs. This argument is ignored when querying for a group. To use this argument, you must have advanced search configured, advanced vulnerability management set up and `vulnerabilities_across_contexts` feature flag enabled. Introduced in GitLab 18.11: Status: Experiment.
         */
        public SecurityMetricsArgs trackedRefIds() {
            return $_arg("trackedRefIds");
        }

        /**
         * Filter by tracked ref IDs. This argument is ignored when querying for a group. To use this argument, you must have advanced search configured, advanced vulnerability management set up and `vulnerabilities_across_contexts` feature flag enabled. Introduced in GitLab 18.11: Status: Experiment.
         */
        public SecurityMetricsArgs trackedRefIds(Consumer<CgArgBuilder> options) {
            return $_arg("trackedRefIds", options);
        }
    }

    /**
     * Arguments of <code>securityPolicies</code>. The required ones are always parameters of the method.
     */
    public static class SecurityPoliciesArgs extends CgFieldBuilder<SecurityPoliciesArgs> {

        public SecurityPoliciesArgs $_addAllArgs() {
            $_arg("relationship");
            $_arg("includeUnscoped");
            $_arg("type");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter policies by the given policy relationship.
         */
        public SecurityPoliciesArgs relationship() {
            return $_arg("relationship");
        }

        /**
         * Filter policies by the given policy relationship.
         */
        public SecurityPoliciesArgs relationship(Consumer<CgArgBuilder> options) {
            return $_arg("relationship", options);
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public SecurityPoliciesArgs includeUnscoped() {
            return $_arg("includeUnscoped");
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public SecurityPoliciesArgs includeUnscoped(Consumer<CgArgBuilder> options) {
            return $_arg("includeUnscoped", options);
        }

        /**
         * Filter policies by type.
         */
        public SecurityPoliciesArgs type() {
            return $_arg("type");
        }

        /**
         * Filter policies by type.
         */
        public SecurityPoliciesArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityPolicyEligibleProjects</code>. The required ones are always parameters of the method.
     */
    public static class SecurityPolicyEligibleProjectsArgs extends CgFieldBuilder<SecurityPolicyEligibleProjectsArgs> {

        public SecurityPolicyEligibleProjectsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("ids");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for project name or path.
         */
        public SecurityPolicyEligibleProjectsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for project name or path.
         */
        public SecurityPolicyEligibleProjectsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Filter eligible projects by global IDs (used to hydrate already-selected projects). A maximum of 100 IDs can be provided.
         */
        public SecurityPolicyEligibleProjectsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter eligible projects by global IDs (used to hydrate already-selected projects). A maximum of 100 IDs can be provided.
         */
        public SecurityPolicyEligibleProjectsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPolicyEligibleProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPolicyEligibleProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPolicyEligibleProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPolicyEligibleProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPolicyEligibleProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPolicyEligibleProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPolicyEligibleProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPolicyEligibleProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityPolicyProjectLinkedGroups</code>. The required ones are always parameters of the method.
     */
    public static class SecurityPolicyProjectLinkedGroupsArgs extends CgFieldBuilder<SecurityPolicyProjectLinkedGroupsArgs> {

        public SecurityPolicyProjectLinkedGroupsArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("topLevelOnly");
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter groups by IDs.
         */
        public SecurityPolicyProjectLinkedGroupsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter groups by IDs.
         */
        public SecurityPolicyProjectLinkedGroupsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Only include top-level groups.
         */
        public SecurityPolicyProjectLinkedGroupsArgs topLevelOnly() {
            return $_arg("topLevelOnly");
        }

        /**
         * Only include top-level groups.
         */
        public SecurityPolicyProjectLinkedGroupsArgs topLevelOnly(Consumer<CgArgBuilder> options) {
            return $_arg("topLevelOnly", options);
        }

        /**
         * Search query for groups.
         */
        public SecurityPolicyProjectLinkedGroupsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for groups.
         */
        public SecurityPolicyProjectLinkedGroupsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPolicyProjectLinkedGroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPolicyProjectLinkedGroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPolicyProjectLinkedGroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPolicyProjectLinkedGroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPolicyProjectLinkedGroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPolicyProjectLinkedGroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPolicyProjectLinkedGroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPolicyProjectLinkedGroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityPolicyProjectLinkedNamespaces</code>. The required ones are always parameters of the method.
     */
    public static class SecurityPolicyProjectLinkedNamespacesArgs extends CgFieldBuilder<SecurityPolicyProjectLinkedNamespacesArgs> {

        public SecurityPolicyProjectLinkedNamespacesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPolicyProjectLinkedNamespacesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPolicyProjectLinkedNamespacesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPolicyProjectLinkedNamespacesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPolicyProjectLinkedNamespacesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPolicyProjectLinkedNamespacesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPolicyProjectLinkedNamespacesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPolicyProjectLinkedNamespacesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPolicyProjectLinkedNamespacesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityPolicyProjectLinkedProjects</code>. The required ones are always parameters of the method.
     */
    public static class SecurityPolicyProjectLinkedProjectsArgs extends CgFieldBuilder<SecurityPolicyProjectLinkedProjectsArgs> {

        public SecurityPolicyProjectLinkedProjectsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPolicyProjectLinkedProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPolicyProjectLinkedProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPolicyProjectLinkedProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPolicyProjectLinkedProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPolicyProjectLinkedProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPolicyProjectLinkedProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPolicyProjectLinkedProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPolicyProjectLinkedProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityPolicyProjectSuggestions</code>. The required ones are always parameters of the method.
     */
    public static class SecurityPolicyProjectSuggestionsArgs extends CgFieldBuilder<SecurityPolicyProjectSuggestionsArgs> {

        public SecurityPolicyProjectSuggestionsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("onlyLinked");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for projects' full paths.
         */
        public SecurityPolicyProjectSuggestionsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for projects' full paths.
         */
        public SecurityPolicyProjectSuggestionsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Whether to suggest only projects already linked as security policy projects.
         */
        public SecurityPolicyProjectSuggestionsArgs onlyLinked() {
            return $_arg("onlyLinked");
        }

        /**
         * Whether to suggest only projects already linked as security policy projects.
         */
        public SecurityPolicyProjectSuggestionsArgs onlyLinked(Consumer<CgArgBuilder> options) {
            return $_arg("onlyLinked", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPolicyProjectSuggestionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityPolicyProjectSuggestionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPolicyProjectSuggestionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityPolicyProjectSuggestionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPolicyProjectSuggestionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityPolicyProjectSuggestionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPolicyProjectSuggestionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityPolicyProjectSuggestionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityTrackedRefs</code>. The required ones are always parameters of the method.
     */
    public static class SecurityTrackedRefsArgs extends CgFieldBuilder<SecurityTrackedRefsArgs> {

        public SecurityTrackedRefsArgs $_addAllArgs() {
            $_arg("state");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter by tracking state. Values: "TRACKED", "UNTRACKED". Returns all refs if not specified.
         */
        public SecurityTrackedRefsArgs state() {
            return $_arg("state");
        }

        /**
         * Filter by tracking state. Values: "TRACKED", "UNTRACKED". Returns all refs if not specified.
         */
        public SecurityTrackedRefsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityTrackedRefsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecurityTrackedRefsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityTrackedRefsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecurityTrackedRefsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityTrackedRefsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecurityTrackedRefsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityTrackedRefsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecurityTrackedRefsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityTrainingProviders</code>. The required ones are always parameters of the method.
     */
    public static class SecurityTrainingProvidersArgs extends CgFieldBuilder<SecurityTrainingProvidersArgs> {

        public SecurityTrainingProvidersArgs $_addAllArgs() {
            $_arg("onlyEnabled");
            return this;
        }

        /**
         * Filter the list by only enabled security trainings.
         */
        public SecurityTrainingProvidersArgs onlyEnabled() {
            return $_arg("onlyEnabled");
        }

        /**
         * Filter the list by only enabled security trainings.
         */
        public SecurityTrainingProvidersArgs onlyEnabled(Consumer<CgArgBuilder> options) {
            return $_arg("onlyEnabled", options);
        }
    }

    /**
     * Arguments of <code>securityTrainingUrls</code>. The required ones are always parameters of the method.
     */
    public static class SecurityTrainingUrlsArgs extends CgFieldBuilder<SecurityTrainingUrlsArgs> {

        public SecurityTrainingUrlsArgs $_addAllArgs() {
            $_arg("identifierExternalIds");
            $_arg("filename");
            return this;
        }

        /**
         * List of external IDs of vulnerability identifiers.
         */
        public SecurityTrainingUrlsArgs identifierExternalIds() {
            return $_arg("identifierExternalIds");
        }

        /**
         * List of external IDs of vulnerability identifiers.
         */
        public SecurityTrainingUrlsArgs identifierExternalIds(Consumer<CgArgBuilder> options) {
            return $_arg("identifierExternalIds", options);
        }

        /**
         * Filename to filter security training URLs by programming language.
         */
        public SecurityTrainingUrlsArgs filename() {
            return $_arg("filename");
        }

        /**
         * Filename to filter security training URLs by programming language.
         */
        public SecurityTrainingUrlsArgs filename(Consumer<CgArgBuilder> options) {
            return $_arg("filename", options);
        }
    }

    /**
     * Arguments of <code>sentryDetailedError</code>. The required ones are always parameters of the method.
     */
    public static class SentryDetailedErrorArgs extends CgFieldBuilder<SentryDetailedErrorArgs> {

        public SentryDetailedErrorArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the Sentry issue.
         */
        public SentryDetailedErrorArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the Sentry issue.
         */
        public SentryDetailedErrorArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>services</code>. The required ones are always parameters of the method.
     */
    public static class ServicesArgs extends CgFieldBuilder<ServicesArgs> {

        public ServicesArgs $_addAllArgs() {
            $_arg("active");
            $_arg("type");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Indicates if the integration is active.
         */
        public ServicesArgs active() {
            return $_arg("active");
        }

        /**
         * Indicates if the integration is active.
         */
        public ServicesArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Type of integration.
         */
        public ServicesArgs type() {
            return $_arg("type");
        }

        /**
         * Type of integration.
         */
        public ServicesArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ServicesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ServicesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ServicesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ServicesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ServicesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ServicesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ServicesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ServicesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>snippets</code>. The required ones are always parameters of the method.
     */
    public static class SnippetsArgs extends CgFieldBuilder<SnippetsArgs> {

        public SnippetsArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("visibility");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Array of global snippet IDs. For example, `gid://gitlab/ProjectSnippet/1`.
         */
        public SnippetsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Array of global snippet IDs. For example, `gid://gitlab/ProjectSnippet/1`.
         */
        public SnippetsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Visibility of the snippet.
         */
        public SnippetsArgs visibility() {
            return $_arg("visibility");
        }

        /**
         * Visibility of the snippet.
         */
        public SnippetsArgs visibility(Consumer<CgArgBuilder> options) {
            return $_arg("visibility", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SnippetsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SnippetsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SnippetsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SnippetsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SnippetsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SnippetsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SnippetsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SnippetsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>sourcedMergeRequests</code>. The required ones are always parameters of the method.
     */
    public static class SourcedMergeRequestsArgs extends CgFieldBuilder<SourcedMergeRequestsArgs> {

        public SourcedMergeRequestsArgs $_addAllArgs() {
            $_arg("sourceBranches");
            $_arg("state");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Array of source branch names (maximum is 100). All resolved merge requests will have one of these branches as their source.
         */
        public SourcedMergeRequestsArgs sourceBranches() {
            return $_arg("sourceBranches");
        }

        /**
         * Array of source branch names (maximum is 100). All resolved merge requests will have one of these branches as their source.
         */
        public SourcedMergeRequestsArgs sourceBranches(Consumer<CgArgBuilder> options) {
            return $_arg("sourceBranches", options);
        }

        /**
         * Merge request state. If provided, all resolved merge requests will have the state.
         */
        public SourcedMergeRequestsArgs state() {
            return $_arg("state");
        }

        /**
         * Merge request state. If provided, all resolved merge requests will have the state.
         */
        public SourcedMergeRequestsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SourcedMergeRequestsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SourcedMergeRequestsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SourcedMergeRequestsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SourcedMergeRequestsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SourcedMergeRequestsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SourcedMergeRequestsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SourcedMergeRequestsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SourcedMergeRequestsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>targetBranchRules</code>. The required ones are always parameters of the method.
     */
    public static class TargetBranchRulesArgs extends CgFieldBuilder<TargetBranchRulesArgs> {

        public TargetBranchRulesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TargetBranchRulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TargetBranchRulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TargetBranchRulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TargetBranchRulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TargetBranchRulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TargetBranchRulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TargetBranchRulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TargetBranchRulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>terraformState</code>. The required ones are always parameters of the method.
     */
    public static class TerraformStateArgs extends CgFieldBuilder<TerraformStateArgs> {

        public TerraformStateArgs $_addAllArgs() {
            $_arg("name");
            return this;
        }

        /**
         * Name of the Terraform state.
         */
        public TerraformStateArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the Terraform state.
         */
        public TerraformStateArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>terraformStateProtectionRules</code>. The required ones are always parameters of the method.
     */
    public static class TerraformStateProtectionRulesArgs extends CgFieldBuilder<TerraformStateProtectionRulesArgs> {

        public TerraformStateProtectionRulesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TerraformStateProtectionRulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TerraformStateProtectionRulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TerraformStateProtectionRulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TerraformStateProtectionRulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TerraformStateProtectionRulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TerraformStateProtectionRulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TerraformStateProtectionRulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TerraformStateProtectionRulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>terraformStates</code>. The required ones are always parameters of the method.
     */
    public static class TerraformStatesArgs extends CgFieldBuilder<TerraformStatesArgs> {

        public TerraformStatesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TerraformStatesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TerraformStatesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TerraformStatesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TerraformStatesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TerraformStatesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TerraformStatesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TerraformStatesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TerraformStatesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>timelogCategories</code>. The required ones are always parameters of the method.
     */
    public static class TimelogCategoriesArgs extends CgFieldBuilder<TimelogCategoriesArgs> {

        public TimelogCategoriesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TimelogCategoriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TimelogCategoriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TimelogCategoriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TimelogCategoriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TimelogCategoriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TimelogCategoriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TimelogCategoriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TimelogCategoriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>timelogs</code>. The required ones are always parameters of the method.
     */
    public static class TimelogsArgs extends CgFieldBuilder<TimelogsArgs> {

        public TimelogsArgs $_addAllArgs() {
            $_arg("startDate");
            $_arg("endDate");
            $_arg("startTime");
            $_arg("endTime");
            $_arg("projectId");
            $_arg("groupId");
            $_arg("username");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * List timelogs within a date range where the logged date is equal to or after startDate.
         */
        public TimelogsArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * List timelogs within a date range where the logged date is equal to or after startDate.
         */
        public TimelogsArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * List timelogs within a date range where the logged date is equal to or before endDate.
         */
        public TimelogsArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * List timelogs within a date range where the logged date is equal to or before endDate.
         */
        public TimelogsArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * List timelogs within a time range where the logged time is equal to or after startTime.
         */
        public TimelogsArgs startTime() {
            return $_arg("startTime");
        }

        /**
         * List timelogs within a time range where the logged time is equal to or after startTime.
         */
        public TimelogsArgs startTime(Consumer<CgArgBuilder> options) {
            return $_arg("startTime", options);
        }

        /**
         * List timelogs within a time range where the logged time is equal to or before endTime.
         */
        public TimelogsArgs endTime() {
            return $_arg("endTime");
        }

        /**
         * List timelogs within a time range where the logged time is equal to or before endTime.
         */
        public TimelogsArgs endTime(Consumer<CgArgBuilder> options) {
            return $_arg("endTime", options);
        }

        /**
         * List timelogs for a project.
         */
        public TimelogsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * List timelogs for a project.
         */
        public TimelogsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * List timelogs for a group.
         */
        public TimelogsArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * List timelogs for a group.
         */
        public TimelogsArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * List timelogs for a user.
         */
        public TimelogsArgs username() {
            return $_arg("username");
        }

        /**
         * List timelogs for a user.
         */
        public TimelogsArgs username(Consumer<CgArgBuilder> options) {
            return $_arg("username", options);
        }

        /**
         * List timelogs in a particular order.
         */
        public TimelogsArgs sort() {
            return $_arg("sort");
        }

        /**
         * List timelogs in a particular order.
         */
        public TimelogsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TimelogsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TimelogsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TimelogsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TimelogsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TimelogsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TimelogsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TimelogsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TimelogsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>unprotectedBranches</code>. The required ones are always parameters of the method.
     */
    public static class UnprotectedBranchesArgs extends CgFieldBuilder<UnprotectedBranchesArgs> {

        public UnprotectedBranchesArgs $_addAllArgs() {
            $_arg("search");
            $_arg("after");
            $_arg("first");
            return this;
        }

        /**
         * Search query to filter branch names (case-insensitive).
         */
        public UnprotectedBranchesArgs search() {
            return $_arg("search");
        }

        /**
         * Search query to filter branch names (case-insensitive).
         */
        public UnprotectedBranchesArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UnprotectedBranchesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UnprotectedBranchesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UnprotectedBranchesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UnprotectedBranchesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }
    }

    /**
     * Arguments of <code>userAccessAuthorizedAgents</code>. The required ones are always parameters of the method.
     */
    public static class UserAccessAuthorizedAgentsArgs extends CgFieldBuilder<UserAccessAuthorizedAgentsArgs> {

        public UserAccessAuthorizedAgentsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserAccessAuthorizedAgentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserAccessAuthorizedAgentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserAccessAuthorizedAgentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserAccessAuthorizedAgentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserAccessAuthorizedAgentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserAccessAuthorizedAgentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserAccessAuthorizedAgentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserAccessAuthorizedAgentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>valueStreamDashboardUsageOverview</code>. The required ones are always parameters of the method.
     */
    public static class ValueStreamDashboardUsageOverviewArgs extends CgFieldBuilder<ValueStreamDashboardUsageOverviewArgs> {

        public ValueStreamDashboardUsageOverviewArgs $_addAllArgs() {
            $_arg("timeframe");
            $_arg("identifier");
            return this;
        }

        /**
         * Counts recorded during this time frame, usually from beginning of the month until the end of the month (the system runs monthly aggregations).
         */
        public ValueStreamDashboardUsageOverviewArgs timeframe() {
            return $_arg("timeframe");
        }

        /**
         * Counts recorded during this time frame, usually from beginning of the month until the end of the month (the system runs monthly aggregations).
         */
        public ValueStreamDashboardUsageOverviewArgs timeframe(Consumer<TimeframeCgBuilder> selection) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection);
        }

        /**
         * Counts recorded during this time frame, usually from beginning of the month until the end of the month (the system runs monthly aggregations).
         */
        public ValueStreamDashboardUsageOverviewArgs timeframe(Consumer<TimeframeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection, options);
        }

        /**
         * Type of counts to retrieve.
         */
        public ValueStreamDashboardUsageOverviewArgs identifier() {
            return $_arg("identifier");
        }

        /**
         * Type of counts to retrieve.
         */
        public ValueStreamDashboardUsageOverviewArgs identifier(Consumer<CgArgBuilder> options) {
            return $_arg("identifier", options);
        }
    }

    /**
     * Arguments of <code>valueStreams</code>. The required ones are always parameters of the method.
     */
    public static class ValueStreamsArgs extends CgFieldBuilder<ValueStreamsArgs> {

        public ValueStreamsArgs $_addAllArgs() {
            $_arg("id");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Value stream id.
         */
        public ValueStreamsArgs id() {
            return $_arg("id");
        }

        /**
         * Value stream id.
         */
        public ValueStreamsArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ValueStreamsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ValueStreamsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ValueStreamsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ValueStreamsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ValueStreamsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ValueStreamsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ValueStreamsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ValueStreamsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>visibleForks</code>. The required ones are always parameters of the method.
     */
    public static class VisibleForksArgs extends CgFieldBuilder<VisibleForksArgs> {

        public VisibleForksArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("minimumAccessLevel");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VisibleForksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VisibleForksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VisibleForksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VisibleForksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VisibleForksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VisibleForksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VisibleForksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VisibleForksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * Minimum access level.
         */
        public VisibleForksArgs minimumAccessLevel() {
            return $_arg("minimumAccessLevel");
        }

        /**
         * Minimum access level.
         */
        public VisibleForksArgs minimumAccessLevel(Consumer<CgArgBuilder> options) {
            return $_arg("minimumAccessLevel", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilities</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilitiesArgs extends CgFieldBuilder<VulnerabilitiesArgs> {

        public VulnerabilitiesArgs $_addAllArgs() {
            $_arg("projectId");
            $_arg("reportType");
            $_arg("severity");
            $_arg("state");
            $_arg("owaspTopTen");
            $_arg("owaspTopTen2021");
            $_arg("owaspTopTen2025");
            $_arg("identifierName");
            $_arg("scanner");
            $_arg("scannerId");
            $_arg("sort");
            $_arg("hasResolution");
            $_arg("hasAiResolution");
            $_arg("hasIssues");
            $_arg("hasMergeRequest");
            $_arg("image");
            $_arg("clusterId");
            $_arg("clusterAgentId");
            $_arg("dismissalReason");
            $_arg("hasRemediations");
            $_arg("reachability");
            $_arg("validityCheck");
            $_arg("policyViolations");
            $_arg("policyAutoDismissed");
            $_arg("falsePositive");
            $_arg("malware");
            $_arg("trackedRefIds");
            $_arg("trackedRefsScope");
            $_arg("securityAttributesFilters");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter vulnerabilities by project.
         */
        public VulnerabilitiesArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Filter vulnerabilities by project.
         */
        public VulnerabilitiesArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Filter vulnerabilities by report type.
         */
        public VulnerabilitiesArgs reportType() {
            return $_arg("reportType");
        }

        /**
         * Filter vulnerabilities by report type.
         */
        public VulnerabilitiesArgs reportType(Consumer<CgArgBuilder> options) {
            return $_arg("reportType", options);
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public VulnerabilitiesArgs severity() {
            return $_arg("severity");
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public VulnerabilitiesArgs severity(Consumer<CgArgBuilder> options) {
            return $_arg("severity", options);
        }

        /**
         * Filter vulnerabilities by state.
         */
        public VulnerabilitiesArgs state() {
            return $_arg("state");
        }

        /**
         * Filter vulnerabilities by state.
         */
        public VulnerabilitiesArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2017 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 values.
         */
        public VulnerabilitiesArgs owaspTopTen() {
            return $_arg("owaspTopTen");
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2017 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 values.
         */
        public VulnerabilitiesArgs owaspTopTen(Consumer<CgArgBuilder> options) {
            return $_arg("owaspTopTen", options);
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2021 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 2021 values. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.1: Status: Experiment.
         */
        public VulnerabilitiesArgs owaspTopTen2021() {
            return $_arg("owaspTopTen2021");
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2021 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 2021 values. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.1: Status: Experiment.
         */
        public VulnerabilitiesArgs owaspTopTen2021(Consumer<CgArgBuilder> options) {
            return $_arg("owaspTopTen2021", options);
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2025 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 2025 values. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 19.0: Status: Experiment.
         */
        public VulnerabilitiesArgs owaspTopTen2025() {
            return $_arg("owaspTopTen2025");
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2025 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 2025 values. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 19.0: Status: Experiment.
         */
        public VulnerabilitiesArgs owaspTopTen2025(Consumer<CgArgBuilder> options) {
            return $_arg("owaspTopTen2025", options);
        }

        /**
         * Filter vulnerabilities by identifier name. Ignored when applied on instance security dashboard queries.
         */
        public VulnerabilitiesArgs identifierName() {
            return $_arg("identifierName");
        }

        /**
         * Filter vulnerabilities by identifier name. Ignored when applied on instance security dashboard queries.
         */
        public VulnerabilitiesArgs identifierName(Consumer<CgArgBuilder> options) {
            return $_arg("identifierName", options);
        }

        /**
         * Filter vulnerabilities by VulnerabilityScanner.externalId.
         */
        public VulnerabilitiesArgs scanner() {
            return $_arg("scanner");
        }

        /**
         * Filter vulnerabilities by VulnerabilityScanner.externalId.
         */
        public VulnerabilitiesArgs scanner(Consumer<CgArgBuilder> options) {
            return $_arg("scanner", options);
        }

        /**
         * Filter vulnerabilities by scanner ID.
         */
        public VulnerabilitiesArgs scannerId() {
            return $_arg("scannerId");
        }

        /**
         * Filter vulnerabilities by scanner ID.
         */
        public VulnerabilitiesArgs scannerId(Consumer<CgArgBuilder> options) {
            return $_arg("scannerId", options);
        }

        /**
         * List vulnerabilities by sort order.
         */
        public VulnerabilitiesArgs sort() {
            return $_arg("sort");
        }

        /**
         * List vulnerabilities by sort order.
         */
        public VulnerabilitiesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns only the vulnerabilities which have been resolved on default branch.
         */
        public VulnerabilitiesArgs hasResolution() {
            return $_arg("hasResolution");
        }

        /**
         * Returns only the vulnerabilities which have been resolved on default branch.
         */
        public VulnerabilitiesArgs hasResolution(Consumer<CgArgBuilder> options) {
            return $_arg("hasResolution", options);
        }

        /**
         * Returns only the vulnerabilities which can likely be resolved by GitLab Duo Vulnerability Resolution.
         */
        public VulnerabilitiesArgs hasAiResolution() {
            return $_arg("hasAiResolution");
        }

        /**
         * Returns only the vulnerabilities which can likely be resolved by GitLab Duo Vulnerability Resolution.
         */
        public VulnerabilitiesArgs hasAiResolution(Consumer<CgArgBuilder> options) {
            return $_arg("hasAiResolution", options);
        }

        /**
         * Returns only the vulnerabilities which have linked issues.
         */
        public VulnerabilitiesArgs hasIssues() {
            return $_arg("hasIssues");
        }

        /**
         * Returns only the vulnerabilities which have linked issues.
         */
        public VulnerabilitiesArgs hasIssues(Consumer<CgArgBuilder> options) {
            return $_arg("hasIssues", options);
        }

        /**
         * Returns only the vulnerabilities which have linked merge requests.
         */
        public VulnerabilitiesArgs hasMergeRequest() {
            return $_arg("hasMergeRequest");
        }

        /**
         * Returns only the vulnerabilities which have linked merge requests.
         */
        public VulnerabilitiesArgs hasMergeRequest(Consumer<CgArgBuilder> options) {
            return $_arg("hasMergeRequest", options);
        }

        /**
         * Filter vulnerabilities by location image. When this filter is present, the response only matches entries for a `reportType` that includes `container_scanning`, `cluster_image_scanning`.
         */
        public VulnerabilitiesArgs image() {
            return $_arg("image");
        }

        /**
         * Filter vulnerabilities by location image. When this filter is present, the response only matches entries for a `reportType` that includes `container_scanning`, `cluster_image_scanning`.
         */
        public VulnerabilitiesArgs image(Consumer<CgArgBuilder> options) {
            return $_arg("image", options);
        }

        /**
         * Filter vulnerabilities by `cluster_id`. Vulnerabilities with a `reportType` of `cluster_image_scanning` are only included with this filter.
         */
        public VulnerabilitiesArgs clusterId() {
            return $_arg("clusterId");
        }

        /**
         * Filter vulnerabilities by `cluster_id`. Vulnerabilities with a `reportType` of `cluster_image_scanning` are only included with this filter.
         */
        public VulnerabilitiesArgs clusterId(Consumer<CgArgBuilder> options) {
            return $_arg("clusterId", options);
        }

        /**
         * Filter vulnerabilities by `cluster_agent_id`. Vulnerabilities with a `reportType` of `cluster_image_scanning` are only included with this filter.
         */
        public VulnerabilitiesArgs clusterAgentId() {
            return $_arg("clusterAgentId");
        }

        /**
         * Filter vulnerabilities by `cluster_agent_id`. Vulnerabilities with a `reportType` of `cluster_image_scanning` are only included with this filter.
         */
        public VulnerabilitiesArgs clusterAgentId(Consumer<CgArgBuilder> options) {
            return $_arg("clusterAgentId", options);
        }

        /**
         * Filter by dismissal reason. Only dismissed Vulnerabilities will be included with the filter.
         */
        public VulnerabilitiesArgs dismissalReason() {
            return $_arg("dismissalReason");
        }

        /**
         * Filter by dismissal reason. Only dismissed Vulnerabilities will be included with the filter.
         */
        public VulnerabilitiesArgs dismissalReason(Consumer<CgArgBuilder> options) {
            return $_arg("dismissalReason", options);
        }

        /**
         * Returns only the vulnerabilities which have remediations.
         */
        public VulnerabilitiesArgs hasRemediations() {
            return $_arg("hasRemediations");
        }

        /**
         * Returns only the vulnerabilities which have remediations.
         */
        public VulnerabilitiesArgs hasRemediations(Consumer<CgArgBuilder> options) {
            return $_arg("hasRemediations", options);
        }

        /**
         * Filter vulnerabilities by reachability. Introduced in GitLab 18.2: Status: Experiment.
         */
        public VulnerabilitiesArgs reachability() {
            return $_arg("reachability");
        }

        /**
         * Filter vulnerabilities by reachability. Introduced in GitLab 18.2: Status: Experiment.
         */
        public VulnerabilitiesArgs reachability(Consumer<CgArgBuilder> options) {
            return $_arg("reachability", options);
        }

        /**
         * Filter vulnerabilities by validity check. Introduced in GitLab 18.5: Status: Experiment.
         */
        public VulnerabilitiesArgs validityCheck() {
            return $_arg("validityCheck");
        }

        /**
         * Filter vulnerabilities by validity check. Introduced in GitLab 18.5: Status: Experiment.
         */
        public VulnerabilitiesArgs validityCheck(Consumer<CgArgBuilder> options) {
            return $_arg("validityCheck", options);
        }

        /**
         * Filter by security policy violations. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.6: Status: Experiment.
         */
        public VulnerabilitiesArgs policyViolations() {
            return $_arg("policyViolations");
        }

        /**
         * Filter by security policy violations. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.6: Status: Experiment.
         */
        public VulnerabilitiesArgs policyViolations(Consumer<CgArgBuilder> options) {
            return $_arg("policyViolations", options);
        }

        /**
         * Returns only the vulnerabilities which have been auto dismissed by security policies. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.8: Status: Experiment.
         */
        public VulnerabilitiesArgs policyAutoDismissed() {
            return $_arg("policyAutoDismissed");
        }

        /**
         * Returns only the vulnerabilities which have been auto dismissed by security policies. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.8: Status: Experiment.
         */
        public VulnerabilitiesArgs policyAutoDismissed(Consumer<CgArgBuilder> options) {
            return $_arg("policyAutoDismissed", options);
        }

        /**
         * Returns only the vulnerabilities with false positive flag. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.8: Status: Experiment.
         */
        public VulnerabilitiesArgs falsePositive() {
            return $_arg("falsePositive");
        }

        /**
         * Returns only the vulnerabilities with false positive flag. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.8: Status: Experiment.
         */
        public VulnerabilitiesArgs falsePositive(Consumer<CgArgBuilder> options) {
            return $_arg("falsePositive", options);
        }

        /**
         * Filter vulnerabilities by malware status. When true, returns only malware vulnerabilities (identified by GLAM-* identifiers). When false, returns only non-malware vulnerabilities. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Cannot be combined with `trackedRefsScope: ALL_REFS` or with `trackedRefIds` referring to a non-default-branch ref.
         */
        public VulnerabilitiesArgs malware() {
            return $_arg("malware");
        }

        /**
         * Filter vulnerabilities by malware status. When true, returns only malware vulnerabilities (identified by GLAM-* identifiers). When false, returns only non-malware vulnerabilities. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Cannot be combined with `trackedRefsScope: ALL_REFS` or with `trackedRefIds` referring to a non-default-branch ref.
         */
        public VulnerabilitiesArgs malware(Consumer<CgArgBuilder> options) {
            return $_arg("malware", options);
        }

        /**
         * Filter vulnerabilities by tracked ref IDs. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Introduced in GitLab 18.10: Status: Experiment.
         */
        public VulnerabilitiesArgs trackedRefIds() {
            return $_arg("trackedRefIds");
        }

        /**
         * Filter vulnerabilities by tracked ref IDs. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Introduced in GitLab 18.10: Status: Experiment.
         */
        public VulnerabilitiesArgs trackedRefIds(Consumer<CgArgBuilder> options) {
            return $_arg("trackedRefIds", options);
        }

        /**
         * Filter by tracked ref scope. To use this argument, you must have advanced search configured and advanced vulnerability management set up and the `vulnerabilities_across_contexts` feature flag enabled. Introduced in GitLab 18.9: Status: Experiment.
         */
        public VulnerabilitiesArgs trackedRefsScope() {
            return $_arg("trackedRefsScope");
        }

        /**
         * Filter by tracked ref scope. To use this argument, you must have advanced search configured and advanced vulnerability management set up and the `vulnerabilities_across_contexts` feature flag enabled. Introduced in GitLab 18.9: Status: Experiment.
         */
        public VulnerabilitiesArgs trackedRefsScope(Consumer<CgArgBuilder> options) {
            return $_arg("trackedRefsScope", options);
        }

        /**
         * Filter vulnerabilities by the security attributes of their projects. Up to 20 filters. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Available on group queries only, when the `vulnerability_report_security_attributes_filter` feature flag is enabled. Introduced in GitLab 19.5: Status: Experiment.
         */
        public VulnerabilitiesArgs securityAttributesFilters() {
            return $_arg("securityAttributesFilters");
        }

        /**
         * Filter vulnerabilities by the security attributes of their projects. Up to 20 filters. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Available on group queries only, when the `vulnerability_report_security_attributes_filter` feature flag is enabled. Introduced in GitLab 19.5: Status: Experiment.
         */
        public VulnerabilitiesArgs securityAttributesFilters(Consumer<AttributeFilterInputCgBuilder> selection) {
            return $_arg("securityAttributesFilters", new AttributeFilterInputCgBuilder(), selection);
        }

        /**
         * Filter vulnerabilities by the security attributes of their projects. Up to 20 filters. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Available on group queries only, when the `vulnerability_report_security_attributes_filter` feature flag is enabled. Introduced in GitLab 19.5: Status: Experiment.
         */
        public VulnerabilitiesArgs securityAttributesFilters(Consumer<AttributeFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("securityAttributesFilters", new AttributeFilterInputCgBuilder(), selection, options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilitiesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilitiesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilitiesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilitiesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilitiesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilitiesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilitiesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilitiesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilitiesCountByDay</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilitiesCountByDayArgs extends CgFieldBuilder<VulnerabilitiesCountByDayArgs> {

        public VulnerabilitiesCountByDayArgs $_addAllArgs() {
            $_arg("startDate");
            $_arg("endDate");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * First day for which to fetch vulnerability history.
         */
        public VulnerabilitiesCountByDayArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * First day for which to fetch vulnerability history.
         */
        public VulnerabilitiesCountByDayArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * Last day for which to fetch vulnerability history.
         */
        public VulnerabilitiesCountByDayArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * Last day for which to fetch vulnerability history.
         */
        public VulnerabilitiesCountByDayArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilitiesCountByDayArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilitiesCountByDayArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilitiesCountByDayArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilitiesCountByDayArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilitiesCountByDayArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilitiesCountByDayArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilitiesCountByDayArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilitiesCountByDayArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityIdentifierSearch</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityIdentifierSearchArgs extends CgFieldBuilder<VulnerabilityIdentifierSearchArgs> {

        public VulnerabilityIdentifierSearchArgs $_addAllArgs() {
            $_arg("name");
            return this;
        }

        /**
         * Search identifier by name. Substring or partial match search is supported and argument should be greater than 3 characters.
         */
        public VulnerabilityIdentifierSearchArgs name() {
            return $_arg("name");
        }

        /**
         * Search identifier by name. Substring or partial match search is supported and argument should be greater than 3 characters.
         */
        public VulnerabilityIdentifierSearchArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityImages</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityImagesArgs extends CgFieldBuilder<VulnerabilityImagesArgs> {

        public VulnerabilityImagesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityImagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityImagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityImagesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityImagesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityImagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityImagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityImagesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityImagesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityManagementPolicies</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityManagementPoliciesArgs extends CgFieldBuilder<VulnerabilityManagementPoliciesArgs> {

        public VulnerabilityManagementPoliciesArgs $_addAllArgs() {
            $_arg("relationship");
            $_arg("includeUnscoped");
            $_arg("deduplicatePolicies");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter policies by the given policy relationship. Default is DIRECT.
         */
        public VulnerabilityManagementPoliciesArgs relationship() {
            return $_arg("relationship");
        }

        /**
         * Filter policies by the given policy relationship. Default is DIRECT.
         */
        public VulnerabilityManagementPoliciesArgs relationship(Consumer<CgArgBuilder> options) {
            return $_arg("relationship", options);
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public VulnerabilityManagementPoliciesArgs includeUnscoped() {
            return $_arg("includeUnscoped");
        }

        /**
         * Filter policies that are scoped to the project.
         */
        public VulnerabilityManagementPoliciesArgs includeUnscoped(Consumer<CgArgBuilder> options) {
            return $_arg("includeUnscoped", options);
        }

        /**
         * Remove duplicate policies when the same policy is applied via multiple routes.
         */
        public VulnerabilityManagementPoliciesArgs deduplicatePolicies() {
            return $_arg("deduplicatePolicies");
        }

        /**
         * Remove duplicate policies when the same policy is applied via multiple routes.
         */
        public VulnerabilityManagementPoliciesArgs deduplicatePolicies(Consumer<CgArgBuilder> options) {
            return $_arg("deduplicatePolicies", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityManagementPoliciesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityManagementPoliciesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityManagementPoliciesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityManagementPoliciesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityManagementPoliciesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityManagementPoliciesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityManagementPoliciesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityManagementPoliciesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityScanners</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityScannersArgs extends CgFieldBuilder<VulnerabilityScannersArgs> {

        public VulnerabilityScannersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityScannersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VulnerabilityScannersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityScannersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VulnerabilityScannersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityScannersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VulnerabilityScannersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityScannersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VulnerabilityScannersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>vulnerabilitySeveritiesCount</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilitySeveritiesCountArgs extends CgFieldBuilder<VulnerabilitySeveritiesCountArgs> {

        public VulnerabilitySeveritiesCountArgs $_addAllArgs() {
            $_arg("projectId");
            $_arg("reportType");
            $_arg("severity");
            $_arg("state");
            $_arg("owaspTopTen");
            $_arg("owaspTopTen2021");
            $_arg("owaspTopTen2025");
            $_arg("scanner");
            $_arg("scannerId");
            $_arg("hasIssues");
            $_arg("hasResolution");
            $_arg("hasAiResolution");
            $_arg("image");
            $_arg("clusterAgentId");
            $_arg("hasMergeRequest");
            $_arg("dismissalReason");
            $_arg("hasRemediations");
            $_arg("capped");
            $_arg("identifierName");
            $_arg("reachability");
            $_arg("validityCheck");
            $_arg("policyViolations");
            $_arg("policyAutoDismissed");
            $_arg("falsePositive");
            $_arg("trackedRefIds");
            $_arg("trackedRefsScope");
            $_arg("malware");
            $_arg("securityAttributesFilters");
            return this;
        }

        /**
         * Filter vulnerabilities by project.
         */
        public VulnerabilitySeveritiesCountArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Filter vulnerabilities by project.
         */
        public VulnerabilitySeveritiesCountArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Filter vulnerabilities by report type.
         */
        public VulnerabilitySeveritiesCountArgs reportType() {
            return $_arg("reportType");
        }

        /**
         * Filter vulnerabilities by report type.
         */
        public VulnerabilitySeveritiesCountArgs reportType(Consumer<CgArgBuilder> options) {
            return $_arg("reportType", options);
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public VulnerabilitySeveritiesCountArgs severity() {
            return $_arg("severity");
        }

        /**
         * Filter vulnerabilities by severity.
         */
        public VulnerabilitySeveritiesCountArgs severity(Consumer<CgArgBuilder> options) {
            return $_arg("severity", options);
        }

        /**
         * Filter vulnerabilities by state.
         */
        public VulnerabilitySeveritiesCountArgs state() {
            return $_arg("state");
        }

        /**
         * Filter vulnerabilities by state.
         */
        public VulnerabilitySeveritiesCountArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2017 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 values.
         */
        public VulnerabilitySeveritiesCountArgs owaspTopTen() {
            return $_arg("owaspTopTen");
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2017 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 values.
         */
        public VulnerabilitySeveritiesCountArgs owaspTopTen(Consumer<CgArgBuilder> options) {
            return $_arg("owaspTopTen", options);
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2021 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 2021 values. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.1: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs owaspTopTen2021() {
            return $_arg("owaspTopTen2021");
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2021 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 2021 values. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.1: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs owaspTopTen2021(Consumer<CgArgBuilder> options) {
            return $_arg("owaspTopTen2021", options);
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2025 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 2025 values. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 19.0: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs owaspTopTen2025() {
            return $_arg("owaspTopTen2025");
        }

        /**
         * Filter vulnerabilities by OWASP Top 10 2025 category. Wildcard value `NONE` is also supported but it cannot be combined with other OWASP top 10 2025 values. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 19.0: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs owaspTopTen2025(Consumer<CgArgBuilder> options) {
            return $_arg("owaspTopTen2025", options);
        }

        /**
         * Filter vulnerabilities by scanner.
         */
        public VulnerabilitySeveritiesCountArgs scanner() {
            return $_arg("scanner");
        }

        /**
         * Filter vulnerabilities by scanner.
         */
        public VulnerabilitySeveritiesCountArgs scanner(Consumer<CgArgBuilder> options) {
            return $_arg("scanner", options);
        }

        /**
         * Filter vulnerabilities by scanner ID.
         */
        public VulnerabilitySeveritiesCountArgs scannerId() {
            return $_arg("scannerId");
        }

        /**
         * Filter vulnerabilities by scanner ID.
         */
        public VulnerabilitySeveritiesCountArgs scannerId(Consumer<CgArgBuilder> options) {
            return $_arg("scannerId", options);
        }

        /**
         * Filter vulnerabilities that do or do not have issues.
         */
        public VulnerabilitySeveritiesCountArgs hasIssues() {
            return $_arg("hasIssues");
        }

        /**
         * Filter vulnerabilities that do or do not have issues.
         */
        public VulnerabilitySeveritiesCountArgs hasIssues(Consumer<CgArgBuilder> options) {
            return $_arg("hasIssues", options);
        }

        /**
         * Filter vulnerabilities that do or do not have a resolution.
         */
        public VulnerabilitySeveritiesCountArgs hasResolution() {
            return $_arg("hasResolution");
        }

        /**
         * Filter vulnerabilities that do or do not have a resolution.
         */
        public VulnerabilitySeveritiesCountArgs hasResolution(Consumer<CgArgBuilder> options) {
            return $_arg("hasResolution", options);
        }

        /**
         * Filters vulnerabilities which can or can not be resolved by GitLab Duo Vulnerability Resolution.
         */
        public VulnerabilitySeveritiesCountArgs hasAiResolution() {
            return $_arg("hasAiResolution");
        }

        /**
         * Filters vulnerabilities which can or can not be resolved by GitLab Duo Vulnerability Resolution.
         */
        public VulnerabilitySeveritiesCountArgs hasAiResolution(Consumer<CgArgBuilder> options) {
            return $_arg("hasAiResolution", options);
        }

        /**
         * Filter vulnerabilities by location image. When this filter is present, the response only matches entries for a `reportType` that includes `container_scanning`, `cluster_image_scanning`.
         */
        public VulnerabilitySeveritiesCountArgs image() {
            return $_arg("image");
        }

        /**
         * Filter vulnerabilities by location image. When this filter is present, the response only matches entries for a `reportType` that includes `container_scanning`, `cluster_image_scanning`.
         */
        public VulnerabilitySeveritiesCountArgs image(Consumer<CgArgBuilder> options) {
            return $_arg("image", options);
        }

        /**
         * Filter vulnerabilities by `cluster_agent_id`. Vulnerabilities with a `reportType` of `cluster_image_scanning` are only included with this filter.
         */
        public VulnerabilitySeveritiesCountArgs clusterAgentId() {
            return $_arg("clusterAgentId");
        }

        /**
         * Filter vulnerabilities by `cluster_agent_id`. Vulnerabilities with a `reportType` of `cluster_image_scanning` are only included with this filter.
         */
        public VulnerabilitySeveritiesCountArgs clusterAgentId(Consumer<CgArgBuilder> options) {
            return $_arg("clusterAgentId", options);
        }

        /**
         * Filter vulnerabilities that do or do not have a merge request.
         */
        public VulnerabilitySeveritiesCountArgs hasMergeRequest() {
            return $_arg("hasMergeRequest");
        }

        /**
         * Filter vulnerabilities that do or do not have a merge request.
         */
        public VulnerabilitySeveritiesCountArgs hasMergeRequest(Consumer<CgArgBuilder> options) {
            return $_arg("hasMergeRequest", options);
        }

        /**
         * Filter by dismissal reason.
         */
        public VulnerabilitySeveritiesCountArgs dismissalReason() {
            return $_arg("dismissalReason");
        }

        /**
         * Filter by dismissal reason.
         */
        public VulnerabilitySeveritiesCountArgs dismissalReason(Consumer<CgArgBuilder> options) {
            return $_arg("dismissalReason", options);
        }

        /**
         * Filter vulnerabilities that do or do not have remediations.
         */
        public VulnerabilitySeveritiesCountArgs hasRemediations() {
            return $_arg("hasRemediations");
        }

        /**
         * Filter vulnerabilities that do or do not have remediations.
         */
        public VulnerabilitySeveritiesCountArgs hasRemediations(Consumer<CgArgBuilder> options) {
            return $_arg("hasRemediations", options);
        }

        /**
         * Default value is false. When set to true, the count returned for each severity is capped at a maximum of 1001. Ignored when used along with any argument that requires advanced vulnerability management.
         */
        public VulnerabilitySeveritiesCountArgs capped() {
            return $_arg("capped");
        }

        /**
         * Default value is false. When set to true, the count returned for each severity is capped at a maximum of 1001. Ignored when used along with any argument that requires advanced vulnerability management.
         */
        public VulnerabilitySeveritiesCountArgs capped(Consumer<CgArgBuilder> options) {
            return $_arg("capped", options);
        }

        /**
         * Filter vulnerabilities by identifier name. Ignored when applied on instance security dashboard queries. Introduced in GitLab 17.7: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs identifierName() {
            return $_arg("identifierName");
        }

        /**
         * Filter vulnerabilities by identifier name. Ignored when applied on instance security dashboard queries. Introduced in GitLab 17.7: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs identifierName(Consumer<CgArgBuilder> options) {
            return $_arg("identifierName", options);
        }

        /**
         * Filter vulnerabilities by reachability. Introduced in GitLab 18.2: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs reachability() {
            return $_arg("reachability");
        }

        /**
         * Filter vulnerabilities by reachability. Introduced in GitLab 18.2: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs reachability(Consumer<CgArgBuilder> options) {
            return $_arg("reachability", options);
        }

        /**
         * Filter vulnerabilities by token status. Introduced in GitLab 18.5: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs validityCheck() {
            return $_arg("validityCheck");
        }

        /**
         * Filter vulnerabilities by token status. Introduced in GitLab 18.5: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs validityCheck(Consumer<CgArgBuilder> options) {
            return $_arg("validityCheck", options);
        }

        /**
         * Filter by security policy violations. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.6: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs policyViolations() {
            return $_arg("policyViolations");
        }

        /**
         * Filter by security policy violations. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.6: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs policyViolations(Consumer<CgArgBuilder> options) {
            return $_arg("policyViolations", options);
        }

        /**
         * Filter by policy auto dismissed. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.8: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs policyAutoDismissed() {
            return $_arg("policyAutoDismissed");
        }

        /**
         * Filter by policy auto dismissed. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.8: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs policyAutoDismissed(Consumer<CgArgBuilder> options) {
            return $_arg("policyAutoDismissed", options);
        }

        /**
         * Returns only the vulnerabilities with false positive flag. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.8: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs falsePositive() {
            return $_arg("falsePositive");
        }

        /**
         * Returns only the vulnerabilities with false positive flag. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Introduced in GitLab 18.8: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs falsePositive(Consumer<CgArgBuilder> options) {
            return $_arg("falsePositive", options);
        }

        /**
         * Filter vulnerabilities by tracked ref IDs. To use this argument, you must have advanced search configured, advanced vulnerability management set up and `vulnerabilities_across_contexts` feature flag enabled. Introduced in GitLab 18.11: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs trackedRefIds() {
            return $_arg("trackedRefIds");
        }

        /**
         * Filter vulnerabilities by tracked ref IDs. To use this argument, you must have advanced search configured, advanced vulnerability management set up and `vulnerabilities_across_contexts` feature flag enabled. Introduced in GitLab 18.11: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs trackedRefIds(Consumer<CgArgBuilder> options) {
            return $_arg("trackedRefIds", options);
        }

        /**
         * Filter by tracked ref scope. To use this argument, you must have advanced search configured, advanced vulnerability management set up and `vulnerabilities_across_contexts` feature flag enabled. Introduced in GitLab 18.11: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs trackedRefsScope() {
            return $_arg("trackedRefsScope");
        }

        /**
         * Filter by tracked ref scope. To use this argument, you must have advanced search configured, advanced vulnerability management set up and `vulnerabilities_across_contexts` feature flag enabled. Introduced in GitLab 18.11: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs trackedRefsScope(Consumer<CgArgBuilder> options) {
            return $_arg("trackedRefsScope", options);
        }

        /**
         * Filter vulnerabilities by malware status. When true, returns only malware vulnerabilities (identified by GLAM-* identifiers). When false, returns only non-malware vulnerabilities. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Cannot be combined with `trackedRefsScope: ALL_REFS` or with `trackedRefIds` referring to a non-default-branch ref.
         */
        public VulnerabilitySeveritiesCountArgs malware() {
            return $_arg("malware");
        }

        /**
         * Filter vulnerabilities by malware status. When true, returns only malware vulnerabilities (identified by GLAM-* identifiers). When false, returns only non-malware vulnerabilities. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Not supported on Instance Security Dashboard queries. Cannot be combined with `trackedRefsScope: ALL_REFS` or with `trackedRefIds` referring to a non-default-branch ref.
         */
        public VulnerabilitySeveritiesCountArgs malware(Consumer<CgArgBuilder> options) {
            return $_arg("malware", options);
        }

        /**
         * Filter vulnerabilities by the security attributes of their projects. Up to 20 filters. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Available on group queries only, when the `vulnerability_report_security_attributes_filter` feature flag is enabled. Introduced in GitLab 19.5: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs securityAttributesFilters() {
            return $_arg("securityAttributesFilters");
        }

        /**
         * Filter vulnerabilities by the security attributes of their projects. Up to 20 filters. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Available on group queries only, when the `vulnerability_report_security_attributes_filter` feature flag is enabled. Introduced in GitLab 19.5: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs securityAttributesFilters(Consumer<AttributeFilterInputCgBuilder> selection) {
            return $_arg("securityAttributesFilters", new AttributeFilterInputCgBuilder(), selection);
        }

        /**
         * Filter vulnerabilities by the security attributes of their projects. Up to 20 filters. To use this argument, you must have advanced search configured and advanced vulnerability management set up. Available on group queries only, when the `vulnerability_report_security_attributes_filter` feature flag is enabled. Introduced in GitLab 19.5: Status: Experiment.
         */
        public VulnerabilitySeveritiesCountArgs securityAttributesFilters(Consumer<AttributeFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("securityAttributesFilters", new AttributeFilterInputCgBuilder(), selection, options);
        }
    }

    /**
     * Arguments of <code>vulnerabilityWorkflowExecution</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityWorkflowExecutionArgs extends CgFieldBuilder<VulnerabilityWorkflowExecutionArgs> {

        public VulnerabilityWorkflowExecutionArgs $_addAllArgs() {
            $_arg("executionId");
            $_arg("workflow");
            return this;
        }

        /**
         * Execution identifier. When omitted, returns the latest execution.
         */
        public VulnerabilityWorkflowExecutionArgs executionId() {
            return $_arg("executionId");
        }

        /**
         * Execution identifier. When omitted, returns the latest execution.
         */
        public VulnerabilityWorkflowExecutionArgs executionId(Consumer<CgArgBuilder> options) {
            return $_arg("executionId", options);
        }

        /**
         * Duo workflow associated with the execution.
         */
        public VulnerabilityWorkflowExecutionArgs workflow() {
            return $_arg("workflow");
        }

        /**
         * Duo workflow associated with the execution.
         */
        public VulnerabilityWorkflowExecutionArgs workflow(Consumer<CgArgBuilder> options) {
            return $_arg("workflow", options);
        }
    }

    /**
     * Arguments of <code>webhook</code>. The required ones are always parameters of the method.
     */
    public static class WebhookArgs extends CgFieldBuilder<WebhookArgs> {

        public WebhookArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the project webhook.
         */
        public WebhookArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the project webhook.
         */
        public WebhookArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>wikiPages</code>. The required ones are always parameters of the method.
     */
    public static class WikiPagesArgs extends CgFieldBuilder<WikiPagesArgs> {

        public WikiPagesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("first");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WikiPagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WikiPagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WikiPagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WikiPagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }
    }

    /**
     * Arguments of <code>workItemStateCounts</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemStateCountsArgs extends CgFieldBuilder<WorkItemStateCountsArgs> {

        public WorkItemStateCountsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("in");
            $_arg("ids");
            $_arg("authorUsername");
            $_arg("confidential");
            $_arg("assigneeUsernames");
            $_arg("assigneeWildcardId");
            $_arg("labelName");
            $_arg("milestoneTitle");
            $_arg("milestoneWildcardId");
            $_arg("myReactionEmoji");
            $_arg("iids");
            $_arg("state");
            $_arg("types");
            $_arg("workItemTypeIds");
            $_arg("createdBefore");
            $_arg("createdAfter");
            $_arg("updatedBefore");
            $_arg("updatedAfter");
            $_arg("dueBefore");
            $_arg("dueAfter");
            $_arg("closedBefore");
            $_arg("closedAfter");
            $_arg("subscribed");
            $_arg("not");
            $_arg("or");
            $_arg("hierarchyFilters");
            $_arg("parentIds");
            $_arg("parentWildcardId");
            $_arg("includeDescendantWorkItems");
            $_arg("releaseTag");
            $_arg("releaseTagWildcardId");
            $_arg("crmContactId");
            $_arg("crmOrganizationId");
            $_arg("iid");
            $_arg("sort");
            $_arg("verificationStatusWidget");
            $_arg("requirementLegacyWidget");
            $_arg("healthStatusFilter");
            $_arg("weight");
            $_arg("weightWildcardId");
            $_arg("customField");
            $_arg("status");
            $_arg("iterationId");
            $_arg("iterationWildcardId");
            $_arg("iterationCadenceId");
            return this;
        }

        /**
         * Search query for title or description.
         */
        public WorkItemStateCountsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public WorkItemStateCountsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public WorkItemStateCountsArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public WorkItemStateCountsArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * Filter by global IDs of work items (maximum is 100 IDs).
         */
        public WorkItemStateCountsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter by global IDs of work items (maximum is 100 IDs).
         */
        public WorkItemStateCountsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filter work items by author username.
         */
        public WorkItemStateCountsArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Filter work items by author username.
         */
        public WorkItemStateCountsArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Filter for confidential work items. If `false`, excludes confidential work items. If `true`, returns only confidential work items.
         */
        public WorkItemStateCountsArgs confidential() {
            return $_arg("confidential");
        }

        /**
         * Filter for confidential work items. If `false`, excludes confidential work items. If `true`, returns only confidential work items.
         */
        public WorkItemStateCountsArgs confidential(Consumer<CgArgBuilder> options) {
            return $_arg("confidential", options);
        }

        /**
         * Usernames of users assigned to the work item (maximum is 100 usernames).
         */
        public WorkItemStateCountsArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the work item (maximum is 100 usernames).
         */
        public WorkItemStateCountsArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Filter by assignee wildcard. Incompatible with `assigneeUsernames`.
         */
        public WorkItemStateCountsArgs assigneeWildcardId() {
            return $_arg("assigneeWildcardId");
        }

        /**
         * Filter by assignee wildcard. Incompatible with `assigneeUsernames`.
         */
        public WorkItemStateCountsArgs assigneeWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeWildcardId", options);
        }

        /**
         * Labels applied to the work item (maximum is 100 labels).
         */
        public WorkItemStateCountsArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Labels applied to the work item (maximum is 100 labels).
         */
        public WorkItemStateCountsArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Milestone applied to the work item (maximum is 100 milestones).
         */
        public WorkItemStateCountsArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Milestone applied to the work item (maximum is 100 milestones).
         */
        public WorkItemStateCountsArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter by milestone ID wildcard. Incompatible with `milestoneTitle`.
         */
        public WorkItemStateCountsArgs milestoneWildcardId() {
            return $_arg("milestoneWildcardId");
        }

        /**
         * Filter by milestone ID wildcard. Incompatible with `milestoneTitle`.
         */
        public WorkItemStateCountsArgs milestoneWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneWildcardId", options);
        }

        /**
         * Filter by reaction emoji applied by the current user. Wildcard values `NONE` and `ANY` are supported.
         */
        public WorkItemStateCountsArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user. Wildcard values `NONE` and `ANY` are supported.
         */
        public WorkItemStateCountsArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * List of IIDs of work items. For example, `["1", "2"]` (maximum is 100 IIDs).
         */
        public WorkItemStateCountsArgs iids() {
            return $_arg("iids");
        }

        /**
         * List of IIDs of work items. For example, `["1", "2"]` (maximum is 100 IIDs).
         */
        public WorkItemStateCountsArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Current state of the work item.
         */
        public WorkItemStateCountsArgs state() {
            return $_arg("state");
        }

        /**
         * Current state of the work item.
         */
        public WorkItemStateCountsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Filter work items by the given work item types.
         */
        public WorkItemStateCountsArgs types() {
            return $_arg("types");
        }

        /**
         * Filter work items by the given work item types.
         */
        public WorkItemStateCountsArgs types(Consumer<CgArgBuilder> options) {
            return $_arg("types", options);
        }

        /**
         * Filter work items by work item type global IDs.
         */
        public WorkItemStateCountsArgs workItemTypeIds() {
            return $_arg("workItemTypeIds");
        }

        /**
         * Filter work items by work item type global IDs.
         */
        public WorkItemStateCountsArgs workItemTypeIds(Consumer<CgArgBuilder> options) {
            return $_arg("workItemTypeIds", options);
        }

        /**
         * Work items created before the timestamp.
         */
        public WorkItemStateCountsArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Work items created before the timestamp.
         */
        public WorkItemStateCountsArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Work items created after the timestamp.
         */
        public WorkItemStateCountsArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Work items created after the timestamp.
         */
        public WorkItemStateCountsArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Work items updated before the timestamp.
         */
        public WorkItemStateCountsArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Work items updated before the timestamp.
         */
        public WorkItemStateCountsArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Work items updated after the timestamp.
         */
        public WorkItemStateCountsArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Work items updated after the timestamp.
         */
        public WorkItemStateCountsArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Work items due before the timestamp.
         */
        public WorkItemStateCountsArgs dueBefore() {
            return $_arg("dueBefore");
        }

        /**
         * Work items due before the timestamp.
         */
        public WorkItemStateCountsArgs dueBefore(Consumer<CgArgBuilder> options) {
            return $_arg("dueBefore", options);
        }

        /**
         * Work items due after the timestamp.
         */
        public WorkItemStateCountsArgs dueAfter() {
            return $_arg("dueAfter");
        }

        /**
         * Work items due after the timestamp.
         */
        public WorkItemStateCountsArgs dueAfter(Consumer<CgArgBuilder> options) {
            return $_arg("dueAfter", options);
        }

        /**
         * Work items closed before the date.
         */
        public WorkItemStateCountsArgs closedBefore() {
            return $_arg("closedBefore");
        }

        /**
         * Work items closed before the date.
         */
        public WorkItemStateCountsArgs closedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("closedBefore", options);
        }

        /**
         * Work items closed after the date.
         */
        public WorkItemStateCountsArgs closedAfter() {
            return $_arg("closedAfter");
        }

        /**
         * Work items closed after the date.
         */
        public WorkItemStateCountsArgs closedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("closedAfter", options);
        }

        /**
         * Work items the current user is subscribed to.
         */
        public WorkItemStateCountsArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Work items the current user is subscribed to.
         */
        public WorkItemStateCountsArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * Negated work item arguments.
         */
        public WorkItemStateCountsArgs not() {
            return $_arg("not");
        }

        /**
         * Negated work item arguments.
         */
        public WorkItemStateCountsArgs not(Consumer<NegatedWorkItemFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedWorkItemFilterInputCgBuilder(), selection);
        }

        /**
         * Negated work item arguments.
         */
        public WorkItemStateCountsArgs not(Consumer<NegatedWorkItemFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedWorkItemFilterInputCgBuilder(), selection, options);
        }

        /**
         * List of arguments with inclusive `OR`.
         */
        public WorkItemStateCountsArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive `OR`.
         */
        public WorkItemStateCountsArgs or(Consumer<UnionedWorkItemFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedWorkItemFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive `OR`.
         */
        public WorkItemStateCountsArgs or(Consumer<UnionedWorkItemFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedWorkItemFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filtering options related to the work item hierarchy. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemStateCountsArgs hierarchyFilters() {
            return $_arg("hierarchyFilters");
        }

        /**
         * Filtering options related to the work item hierarchy. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemStateCountsArgs hierarchyFilters(Consumer<HierarchyFilterInputCgBuilder> selection) {
            return $_arg("hierarchyFilters", new HierarchyFilterInputCgBuilder(), selection);
        }

        /**
         * Filtering options related to the work item hierarchy. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemStateCountsArgs hierarchyFilters(Consumer<HierarchyFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("hierarchyFilters", new HierarchyFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter work items by global IDs of their parent items (maximum is 100 IDs).
         */
        public WorkItemStateCountsArgs parentIds() {
            return $_arg("parentIds");
        }

        /**
         * Filter work items by global IDs of their parent items (maximum is 100 IDs).
         */
        public WorkItemStateCountsArgs parentIds(Consumer<CgArgBuilder> options) {
            return $_arg("parentIds", options);
        }

        /**
         * Filter by parent ID wildcard. Incompatible with parentIds. Introduced in GitLab 18.5: Status: Experiment.
         */
        public WorkItemStateCountsArgs parentWildcardId() {
            return $_arg("parentWildcardId");
        }

        /**
         * Filter by parent ID wildcard. Incompatible with parentIds. Introduced in GitLab 18.5: Status: Experiment.
         */
        public WorkItemStateCountsArgs parentWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("parentWildcardId", options);
        }

        /**
         * Whether to include work items of descendant parents when filtering by parent_ids. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemStateCountsArgs includeDescendantWorkItems() {
            return $_arg("includeDescendantWorkItems");
        }

        /**
         * Whether to include work items of descendant parents when filtering by parent_ids. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemStateCountsArgs includeDescendantWorkItems(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendantWorkItems", options);
        }

        /**
         * Release tag associated with the work item's milestone (maximum is 100 tags). Ignored when parent is a group.
         */
        public WorkItemStateCountsArgs releaseTag() {
            return $_arg("releaseTag");
        }

        /**
         * Release tag associated with the work item's milestone (maximum is 100 tags). Ignored when parent is a group.
         */
        public WorkItemStateCountsArgs releaseTag(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTag", options);
        }

        /**
         * Filter by release tag wildcard.
         */
        public WorkItemStateCountsArgs releaseTagWildcardId() {
            return $_arg("releaseTagWildcardId");
        }

        /**
         * Filter by release tag wildcard.
         */
        public WorkItemStateCountsArgs releaseTagWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTagWildcardId", options);
        }

        /**
         * Filter by ID of CRM contact.
         */
        public WorkItemStateCountsArgs crmContactId() {
            return $_arg("crmContactId");
        }

        /**
         * Filter by ID of CRM contact.
         */
        public WorkItemStateCountsArgs crmContactId(Consumer<CgArgBuilder> options) {
            return $_arg("crmContactId", options);
        }

        /**
         * Filter by ID of CRM contact organization.
         */
        public WorkItemStateCountsArgs crmOrganizationId() {
            return $_arg("crmOrganizationId");
        }

        /**
         * Filter by ID of CRM contact organization.
         */
        public WorkItemStateCountsArgs crmOrganizationId(Consumer<CgArgBuilder> options) {
            return $_arg("crmOrganizationId", options);
        }

        /**
         * IID of the work item. For example, "1".
         */
        public WorkItemStateCountsArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the work item. For example, "1".
         */
        public WorkItemStateCountsArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * Sort work items by criteria.
         */
        public WorkItemStateCountsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort work items by criteria.
         */
        public WorkItemStateCountsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Input for verification status widget filter.
         */
        public WorkItemStateCountsArgs verificationStatusWidget() {
            return $_arg("verificationStatusWidget");
        }

        /**
         * Input for verification status widget filter.
         */
        public WorkItemStateCountsArgs verificationStatusWidget(Consumer<VerificationStatusFilterInputCgBuilder> selection) {
            return $_arg("verificationStatusWidget", new VerificationStatusFilterInputCgBuilder(), selection);
        }

        /**
         * Input for verification status widget filter.
         */
        public WorkItemStateCountsArgs verificationStatusWidget(Consumer<VerificationStatusFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("verificationStatusWidget", new VerificationStatusFilterInputCgBuilder(), selection, options);
        }

        /**
         * Input for legacy requirement widget filter. Deprecated in GitLab 15.9: Use work item IID filter instead.
         *
         * @deprecated Use work item IID filter instead. Deprecated in GitLab 15.9.
         */
        @Deprecated
        public WorkItemStateCountsArgs requirementLegacyWidget() {
            return $_arg("requirementLegacyWidget");
        }

        /**
         * Input for legacy requirement widget filter. Deprecated in GitLab 15.9: Use work item IID filter instead.
         *
         * @deprecated Use work item IID filter instead. Deprecated in GitLab 15.9.
         */
        @Deprecated
        public WorkItemStateCountsArgs requirementLegacyWidget(Consumer<RequirementLegacyFilterInputCgBuilder> selection) {
            return $_arg("requirementLegacyWidget", new RequirementLegacyFilterInputCgBuilder(), selection);
        }

        /**
         * Input for legacy requirement widget filter. Deprecated in GitLab 15.9: Use work item IID filter instead.
         *
         * @deprecated Use work item IID filter instead. Deprecated in GitLab 15.9.
         */
        @Deprecated
        public WorkItemStateCountsArgs requirementLegacyWidget(Consumer<RequirementLegacyFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("requirementLegacyWidget", new RequirementLegacyFilterInputCgBuilder(), selection, options);
        }

        /**
         * Health status of the work item, "none" and "any" values are supported.
         */
        public WorkItemStateCountsArgs healthStatusFilter() {
            return $_arg("healthStatusFilter");
        }

        /**
         * Health status of the work item, "none" and "any" values are supported.
         */
        public WorkItemStateCountsArgs healthStatusFilter(Consumer<CgArgBuilder> options) {
            return $_arg("healthStatusFilter", options);
        }

        /**
         * Weight applied to the work item, "none" and "any" values are supported.
         */
        public WorkItemStateCountsArgs weight() {
            return $_arg("weight");
        }

        /**
         * Weight applied to the work item, "none" and "any" values are supported.
         */
        public WorkItemStateCountsArgs weight(Consumer<CgArgBuilder> options) {
            return $_arg("weight", options);
        }

        /**
         * Filter by weight ID wildcard. Incompatible with weight.
         */
        public WorkItemStateCountsArgs weightWildcardId() {
            return $_arg("weightWildcardId");
        }

        /**
         * Filter by weight ID wildcard. Incompatible with weight.
         */
        public WorkItemStateCountsArgs weightWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("weightWildcardId", options);
        }

        /**
         * Filter by custom fields (maximum is 100 fields). Introduced in GitLab 17.10: Status: Experiment.
         */
        public WorkItemStateCountsArgs customField() {
            return $_arg("customField");
        }

        /**
         * Filter by custom fields (maximum is 100 fields). Introduced in GitLab 17.10: Status: Experiment.
         */
        public WorkItemStateCountsArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
        }

        /**
         * Filter by custom fields (maximum is 100 fields). Introduced in GitLab 17.10: Status: Experiment.
         */
        public WorkItemStateCountsArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public WorkItemStateCountsArgs status() {
            return $_arg("status");
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public WorkItemStateCountsArgs status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection) {
            return $_arg("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection);
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public WorkItemStateCountsArgs status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection, options);
        }

        /**
         * List of iteration Global IDs applied to the issue (maximum is 100 IDs).
         */
        public WorkItemStateCountsArgs iterationId() {
            return $_arg("iterationId");
        }

        /**
         * List of iteration Global IDs applied to the issue (maximum is 100 IDs).
         */
        public WorkItemStateCountsArgs iterationId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationId", options);
        }

        /**
         * Filter by iteration ID wildcard.
         */
        public WorkItemStateCountsArgs iterationWildcardId() {
            return $_arg("iterationWildcardId");
        }

        /**
         * Filter by iteration ID wildcard.
         */
        public WorkItemStateCountsArgs iterationWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationWildcardId", options);
        }

        /**
         * Filter by a list of iteration cadence IDs (maximum is 100 IDs).
         */
        public WorkItemStateCountsArgs iterationCadenceId() {
            return $_arg("iterationCadenceId");
        }

        /**
         * Filter by a list of iteration cadence IDs (maximum is 100 IDs).
         */
        public WorkItemStateCountsArgs iterationCadenceId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationCadenceId", options);
        }
    }

    /**
     * Arguments of <code>workItemTypes</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemTypesArgs extends CgFieldBuilder<WorkItemTypesArgs> {

        public WorkItemTypesArgs $_addAllArgs() {
            $_arg("name");
            $_arg("onlyAvailable");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter work item types by the given name. Deprecated in GitLab 19.0: Name-based filtering is no longer supported with introduction of configurable work item types in 19.0.
         *
         * @deprecated Name-based filtering is no longer supported with introduction of configurable work item types in 19.0. Deprecated in GitLab 19.0.
         */
        @Deprecated
        public WorkItemTypesArgs name() {
            return $_arg("name");
        }

        /**
         * Filter work item types by the given name. Deprecated in GitLab 19.0: Name-based filtering is no longer supported with introduction of configurable work item types in 19.0.
         *
         * @deprecated Name-based filtering is no longer supported with introduction of configurable work item types in 19.0. Deprecated in GitLab 19.0.
         */
        @Deprecated
        public WorkItemTypesArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * When true, returns only the available work item types for the current user. This experimental field will be removed in 19.0. Use canUserCreateItems and isFilterableListView fields from the WorkItemTypes API instead. Introduced in GitLab 18.6: Status: Experiment.
         */
        public WorkItemTypesArgs onlyAvailable() {
            return $_arg("onlyAvailable");
        }

        /**
         * When true, returns only the available work item types for the current user. This experimental field will be removed in 19.0. Use canUserCreateItems and isFilterableListView fields from the WorkItemTypes API instead. Introduced in GitLab 18.6: Status: Experiment.
         */
        public WorkItemTypesArgs onlyAvailable(Consumer<CgArgBuilder> options) {
            return $_arg("onlyAvailable", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemTypesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemTypesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemTypesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemTypesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemTypesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemTypesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemTypesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemTypesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>workItems</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemsArgs extends CgFieldBuilder<WorkItemsArgs> {

        public WorkItemsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("in");
            $_arg("ids");
            $_arg("authorUsername");
            $_arg("confidential");
            $_arg("assigneeUsernames");
            $_arg("assigneeWildcardId");
            $_arg("labelName");
            $_arg("milestoneTitle");
            $_arg("milestoneWildcardId");
            $_arg("myReactionEmoji");
            $_arg("iids");
            $_arg("state");
            $_arg("types");
            $_arg("workItemTypeIds");
            $_arg("createdBefore");
            $_arg("createdAfter");
            $_arg("updatedBefore");
            $_arg("updatedAfter");
            $_arg("dueBefore");
            $_arg("dueAfter");
            $_arg("closedBefore");
            $_arg("closedAfter");
            $_arg("subscribed");
            $_arg("not");
            $_arg("or");
            $_arg("hierarchyFilters");
            $_arg("parentIds");
            $_arg("parentWildcardId");
            $_arg("includeDescendantWorkItems");
            $_arg("releaseTag");
            $_arg("releaseTagWildcardId");
            $_arg("crmContactId");
            $_arg("crmOrganizationId");
            $_arg("iid");
            $_arg("sort");
            $_arg("verificationStatusWidget");
            $_arg("requirementLegacyWidget");
            $_arg("healthStatusFilter");
            $_arg("weight");
            $_arg("weightWildcardId");
            $_arg("customField");
            $_arg("status");
            $_arg("iterationId");
            $_arg("iterationWildcardId");
            $_arg("iterationCadenceId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for title or description.
         */
        public WorkItemsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public WorkItemsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public WorkItemsArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public WorkItemsArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * Filter by global IDs of work items (maximum is 100 IDs).
         */
        public WorkItemsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter by global IDs of work items (maximum is 100 IDs).
         */
        public WorkItemsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filter work items by author username.
         */
        public WorkItemsArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Filter work items by author username.
         */
        public WorkItemsArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Filter for confidential work items. If `false`, excludes confidential work items. If `true`, returns only confidential work items.
         */
        public WorkItemsArgs confidential() {
            return $_arg("confidential");
        }

        /**
         * Filter for confidential work items. If `false`, excludes confidential work items. If `true`, returns only confidential work items.
         */
        public WorkItemsArgs confidential(Consumer<CgArgBuilder> options) {
            return $_arg("confidential", options);
        }

        /**
         * Usernames of users assigned to the work item (maximum is 100 usernames).
         */
        public WorkItemsArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the work item (maximum is 100 usernames).
         */
        public WorkItemsArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Filter by assignee wildcard. Incompatible with `assigneeUsernames`.
         */
        public WorkItemsArgs assigneeWildcardId() {
            return $_arg("assigneeWildcardId");
        }

        /**
         * Filter by assignee wildcard. Incompatible with `assigneeUsernames`.
         */
        public WorkItemsArgs assigneeWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeWildcardId", options);
        }

        /**
         * Labels applied to the work item (maximum is 100 labels).
         */
        public WorkItemsArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Labels applied to the work item (maximum is 100 labels).
         */
        public WorkItemsArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Milestone applied to the work item (maximum is 100 milestones).
         */
        public WorkItemsArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Milestone applied to the work item (maximum is 100 milestones).
         */
        public WorkItemsArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter by milestone ID wildcard. Incompatible with `milestoneTitle`.
         */
        public WorkItemsArgs milestoneWildcardId() {
            return $_arg("milestoneWildcardId");
        }

        /**
         * Filter by milestone ID wildcard. Incompatible with `milestoneTitle`.
         */
        public WorkItemsArgs milestoneWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneWildcardId", options);
        }

        /**
         * Filter by reaction emoji applied by the current user. Wildcard values `NONE` and `ANY` are supported.
         */
        public WorkItemsArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user. Wildcard values `NONE` and `ANY` are supported.
         */
        public WorkItemsArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * List of IIDs of work items. For example, `["1", "2"]` (maximum is 100 IIDs).
         */
        public WorkItemsArgs iids() {
            return $_arg("iids");
        }

        /**
         * List of IIDs of work items. For example, `["1", "2"]` (maximum is 100 IIDs).
         */
        public WorkItemsArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Current state of the work item.
         */
        public WorkItemsArgs state() {
            return $_arg("state");
        }

        /**
         * Current state of the work item.
         */
        public WorkItemsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Filter work items by the given work item types.
         */
        public WorkItemsArgs types() {
            return $_arg("types");
        }

        /**
         * Filter work items by the given work item types.
         */
        public WorkItemsArgs types(Consumer<CgArgBuilder> options) {
            return $_arg("types", options);
        }

        /**
         * Filter work items by work item type global IDs.
         */
        public WorkItemsArgs workItemTypeIds() {
            return $_arg("workItemTypeIds");
        }

        /**
         * Filter work items by work item type global IDs.
         */
        public WorkItemsArgs workItemTypeIds(Consumer<CgArgBuilder> options) {
            return $_arg("workItemTypeIds", options);
        }

        /**
         * Work items created before the timestamp.
         */
        public WorkItemsArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Work items created before the timestamp.
         */
        public WorkItemsArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Work items created after the timestamp.
         */
        public WorkItemsArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Work items created after the timestamp.
         */
        public WorkItemsArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Work items updated before the timestamp.
         */
        public WorkItemsArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Work items updated before the timestamp.
         */
        public WorkItemsArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Work items updated after the timestamp.
         */
        public WorkItemsArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Work items updated after the timestamp.
         */
        public WorkItemsArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Work items due before the timestamp.
         */
        public WorkItemsArgs dueBefore() {
            return $_arg("dueBefore");
        }

        /**
         * Work items due before the timestamp.
         */
        public WorkItemsArgs dueBefore(Consumer<CgArgBuilder> options) {
            return $_arg("dueBefore", options);
        }

        /**
         * Work items due after the timestamp.
         */
        public WorkItemsArgs dueAfter() {
            return $_arg("dueAfter");
        }

        /**
         * Work items due after the timestamp.
         */
        public WorkItemsArgs dueAfter(Consumer<CgArgBuilder> options) {
            return $_arg("dueAfter", options);
        }

        /**
         * Work items closed before the date.
         */
        public WorkItemsArgs closedBefore() {
            return $_arg("closedBefore");
        }

        /**
         * Work items closed before the date.
         */
        public WorkItemsArgs closedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("closedBefore", options);
        }

        /**
         * Work items closed after the date.
         */
        public WorkItemsArgs closedAfter() {
            return $_arg("closedAfter");
        }

        /**
         * Work items closed after the date.
         */
        public WorkItemsArgs closedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("closedAfter", options);
        }

        /**
         * Work items the current user is subscribed to.
         */
        public WorkItemsArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Work items the current user is subscribed to.
         */
        public WorkItemsArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * Negated work item arguments.
         */
        public WorkItemsArgs not() {
            return $_arg("not");
        }

        /**
         * Negated work item arguments.
         */
        public WorkItemsArgs not(Consumer<NegatedWorkItemFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedWorkItemFilterInputCgBuilder(), selection);
        }

        /**
         * Negated work item arguments.
         */
        public WorkItemsArgs not(Consumer<NegatedWorkItemFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedWorkItemFilterInputCgBuilder(), selection, options);
        }

        /**
         * List of arguments with inclusive `OR`.
         */
        public WorkItemsArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive `OR`.
         */
        public WorkItemsArgs or(Consumer<UnionedWorkItemFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedWorkItemFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive `OR`.
         */
        public WorkItemsArgs or(Consumer<UnionedWorkItemFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedWorkItemFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filtering options related to the work item hierarchy. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemsArgs hierarchyFilters() {
            return $_arg("hierarchyFilters");
        }

        /**
         * Filtering options related to the work item hierarchy. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemsArgs hierarchyFilters(Consumer<HierarchyFilterInputCgBuilder> selection) {
            return $_arg("hierarchyFilters", new HierarchyFilterInputCgBuilder(), selection);
        }

        /**
         * Filtering options related to the work item hierarchy. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemsArgs hierarchyFilters(Consumer<HierarchyFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("hierarchyFilters", new HierarchyFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter work items by global IDs of their parent items (maximum is 100 IDs).
         */
        public WorkItemsArgs parentIds() {
            return $_arg("parentIds");
        }

        /**
         * Filter work items by global IDs of their parent items (maximum is 100 IDs).
         */
        public WorkItemsArgs parentIds(Consumer<CgArgBuilder> options) {
            return $_arg("parentIds", options);
        }

        /**
         * Filter by parent ID wildcard. Incompatible with parentIds. Introduced in GitLab 18.5: Status: Experiment.
         */
        public WorkItemsArgs parentWildcardId() {
            return $_arg("parentWildcardId");
        }

        /**
         * Filter by parent ID wildcard. Incompatible with parentIds. Introduced in GitLab 18.5: Status: Experiment.
         */
        public WorkItemsArgs parentWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("parentWildcardId", options);
        }

        /**
         * Whether to include work items of descendant parents when filtering by parent_ids. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemsArgs includeDescendantWorkItems() {
            return $_arg("includeDescendantWorkItems");
        }

        /**
         * Whether to include work items of descendant parents when filtering by parent_ids. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemsArgs includeDescendantWorkItems(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendantWorkItems", options);
        }

        /**
         * Release tag associated with the work item's milestone (maximum is 100 tags). Ignored when parent is a group.
         */
        public WorkItemsArgs releaseTag() {
            return $_arg("releaseTag");
        }

        /**
         * Release tag associated with the work item's milestone (maximum is 100 tags). Ignored when parent is a group.
         */
        public WorkItemsArgs releaseTag(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTag", options);
        }

        /**
         * Filter by release tag wildcard.
         */
        public WorkItemsArgs releaseTagWildcardId() {
            return $_arg("releaseTagWildcardId");
        }

        /**
         * Filter by release tag wildcard.
         */
        public WorkItemsArgs releaseTagWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTagWildcardId", options);
        }

        /**
         * Filter by ID of CRM contact.
         */
        public WorkItemsArgs crmContactId() {
            return $_arg("crmContactId");
        }

        /**
         * Filter by ID of CRM contact.
         */
        public WorkItemsArgs crmContactId(Consumer<CgArgBuilder> options) {
            return $_arg("crmContactId", options);
        }

        /**
         * Filter by ID of CRM contact organization.
         */
        public WorkItemsArgs crmOrganizationId() {
            return $_arg("crmOrganizationId");
        }

        /**
         * Filter by ID of CRM contact organization.
         */
        public WorkItemsArgs crmOrganizationId(Consumer<CgArgBuilder> options) {
            return $_arg("crmOrganizationId", options);
        }

        /**
         * IID of the work item. For example, "1".
         */
        public WorkItemsArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the work item. For example, "1".
         */
        public WorkItemsArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * Sort work items by criteria.
         */
        public WorkItemsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort work items by criteria.
         */
        public WorkItemsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Input for verification status widget filter.
         */
        public WorkItemsArgs verificationStatusWidget() {
            return $_arg("verificationStatusWidget");
        }

        /**
         * Input for verification status widget filter.
         */
        public WorkItemsArgs verificationStatusWidget(Consumer<VerificationStatusFilterInputCgBuilder> selection) {
            return $_arg("verificationStatusWidget", new VerificationStatusFilterInputCgBuilder(), selection);
        }

        /**
         * Input for verification status widget filter.
         */
        public WorkItemsArgs verificationStatusWidget(Consumer<VerificationStatusFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("verificationStatusWidget", new VerificationStatusFilterInputCgBuilder(), selection, options);
        }

        /**
         * Input for legacy requirement widget filter. Deprecated in GitLab 15.9: Use work item IID filter instead.
         *
         * @deprecated Use work item IID filter instead. Deprecated in GitLab 15.9.
         */
        @Deprecated
        public WorkItemsArgs requirementLegacyWidget() {
            return $_arg("requirementLegacyWidget");
        }

        /**
         * Input for legacy requirement widget filter. Deprecated in GitLab 15.9: Use work item IID filter instead.
         *
         * @deprecated Use work item IID filter instead. Deprecated in GitLab 15.9.
         */
        @Deprecated
        public WorkItemsArgs requirementLegacyWidget(Consumer<RequirementLegacyFilterInputCgBuilder> selection) {
            return $_arg("requirementLegacyWidget", new RequirementLegacyFilterInputCgBuilder(), selection);
        }

        /**
         * Input for legacy requirement widget filter. Deprecated in GitLab 15.9: Use work item IID filter instead.
         *
         * @deprecated Use work item IID filter instead. Deprecated in GitLab 15.9.
         */
        @Deprecated
        public WorkItemsArgs requirementLegacyWidget(Consumer<RequirementLegacyFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("requirementLegacyWidget", new RequirementLegacyFilterInputCgBuilder(), selection, options);
        }

        /**
         * Health status of the work item, "none" and "any" values are supported.
         */
        public WorkItemsArgs healthStatusFilter() {
            return $_arg("healthStatusFilter");
        }

        /**
         * Health status of the work item, "none" and "any" values are supported.
         */
        public WorkItemsArgs healthStatusFilter(Consumer<CgArgBuilder> options) {
            return $_arg("healthStatusFilter", options);
        }

        /**
         * Weight applied to the work item, "none" and "any" values are supported.
         */
        public WorkItemsArgs weight() {
            return $_arg("weight");
        }

        /**
         * Weight applied to the work item, "none" and "any" values are supported.
         */
        public WorkItemsArgs weight(Consumer<CgArgBuilder> options) {
            return $_arg("weight", options);
        }

        /**
         * Filter by weight ID wildcard. Incompatible with weight.
         */
        public WorkItemsArgs weightWildcardId() {
            return $_arg("weightWildcardId");
        }

        /**
         * Filter by weight ID wildcard. Incompatible with weight.
         */
        public WorkItemsArgs weightWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("weightWildcardId", options);
        }

        /**
         * Filter by custom fields (maximum is 100 fields). Introduced in GitLab 17.10: Status: Experiment.
         */
        public WorkItemsArgs customField() {
            return $_arg("customField");
        }

        /**
         * Filter by custom fields (maximum is 100 fields). Introduced in GitLab 17.10: Status: Experiment.
         */
        public WorkItemsArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
        }

        /**
         * Filter by custom fields (maximum is 100 fields). Introduced in GitLab 17.10: Status: Experiment.
         */
        public WorkItemsArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public WorkItemsArgs status() {
            return $_arg("status");
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public WorkItemsArgs status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection) {
            return $_arg("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection);
        }

        /**
         * Filter by status. Introduced in GitLab 18.0: Status: Experiment.
         */
        public WorkItemsArgs status(Consumer<WorkItemWidgetStatusFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("status", new WorkItemWidgetStatusFilterInputCgBuilder(), selection, options);
        }

        /**
         * List of iteration Global IDs applied to the issue (maximum is 100 IDs).
         */
        public WorkItemsArgs iterationId() {
            return $_arg("iterationId");
        }

        /**
         * List of iteration Global IDs applied to the issue (maximum is 100 IDs).
         */
        public WorkItemsArgs iterationId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationId", options);
        }

        /**
         * Filter by iteration ID wildcard.
         */
        public WorkItemsArgs iterationWildcardId() {
            return $_arg("iterationWildcardId");
        }

        /**
         * Filter by iteration ID wildcard.
         */
        public WorkItemsArgs iterationWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationWildcardId", options);
        }

        /**
         * Filter by a list of iteration cadence IDs (maximum is 100 IDs).
         */
        public WorkItemsArgs iterationCadenceId() {
            return $_arg("iterationCadenceId");
        }

        /**
         * Filter by a list of iteration cadence IDs (maximum is 100 IDs).
         */
        public WorkItemsArgs iterationCadenceId(Consumer<CgArgBuilder> options) {
            return $_arg("iterationCadenceId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

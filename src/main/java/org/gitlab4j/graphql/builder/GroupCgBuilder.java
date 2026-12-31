package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class GroupCgBuilder extends CgTypeBuilder<GroupCgBuilder> {

    public GroupCgBuilder() {
        super("Group");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupCgBuilder $_addAllFields() {
        $_field("achievementsPath");
        $_field("actualRepositorySizeLimit");
        $_field("actualSizeLimit");
        $_field("additionalPurchasedStorageSize");
        $_field("adminEditPath");
        $_field("adminShowPath");
        $_field("allowStaleRunnerPruning");
        $_field("archived");
        $_field("autoDevopsEnabled");
        $_field("avatarUrl");
        $_field("billableMembersCount");
        $_field("containerRepositoriesCount");
        $_field("containsLockedProjects");
        $_field("createdAt");
        $_field("crossProjectPipelineAvailable");
        $_field("dependencyProxyBlobCount");
        $_field("dependencyProxyImageCount");
        $_field("dependencyProxyImagePrefix");
        $_field("dependencyProxyTotalSize");
        $_field("dependencyProxyTotalSizeBytes");
        $_field("descendantGroupsCount");
        $_field("description");
        $_field("descriptionHtml");
        $_field("editPath");
        $_field("emailsDisabled");
        $_field("emailsEnabled");
        $_field("enforceFreeUserCap");
        $_field("fullName");
        $_field("fullPath");
        $_field("groupMembersCount");
        $_field("id");
        $_field("isLinkedToSubscription");
        $_field("isSelfArchived");
        $_field("lfsEnabled");
        $_field("lockMathRenderingLimitsEnabled");
        $_field("mathRenderingLimitsEnabled");
        $_field("mentionsDisabled");
        $_field("name");
        $_field("path");
        $_field("projectCreationLevel");
        $_field("projectsCount");
        $_field("repositorySizeExcessProjectCount");
        $_field("requestAccessEnabled");
        $_field("requireTwoFactorAuthentication");
        $_field("shareWithGroupLock");
        $_field("sharedRunnersSetting");
        $_field("storageSizeLimit");
        $_field("subgroupCreationLevel");
        $_field("totalRepositorySize");
        $_field("totalRepositorySizeExcess");
        $_field("twoFactorGracePeriod");
        $_field("updatedAt");
        $_field("visibility");
        $_field("webPath");
        $_field("webUrl");
        return this;
    }

    /**
     * Achievements for the namespace.
     */
    public GroupCgBuilder achievements(Consumer<AchievementConnectionCgBuilder> selection) {
        return $_field("achievements", new AchievementConnectionCgBuilder(), selection);
    }

    /**
     * Achievements for the namespace.
     */
    public GroupCgBuilder achievements(AchievementConnectionCgBuilder selection) {
        return $_field("achievements", selection);
    }

    /**
     * Achievements for the namespace.
     */
    public GroupCgBuilder achievements(Consumer<AchievementConnectionCgBuilder> selection, Consumer<AchievementsArgs> options) {
        return $_field("achievements", new AchievementConnectionCgBuilder(), selection, new AchievementsArgs(), options);
    }

    /**
     * Achievements for the namespace.
     */
    public GroupCgBuilder achievements(AchievementConnectionCgBuilder selection, Consumer<AchievementsArgs> options) {
        return $_field("achievements", selection, new AchievementsArgs(), options);
    }

    /**
     * Path for the namespace's achievements. Returns `null` if the namespace is not a group.
     */
    public GroupCgBuilder achievementsPath() {
        return $_field("achievementsPath");
    }

    /**
     * Path for the namespace's achievements. Returns `null` if the namespace is not a group.
     */
    public GroupCgBuilder achievementsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("achievementsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size limit for repositories in the namespace in bytes. This limit only applies to namespaces under Project limit enforcement.
     */
    public GroupCgBuilder actualRepositorySizeLimit() {
        return $_field("actualRepositorySizeLimit");
    }

    /**
     * Size limit for repositories in the namespace in bytes. This limit only applies to namespaces under Project limit enforcement.
     */
    public GroupCgBuilder actualRepositorySizeLimit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actualRepositorySizeLimit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The actual storage size limit (in bytes) based on the enforcement type of either repository or namespace. This limit is agnostic of enforcement type.
     */
    public GroupCgBuilder actualSizeLimit() {
        return $_field("actualSizeLimit");
    }

    /**
     * The actual storage size limit (in bytes) based on the enforcement type of either repository or namespace. This limit is agnostic of enforcement type.
     */
    public GroupCgBuilder actualSizeLimit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actualSizeLimit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Users in the namespace hierarchy that add-ons are applicable for. This only applies to root namespaces. Introduced in GitLab 16.5: Status: Experiment.
     */
    public GroupCgBuilder addOnEligibleUsers(Consumer<AddOnUserConnectionCgBuilder> selection) {
        return $_field("addOnEligibleUsers", new AddOnUserConnectionCgBuilder(), selection);
    }

    /**
     * Users in the namespace hierarchy that add-ons are applicable for. This only applies to root namespaces. Introduced in GitLab 16.5: Status: Experiment.
     */
    public GroupCgBuilder addOnEligibleUsers(AddOnUserConnectionCgBuilder selection) {
        return $_field("addOnEligibleUsers", selection);
    }

    /**
     * Users in the namespace hierarchy that add-ons are applicable for. This only applies to root namespaces. Introduced in GitLab 16.5: Status: Experiment.
     */
    public GroupCgBuilder addOnEligibleUsers(Consumer<AddOnUserConnectionCgBuilder> selection, Consumer<AddOnEligibleUsersArgs> options) {
        return $_field("addOnEligibleUsers", new AddOnUserConnectionCgBuilder(), selection, new AddOnEligibleUsersArgs(), options);
    }

    /**
     * Users in the namespace hierarchy that add-ons are applicable for. This only applies to root namespaces. Introduced in GitLab 16.5: Status: Experiment.
     */
    public GroupCgBuilder addOnEligibleUsers(AddOnUserConnectionCgBuilder selection, Consumer<AddOnEligibleUsersArgs> options) {
        return $_field("addOnEligibleUsers", selection, new AddOnEligibleUsersArgs(), options);
    }

    /**
     * Additional storage purchased for the root namespace in bytes.
     */
    public GroupCgBuilder additionalPurchasedStorageSize() {
        return $_field("additionalPurchasedStorageSize");
    }

    /**
     * Additional storage purchased for the root namespace in bytes.
     */
    public GroupCgBuilder additionalPurchasedStorageSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("additionalPurchasedStorageSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Admin path for editing group. Only available to admins.
     */
    public GroupCgBuilder adminEditPath() {
        return $_field("adminEditPath");
    }

    /**
     * Admin path for editing group. Only available to admins.
     */
    public GroupCgBuilder adminEditPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminEditPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Admin path of the group. Only available to admins.
     */
    public GroupCgBuilder adminShowPath() {
        return $_field("adminShowPath");
    }

    /**
     * Admin path of the group. Only available to admins.
     */
    public GroupCgBuilder adminShowPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminShowPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether AI audit events are stored for the group. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GroupCgBuilder aiAuditEventsStorageEnabled() {
        return $_field("aiAuditEventsStorageEnabled");
    }

    /**
     * Indicates whether AI audit events are stored for the group. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GroupCgBuilder aiAuditEventsStorageEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiAuditEventsStorageEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of allowed or denied domains for AI features. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder aiDomainSettings(Consumer<StringConnectionCgBuilder> selection) {
        return $_field("aiDomainSettings", new StringConnectionCgBuilder(), selection);
    }

    /**
     * List of allowed or denied domains for AI features. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder aiDomainSettings(StringConnectionCgBuilder selection) {
        return $_field("aiDomainSettings", selection);
    }

    /**
     * List of allowed or denied domains for AI features. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder aiDomainSettings(Consumer<StringConnectionCgBuilder> selection, Consumer<AiDomainSettingsArgs> options) {
        return $_field("aiDomainSettings", new StringConnectionCgBuilder(), selection, new AiDomainSettingsArgs(), options);
    }

    /**
     * List of allowed or denied domains for AI features. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder aiDomainSettings(StringConnectionCgBuilder selection, Consumer<AiDomainSettingsArgs> options) {
        return $_field("aiDomainSettings", selection, new AiDomainSettingsArgs(), options);
    }

    /**
     * Aggregated AI governance dashboard metrics. Returns null when the `ai_governance_dashboard` feature flag is disabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder aiGovernanceMetrics(Consumer<AiGovernanceMetricsCgBuilder> selection) {
        return $_field("aiGovernanceMetrics", new AiGovernanceMetricsCgBuilder(), selection);
    }

    /**
     * Aggregated AI governance dashboard metrics. Returns null when the `ai_governance_dashboard` feature flag is disabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder aiGovernanceMetrics(AiGovernanceMetricsCgBuilder selection) {
        return $_field("aiGovernanceMetrics", selection);
    }

    /**
     * Aggregated AI governance dashboard metrics. Returns null when the `ai_governance_dashboard` feature flag is disabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder aiGovernanceMetrics(Consumer<AiGovernanceMetricsCgBuilder> selection, Consumer<AiGovernanceMetricsArgs> options) {
        return $_field("aiGovernanceMetrics", new AiGovernanceMetricsCgBuilder(), selection, new AiGovernanceMetricsArgs(), options);
    }

    /**
     * Aggregated AI governance dashboard metrics. Returns null when the `ai_governance_dashboard` feature flag is disabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder aiGovernanceMetrics(AiGovernanceMetricsCgBuilder selection, Consumer<AiGovernanceMetricsArgs> options) {
        return $_field("aiGovernanceMetrics", selection, new AiGovernanceMetricsArgs(), options);
    }

    /**
     * AI sessions for the group, from GitLab Duo and external agents. Returns no sessions when the `ai_governance_sessions_api` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder aiGovernanceSessions(Consumer<AiGovernanceSessionConnectionCgBuilder> selection) {
        return $_field("aiGovernanceSessions", new AiGovernanceSessionConnectionCgBuilder(), selection);
    }

    /**
     * AI sessions for the group, from GitLab Duo and external agents. Returns no sessions when the `ai_governance_sessions_api` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder aiGovernanceSessions(AiGovernanceSessionConnectionCgBuilder selection) {
        return $_field("aiGovernanceSessions", selection);
    }

    /**
     * AI sessions for the group, from GitLab Duo and external agents. Returns no sessions when the `ai_governance_sessions_api` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder aiGovernanceSessions(Consumer<AiGovernanceSessionConnectionCgBuilder> selection, Consumer<AiGovernanceSessionsArgs> options) {
        return $_field("aiGovernanceSessions", new AiGovernanceSessionConnectionCgBuilder(), selection, new AiGovernanceSessionsArgs(), options);
    }

    /**
     * AI sessions for the group, from GitLab Duo and external agents. Returns no sessions when the `ai_governance_sessions_api` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder aiGovernanceSessions(AiGovernanceSessionConnectionCgBuilder selection, Consumer<AiGovernanceSessionsArgs> options) {
        return $_field("aiGovernanceSessions", selection, new AiGovernanceSessionsArgs(), options);
    }

    /**
     * Top tools invoked by AI agents, with invocation counts. Returns null when the `ai_governance_dashboard` or `ai_governance_tool_calls` feature flag is disabled or when ClickHouse is not enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder aiGovernanceToolCalls(Consumer<AiGovernanceToolCallsReportCgBuilder> selection) {
        return $_field("aiGovernanceToolCalls", new AiGovernanceToolCallsReportCgBuilder(), selection);
    }

    /**
     * Top tools invoked by AI agents, with invocation counts. Returns null when the `ai_governance_dashboard` or `ai_governance_tool_calls` feature flag is disabled or when ClickHouse is not enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder aiGovernanceToolCalls(AiGovernanceToolCallsReportCgBuilder selection) {
        return $_field("aiGovernanceToolCalls", selection);
    }

    /**
     * Top tools invoked by AI agents, with invocation counts. Returns null when the `ai_governance_dashboard` or `ai_governance_tool_calls` feature flag is disabled or when ClickHouse is not enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder aiGovernanceToolCalls(Consumer<AiGovernanceToolCallsReportCgBuilder> selection, Consumer<AiGovernanceToolCallsArgs> options) {
        return $_field("aiGovernanceToolCalls", new AiGovernanceToolCallsReportCgBuilder(), selection, new AiGovernanceToolCallsArgs(), options);
    }

    /**
     * Top tools invoked by AI agents, with invocation counts. Returns null when the `ai_governance_dashboard` or `ai_governance_tool_calls` feature flag is disabled or when ClickHouse is not enabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder aiGovernanceToolCalls(AiGovernanceToolCallsReportCgBuilder selection, Consumer<AiGovernanceToolCallsArgs> options) {
        return $_field("aiGovernanceToolCalls", selection, new AiGovernanceToolCallsArgs(), options);
    }

    /**
     * AI-related metrics. Introduced in GitLab 16.11: Status: Experiment.
     */
    public GroupCgBuilder aiMetrics(Consumer<AiMetricsCgBuilder> selection) {
        return $_field("aiMetrics", new AiMetricsCgBuilder(), selection);
    }

    /**
     * AI-related metrics. Introduced in GitLab 16.11: Status: Experiment.
     */
    public GroupCgBuilder aiMetrics(AiMetricsCgBuilder selection) {
        return $_field("aiMetrics", selection);
    }

    /**
     * AI-related metrics. Introduced in GitLab 16.11: Status: Experiment.
     */
    public GroupCgBuilder aiMetrics(Consumer<AiMetricsCgBuilder> selection, Consumer<AiMetricsArgs> options) {
        return $_field("aiMetrics", new AiMetricsCgBuilder(), selection, new AiMetricsArgs(), options);
    }

    /**
     * AI-related metrics. Introduced in GitLab 16.11: Status: Experiment.
     */
    public GroupCgBuilder aiMetrics(AiMetricsCgBuilder selection, Consumer<AiMetricsArgs> options) {
        return $_field("aiMetrics", selection, new AiMetricsArgs(), options);
    }

    /**
     * AI settings for the namespace. Introduced in GitLab 18.8: Status: Experiment.
     */
    public GroupCgBuilder aiSettings(Consumer<AiNamespaceSettingsCgBuilder> selection) {
        return $_field("aiSettings", new AiNamespaceSettingsCgBuilder(), selection);
    }

    /**
     * AI settings for the namespace. Introduced in GitLab 18.8: Status: Experiment.
     */
    public GroupCgBuilder aiSettings(AiNamespaceSettingsCgBuilder selection) {
        return $_field("aiSettings", selection);
    }

    /**
     * AI settings for the namespace. Introduced in GitLab 18.8: Status: Experiment.
     */
    public GroupCgBuilder aiSettings(Consumer<AiNamespaceSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiSettings", new AiNamespaceSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI settings for the namespace. Introduced in GitLab 18.8: Status: Experiment.
     */
    public GroupCgBuilder aiSettings(AiNamespaceSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI-related data. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder aiUsageData(Consumer<AiUsageDataCgBuilder> selection) {
        return $_field("aiUsageData", new AiUsageDataCgBuilder(), selection);
    }

    /**
     * AI-related data. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder aiUsageData(AiUsageDataCgBuilder selection) {
        return $_field("aiUsageData", selection);
    }

    /**
     * AI-related data. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder aiUsageData(Consumer<AiUsageDataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiUsageData", new AiUsageDataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI-related data. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder aiUsageData(AiUsageDataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiUsageData", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI-related user metrics. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder aiUserMetrics(Consumer<AiUserMetricsConnectionCgBuilder> selection) {
        return $_field("aiUserMetrics", new AiUserMetricsConnectionCgBuilder(), selection);
    }

    /**
     * AI-related user metrics. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder aiUserMetrics(AiUserMetricsConnectionCgBuilder selection) {
        return $_field("aiUserMetrics", selection);
    }

    /**
     * AI-related user metrics. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder aiUserMetrics(Consumer<AiUserMetricsConnectionCgBuilder> selection, Consumer<AiUserMetricsArgs> options) {
        return $_field("aiUserMetrics", new AiUserMetricsConnectionCgBuilder(), selection, new AiUserMetricsArgs(), options);
    }

    /**
     * AI-related user metrics. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder aiUserMetrics(AiUserMetricsConnectionCgBuilder selection, Consumer<AiUserMetricsArgs> options) {
        return $_field("aiUserMetrics", selection, new AiUserMetricsArgs(), options);
    }

    /**
     * Indicates whether to regularly prune stale group runners. Defaults to false.
     */
    public GroupCgBuilder allowStaleRunnerPruning() {
        return $_field("allowStaleRunnerPruning");
    }

    /**
     * Indicates whether to regularly prune stale group runners. Defaults to false.
     */
    public GroupCgBuilder allowStaleRunnerPruning(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowStaleRunnerPruning", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Amazon S3 configurations that receive audit events belonging to the group. Deprecated in GitLab 18.10: Use `externalAuditEventStreamingDestinations` with `amazonS3` category instead.
     *
     * @deprecated Use `externalAuditEventStreamingDestinations` with `amazonS3` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public GroupCgBuilder amazonS3Configurations(Consumer<AmazonS3ConfigurationTypeConnectionCgBuilder> selection) {
        return $_field("amazonS3Configurations", new AmazonS3ConfigurationTypeConnectionCgBuilder(), selection);
    }

    /**
     * Amazon S3 configurations that receive audit events belonging to the group. Deprecated in GitLab 18.10: Use `externalAuditEventStreamingDestinations` with `amazonS3` category instead.
     *
     * @deprecated Use `externalAuditEventStreamingDestinations` with `amazonS3` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public GroupCgBuilder amazonS3Configurations(AmazonS3ConfigurationTypeConnectionCgBuilder selection) {
        return $_field("amazonS3Configurations", selection);
    }

    /**
     * Amazon S3 configurations that receive audit events belonging to the group. Deprecated in GitLab 18.10: Use `externalAuditEventStreamingDestinations` with `amazonS3` category instead.
     *
     * @deprecated Use `externalAuditEventStreamingDestinations` with `amazonS3` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public GroupCgBuilder amazonS3Configurations(Consumer<AmazonS3ConfigurationTypeConnectionCgBuilder> selection, Consumer<AmazonS3ConfigurationsArgs> options) {
        return $_field("amazonS3Configurations", new AmazonS3ConfigurationTypeConnectionCgBuilder(), selection, new AmazonS3ConfigurationsArgs(), options);
    }

    /**
     * Amazon S3 configurations that receive audit events belonging to the group. Deprecated in GitLab 18.10: Use `externalAuditEventStreamingDestinations` with `amazonS3` category instead.
     *
     * @deprecated Use `externalAuditEventStreamingDestinations` with `amazonS3` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public GroupCgBuilder amazonS3Configurations(AmazonS3ConfigurationTypeConnectionCgBuilder selection, Consumer<AmazonS3ConfigurationsArgs> options) {
        return $_field("amazonS3Configurations", selection, new AmazonS3ConfigurationsArgs(), options);
    }

    /**
     * Group analytics aggregation endpoints. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder analytics(Consumer<AnalyticsCgBuilder> selection) {
        return $_field("analytics", new AnalyticsCgBuilder(), selection);
    }

    /**
     * Group analytics aggregation endpoints. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder analytics(AnalyticsCgBuilder selection) {
        return $_field("analytics", selection);
    }

    /**
     * Group analytics aggregation endpoints. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder analytics(Consumer<AnalyticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analytics", new AnalyticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group analytics aggregation endpoints. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder analytics(AnalyticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analytics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status for all analyzers in the group.
     */
    public GroupCgBuilder analyzerStatuses(Consumer<AnalyzerGroupStatusTypeCgBuilder> selection) {
        return $_field("analyzerStatuses", new AnalyzerGroupStatusTypeCgBuilder(), selection);
    }

    /**
     * Status for all analyzers in the group.
     */
    public GroupCgBuilder analyzerStatuses(AnalyzerGroupStatusTypeCgBuilder selection) {
        return $_field("analyzerStatuses", selection);
    }

    /**
     * Status for all analyzers in the group.
     */
    public GroupCgBuilder analyzerStatuses(Consumer<AnalyzerGroupStatusTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analyzerStatuses", new AnalyzerGroupStatusTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status for all analyzers in the group.
     */
    public GroupCgBuilder analyzerStatuses(AnalyzerGroupStatusTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analyzerStatuses", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approval Policies of the project
     */
    public GroupCgBuilder approvalPolicies(Consumer<ApprovalPolicyConnectionCgBuilder> selection) {
        return $_field("approvalPolicies", new ApprovalPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Approval Policies of the project
     */
    public GroupCgBuilder approvalPolicies(ApprovalPolicyConnectionCgBuilder selection) {
        return $_field("approvalPolicies", selection);
    }

    /**
     * Approval Policies of the project
     */
    public GroupCgBuilder approvalPolicies(Consumer<ApprovalPolicyConnectionCgBuilder> selection, Consumer<ApprovalPoliciesArgs> options) {
        return $_field("approvalPolicies", new ApprovalPolicyConnectionCgBuilder(), selection, new ApprovalPoliciesArgs(), options);
    }

    /**
     * Approval Policies of the project
     */
    public GroupCgBuilder approvalPolicies(ApprovalPolicyConnectionCgBuilder selection, Consumer<ApprovalPoliciesArgs> options) {
        return $_field("approvalPolicies", selection, new ApprovalPoliciesArgs(), options);
    }

    /**
     * Indicates if the group or any ancestor is archived.
     */
    public GroupCgBuilder archived() {
        return $_field("archived");
    }

    /**
     * Indicates if the group or any ancestor is archived.
     */
    public GroupCgBuilder archived(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("archived", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether Auto DevOps is enabled for all projects within the group.
     */
    public GroupCgBuilder autoDevopsEnabled() {
        return $_field("autoDevopsEnabled");
    }

    /**
     * Indicates whether Auto DevOps is enabled for all projects within the group.
     */
    public GroupCgBuilder autoDevopsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autoDevopsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Search users for autocompletion
     */
    public GroupCgBuilder autocompleteUsers(Consumer<AutocompletedUserCgBuilder> selection) {
        return $_field("autocompleteUsers", new AutocompletedUserCgBuilder(), selection);
    }

    /**
     * Search users for autocompletion
     */
    public GroupCgBuilder autocompleteUsers(AutocompletedUserCgBuilder selection) {
        return $_field("autocompleteUsers", selection);
    }

    /**
     * Search users for autocompletion
     */
    public GroupCgBuilder autocompleteUsers(Consumer<AutocompletedUserCgBuilder> selection, Consumer<AutocompleteUsersArgs> options) {
        return $_field("autocompleteUsers", new AutocompletedUserCgBuilder(), selection, new AutocompleteUsersArgs(), options);
    }

    /**
     * Search users for autocompletion
     */
    public GroupCgBuilder autocompleteUsers(AutocompletedUserCgBuilder selection, Consumer<AutocompleteUsersArgs> options) {
        return $_field("autocompleteUsers", selection, new AutocompleteUsersArgs(), options);
    }

    /**
     * Features available on the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public GroupCgBuilder availableFeatures(Consumer<NamespaceAvailableFeaturesCgBuilder> selection) {
        return $_field("availableFeatures", new NamespaceAvailableFeaturesCgBuilder(), selection);
    }

    /**
     * Features available on the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public GroupCgBuilder availableFeatures(NamespaceAvailableFeaturesCgBuilder selection) {
        return $_field("availableFeatures", selection);
    }

    /**
     * Features available on the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public GroupCgBuilder availableFeatures(Consumer<NamespaceAvailableFeaturesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableFeatures", new NamespaceAvailableFeaturesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Features available on the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public GroupCgBuilder availableFeatures(NamespaceAvailableFeaturesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableFeatures", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security scan profiles available for the group. Introduced in GitLab 18.8: Status: Experiment.
     */
    public GroupCgBuilder availableSecurityScanProfiles(Consumer<ScanProfileTypeCgBuilder> selection) {
        return $_field("availableSecurityScanProfiles", new ScanProfileTypeCgBuilder(), selection);
    }

    /**
     * Security scan profiles available for the group. Introduced in GitLab 18.8: Status: Experiment.
     */
    public GroupCgBuilder availableSecurityScanProfiles(ScanProfileTypeCgBuilder selection) {
        return $_field("availableSecurityScanProfiles", selection);
    }

    /**
     * Security scan profiles available for the group. Introduced in GitLab 18.8: Status: Experiment.
     */
    public GroupCgBuilder availableSecurityScanProfiles(Consumer<ScanProfileTypeCgBuilder> selection, Consumer<AvailableSecurityScanProfilesArgs> options) {
        return $_field("availableSecurityScanProfiles", new ScanProfileTypeCgBuilder(), selection, new AvailableSecurityScanProfilesArgs(), options);
    }

    /**
     * Security scan profiles available for the group. Introduced in GitLab 18.8: Status: Experiment.
     */
    public GroupCgBuilder availableSecurityScanProfiles(ScanProfileTypeCgBuilder selection, Consumer<AvailableSecurityScanProfilesArgs> options) {
        return $_field("availableSecurityScanProfiles", selection, new AvailableSecurityScanProfilesArgs(), options);
    }

    /**
     * Avatar URL of the group.
     */
    public GroupCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * Avatar URL of the group.
     */
    public GroupCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of billable users in the group.
     */
    public GroupCgBuilder billableMembersCount() {
        return $_field("billableMembersCount");
    }

    /**
     * Number of billable users in the group.
     */
    public GroupCgBuilder billableMembersCount(Consumer<BillableMembersCountArgs> options) {
        return $_field("billableMembersCount", new BillableMembersCountArgs(), options);
    }

    /**
     * A single board of the group.
     */
    public GroupCgBuilder board(Consumer<BoardCgBuilder> selection) {
        return $_field("board", new BoardCgBuilder(), selection);
    }

    /**
     * A single board of the group.
     */
    public GroupCgBuilder board(BoardCgBuilder selection) {
        return $_field("board", selection);
    }

    /**
     * A single board of the group.
     */
    public GroupCgBuilder board(Consumer<BoardCgBuilder> selection, Consumer<BoardArgs> options) {
        return $_field("board", new BoardCgBuilder(), selection, new BoardArgs(), options);
    }

    /**
     * A single board of the group.
     */
    public GroupCgBuilder board(BoardCgBuilder selection, Consumer<BoardArgs> options) {
        return $_field("board", selection, new BoardArgs(), options);
    }

    /**
     * Boards of the group.
     */
    public GroupCgBuilder boards(Consumer<BoardConnectionCgBuilder> selection) {
        return $_field("boards", new BoardConnectionCgBuilder(), selection);
    }

    /**
     * Boards of the group.
     */
    public GroupCgBuilder boards(BoardConnectionCgBuilder selection) {
        return $_field("boards", selection);
    }

    /**
     * Boards of the group.
     */
    public GroupCgBuilder boards(Consumer<BoardConnectionCgBuilder> selection, Consumer<BoardsArgs> options) {
        return $_field("boards", new BoardConnectionCgBuilder(), selection, new BoardsArgs(), options);
    }

    /**
     * Boards of the group.
     */
    public GroupCgBuilder boards(BoardConnectionCgBuilder selection, Consumer<BoardsArgs> options) {
        return $_field("boards", selection, new BoardsArgs(), options);
    }

    /**
     * Indicates whether built-in project templates are available for new projects in the group. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder builtInProjectTemplatesEnabled() {
        return $_field("builtInProjectTemplatesEnabled");
    }

    /**
     * Indicates whether built-in project templates are available for new projects in the group. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder builtInProjectTemplatesEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("builtInProjectTemplatesEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user can push the initial commit to the default branch of new projects in the namespace. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder canPushInitialCommit() {
        return $_field("canPushInitialCommit");
    }

    /**
     * Whether the current user can push the initial commit to the default branch of new projects in the namespace. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder canPushInitialCommit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canPushInitialCommit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace CI/CD settings for the namespace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public GroupCgBuilder ciCdSettings(Consumer<CiCdSettingsCgBuilder> selection) {
        return $_field("ciCdSettings", new CiCdSettingsCgBuilder(), selection);
    }

    /**
     * Namespace CI/CD settings for the namespace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public GroupCgBuilder ciCdSettings(CiCdSettingsCgBuilder selection) {
        return $_field("ciCdSettings", selection);
    }

    /**
     * Namespace CI/CD settings for the namespace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public GroupCgBuilder ciCdSettings(Consumer<CiCdSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciCdSettings", new CiCdSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace CI/CD settings for the namespace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public GroupCgBuilder ciCdSettings(CiCdSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciCdSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time taken for CI jobs to be picked up by this group's runners by percentile. Available to users with Maintainer role for the group. Enable the ClickHouse database backend to use this query.
     */
    public GroupCgBuilder ciQueueingHistory(Consumer<QueueingDelayHistoryCgBuilder> selection) {
        return $_field("ciQueueingHistory", new QueueingDelayHistoryCgBuilder(), selection);
    }

    /**
     * Time taken for CI jobs to be picked up by this group's runners by percentile. Available to users with Maintainer role for the group. Enable the ClickHouse database backend to use this query.
     */
    public GroupCgBuilder ciQueueingHistory(QueueingDelayHistoryCgBuilder selection) {
        return $_field("ciQueueingHistory", selection);
    }

    /**
     * Time taken for CI jobs to be picked up by this group's runners by percentile. Available to users with Maintainer role for the group. Enable the ClickHouse database backend to use this query.
     */
    public GroupCgBuilder ciQueueingHistory(Consumer<QueueingDelayHistoryCgBuilder> selection, Consumer<CiQueueingHistoryArgs> options) {
        return $_field("ciQueueingHistory", new QueueingDelayHistoryCgBuilder(), selection, new CiQueueingHistoryArgs(), options);
    }

    /**
     * Time taken for CI jobs to be picked up by this group's runners by percentile. Available to users with Maintainer role for the group. Enable the ClickHouse database backend to use this query.
     */
    public GroupCgBuilder ciQueueingHistory(QueueingDelayHistoryCgBuilder selection, Consumer<CiQueueingHistoryArgs> options) {
        return $_field("ciQueueingHistory", selection, new CiQueueingHistoryArgs(), options);
    }

    /**
     * List of the group's CI/CD variables.
     */
    public GroupCgBuilder ciVariables(Consumer<CiGroupVariableConnectionCgBuilder> selection) {
        return $_field("ciVariables", new CiGroupVariableConnectionCgBuilder(), selection);
    }

    /**
     * List of the group's CI/CD variables.
     */
    public GroupCgBuilder ciVariables(CiGroupVariableConnectionCgBuilder selection) {
        return $_field("ciVariables", selection);
    }

    /**
     * List of the group's CI/CD variables.
     */
    public GroupCgBuilder ciVariables(Consumer<CiGroupVariableConnectionCgBuilder> selection, Consumer<CiVariablesArgs> options) {
        return $_field("ciVariables", new CiGroupVariableConnectionCgBuilder(), selection, new CiVariablesArgs(), options);
    }

    /**
     * List of the group's CI/CD variables.
     */
    public GroupCgBuilder ciVariables(CiGroupVariableConnectionCgBuilder selection, Consumer<CiVariablesArgs> options) {
        return $_field("ciVariables", selection, new CiVariablesArgs(), options);
    }

    /**
     * Cluster agents associated with projects in the group and its subgroups.
     */
    public GroupCgBuilder clusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection) {
        return $_field("clusterAgents", new ClusterAgentConnectionCgBuilder(), selection);
    }

    /**
     * Cluster agents associated with projects in the group and its subgroups.
     */
    public GroupCgBuilder clusterAgents(ClusterAgentConnectionCgBuilder selection) {
        return $_field("clusterAgents", selection);
    }

    /**
     * Cluster agents associated with projects in the group and its subgroups.
     */
    public GroupCgBuilder clusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection, Consumer<ClusterAgentsArgs> options) {
        return $_field("clusterAgents", new ClusterAgentConnectionCgBuilder(), selection, new ClusterAgentsArgs(), options);
    }

    /**
     * Cluster agents associated with projects in the group and its subgroups.
     */
    public GroupCgBuilder clusterAgents(ClusterAgentConnectionCgBuilder selection, Consumer<ClusterAgentsArgs> options) {
        return $_field("clusterAgents", selection, new ClusterAgentsArgs(), options);
    }

    /**
     * Represents the code coverage activity for this group.
     */
    public GroupCgBuilder codeCoverageActivities(Consumer<CodeCoverageActivityConnectionCgBuilder> selection) {
        return $_field("codeCoverageActivities", new CodeCoverageActivityConnectionCgBuilder(), selection);
    }

    /**
     * Represents the code coverage activity for this group.
     */
    public GroupCgBuilder codeCoverageActivities(CodeCoverageActivityConnectionCgBuilder selection) {
        return $_field("codeCoverageActivities", selection);
    }

    /**
     * Represents the code coverage activity for this group.
     */
    public GroupCgBuilder codeCoverageActivities(Consumer<CodeCoverageActivityConnectionCgBuilder> selection, Consumer<CodeCoverageActivitiesArgs> options) {
        return $_field("codeCoverageActivities", new CodeCoverageActivityConnectionCgBuilder(), selection, new CodeCoverageActivitiesArgs(), options);
    }

    /**
     * Represents the code coverage activity for this group.
     */
    public GroupCgBuilder codeCoverageActivities(CodeCoverageActivityConnectionCgBuilder selection, Consumer<CodeCoverageActivitiesArgs> options) {
        return $_field("codeCoverageActivities", selection, new CodeCoverageActivitiesArgs(), options);
    }

    /**
     * Summary of compliance framework coverage in a group and its subgroups. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder complianceFrameworkCoverageSummary(Consumer<ComplianceFrameworkCoverageSummaryCgBuilder> selection) {
        return $_field("complianceFrameworkCoverageSummary", new ComplianceFrameworkCoverageSummaryCgBuilder(), selection);
    }

    /**
     * Summary of compliance framework coverage in a group and its subgroups. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder complianceFrameworkCoverageSummary(ComplianceFrameworkCoverageSummaryCgBuilder selection) {
        return $_field("complianceFrameworkCoverageSummary", selection);
    }

    /**
     * Summary of compliance framework coverage in a group and its subgroups. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder complianceFrameworkCoverageSummary(Consumer<ComplianceFrameworkCoverageSummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceFrameworkCoverageSummary", new ComplianceFrameworkCoverageSummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summary of compliance framework coverage in a group and its subgroups. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder complianceFrameworkCoverageSummary(ComplianceFrameworkCoverageSummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceFrameworkCoverageSummary", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance frameworks available to projects in this namespace.
     */
    public GroupCgBuilder complianceFrameworks(Consumer<ComplianceFrameworkConnectionCgBuilder> selection) {
        return $_field("complianceFrameworks", new ComplianceFrameworkConnectionCgBuilder(), selection);
    }

    /**
     * Compliance frameworks available to projects in this namespace.
     */
    public GroupCgBuilder complianceFrameworks(ComplianceFrameworkConnectionCgBuilder selection) {
        return $_field("complianceFrameworks", selection);
    }

    /**
     * Compliance frameworks available to projects in this namespace.
     */
    public GroupCgBuilder complianceFrameworks(Consumer<ComplianceFrameworkConnectionCgBuilder> selection, Consumer<ComplianceFrameworksArgs> options) {
        return $_field("complianceFrameworks", new ComplianceFrameworkConnectionCgBuilder(), selection, new ComplianceFrameworksArgs(), options);
    }

    /**
     * Compliance frameworks available to projects in this namespace.
     */
    public GroupCgBuilder complianceFrameworks(ComplianceFrameworkConnectionCgBuilder selection, Consumer<ComplianceFrameworksArgs> options) {
        return $_field("complianceFrameworks", selection, new ComplianceFrameworksArgs(), options);
    }

    /**
     * Detailed compliance framework coverage for each framework in the group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder complianceFrameworksCoverageDetails(Consumer<ComplianceFrameworkCoverageDetailConnectionCgBuilder> selection) {
        return $_field("complianceFrameworksCoverageDetails", new ComplianceFrameworkCoverageDetailConnectionCgBuilder(), selection);
    }

    /**
     * Detailed compliance framework coverage for each framework in the group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder complianceFrameworksCoverageDetails(ComplianceFrameworkCoverageDetailConnectionCgBuilder selection) {
        return $_field("complianceFrameworksCoverageDetails", selection);
    }

    /**
     * Detailed compliance framework coverage for each framework in the group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder complianceFrameworksCoverageDetails(Consumer<ComplianceFrameworkCoverageDetailConnectionCgBuilder> selection, Consumer<ComplianceFrameworksCoverageDetailsArgs> options) {
        return $_field("complianceFrameworksCoverageDetails", new ComplianceFrameworkCoverageDetailConnectionCgBuilder(), selection, new ComplianceFrameworksCoverageDetailsArgs(), options);
    }

    /**
     * Detailed compliance framework coverage for each framework in the group. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder complianceFrameworksCoverageDetails(ComplianceFrameworkCoverageDetailConnectionCgBuilder selection, Consumer<ComplianceFrameworksCoverageDetailsArgs> options) {
        return $_field("complianceFrameworksCoverageDetails", selection, new ComplianceFrameworksCoverageDetailsArgs(), options);
    }

    /**
     * Frameworks missing either project assignments or requirements definitions. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder complianceFrameworksNeedingAttention(Consumer<ComplianceFrameworksNeedingAttentionConnectionCgBuilder> selection) {
        return $_field("complianceFrameworksNeedingAttention", new ComplianceFrameworksNeedingAttentionConnectionCgBuilder(), selection);
    }

    /**
     * Frameworks missing either project assignments or requirements definitions. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder complianceFrameworksNeedingAttention(ComplianceFrameworksNeedingAttentionConnectionCgBuilder selection) {
        return $_field("complianceFrameworksNeedingAttention", selection);
    }

    /**
     * Frameworks missing either project assignments or requirements definitions. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder complianceFrameworksNeedingAttention(Consumer<ComplianceFrameworksNeedingAttentionConnectionCgBuilder> selection, Consumer<ComplianceFrameworksNeedingAttentionArgs> options) {
        return $_field("complianceFrameworksNeedingAttention", new ComplianceFrameworksNeedingAttentionConnectionCgBuilder(), selection, new ComplianceFrameworksNeedingAttentionArgs(), options);
    }

    /**
     * Frameworks missing either project assignments or requirements definitions. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder complianceFrameworksNeedingAttention(ComplianceFrameworksNeedingAttentionConnectionCgBuilder selection, Consumer<ComplianceFrameworksNeedingAttentionArgs> options) {
        return $_field("complianceFrameworksNeedingAttention", selection, new ComplianceFrameworksNeedingAttentionArgs(), options);
    }

    /**
     * Compliance control status summary showing count of passed, failed, and pending controls. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder complianceRequirementControlCoverage(Consumer<RequirementControlCoverageCgBuilder> selection) {
        return $_field("complianceRequirementControlCoverage", new RequirementControlCoverageCgBuilder(), selection);
    }

    /**
     * Compliance control status summary showing count of passed, failed, and pending controls. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder complianceRequirementControlCoverage(RequirementControlCoverageCgBuilder selection) {
        return $_field("complianceRequirementControlCoverage", selection);
    }

    /**
     * Compliance control status summary showing count of passed, failed, and pending controls. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder complianceRequirementControlCoverage(Consumer<RequirementControlCoverageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceRequirementControlCoverage", new RequirementControlCoverageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance control status summary showing count of passed, failed, and pending controls. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder complianceRequirementControlCoverage(RequirementControlCoverageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceRequirementControlCoverage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance requirement coverage statistics for the group. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder complianceRequirementCoverage(Consumer<RequirementCoverageCgBuilder> selection) {
        return $_field("complianceRequirementCoverage", new RequirementCoverageCgBuilder(), selection);
    }

    /**
     * Compliance requirement coverage statistics for the group. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder complianceRequirementCoverage(RequirementCoverageCgBuilder selection) {
        return $_field("complianceRequirementCoverage", selection);
    }

    /**
     * Compliance requirement coverage statistics for the group. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder complianceRequirementCoverage(Consumer<RequirementCoverageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceRequirementCoverage", new RequirementCoverageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance requirement coverage statistics for the group. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder complianceRequirementCoverage(RequirementCoverageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceRequirementCoverage", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find software dependency versions by component name. Introduced in GitLab 18.0: Status: Experiment.
     */
    public GroupCgBuilder componentVersions(Consumer<ComponentVersionConnectionCgBuilder> selection) {
        return $_field("componentVersions", new ComponentVersionConnectionCgBuilder(), selection);
    }

    /**
     * Find software dependency versions by component name. Introduced in GitLab 18.0: Status: Experiment.
     */
    public GroupCgBuilder componentVersions(ComponentVersionConnectionCgBuilder selection) {
        return $_field("componentVersions", selection);
    }

    /**
     * Find software dependency versions by component name. Introduced in GitLab 18.0: Status: Experiment.
     */
    public GroupCgBuilder componentVersions(Consumer<ComponentVersionConnectionCgBuilder> selection, Consumer<ComponentVersionsArgs> options) {
        return $_field("componentVersions", new ComponentVersionConnectionCgBuilder(), selection, new ComponentVersionsArgs(), options);
    }

    /**
     * Find software dependency versions by component name. Introduced in GitLab 18.0: Status: Experiment.
     */
    public GroupCgBuilder componentVersions(ComponentVersionConnectionCgBuilder selection, Consumer<ComponentVersionsArgs> options) {
        return $_field("componentVersions", selection, new ComponentVersionsArgs(), options);
    }

    /**
     * Find software dependencies by name. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder components(Consumer<ComponentCgBuilder> selection) {
        return $_field("components", new ComponentCgBuilder(), selection);
    }

    /**
     * Find software dependencies by name. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder components(ComponentCgBuilder selection) {
        return $_field("components", selection);
    }

    /**
     * Find software dependencies by name. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder components(Consumer<ComponentCgBuilder> selection, Consumer<ComponentsArgs> options) {
        return $_field("components", new ComponentCgBuilder(), selection, new ComponentsArgs(), options);
    }

    /**
     * Find software dependencies by name. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder components(ComponentCgBuilder selection, Consumer<ComponentsArgs> options) {
        return $_field("components", selection, new ComponentsArgs(), options);
    }

    /**
     * Counts of contacts by state for the group.
     */
    public GroupCgBuilder contactStateCounts(Consumer<ContactStateCountsCgBuilder> selection) {
        return $_field("contactStateCounts", new ContactStateCountsCgBuilder(), selection);
    }

    /**
     * Counts of contacts by state for the group.
     */
    public GroupCgBuilder contactStateCounts(ContactStateCountsCgBuilder selection) {
        return $_field("contactStateCounts", selection);
    }

    /**
     * Counts of contacts by state for the group.
     */
    public GroupCgBuilder contactStateCounts(Consumer<ContactStateCountsCgBuilder> selection, Consumer<ContactStateCountsArgs> options) {
        return $_field("contactStateCounts", new ContactStateCountsCgBuilder(), selection, new ContactStateCountsArgs(), options);
    }

    /**
     * Counts of contacts by state for the group.
     */
    public GroupCgBuilder contactStateCounts(ContactStateCountsCgBuilder selection, Consumer<ContactStateCountsArgs> options) {
        return $_field("contactStateCounts", selection, new ContactStateCountsArgs(), options);
    }

    /**
     * Find contacts of this group.
     */
    public GroupCgBuilder contacts(Consumer<CustomerRelationsContactConnectionCgBuilder> selection) {
        return $_field("contacts", new CustomerRelationsContactConnectionCgBuilder(), selection);
    }

    /**
     * Find contacts of this group.
     */
    public GroupCgBuilder contacts(CustomerRelationsContactConnectionCgBuilder selection) {
        return $_field("contacts", selection);
    }

    /**
     * Find contacts of this group.
     */
    public GroupCgBuilder contacts(Consumer<CustomerRelationsContactConnectionCgBuilder> selection, Consumer<ContactsArgs> options) {
        return $_field("contacts", new CustomerRelationsContactConnectionCgBuilder(), selection, new ContactsArgs(), options);
    }

    /**
     * Find contacts of this group.
     */
    public GroupCgBuilder contacts(CustomerRelationsContactConnectionCgBuilder selection, Consumer<ContactsArgs> options) {
        return $_field("contacts", selection, new ContactsArgs(), options);
    }

    /**
     * Container repositories of the group.
     */
    public GroupCgBuilder containerRepositories(Consumer<ContainerRepositoryConnectionCgBuilder> selection) {
        return $_field("containerRepositories", new ContainerRepositoryConnectionCgBuilder(), selection);
    }

    /**
     * Container repositories of the group.
     */
    public GroupCgBuilder containerRepositories(ContainerRepositoryConnectionCgBuilder selection) {
        return $_field("containerRepositories", selection);
    }

    /**
     * Container repositories of the group.
     */
    public GroupCgBuilder containerRepositories(Consumer<ContainerRepositoryConnectionCgBuilder> selection, Consumer<ContainerRepositoriesArgs> options) {
        return $_field("containerRepositories", new ContainerRepositoryConnectionCgBuilder(), selection, new ContainerRepositoriesArgs(), options);
    }

    /**
     * Container repositories of the group.
     */
    public GroupCgBuilder containerRepositories(ContainerRepositoryConnectionCgBuilder selection, Consumer<ContainerRepositoriesArgs> options) {
        return $_field("containerRepositories", selection, new ContainerRepositoriesArgs(), options);
    }

    /**
     * Number of container repositories in the group.
     */
    public GroupCgBuilder containerRepositoriesCount() {
        return $_field("containerRepositoriesCount");
    }

    /**
     * Number of container repositories in the group.
     */
    public GroupCgBuilder containerRepositoriesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerRepositoriesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Includes at least one project where the repository size exceeds the limit. This only applies to namespaces under Project limit enforcement.
     */
    public GroupCgBuilder containsLockedProjects() {
        return $_field("containsLockedProjects");
    }

    /**
     * Includes at least one project where the repository size exceeds the limit. This only applies to namespaces under Project limit enforcement.
     */
    public GroupCgBuilder containsLockedProjects(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containsLockedProjects", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Provides the aggregated contributions by users within the group and its subgroups
     */
    public GroupCgBuilder contributions(Consumer<ContributionAnalyticsContributionConnectionCgBuilder> selection) {
        return $_field("contributions", new ContributionAnalyticsContributionConnectionCgBuilder(), selection);
    }

    /**
     * Provides the aggregated contributions by users within the group and its subgroups
     */
    public GroupCgBuilder contributions(ContributionAnalyticsContributionConnectionCgBuilder selection) {
        return $_field("contributions", selection);
    }

    /**
     * Provides the aggregated contributions by users within the group and its subgroups
     */
    public GroupCgBuilder contributions(Consumer<ContributionAnalyticsContributionConnectionCgBuilder> selection, Consumer<ContributionsArgs> options) {
        return $_field("contributions", new ContributionAnalyticsContributionConnectionCgBuilder(), selection, new ContributionsArgs(), options);
    }

    /**
     * Provides the aggregated contributions by users within the group and its subgroups
     */
    public GroupCgBuilder contributions(ContributionAnalyticsContributionConnectionCgBuilder selection, Consumer<ContributionsArgs> options) {
        return $_field("contributions", selection, new ContributionsArgs(), options);
    }

    /**
     * Timestamp of the group creation.
     */
    public GroupCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of the group creation.
     */
    public GroupCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the cross_project_pipeline feature is available for the namespace.
     */
    public GroupCgBuilder crossProjectPipelineAvailable() {
        return $_field("crossProjectPipelineAvailable");
    }

    /**
     * Indicates if the cross_project_pipeline feature is available for the namespace.
     */
    public GroupCgBuilder crossProjectPipelineAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("crossProjectPipelineAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom attributes of the group. Only available to admins.
     */
    public GroupCgBuilder customAttributes(Consumer<CustomAttributeCgBuilder> selection) {
        return $_field("customAttributes", new CustomAttributeCgBuilder(), selection);
    }

    /**
     * Custom attributes of the group. Only available to admins.
     */
    public GroupCgBuilder customAttributes(CustomAttributeCgBuilder selection) {
        return $_field("customAttributes", selection);
    }

    /**
     * Custom attributes of the group. Only available to admins.
     */
    public GroupCgBuilder customAttributes(Consumer<CustomAttributeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customAttributes", new CustomAttributeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom attributes of the group. Only available to admins.
     */
    public GroupCgBuilder customAttributes(CustomAttributeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customAttributes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom emoji in this namespace.
     */
    public GroupCgBuilder customEmoji(Consumer<CustomEmojiConnectionCgBuilder> selection) {
        return $_field("customEmoji", new CustomEmojiConnectionCgBuilder(), selection);
    }

    /**
     * Custom emoji in this namespace.
     */
    public GroupCgBuilder customEmoji(CustomEmojiConnectionCgBuilder selection) {
        return $_field("customEmoji", selection);
    }

    /**
     * Custom emoji in this namespace.
     */
    public GroupCgBuilder customEmoji(Consumer<CustomEmojiConnectionCgBuilder> selection, Consumer<CustomEmojiArgs> options) {
        return $_field("customEmoji", new CustomEmojiConnectionCgBuilder(), selection, new CustomEmojiArgs(), options);
    }

    /**
     * Custom emoji in this namespace.
     */
    public GroupCgBuilder customEmoji(CustomEmojiConnectionCgBuilder selection, Consumer<CustomEmojiArgs> options) {
        return $_field("customEmoji", selection, new CustomEmojiArgs(), options);
    }

    /**
     * A custom field configured for the group. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder customField(Consumer<CustomFieldCgBuilder> selection) {
        return $_field("customField", new CustomFieldCgBuilder(), selection);
    }

    /**
     * A custom field configured for the group. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder customField(CustomFieldCgBuilder selection) {
        return $_field("customField", selection);
    }

    /**
     * A custom field configured for the group. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder customField(Consumer<CustomFieldCgBuilder> selection, Consumer<CustomFieldArgs> options) {
        return $_field("customField", new CustomFieldCgBuilder(), selection, new CustomFieldArgs(), options);
    }

    /**
     * A custom field configured for the group. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder customField(CustomFieldCgBuilder selection, Consumer<CustomFieldArgs> options) {
        return $_field("customField", selection, new CustomFieldArgs(), options);
    }

    /**
     * Custom fields configured for the group. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder customFields(Consumer<CustomFieldConnectionCgBuilder> selection) {
        return $_field("customFields", new CustomFieldConnectionCgBuilder(), selection);
    }

    /**
     * Custom fields configured for the group. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder customFields(CustomFieldConnectionCgBuilder selection) {
        return $_field("customFields", selection);
    }

    /**
     * Custom fields configured for the group. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder customFields(Consumer<CustomFieldConnectionCgBuilder> selection, Consumer<CustomFieldsArgs> options) {
        return $_field("customFields", new CustomFieldConnectionCgBuilder(), selection, new CustomFieldsArgs(), options);
    }

    /**
     * Custom fields configured for the group. Introduced in GitLab 17.5: Status: Experiment.
     */
    public GroupCgBuilder customFields(CustomFieldConnectionCgBuilder selection, Consumer<CustomFieldsArgs> options) {
        return $_field("customFields", selection, new CustomFieldsArgs(), options);
    }

    /**
     * Visualizations of the group or associated configuration project.
     */
    public GroupCgBuilder customizableDashboardVisualizations(Consumer<CustomizableDashboardVisualizationConnectionCgBuilder> selection) {
        return $_field("customizableDashboardVisualizations", new CustomizableDashboardVisualizationConnectionCgBuilder(), selection);
    }

    /**
     * Visualizations of the group or associated configuration project.
     */
    public GroupCgBuilder customizableDashboardVisualizations(CustomizableDashboardVisualizationConnectionCgBuilder selection) {
        return $_field("customizableDashboardVisualizations", selection);
    }

    /**
     * Visualizations of the group or associated configuration project.
     */
    public GroupCgBuilder customizableDashboardVisualizations(Consumer<CustomizableDashboardVisualizationConnectionCgBuilder> selection, Consumer<CustomizableDashboardVisualizationsArgs> options) {
        return $_field("customizableDashboardVisualizations", new CustomizableDashboardVisualizationConnectionCgBuilder(), selection, new CustomizableDashboardVisualizationsArgs(), options);
    }

    /**
     * Visualizations of the group or associated configuration project.
     */
    public GroupCgBuilder customizableDashboardVisualizations(CustomizableDashboardVisualizationConnectionCgBuilder selection, Consumer<CustomizableDashboardVisualizationsArgs> options) {
        return $_field("customizableDashboardVisualizations", selection, new CustomizableDashboardVisualizationsArgs(), options);
    }

    /**
     * Customizable dashboards for the group.
     */
    public GroupCgBuilder customizableDashboards(Consumer<CustomizableDashboardConnectionCgBuilder> selection) {
        return $_field("customizableDashboards", new CustomizableDashboardConnectionCgBuilder(), selection);
    }

    /**
     * Customizable dashboards for the group.
     */
    public GroupCgBuilder customizableDashboards(CustomizableDashboardConnectionCgBuilder selection) {
        return $_field("customizableDashboards", selection);
    }

    /**
     * Customizable dashboards for the group.
     */
    public GroupCgBuilder customizableDashboards(Consumer<CustomizableDashboardConnectionCgBuilder> selection, Consumer<CustomizableDashboardsArgs> options) {
        return $_field("customizableDashboards", new CustomizableDashboardConnectionCgBuilder(), selection, new CustomizableDashboardsArgs(), options);
    }

    /**
     * Customizable dashboards for the group.
     */
    public GroupCgBuilder customizableDashboards(CustomizableDashboardConnectionCgBuilder selection, Consumer<CustomizableDashboardsArgs> options) {
        return $_field("customizableDashboards", selection, new CustomizableDashboardsArgs(), options);
    }

    /**
     * Data transfer data point for a specific period. This is mocked data under a development feature flag.
     */
    public GroupCgBuilder dataTransfer(Consumer<GroupDataTransferCgBuilder> selection) {
        return $_field("dataTransfer", new GroupDataTransferCgBuilder(), selection);
    }

    /**
     * Data transfer data point for a specific period. This is mocked data under a development feature flag.
     */
    public GroupCgBuilder dataTransfer(GroupDataTransferCgBuilder selection) {
        return $_field("dataTransfer", selection);
    }

    /**
     * Data transfer data point for a specific period. This is mocked data under a development feature flag.
     */
    public GroupCgBuilder dataTransfer(Consumer<GroupDataTransferCgBuilder> selection, Consumer<DataTransferArgs> options) {
        return $_field("dataTransfer", new GroupDataTransferCgBuilder(), selection, new DataTransferArgs(), options);
    }

    /**
     * Data transfer data point for a specific period. This is mocked data under a development feature flag.
     */
    public GroupCgBuilder dataTransfer(GroupDataTransferCgBuilder selection, Consumer<DataTransferArgs> options) {
        return $_field("dataTransfer", selection, new DataTransferArgs(), options);
    }

    /**
     * Software dependencies used by projects under this group.
     */
    public GroupCgBuilder dependencies(Consumer<DependencyConnectionCgBuilder> selection) {
        return $_field("dependencies", new DependencyConnectionCgBuilder(), selection);
    }

    /**
     * Software dependencies used by projects under this group.
     */
    public GroupCgBuilder dependencies(DependencyConnectionCgBuilder selection) {
        return $_field("dependencies", selection);
    }

    /**
     * Software dependencies used by projects under this group.
     */
    public GroupCgBuilder dependencies(Consumer<DependencyConnectionCgBuilder> selection, Consumer<DependenciesArgs> options) {
        return $_field("dependencies", new DependencyConnectionCgBuilder(), selection, new DependenciesArgs(), options);
    }

    /**
     * Software dependencies used by projects under this group.
     */
    public GroupCgBuilder dependencies(DependencyConnectionCgBuilder selection, Consumer<DependenciesArgs> options) {
        return $_field("dependencies", selection, new DependenciesArgs(), options);
    }

    /**
     * Software dependencies used by projects under this group. Introduced in GitLab 18.0: Status: Experiment.
     */
    public GroupCgBuilder dependencyAggregations(Consumer<DependencyAggregationConnectionCgBuilder> selection) {
        return $_field("dependencyAggregations", new DependencyAggregationConnectionCgBuilder(), selection);
    }

    /**
     * Software dependencies used by projects under this group. Introduced in GitLab 18.0: Status: Experiment.
     */
    public GroupCgBuilder dependencyAggregations(DependencyAggregationConnectionCgBuilder selection) {
        return $_field("dependencyAggregations", selection);
    }

    /**
     * Software dependencies used by projects under this group. Introduced in GitLab 18.0: Status: Experiment.
     */
    public GroupCgBuilder dependencyAggregations(Consumer<DependencyAggregationConnectionCgBuilder> selection, Consumer<DependencyAggregationsArgs> options) {
        return $_field("dependencyAggregations", new DependencyAggregationConnectionCgBuilder(), selection, new DependencyAggregationsArgs(), options);
    }

    /**
     * Software dependencies used by projects under this group. Introduced in GitLab 18.0: Status: Experiment.
     */
    public GroupCgBuilder dependencyAggregations(DependencyAggregationConnectionCgBuilder selection, Consumer<DependencyAggregationsArgs> options) {
        return $_field("dependencyAggregations", selection, new DependencyAggregationsArgs(), options);
    }

    /**
     * Aggregate dependency firewall activity totals for the group. Available behind the `dependency_firewall_phase1` feature flag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder dependencyFirewallActivitySummary(Consumer<DependencyFirewallActivitySummaryCgBuilder> selection) {
        return $_field("dependencyFirewallActivitySummary", new DependencyFirewallActivitySummaryCgBuilder(), selection);
    }

    /**
     * Aggregate dependency firewall activity totals for the group. Available behind the `dependency_firewall_phase1` feature flag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder dependencyFirewallActivitySummary(DependencyFirewallActivitySummaryCgBuilder selection) {
        return $_field("dependencyFirewallActivitySummary", selection);
    }

    /**
     * Aggregate dependency firewall activity totals for the group. Available behind the `dependency_firewall_phase1` feature flag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder dependencyFirewallActivitySummary(Consumer<DependencyFirewallActivitySummaryCgBuilder> selection, Consumer<DependencyFirewallActivitySummaryArgs> options) {
        return $_field("dependencyFirewallActivitySummary", new DependencyFirewallActivitySummaryCgBuilder(), selection, new DependencyFirewallActivitySummaryArgs(), options);
    }

    /**
     * Aggregate dependency firewall activity totals for the group. Available behind the `dependency_firewall_phase1` feature flag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder dependencyFirewallActivitySummary(DependencyFirewallActivitySummaryCgBuilder selection, Consumer<DependencyFirewallActivitySummaryArgs> options) {
        return $_field("dependencyFirewallActivitySummary", selection, new DependencyFirewallActivitySummaryArgs(), options);
    }

    /**
     * Dependency firewall per-rule block and warn activity for the group. Available behind the `dependency_firewall_phase1` feature flag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder dependencyFirewallRuleActivity(Consumer<DependencyFirewallRuleActivityCgBuilder> selection) {
        return $_field("dependencyFirewallRuleActivity", new DependencyFirewallRuleActivityCgBuilder(), selection);
    }

    /**
     * Dependency firewall per-rule block and warn activity for the group. Available behind the `dependency_firewall_phase1` feature flag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder dependencyFirewallRuleActivity(DependencyFirewallRuleActivityCgBuilder selection) {
        return $_field("dependencyFirewallRuleActivity", selection);
    }

    /**
     * Dependency firewall per-rule block and warn activity for the group. Available behind the `dependency_firewall_phase1` feature flag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder dependencyFirewallRuleActivity(Consumer<DependencyFirewallRuleActivityCgBuilder> selection, Consumer<DependencyFirewallRuleActivityArgs> options) {
        return $_field("dependencyFirewallRuleActivity", new DependencyFirewallRuleActivityCgBuilder(), selection, new DependencyFirewallRuleActivityArgs(), options);
    }

    /**
     * Dependency firewall per-rule block and warn activity for the group. Available behind the `dependency_firewall_phase1` feature flag. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder dependencyFirewallRuleActivity(DependencyFirewallRuleActivityCgBuilder selection, Consumer<DependencyFirewallRuleActivityArgs> options) {
        return $_field("dependencyFirewallRuleActivity", selection, new DependencyFirewallRuleActivityArgs(), options);
    }

    /**
     * Locations of a software dependency across projects under this group. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GroupCgBuilder dependencyLocations(Consumer<DependencyLocationConnectionCgBuilder> selection) {
        return $_field("dependencyLocations", new DependencyLocationConnectionCgBuilder(), selection);
    }

    /**
     * Locations of a software dependency across projects under this group. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GroupCgBuilder dependencyLocations(DependencyLocationConnectionCgBuilder selection) {
        return $_field("dependencyLocations", selection);
    }

    /**
     * Locations of a software dependency across projects under this group. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GroupCgBuilder dependencyLocations(Consumer<DependencyLocationConnectionCgBuilder> selection, Consumer<DependencyLocationsArgs> options) {
        return $_field("dependencyLocations", new DependencyLocationConnectionCgBuilder(), selection, new DependencyLocationsArgs(), options);
    }

    /**
     * Locations of a software dependency across projects under this group. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GroupCgBuilder dependencyLocations(DependencyLocationConnectionCgBuilder selection, Consumer<DependencyLocationsArgs> options) {
        return $_field("dependencyLocations", selection, new DependencyLocationsArgs(), options);
    }

    /**
     * Number of dependency proxy blobs cached in the group.
     */
    public GroupCgBuilder dependencyProxyBlobCount() {
        return $_field("dependencyProxyBlobCount");
    }

    /**
     * Number of dependency proxy blobs cached in the group.
     */
    public GroupCgBuilder dependencyProxyBlobCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxyBlobCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency Proxy blobs.
     */
    public GroupCgBuilder dependencyProxyBlobs(Consumer<DependencyProxyBlobConnectionCgBuilder> selection) {
        return $_field("dependencyProxyBlobs", new DependencyProxyBlobConnectionCgBuilder(), selection);
    }

    /**
     * Dependency Proxy blobs.
     */
    public GroupCgBuilder dependencyProxyBlobs(DependencyProxyBlobConnectionCgBuilder selection) {
        return $_field("dependencyProxyBlobs", selection);
    }

    /**
     * Dependency Proxy blobs.
     */
    public GroupCgBuilder dependencyProxyBlobs(Consumer<DependencyProxyBlobConnectionCgBuilder> selection, Consumer<DependencyProxyBlobsArgs> options) {
        return $_field("dependencyProxyBlobs", new DependencyProxyBlobConnectionCgBuilder(), selection, new DependencyProxyBlobsArgs(), options);
    }

    /**
     * Dependency Proxy blobs.
     */
    public GroupCgBuilder dependencyProxyBlobs(DependencyProxyBlobConnectionCgBuilder selection, Consumer<DependencyProxyBlobsArgs> options) {
        return $_field("dependencyProxyBlobs", selection, new DependencyProxyBlobsArgs(), options);
    }

    /**
     * Number of dependency proxy images cached in the group.
     */
    public GroupCgBuilder dependencyProxyImageCount() {
        return $_field("dependencyProxyImageCount");
    }

    /**
     * Number of dependency proxy images cached in the group.
     */
    public GroupCgBuilder dependencyProxyImageCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxyImageCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Prefix for pulling images when using the dependency proxy.
     */
    public GroupCgBuilder dependencyProxyImagePrefix() {
        return $_field("dependencyProxyImagePrefix");
    }

    /**
     * Prefix for pulling images when using the dependency proxy.
     */
    public GroupCgBuilder dependencyProxyImagePrefix(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxyImagePrefix", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency proxy TTL policy for the group.
     */
    public GroupCgBuilder dependencyProxyImageTtlPolicy(Consumer<DependencyProxyImageTtlGroupPolicyCgBuilder> selection) {
        return $_field("dependencyProxyImageTtlPolicy", new DependencyProxyImageTtlGroupPolicyCgBuilder(), selection);
    }

    /**
     * Dependency proxy TTL policy for the group.
     */
    public GroupCgBuilder dependencyProxyImageTtlPolicy(DependencyProxyImageTtlGroupPolicyCgBuilder selection) {
        return $_field("dependencyProxyImageTtlPolicy", selection);
    }

    /**
     * Dependency proxy TTL policy for the group.
     */
    public GroupCgBuilder dependencyProxyImageTtlPolicy(Consumer<DependencyProxyImageTtlGroupPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxyImageTtlPolicy", new DependencyProxyImageTtlGroupPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency proxy TTL policy for the group.
     */
    public GroupCgBuilder dependencyProxyImageTtlPolicy(DependencyProxyImageTtlGroupPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxyImageTtlPolicy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency Proxy manifests.
     */
    public GroupCgBuilder dependencyProxyManifests(Consumer<DependencyProxyManifestConnectionCgBuilder> selection) {
        return $_field("dependencyProxyManifests", new DependencyProxyManifestConnectionCgBuilder(), selection);
    }

    /**
     * Dependency Proxy manifests.
     */
    public GroupCgBuilder dependencyProxyManifests(DependencyProxyManifestConnectionCgBuilder selection) {
        return $_field("dependencyProxyManifests", selection);
    }

    /**
     * Dependency Proxy manifests.
     */
    public GroupCgBuilder dependencyProxyManifests(Consumer<DependencyProxyManifestConnectionCgBuilder> selection, Consumer<DependencyProxyManifestsArgs> options) {
        return $_field("dependencyProxyManifests", new DependencyProxyManifestConnectionCgBuilder(), selection, new DependencyProxyManifestsArgs(), options);
    }

    /**
     * Dependency Proxy manifests.
     */
    public GroupCgBuilder dependencyProxyManifests(DependencyProxyManifestConnectionCgBuilder selection, Consumer<DependencyProxyManifestsArgs> options) {
        return $_field("dependencyProxyManifests", selection, new DependencyProxyManifestsArgs(), options);
    }

    /**
     * Dependency Proxy settings for the group.
     */
    public GroupCgBuilder dependencyProxySetting(Consumer<DependencyProxySettingCgBuilder> selection) {
        return $_field("dependencyProxySetting", new DependencyProxySettingCgBuilder(), selection);
    }

    /**
     * Dependency Proxy settings for the group.
     */
    public GroupCgBuilder dependencyProxySetting(DependencyProxySettingCgBuilder selection) {
        return $_field("dependencyProxySetting", selection);
    }

    /**
     * Dependency Proxy settings for the group.
     */
    public GroupCgBuilder dependencyProxySetting(Consumer<DependencyProxySettingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxySetting", new DependencyProxySettingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency Proxy settings for the group.
     */
    public GroupCgBuilder dependencyProxySetting(DependencyProxySettingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxySetting", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total size of the dependency proxy cached images.
     */
    public GroupCgBuilder dependencyProxyTotalSize() {
        return $_field("dependencyProxyTotalSize");
    }

    /**
     * Total size of the dependency proxy cached images.
     */
    public GroupCgBuilder dependencyProxyTotalSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxyTotalSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total size of the dependency proxy cached images in bytes, encoded as a string.
     */
    public GroupCgBuilder dependencyProxyTotalSizeBytes() {
        return $_field("dependencyProxyTotalSizeBytes");
    }

    /**
     * Total size of the dependency proxy cached images in bytes, encoded as a string.
     */
    public GroupCgBuilder dependencyProxyTotalSizeBytes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxyTotalSizeBytes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total size of the dependency proxy cached images in bytes. Deprecated in GitLab 16.1: Use `dependencyProxyTotalSizeBytes`.
     *
     * @deprecated Use `dependencyProxyTotalSizeBytes`. Deprecated in GitLab 16.1.
     */
    @Deprecated
    public GroupCgBuilder dependencyProxyTotalSizeInBytes() {
        return $_field("dependencyProxyTotalSizeInBytes");
    }

    /**
     * Total size of the dependency proxy cached images in bytes. Deprecated in GitLab 16.1: Use `dependencyProxyTotalSizeBytes`.
     *
     * @deprecated Use `dependencyProxyTotalSizeBytes`. Deprecated in GitLab 16.1.
     */
    @Deprecated
    public GroupCgBuilder dependencyProxyTotalSizeInBytes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxyTotalSizeInBytes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of descendant groups of this group.
     */
    public GroupCgBuilder descendantGroups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("descendantGroups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * List of descendant groups of this group.
     */
    public GroupCgBuilder descendantGroups(GroupConnectionCgBuilder selection) {
        return $_field("descendantGroups", selection);
    }

    /**
     * List of descendant groups of this group.
     */
    public GroupCgBuilder descendantGroups(Consumer<GroupConnectionCgBuilder> selection, Consumer<DescendantGroupsArgs> options) {
        return $_field("descendantGroups", new GroupConnectionCgBuilder(), selection, new DescendantGroupsArgs(), options);
    }

    /**
     * List of descendant groups of this group.
     */
    public GroupCgBuilder descendantGroups(GroupConnectionCgBuilder selection, Consumer<DescendantGroupsArgs> options) {
        return $_field("descendantGroups", selection, new DescendantGroupsArgs(), options);
    }

    /**
     * Count of direct descendant groups of the group.
     */
    public GroupCgBuilder descendantGroupsCount() {
        return $_field("descendantGroupsCount");
    }

    /**
     * Count of direct descendant groups of the group.
     */
    public GroupCgBuilder descendantGroupsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descendantGroupsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the namespace.
     */
    public GroupCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the namespace.
     */
    public GroupCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public GroupCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public GroupCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the namespace is designated to centrally manage security policies. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder designatedAsCsp() {
        return $_field("designatedAsCsp");
    }

    /**
     * Indicates whether the namespace is designated to centrally manage security policies. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder designatedAsCsp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designatedAsCsp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group's DORA metrics.
     */
    public GroupCgBuilder dora(Consumer<GroupDoraCgBuilder> selection) {
        return $_field("dora", new GroupDoraCgBuilder(), selection);
    }

    /**
     * Group's DORA metrics.
     */
    public GroupCgBuilder dora(GroupDoraCgBuilder selection) {
        return $_field("dora", selection);
    }

    /**
     * Group's DORA metrics.
     */
    public GroupCgBuilder dora(Consumer<GroupDoraCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dora", new GroupDoraCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group's DORA metrics.
     */
    public GroupCgBuilder dora(GroupDoraCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dora", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group's DORA scores for all projects by DORA key metric for the last complete month.
     */
    public GroupCgBuilder doraPerformanceScoreCounts(Consumer<DoraPerformanceScoreCountConnectionCgBuilder> selection) {
        return $_field("doraPerformanceScoreCounts", new DoraPerformanceScoreCountConnectionCgBuilder(), selection);
    }

    /**
     * Group's DORA scores for all projects by DORA key metric for the last complete month.
     */
    public GroupCgBuilder doraPerformanceScoreCounts(DoraPerformanceScoreCountConnectionCgBuilder selection) {
        return $_field("doraPerformanceScoreCounts", selection);
    }

    /**
     * Group's DORA scores for all projects by DORA key metric for the last complete month.
     */
    public GroupCgBuilder doraPerformanceScoreCounts(Consumer<DoraPerformanceScoreCountConnectionCgBuilder> selection, Consumer<DoraPerformanceScoreCountsArgs> options) {
        return $_field("doraPerformanceScoreCounts", new DoraPerformanceScoreCountConnectionCgBuilder(), selection, new DoraPerformanceScoreCountsArgs(), options);
    }

    /**
     * Group's DORA scores for all projects by DORA key metric for the last complete month.
     */
    public GroupCgBuilder doraPerformanceScoreCounts(DoraPerformanceScoreCountConnectionCgBuilder selection, Consumer<DoraPerformanceScoreCountsArgs> options) {
        return $_field("doraPerformanceScoreCounts", selection, new DoraPerformanceScoreCountsArgs(), options);
    }

    /**
     * Indicates whether Duo Agent Platform auto mode is enabled for the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder duoAutoModeEnabled() {
        return $_field("duoAutoModeEnabled");
    }

    /**
     * Indicates whether Duo Agent Platform auto mode is enabled for the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder duoAutoModeEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoAutoModeEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether GitLab Duo features are enabled for the group. Introduced in GitLab 16.10: Status: Experiment.
     */
    public GroupCgBuilder duoFeaturesEnabled() {
        return $_field("duoFeaturesEnabled");
    }

    /**
     * Indicates whether GitLab Duo features are enabled for the group. Introduced in GitLab 16.10: Status: Experiment.
     */
    public GroupCgBuilder duoFeaturesEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoFeaturesEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the group Duo settings page. Introduced in GitLab 18.9: Status: Experiment.
     */
    public GroupCgBuilder duoSettingsPath() {
        return $_field("duoSettingsPath");
    }

    /**
     * Path of the group Duo settings page. Introduced in GitLab 18.9: Status: Experiment.
     */
    public GroupCgBuilder duoSettingsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoSettingsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo Agent Platform session artifacts for the group. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GroupCgBuilder duoWorkflowSessionArtifacts(Consumer<DuoWorkflowSessionArtifactConnectionCgBuilder> selection) {
        return $_field("duoWorkflowSessionArtifacts", new DuoWorkflowSessionArtifactConnectionCgBuilder(), selection);
    }

    /**
     * Duo Agent Platform session artifacts for the group. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GroupCgBuilder duoWorkflowSessionArtifacts(DuoWorkflowSessionArtifactConnectionCgBuilder selection) {
        return $_field("duoWorkflowSessionArtifacts", selection);
    }

    /**
     * Duo Agent Platform session artifacts for the group. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GroupCgBuilder duoWorkflowSessionArtifacts(Consumer<DuoWorkflowSessionArtifactConnectionCgBuilder> selection, Consumer<DuoWorkflowSessionArtifactsArgs> options) {
        return $_field("duoWorkflowSessionArtifacts", new DuoWorkflowSessionArtifactConnectionCgBuilder(), selection, new DuoWorkflowSessionArtifactsArgs(), options);
    }

    /**
     * Duo Agent Platform session artifacts for the group. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GroupCgBuilder duoWorkflowSessionArtifacts(DuoWorkflowSessionArtifactConnectionCgBuilder selection, Consumer<DuoWorkflowSessionArtifactsArgs> options) {
        return $_field("duoWorkflowSessionArtifacts", selection, new DuoWorkflowSessionArtifactsArgs(), options);
    }

    /**
     * Path for editing group.
     */
    public GroupCgBuilder editPath() {
        return $_field("editPath");
    }

    /**
     * Path for editing group.
     */
    public GroupCgBuilder editPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if a group has email notifications disabled.
     */
    public GroupCgBuilder emailsDisabled() {
        return $_field("emailsDisabled");
    }

    /**
     * Indicates if a group has email notifications disabled.
     */
    public GroupCgBuilder emailsDisabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emailsDisabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if a group has email notifications enabled.
     */
    public GroupCgBuilder emailsEnabled() {
        return $_field("emailsEnabled");
    }

    /**
     * Indicates if a group has email notifications enabled.
     */
    public GroupCgBuilder emailsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emailsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the group has limited users for a free plan.
     */
    public GroupCgBuilder enforceFreeUserCap() {
        return $_field("enforceFreeUserCap");
    }

    /**
     * Indicates whether the group has limited users for a free plan.
     */
    public GroupCgBuilder enforceFreeUserCap(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enforceFreeUserCap", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment scopes of the group.
     */
    public GroupCgBuilder environmentScopes(Consumer<CiGroupEnvironmentScopeConnectionCgBuilder> selection) {
        return $_field("environmentScopes", new CiGroupEnvironmentScopeConnectionCgBuilder(), selection);
    }

    /**
     * Environment scopes of the group.
     */
    public GroupCgBuilder environmentScopes(CiGroupEnvironmentScopeConnectionCgBuilder selection) {
        return $_field("environmentScopes", selection);
    }

    /**
     * Environment scopes of the group.
     */
    public GroupCgBuilder environmentScopes(Consumer<CiGroupEnvironmentScopeConnectionCgBuilder> selection, Consumer<EnvironmentScopesArgs> options) {
        return $_field("environmentScopes", new CiGroupEnvironmentScopeConnectionCgBuilder(), selection, new EnvironmentScopesArgs(), options);
    }

    /**
     * Environment scopes of the group.
     */
    public GroupCgBuilder environmentScopes(CiGroupEnvironmentScopeConnectionCgBuilder selection, Consumer<EnvironmentScopesArgs> options) {
        return $_field("environmentScopes", selection, new EnvironmentScopesArgs(), options);
    }

    /**
     * Find a single epic. Deprecated in GitLab 17.5: Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/).
     *
     * @deprecated Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/). Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epic(Consumer<EpicCgBuilder> selection) {
        return $_field("epic", new EpicCgBuilder(), selection);
    }

    /**
     * Find a single epic. Deprecated in GitLab 17.5: Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/).
     *
     * @deprecated Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/). Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epic(EpicCgBuilder selection) {
        return $_field("epic", selection);
    }

    /**
     * Find a single epic. Deprecated in GitLab 17.5: Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/).
     *
     * @deprecated Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/). Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epic(Consumer<EpicCgBuilder> selection, Consumer<EpicArgs> options) {
        return $_field("epic", new EpicCgBuilder(), selection, new EpicArgs(), options);
    }

    /**
     * Find a single epic. Deprecated in GitLab 17.5: Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/).
     *
     * @deprecated Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/). Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epic(EpicCgBuilder selection, Consumer<EpicArgs> options) {
        return $_field("epic", selection, new EpicArgs(), options);
    }

    /**
     * Find a single epic board. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epicBoard(Consumer<EpicBoardCgBuilder> selection) {
        return $_field("epicBoard", new EpicBoardCgBuilder(), selection);
    }

    /**
     * Find a single epic board. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epicBoard(EpicBoardCgBuilder selection) {
        return $_field("epicBoard", selection);
    }

    /**
     * Find a single epic board. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epicBoard(Consumer<EpicBoardCgBuilder> selection, Consumer<EpicBoardArgs> options) {
        return $_field("epicBoard", new EpicBoardCgBuilder(), selection, new EpicBoardArgs(), options);
    }

    /**
     * Find a single epic board. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epicBoard(EpicBoardCgBuilder selection, Consumer<EpicBoardArgs> options) {
        return $_field("epicBoard", selection, new EpicBoardArgs(), options);
    }

    /**
     * Find epic boards. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epicBoards(Consumer<EpicBoardConnectionCgBuilder> selection) {
        return $_field("epicBoards", new EpicBoardConnectionCgBuilder(), selection);
    }

    /**
     * Find epic boards. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epicBoards(EpicBoardConnectionCgBuilder selection) {
        return $_field("epicBoards", selection);
    }

    /**
     * Find epic boards. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epicBoards(Consumer<EpicBoardConnectionCgBuilder> selection, Consumer<EpicBoardsArgs> options) {
        return $_field("epicBoards", new EpicBoardConnectionCgBuilder(), selection, new EpicBoardsArgs(), options);
    }

    /**
     * Find epic boards. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epicBoards(EpicBoardConnectionCgBuilder selection, Consumer<EpicBoardsArgs> options) {
        return $_field("epicBoards", selection, new EpicBoardsArgs(), options);
    }

    /**
     * Find epics. Deprecated in GitLab 17.5: Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/).
     *
     * @deprecated Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/). Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epics(Consumer<EpicConnectionCgBuilder> selection) {
        return $_field("epics", new EpicConnectionCgBuilder(), selection);
    }

    /**
     * Find epics. Deprecated in GitLab 17.5: Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/).
     *
     * @deprecated Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/). Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epics(EpicConnectionCgBuilder selection) {
        return $_field("epics", selection);
    }

    /**
     * Find epics. Deprecated in GitLab 17.5: Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/).
     *
     * @deprecated Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/). Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epics(Consumer<EpicConnectionCgBuilder> selection, Consumer<EpicsArgs> options) {
        return $_field("epics", new EpicConnectionCgBuilder(), selection, new EpicsArgs(), options);
    }

    /**
     * Find epics. Deprecated in GitLab 17.5: Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/).
     *
     * @deprecated Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/). Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epics(EpicConnectionCgBuilder selection, Consumer<EpicsArgs> options) {
        return $_field("epics", selection, new EpicsArgs(), options);
    }

    /**
     * Indicates if Epics are enabled for namespace. Deprecated in GitLab 17.5: Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/).
     *
     * @deprecated Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/). Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epicsEnabled() {
        return $_field("epicsEnabled");
    }

    /**
     * Indicates if Epics are enabled for namespace. Deprecated in GitLab 17.5: Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/).
     *
     * @deprecated Replaced by `WorkItem` type. For more information, see [migration guide](https://docs.gitlab.com/api/graphql/epic_work_items_api_migration_guide/). Deprecated in GitLab 17.5.
     */
    @Deprecated
    public GroupCgBuilder epicsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("epicsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * External locations that receive audit events belonging to the group. Deprecated in GitLab 18.10: Use `externalAuditEventStreamingDestinations` instead.
     *
     * @deprecated Use `externalAuditEventStreamingDestinations` instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public GroupCgBuilder externalAuditEventDestinations(Consumer<ExternalAuditEventDestinationConnectionCgBuilder> selection) {
        return $_field("externalAuditEventDestinations", new ExternalAuditEventDestinationConnectionCgBuilder(), selection);
    }

    /**
     * External locations that receive audit events belonging to the group. Deprecated in GitLab 18.10: Use `externalAuditEventStreamingDestinations` instead.
     *
     * @deprecated Use `externalAuditEventStreamingDestinations` instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public GroupCgBuilder externalAuditEventDestinations(ExternalAuditEventDestinationConnectionCgBuilder selection) {
        return $_field("externalAuditEventDestinations", selection);
    }

    /**
     * External locations that receive audit events belonging to the group. Deprecated in GitLab 18.10: Use `externalAuditEventStreamingDestinations` instead.
     *
     * @deprecated Use `externalAuditEventStreamingDestinations` instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public GroupCgBuilder externalAuditEventDestinations(Consumer<ExternalAuditEventDestinationConnectionCgBuilder> selection, Consumer<ExternalAuditEventDestinationsArgs> options) {
        return $_field("externalAuditEventDestinations", new ExternalAuditEventDestinationConnectionCgBuilder(), selection, new ExternalAuditEventDestinationsArgs(), options);
    }

    /**
     * External locations that receive audit events belonging to the group. Deprecated in GitLab 18.10: Use `externalAuditEventStreamingDestinations` instead.
     *
     * @deprecated Use `externalAuditEventStreamingDestinations` instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public GroupCgBuilder externalAuditEventDestinations(ExternalAuditEventDestinationConnectionCgBuilder selection, Consumer<ExternalAuditEventDestinationsArgs> options) {
        return $_field("externalAuditEventDestinations", selection, new ExternalAuditEventDestinationsArgs(), options);
    }

    /**
     * External destinations that receive audit events belonging to the group. Introduced in GitLab 16.11: Status: Experiment.
     */
    public GroupCgBuilder externalAuditEventStreamingDestinations(Consumer<GroupAuditEventStreamingDestinationConnectionCgBuilder> selection) {
        return $_field("externalAuditEventStreamingDestinations", new GroupAuditEventStreamingDestinationConnectionCgBuilder(), selection);
    }

    /**
     * External destinations that receive audit events belonging to the group. Introduced in GitLab 16.11: Status: Experiment.
     */
    public GroupCgBuilder externalAuditEventStreamingDestinations(GroupAuditEventStreamingDestinationConnectionCgBuilder selection) {
        return $_field("externalAuditEventStreamingDestinations", selection);
    }

    /**
     * External destinations that receive audit events belonging to the group. Introduced in GitLab 16.11: Status: Experiment.
     */
    public GroupCgBuilder externalAuditEventStreamingDestinations(Consumer<GroupAuditEventStreamingDestinationConnectionCgBuilder> selection, Consumer<ExternalAuditEventStreamingDestinationsArgs> options) {
        return $_field("externalAuditEventStreamingDestinations", new GroupAuditEventStreamingDestinationConnectionCgBuilder(), selection, new ExternalAuditEventStreamingDestinationsArgs(), options);
    }

    /**
     * External destinations that receive audit events belonging to the group. Introduced in GitLab 16.11: Status: Experiment.
     */
    public GroupCgBuilder externalAuditEventStreamingDestinations(GroupAuditEventStreamingDestinationConnectionCgBuilder selection, Consumer<ExternalAuditEventStreamingDestinationsArgs> options) {
        return $_field("externalAuditEventStreamingDestinations", selection, new ExternalAuditEventStreamingDestinationsArgs(), options);
    }

    /**
     * Flow metrics for value stream analytics. Introduced in GitLab 15.10: Status: Experiment.
     */
    public GroupCgBuilder flowMetrics(Consumer<GroupValueStreamAnalyticsFlowMetricsCgBuilder> selection) {
        return $_field("flowMetrics", new GroupValueStreamAnalyticsFlowMetricsCgBuilder(), selection);
    }

    /**
     * Flow metrics for value stream analytics. Introduced in GitLab 15.10: Status: Experiment.
     */
    public GroupCgBuilder flowMetrics(GroupValueStreamAnalyticsFlowMetricsCgBuilder selection) {
        return $_field("flowMetrics", selection);
    }

    /**
     * Flow metrics for value stream analytics. Introduced in GitLab 15.10: Status: Experiment.
     */
    public GroupCgBuilder flowMetrics(Consumer<GroupValueStreamAnalyticsFlowMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowMetrics", new GroupValueStreamAnalyticsFlowMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow metrics for value stream analytics. Introduced in GitLab 15.10: Status: Experiment.
     */
    public GroupCgBuilder flowMetrics(GroupValueStreamAnalyticsFlowMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowMetrics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full name of the group.
     */
    public GroupCgBuilder fullName() {
        return $_field("fullName");
    }

    /**
     * Full name of the group.
     */
    public GroupCgBuilder fullName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the group.
     */
    public GroupCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the group.
     */
    public GroupCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Preview Billable User Changes
     */
    public GroupCgBuilder gitlabSubscriptionsPreviewBillableUserChange(Consumer<PreviewBillableUserChangeCgBuilder> selection) {
        return $_field("gitlabSubscriptionsPreviewBillableUserChange", new PreviewBillableUserChangeCgBuilder(), selection);
    }

    /**
     * Preview Billable User Changes
     */
    public GroupCgBuilder gitlabSubscriptionsPreviewBillableUserChange(PreviewBillableUserChangeCgBuilder selection) {
        return $_field("gitlabSubscriptionsPreviewBillableUserChange", selection);
    }

    /**
     * Preview Billable User Changes
     */
    public GroupCgBuilder gitlabSubscriptionsPreviewBillableUserChange(Consumer<PreviewBillableUserChangeCgBuilder> selection, Consumer<GitlabSubscriptionsPreviewBillableUserChangeArgs> options) {
        return $_field("gitlabSubscriptionsPreviewBillableUserChange", new PreviewBillableUserChangeCgBuilder(), selection, new GitlabSubscriptionsPreviewBillableUserChangeArgs(), options);
    }

    /**
     * Preview Billable User Changes
     */
    public GroupCgBuilder gitlabSubscriptionsPreviewBillableUserChange(PreviewBillableUserChangeCgBuilder selection, Consumer<GitlabSubscriptionsPreviewBillableUserChangeArgs> options) {
        return $_field("gitlabSubscriptionsPreviewBillableUserChange", selection, new GitlabSubscriptionsPreviewBillableUserChangeArgs(), options);
    }

    /**
     * Google Cloud logging configurations that receive audit events belonging to the group. Deprecated in GitLab 18.10: Use `externalAuditEventStreamingDestinations` with `gcpLogging` category instead.
     *
     * @deprecated Use `externalAuditEventStreamingDestinations` with `gcpLogging` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public GroupCgBuilder googleCloudLoggingConfigurations(Consumer<GoogleCloudLoggingConfigurationTypeConnectionCgBuilder> selection) {
        return $_field("googleCloudLoggingConfigurations", new GoogleCloudLoggingConfigurationTypeConnectionCgBuilder(), selection);
    }

    /**
     * Google Cloud logging configurations that receive audit events belonging to the group. Deprecated in GitLab 18.10: Use `externalAuditEventStreamingDestinations` with `gcpLogging` category instead.
     *
     * @deprecated Use `externalAuditEventStreamingDestinations` with `gcpLogging` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public GroupCgBuilder googleCloudLoggingConfigurations(GoogleCloudLoggingConfigurationTypeConnectionCgBuilder selection) {
        return $_field("googleCloudLoggingConfigurations", selection);
    }

    /**
     * Google Cloud logging configurations that receive audit events belonging to the group. Deprecated in GitLab 18.10: Use `externalAuditEventStreamingDestinations` with `gcpLogging` category instead.
     *
     * @deprecated Use `externalAuditEventStreamingDestinations` with `gcpLogging` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public GroupCgBuilder googleCloudLoggingConfigurations(Consumer<GoogleCloudLoggingConfigurationTypeConnectionCgBuilder> selection, Consumer<GoogleCloudLoggingConfigurationsArgs> options) {
        return $_field("googleCloudLoggingConfigurations", new GoogleCloudLoggingConfigurationTypeConnectionCgBuilder(), selection, new GoogleCloudLoggingConfigurationsArgs(), options);
    }

    /**
     * Google Cloud logging configurations that receive audit events belonging to the group. Deprecated in GitLab 18.10: Use `externalAuditEventStreamingDestinations` with `gcpLogging` category instead.
     *
     * @deprecated Use `externalAuditEventStreamingDestinations` with `gcpLogging` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public GroupCgBuilder googleCloudLoggingConfigurations(GoogleCloudLoggingConfigurationTypeConnectionCgBuilder selection, Consumer<GoogleCloudLoggingConfigurationsArgs> options) {
        return $_field("googleCloudLoggingConfigurations", selection, new GoogleCloudLoggingConfigurationsArgs(), options);
    }

    /**
     * A membership of a user within this group.
     */
    public GroupCgBuilder groupMembers(Consumer<GroupMemberConnectionCgBuilder> selection) {
        return $_field("groupMembers", new GroupMemberConnectionCgBuilder(), selection);
    }

    /**
     * A membership of a user within this group.
     */
    public GroupCgBuilder groupMembers(GroupMemberConnectionCgBuilder selection) {
        return $_field("groupMembers", selection);
    }

    /**
     * A membership of a user within this group.
     */
    public GroupCgBuilder groupMembers(Consumer<GroupMemberConnectionCgBuilder> selection, Consumer<GroupMembersArgs> options) {
        return $_field("groupMembers", new GroupMemberConnectionCgBuilder(), selection, new GroupMembersArgs(), options);
    }

    /**
     * A membership of a user within this group.
     */
    public GroupCgBuilder groupMembers(GroupMemberConnectionCgBuilder selection, Consumer<GroupMembersArgs> options) {
        return $_field("groupMembers", selection, new GroupMembersArgs(), options);
    }

    /**
     * Count of direct members of the group.
     */
    public GroupCgBuilder groupMembersCount() {
        return $_field("groupMembersCount");
    }

    /**
     * Count of direct members of the group.
     */
    public GroupCgBuilder groupMembersCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupMembersCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the group.
     */
    public GroupCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the group.
     */
    public GroupCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Import source users of the namespace. This field can only be resolved for one namespace in any single request. Introduced in GitLab 17.2: Status: Experiment.
     */
    public GroupCgBuilder importSourceUsers(Consumer<ImportSourceUserConnectionCgBuilder> selection) {
        return $_field("importSourceUsers", new ImportSourceUserConnectionCgBuilder(), selection);
    }

    /**
     * Import source users of the namespace. This field can only be resolved for one namespace in any single request. Introduced in GitLab 17.2: Status: Experiment.
     */
    public GroupCgBuilder importSourceUsers(ImportSourceUserConnectionCgBuilder selection) {
        return $_field("importSourceUsers", selection);
    }

    /**
     * Import source users of the namespace. This field can only be resolved for one namespace in any single request. Introduced in GitLab 17.2: Status: Experiment.
     */
    public GroupCgBuilder importSourceUsers(Consumer<ImportSourceUserConnectionCgBuilder> selection, Consumer<ImportSourceUsersArgs> options) {
        return $_field("importSourceUsers", new ImportSourceUserConnectionCgBuilder(), selection, new ImportSourceUsersArgs(), options);
    }

    /**
     * Import source users of the namespace. This field can only be resolved for one namespace in any single request. Introduced in GitLab 17.2: Status: Experiment.
     */
    public GroupCgBuilder importSourceUsers(ImportSourceUserConnectionCgBuilder selection, Consumer<ImportSourceUsersArgs> options) {
        return $_field("importSourceUsers", selection, new ImportSourceUsersArgs(), options);
    }

    /**
     * Indicates if group is linked to a subscription.
     */
    public GroupCgBuilder isLinkedToSubscription() {
        return $_field("isLinkedToSubscription");
    }

    /**
     * Indicates if group is linked to a subscription.
     */
    public GroupCgBuilder isLinkedToSubscription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isLinkedToSubscription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the group is archived.
     */
    public GroupCgBuilder isSelfArchived() {
        return $_field("isSelfArchived");
    }

    /**
     * Indicates if the group is archived.
     */
    public GroupCgBuilder isSelfArchived(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isSelfArchived", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if group deletion is in progress. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder isSelfDeletionInProgress() {
        return $_field("isSelfDeletionInProgress");
    }

    /**
     * Indicates if group deletion is in progress. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder isSelfDeletionInProgress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isSelfDeletionInProgress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if group deletion is scheduled. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder isSelfDeletionScheduled() {
        return $_field("isSelfDeletionScheduled");
    }

    /**
     * Indicates if group deletion is scheduled. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder isSelfDeletionScheduled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isSelfDeletionScheduled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issues for projects in this group.
     */
    public GroupCgBuilder issues(Consumer<IssueConnectionCgBuilder> selection) {
        return $_field("issues", new IssueConnectionCgBuilder(), selection);
    }

    /**
     * Issues for projects in this group.
     */
    public GroupCgBuilder issues(IssueConnectionCgBuilder selection) {
        return $_field("issues", selection);
    }

    /**
     * Issues for projects in this group.
     */
    public GroupCgBuilder issues(Consumer<IssueConnectionCgBuilder> selection, Consumer<IssuesArgs> options) {
        return $_field("issues", new IssueConnectionCgBuilder(), selection, new IssuesArgs(), options);
    }

    /**
     * Issues for projects in this group.
     */
    public GroupCgBuilder issues(IssueConnectionCgBuilder selection, Consumer<IssuesArgs> options) {
        return $_field("issues", selection, new IssuesArgs(), options);
    }

    /**
     * Find iteration cadences.
     */
    public GroupCgBuilder iterationCadences(Consumer<IterationCadenceConnectionCgBuilder> selection) {
        return $_field("iterationCadences", new IterationCadenceConnectionCgBuilder(), selection);
    }

    /**
     * Find iteration cadences.
     */
    public GroupCgBuilder iterationCadences(IterationCadenceConnectionCgBuilder selection) {
        return $_field("iterationCadences", selection);
    }

    /**
     * Find iteration cadences.
     */
    public GroupCgBuilder iterationCadences(Consumer<IterationCadenceConnectionCgBuilder> selection, Consumer<IterationCadencesArgs> options) {
        return $_field("iterationCadences", new IterationCadenceConnectionCgBuilder(), selection, new IterationCadencesArgs(), options);
    }

    /**
     * Find iteration cadences.
     */
    public GroupCgBuilder iterationCadences(IterationCadenceConnectionCgBuilder selection, Consumer<IterationCadencesArgs> options) {
        return $_field("iterationCadences", selection, new IterationCadencesArgs(), options);
    }

    /**
     * Find iterations.
     */
    public GroupCgBuilder iterations(Consumer<IterationConnectionCgBuilder> selection) {
        return $_field("iterations", new IterationConnectionCgBuilder(), selection);
    }

    /**
     * Find iterations.
     */
    public GroupCgBuilder iterations(IterationConnectionCgBuilder selection) {
        return $_field("iterations", selection);
    }

    /**
     * Find iterations.
     */
    public GroupCgBuilder iterations(Consumer<IterationConnectionCgBuilder> selection, Consumer<IterationsArgs> options) {
        return $_field("iterations", new IterationConnectionCgBuilder(), selection, new IterationsArgs(), options);
    }

    /**
     * Find iterations.
     */
    public GroupCgBuilder iterations(IterationConnectionCgBuilder selection, Consumer<IterationsArgs> options) {
        return $_field("iterations", selection, new IterationsArgs(), options);
    }

    /**
     * Indicates whether the Knowledge Graph can be enabled for the namespace. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder knowledgeGraphAvailable() {
        return $_field("knowledgeGraphAvailable");
    }

    /**
     * Indicates whether the Knowledge Graph can be enabled for the namespace. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder knowledgeGraphAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("knowledgeGraphAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the Knowledge Graph is enabled for the namespace. Introduced in GitLab 18.10: Status: Experiment.
     */
    public GroupCgBuilder knowledgeGraphEnabled() {
        return $_field("knowledgeGraphEnabled");
    }

    /**
     * Indicates whether the Knowledge Graph is enabled for the namespace. Introduced in GitLab 18.10: Status: Experiment.
     */
    public GroupCgBuilder knowledgeGraphEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("knowledgeGraphEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label available on the group.
     */
    public GroupCgBuilder label(Consumer<LabelCgBuilder> selection) {
        return $_field("label", new LabelCgBuilder(), selection);
    }

    /**
     * Label available on the group.
     */
    public GroupCgBuilder label(LabelCgBuilder selection) {
        return $_field("label", selection);
    }

    /**
     * Label available on the group.
     */
    public GroupCgBuilder label(Consumer<LabelCgBuilder> selection, Consumer<LabelArgs> options) {
        return $_field("label", new LabelCgBuilder(), selection, new LabelArgs(), options);
    }

    /**
     * Label available on the group.
     */
    public GroupCgBuilder label(LabelCgBuilder selection, Consumer<LabelArgs> options) {
        return $_field("label", selection, new LabelArgs(), options);
    }

    /**
     * Labels available on this group.
     */
    public GroupCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection);
    }

    /**
     * Labels available on this group.
     */
    public GroupCgBuilder labels(LabelConnectionCgBuilder selection) {
        return $_field("labels", selection);
    }

    /**
     * Labels available on this group.
     */
    public GroupCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection, Consumer<LabelsArgs> options) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection, new LabelsArgs(), options);
    }

    /**
     * Labels available on this group.
     */
    public GroupCgBuilder labels(LabelConnectionCgBuilder selection, Consumer<LabelsArgs> options) {
        return $_field("labels", selection, new LabelsArgs(), options);
    }

    /**
     * Indicates if Large File Storage (LFS) is enabled for namespace.
     */
    public GroupCgBuilder lfsEnabled() {
        return $_field("lfsEnabled");
    }

    /**
     * Indicates if Large File Storage (LFS) is enabled for namespace.
     */
    public GroupCgBuilder lfsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lfsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Check whether a licensed feature is available. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder licensedFeatureAvailability(Consumer<LicensedFeatureAvailabilityCgBuilder> selection) {
        return $_field("licensedFeatureAvailability", new LicensedFeatureAvailabilityCgBuilder(), selection);
    }

    /**
     * Check whether a licensed feature is available. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder licensedFeatureAvailability(LicensedFeatureAvailabilityCgBuilder selection) {
        return $_field("licensedFeatureAvailability", selection);
    }

    /**
     * Check whether a licensed feature is available. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder licensedFeatureAvailability(Consumer<LicensedFeatureAvailabilityCgBuilder> selection, Consumer<LicensedFeatureAvailabilityArgs> options) {
        return $_field("licensedFeatureAvailability", new LicensedFeatureAvailabilityCgBuilder(), selection, new LicensedFeatureAvailabilityArgs(), options);
    }

    /**
     * Check whether a licensed feature is available. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder licensedFeatureAvailability(LicensedFeatureAvailabilityCgBuilder selection, Consumer<LicensedFeatureAvailabilityArgs> options) {
        return $_field("licensedFeatureAvailability", selection, new LicensedFeatureAvailabilityArgs(), options);
    }

    /**
     * Licensed features available on the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder licensedFeatures(Consumer<NamespaceAvailableFeaturesCgBuilder> selection) {
        return $_field("licensedFeatures", new NamespaceAvailableFeaturesCgBuilder(), selection);
    }

    /**
     * Licensed features available on the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder licensedFeatures(NamespaceAvailableFeaturesCgBuilder selection) {
        return $_field("licensedFeatures", selection);
    }

    /**
     * Licensed features available on the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder licensedFeatures(Consumer<NamespaceAvailableFeaturesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licensedFeatures", new NamespaceAvailableFeaturesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Licensed features available on the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder licensedFeatures(NamespaceAvailableFeaturesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licensedFeatures", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Lifecycle templates available to the namespace. Introduced in GitLab 18.4: Status: Experiment.
     */
    public GroupCgBuilder lifecycleTemplates(Consumer<WorkItemLifecycleCgBuilder> selection) {
        return $_field("lifecycleTemplates", new WorkItemLifecycleCgBuilder(), selection);
    }

    /**
     * Lifecycle templates available to the namespace. Introduced in GitLab 18.4: Status: Experiment.
     */
    public GroupCgBuilder lifecycleTemplates(WorkItemLifecycleCgBuilder selection) {
        return $_field("lifecycleTemplates", selection);
    }

    /**
     * Lifecycle templates available to the namespace. Introduced in GitLab 18.4: Status: Experiment.
     */
    public GroupCgBuilder lifecycleTemplates(Consumer<WorkItemLifecycleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lifecycleTemplates", new WorkItemLifecycleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Lifecycle templates available to the namespace. Introduced in GitLab 18.4: Status: Experiment.
     */
    public GroupCgBuilder lifecycleTemplates(WorkItemLifecycleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lifecycleTemplates", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Lifecycles of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder lifecycles(Consumer<WorkItemLifecycleConnectionCgBuilder> selection) {
        return $_field("lifecycles", new WorkItemLifecycleConnectionCgBuilder(), selection);
    }

    /**
     * Lifecycles of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder lifecycles(WorkItemLifecycleConnectionCgBuilder selection) {
        return $_field("lifecycles", selection);
    }

    /**
     * Lifecycles of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder lifecycles(Consumer<WorkItemLifecycleConnectionCgBuilder> selection, Consumer<LifecyclesArgs> options) {
        return $_field("lifecycles", new WorkItemLifecycleConnectionCgBuilder(), selection, new LifecyclesArgs(), options);
    }

    /**
     * Lifecycles of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder lifecycles(WorkItemLifecycleConnectionCgBuilder selection, Consumer<LifecyclesArgs> options) {
        return $_field("lifecycles", selection, new LifecyclesArgs(), options);
    }

    /**
     * Namespace relevant paths to create links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder linkPaths(Consumer<NamespacesLinkPathsCgBuilder> selection) {
        return $_field("linkPaths", new NamespacesLinkPathsCgBuilder(), selection);
    }

    /**
     * Namespace relevant paths to create links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder linkPaths(NamespacesLinkPathsCgBuilder selection) {
        return $_field("linkPaths", selection);
    }

    /**
     * Namespace relevant paths to create links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder linkPaths(Consumer<NamespacesLinkPathsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkPaths", new NamespacesLinkPathsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace relevant paths to create links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder linkPaths(NamespacesLinkPathsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkPaths", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether AI audit events storage is enforced for all subgroups and projects. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GroupCgBuilder lockAiAuditEventsStorageEnabled() {
        return $_field("lockAiAuditEventsStorageEnabled");
    }

    /**
     * Indicates whether AI audit events storage is enforced for all subgroups and projects. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GroupCgBuilder lockAiAuditEventsStorageEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockAiAuditEventsStorageEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the built-in project templates enabled setting is enforced for all subgroups. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder lockBuiltInProjectTemplatesEnabled() {
        return $_field("lockBuiltInProjectTemplatesEnabled");
    }

    /**
     * Indicates if the built-in project templates enabled setting is enforced for all subgroups. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder lockBuiltInProjectTemplatesEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockBuiltInProjectTemplatesEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the Duo Agent Platform auto mode setting is enforced for all subgroups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder lockDuoAutoModeEnabled() {
        return $_field("lockDuoAutoModeEnabled");
    }

    /**
     * Indicates if the Duo Agent Platform auto mode setting is enforced for all subgroups. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder lockDuoAutoModeEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockDuoAutoModeEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the GitLab Duo features enabled setting is enforced for all subgroups. Introduced in GitLab 16.10: Status: Experiment.
     */
    public GroupCgBuilder lockDuoFeaturesEnabled() {
        return $_field("lockDuoFeaturesEnabled");
    }

    /**
     * Indicates if the GitLab Duo features enabled setting is enforced for all subgroups. Introduced in GitLab 16.10: Status: Experiment.
     */
    public GroupCgBuilder lockDuoFeaturesEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockDuoFeaturesEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if math rendering limits are locked for all descendant groups.
     */
    public GroupCgBuilder lockMathRenderingLimitsEnabled() {
        return $_field("lockMathRenderingLimitsEnabled");
    }

    /**
     * Indicates if math rendering limits are locked for all descendant groups.
     */
    public GroupCgBuilder lockMathRenderingLimitsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockMathRenderingLimitsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the tool approval for session setting is enforced for all subgroups. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder lockToolApprovalForSessionEnabled() {
        return $_field("lockToolApprovalForSessionEnabled");
    }

    /**
     * Indicates if the tool approval for session setting is enforced for all subgroups. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder lockToolApprovalForSessionEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockToolApprovalForSessionEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace relevant paths to create markdown links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder markdownPaths(Consumer<MarkdownPathsCgBuilder> selection) {
        return $_field("markdownPaths", new MarkdownPathsCgBuilder(), selection);
    }

    /**
     * Namespace relevant paths to create markdown links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder markdownPaths(MarkdownPathsCgBuilder selection) {
        return $_field("markdownPaths", selection);
    }

    /**
     * Namespace relevant paths to create markdown links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder markdownPaths(Consumer<MarkdownPathsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("markdownPaths", new MarkdownPathsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace relevant paths to create markdown links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder markdownPaths(MarkdownPathsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("markdownPaths", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if group or any ancestor is scheduled to be deleted. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder markedForDeletion() {
        return $_field("markedForDeletion");
    }

    /**
     * Indicates if group or any ancestor is scheduled to be deleted. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder markedForDeletion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("markedForDeletion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when group was scheduled to be deleted. Introduced in GitLab 16.11: Status: Experiment.
     */
    public GroupCgBuilder markedForDeletionOn() {
        return $_field("markedForDeletionOn");
    }

    /**
     * Date when group was scheduled to be deleted. Introduced in GitLab 16.11: Status: Experiment.
     */
    public GroupCgBuilder markedForDeletionOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("markedForDeletionOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if math rendering limits are used for the group.
     */
    public GroupCgBuilder mathRenderingLimitsEnabled() {
        return $_field("mathRenderingLimitsEnabled");
    }

    /**
     * Indicates if math rendering limits are used for the group.
     */
    public GroupCgBuilder mathRenderingLimitsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mathRenderingLimitsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum access level of the current user in the group.
     */
    public GroupCgBuilder maxAccessLevel(Consumer<AccessLevelCgBuilder> selection) {
        return $_field("maxAccessLevel", new AccessLevelCgBuilder(), selection);
    }

    /**
     * Maximum access level of the current user in the group.
     */
    public GroupCgBuilder maxAccessLevel(AccessLevelCgBuilder selection) {
        return $_field("maxAccessLevel", selection);
    }

    /**
     * Maximum access level of the current user in the group.
     */
    public GroupCgBuilder maxAccessLevel(Consumer<AccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxAccessLevel", new AccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum access level of the current user in the group.
     */
    public GroupCgBuilder maxAccessLevel(AccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxAccessLevel", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom roles available for the group. Introduced in GitLab 16.5: Status: Experiment.
     */
    public GroupCgBuilder memberRoles(Consumer<MemberRoleConnectionCgBuilder> selection) {
        return $_field("memberRoles", new MemberRoleConnectionCgBuilder(), selection);
    }

    /**
     * Custom roles available for the group. Introduced in GitLab 16.5: Status: Experiment.
     */
    public GroupCgBuilder memberRoles(MemberRoleConnectionCgBuilder selection) {
        return $_field("memberRoles", selection);
    }

    /**
     * Custom roles available for the group. Introduced in GitLab 16.5: Status: Experiment.
     */
    public GroupCgBuilder memberRoles(Consumer<MemberRoleConnectionCgBuilder> selection, Consumer<MemberRolesArgs> options) {
        return $_field("memberRoles", new MemberRoleConnectionCgBuilder(), selection, new MemberRolesArgs(), options);
    }

    /**
     * Custom roles available for the group. Introduced in GitLab 16.5: Status: Experiment.
     */
    public GroupCgBuilder memberRoles(MemberRoleConnectionCgBuilder selection, Consumer<MemberRolesArgs> options) {
        return $_field("memberRoles", selection, new MemberRolesArgs(), options);
    }

    /**
     * Indicates if a group is disabled from getting mentioned.
     */
    public GroupCgBuilder mentionsDisabled() {
        return $_field("mentionsDisabled");
    }

    /**
     * Indicates if a group is disabled from getting mentioned.
     */
    public GroupCgBuilder mentionsDisabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mentionsDisabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance violations reported on merge requests merged within the group.
     */
    public GroupCgBuilder mergeRequestViolations(Consumer<ComplianceViolationConnectionCgBuilder> selection) {
        return $_field("mergeRequestViolations", new ComplianceViolationConnectionCgBuilder(), selection);
    }

    /**
     * Compliance violations reported on merge requests merged within the group.
     */
    public GroupCgBuilder mergeRequestViolations(ComplianceViolationConnectionCgBuilder selection) {
        return $_field("mergeRequestViolations", selection);
    }

    /**
     * Compliance violations reported on merge requests merged within the group.
     */
    public GroupCgBuilder mergeRequestViolations(Consumer<ComplianceViolationConnectionCgBuilder> selection, Consumer<MergeRequestViolationsArgs> options) {
        return $_field("mergeRequestViolations", new ComplianceViolationConnectionCgBuilder(), selection, new MergeRequestViolationsArgs(), options);
    }

    /**
     * Compliance violations reported on merge requests merged within the group.
     */
    public GroupCgBuilder mergeRequestViolations(ComplianceViolationConnectionCgBuilder selection, Consumer<MergeRequestViolationsArgs> options) {
        return $_field("mergeRequestViolations", selection, new MergeRequestViolationsArgs(), options);
    }

    /**
     * Merge requests for projects in this group.
     */
    public GroupCgBuilder mergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("mergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests for projects in this group.
     */
    public GroupCgBuilder mergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("mergeRequests", selection);
    }

    /**
     * Merge requests for projects in this group.
     */
    public GroupCgBuilder mergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<MergeRequestsArgs> options) {
        return $_field("mergeRequests", new MergeRequestConnectionCgBuilder(), selection, new MergeRequestsArgs(), options);
    }

    /**
     * Merge requests for projects in this group.
     */
    public GroupCgBuilder mergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<MergeRequestsArgs> options) {
        return $_field("mergeRequests", selection, new MergeRequestsArgs(), options);
    }

    /**
     * Indicates if merge requests are enabled for the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public GroupCgBuilder mergeRequestsEnabled() {
        return $_field("mergeRequestsEnabled");
    }

    /**
     * Indicates if merge requests are enabled for the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public GroupCgBuilder mergeRequestsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata information for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupCgBuilder metadata(Consumer<NamespaceMetadataCgBuilder> selection) {
        return $_field("metadata", new NamespaceMetadataCgBuilder(), selection);
    }

    /**
     * Metadata information for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupCgBuilder metadata(NamespaceMetadataCgBuilder selection) {
        return $_field("metadata", selection);
    }

    /**
     * Metadata information for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupCgBuilder metadata(Consumer<NamespaceMetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new NamespaceMetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata information for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupCgBuilder metadata(NamespaceMetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestones of the group.
     */
    public GroupCgBuilder milestones(Consumer<MilestoneConnectionCgBuilder> selection) {
        return $_field("milestones", new MilestoneConnectionCgBuilder(), selection);
    }

    /**
     * Milestones of the group.
     */
    public GroupCgBuilder milestones(MilestoneConnectionCgBuilder selection) {
        return $_field("milestones", selection);
    }

    /**
     * Milestones of the group.
     */
    public GroupCgBuilder milestones(Consumer<MilestoneConnectionCgBuilder> selection, Consumer<MilestonesArgs> options) {
        return $_field("milestones", new MilestoneConnectionCgBuilder(), selection, new MilestonesArgs(), options);
    }

    /**
     * Milestones of the group.
     */
    public GroupCgBuilder milestones(MilestoneConnectionCgBuilder selection, Consumer<MilestonesArgs> options) {
        return $_field("milestones", selection, new MilestonesArgs(), options);
    }

    /**
     * Name of the group.
     */
    public GroupCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the group.
     */
    public GroupCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace settings for the namespace.
     */
    public GroupCgBuilder namespaceSettings(Consumer<NamespaceSettingsCgBuilder> selection) {
        return $_field("namespaceSettings", new NamespaceSettingsCgBuilder(), selection);
    }

    /**
     * Namespace settings for the namespace.
     */
    public GroupCgBuilder namespaceSettings(NamespaceSettingsCgBuilder selection) {
        return $_field("namespaceSettings", selection);
    }

    /**
     * Namespace settings for the namespace.
     */
    public GroupCgBuilder namespaceSettings(Consumer<NamespaceSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceSettings", new NamespaceSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace settings for the namespace.
     */
    public GroupCgBuilder namespaceSettings(NamespaceSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit data of the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder orbit(Consumer<OrbitNamespaceCgBuilder> selection) {
        return $_field("orbit", new OrbitNamespaceCgBuilder(), selection);
    }

    /**
     * Orbit data of the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder orbit(OrbitNamespaceCgBuilder selection) {
        return $_field("orbit", selection);
    }

    /**
     * Orbit data of the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder orbit(Consumer<OrbitNamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("orbit", new OrbitNamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit data of the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder orbit(OrbitNamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("orbit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit access state of the top-level group. Returns null when the user cannot read the Orbit setting of the group. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder orbitAccess(Consumer<OrbitAccessCgBuilder> selection) {
        return $_field("orbitAccess", new OrbitAccessCgBuilder(), selection);
    }

    /**
     * Orbit access state of the top-level group. Returns null when the user cannot read the Orbit setting of the group. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder orbitAccess(OrbitAccessCgBuilder selection) {
        return $_field("orbitAccess", selection);
    }

    /**
     * Orbit access state of the top-level group. Returns null when the user cannot read the Orbit setting of the group. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder orbitAccess(Consumer<OrbitAccessCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("orbitAccess", new OrbitAccessCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit access state of the top-level group. Returns null when the user cannot read the Orbit setting of the group. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder orbitAccess(OrbitAccessCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("orbitAccess", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit trial state of the top-level group, or of the instance on GitLab Self-Managed and GitLab Dedicated. Returns null when the CustomersDot request fails. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder orbitTrial(Consumer<OrbitTrialCgBuilder> selection) {
        return $_field("orbitTrial", new OrbitTrialCgBuilder(), selection);
    }

    /**
     * Orbit trial state of the top-level group, or of the instance on GitLab Self-Managed and GitLab Dedicated. Returns null when the CustomersDot request fails. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder orbitTrial(OrbitTrialCgBuilder selection) {
        return $_field("orbitTrial", selection);
    }

    /**
     * Orbit trial state of the top-level group, or of the instance on GitLab Self-Managed and GitLab Dedicated. Returns null when the CustomersDot request fails. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder orbitTrial(Consumer<OrbitTrialCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("orbitTrial", new OrbitTrialCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit trial state of the top-level group, or of the instance on GitLab Self-Managed and GitLab Dedicated. Returns null when the CustomersDot request fails. This field can be resolved for at most 10 groups in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder orbitTrial(OrbitTrialCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("orbitTrial", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path for editing group at the organization level. Introduced in GitLab 17.1: Status: Experiment.
     */
    public GroupCgBuilder organizationEditPath() {
        return $_field("organizationEditPath");
    }

    /**
     * Path for editing group at the organization level. Introduced in GitLab 17.1: Status: Experiment.
     */
    public GroupCgBuilder organizationEditPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organizationEditPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Counts of organizations by status for the group.
     */
    public GroupCgBuilder organizationStateCounts(Consumer<OrganizationStateCountsCgBuilder> selection) {
        return $_field("organizationStateCounts", new OrganizationStateCountsCgBuilder(), selection);
    }

    /**
     * Counts of organizations by status for the group.
     */
    public GroupCgBuilder organizationStateCounts(OrganizationStateCountsCgBuilder selection) {
        return $_field("organizationStateCounts", selection);
    }

    /**
     * Counts of organizations by status for the group.
     */
    public GroupCgBuilder organizationStateCounts(Consumer<OrganizationStateCountsCgBuilder> selection, Consumer<OrganizationStateCountsArgs> options) {
        return $_field("organizationStateCounts", new OrganizationStateCountsCgBuilder(), selection, new OrganizationStateCountsArgs(), options);
    }

    /**
     * Counts of organizations by status for the group.
     */
    public GroupCgBuilder organizationStateCounts(OrganizationStateCountsCgBuilder selection, Consumer<OrganizationStateCountsArgs> options) {
        return $_field("organizationStateCounts", selection, new OrganizationStateCountsArgs(), options);
    }

    /**
     * Find organizations of this group.
     */
    public GroupCgBuilder organizations(Consumer<CustomerRelationsOrganizationConnectionCgBuilder> selection) {
        return $_field("organizations", new CustomerRelationsOrganizationConnectionCgBuilder(), selection);
    }

    /**
     * Find organizations of this group.
     */
    public GroupCgBuilder organizations(CustomerRelationsOrganizationConnectionCgBuilder selection) {
        return $_field("organizations", selection);
    }

    /**
     * Find organizations of this group.
     */
    public GroupCgBuilder organizations(Consumer<CustomerRelationsOrganizationConnectionCgBuilder> selection, Consumer<OrganizationsArgs> options) {
        return $_field("organizations", new CustomerRelationsOrganizationConnectionCgBuilder(), selection, new OrganizationsArgs(), options);
    }

    /**
     * Find organizations of this group.
     */
    public GroupCgBuilder organizations(CustomerRelationsOrganizationConnectionCgBuilder selection, Consumer<OrganizationsArgs> options) {
        return $_field("organizations", selection, new OrganizationsArgs(), options);
    }

    /**
     * Package settings for the namespace.
     */
    public GroupCgBuilder packageSettings(Consumer<PackageSettingsCgBuilder> selection) {
        return $_field("packageSettings", new PackageSettingsCgBuilder(), selection);
    }

    /**
     * Package settings for the namespace.
     */
    public GroupCgBuilder packageSettings(PackageSettingsCgBuilder selection) {
        return $_field("packageSettings", selection);
    }

    /**
     * Package settings for the namespace.
     */
    public GroupCgBuilder packageSettings(Consumer<PackageSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageSettings", new PackageSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package settings for the namespace.
     */
    public GroupCgBuilder packageSettings(PackageSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Packages of the group. This field can only be resolved for one group in any single request.
     */
    public GroupCgBuilder packages(Consumer<PackageConnectionCgBuilder> selection) {
        return $_field("packages", new PackageConnectionCgBuilder(), selection);
    }

    /**
     * Packages of the group. This field can only be resolved for one group in any single request.
     */
    public GroupCgBuilder packages(PackageConnectionCgBuilder selection) {
        return $_field("packages", selection);
    }

    /**
     * Packages of the group. This field can only be resolved for one group in any single request.
     */
    public GroupCgBuilder packages(Consumer<PackageConnectionCgBuilder> selection, Consumer<PackagesArgs> options) {
        return $_field("packages", new PackageConnectionCgBuilder(), selection, new PackagesArgs(), options);
    }

    /**
     * Packages of the group. This field can only be resolved for one group in any single request.
     */
    public GroupCgBuilder packages(PackageConnectionCgBuilder selection, Consumer<PackagesArgs> options) {
        return $_field("packages", selection, new PackagesArgs(), options);
    }

    /**
     * List of the namespaces's Pages Deployments.
     */
    public GroupCgBuilder pagesDeployments(Consumer<PagesDeploymentConnectionCgBuilder> selection) {
        return $_field("pagesDeployments", new PagesDeploymentConnectionCgBuilder(), selection);
    }

    /**
     * List of the namespaces's Pages Deployments.
     */
    public GroupCgBuilder pagesDeployments(PagesDeploymentConnectionCgBuilder selection) {
        return $_field("pagesDeployments", selection);
    }

    /**
     * List of the namespaces's Pages Deployments.
     */
    public GroupCgBuilder pagesDeployments(Consumer<PagesDeploymentConnectionCgBuilder> selection, Consumer<PagesDeploymentsArgs> options) {
        return $_field("pagesDeployments", new PagesDeploymentConnectionCgBuilder(), selection, new PagesDeploymentsArgs(), options);
    }

    /**
     * List of the namespaces's Pages Deployments.
     */
    public GroupCgBuilder pagesDeployments(PagesDeploymentConnectionCgBuilder selection, Consumer<PagesDeploymentsArgs> options) {
        return $_field("pagesDeployments", selection, new PagesDeploymentsArgs(), options);
    }

    /**
     * Parent group.
     */
    public GroupCgBuilder parent(Consumer<GroupCgBuilder> selection) {
        return $_field("parent", new GroupCgBuilder(), selection);
    }

    /**
     * Parent group.
     */
    public GroupCgBuilder parent(GroupCgBuilder selection) {
        return $_field("parent", selection);
    }

    /**
     * Parent group.
     */
    public GroupCgBuilder parent(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parent", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Parent group.
     */
    public GroupCgBuilder parent(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the namespace.
     */
    public GroupCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the namespace.
     */
    public GroupCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pending member promotions of the group.
     */
    public GroupCgBuilder pendingMemberApprovals(Consumer<MemberApprovalConnectionCgBuilder> selection) {
        return $_field("pendingMemberApprovals", new MemberApprovalConnectionCgBuilder(), selection);
    }

    /**
     * Pending member promotions of the group.
     */
    public GroupCgBuilder pendingMemberApprovals(MemberApprovalConnectionCgBuilder selection) {
        return $_field("pendingMemberApprovals", selection);
    }

    /**
     * Pending member promotions of the group.
     */
    public GroupCgBuilder pendingMemberApprovals(Consumer<MemberApprovalConnectionCgBuilder> selection, Consumer<PendingMemberApprovalsArgs> options) {
        return $_field("pendingMemberApprovals", new MemberApprovalConnectionCgBuilder(), selection, new PendingMemberApprovalsArgs(), options);
    }

    /**
     * Pending member promotions of the group.
     */
    public GroupCgBuilder pendingMemberApprovals(MemberApprovalConnectionCgBuilder selection, Consumer<PendingMemberApprovalsArgs> options) {
        return $_field("pendingMemberApprovals", selection, new PendingMemberApprovalsArgs(), options);
    }

    /**
     * A pending membership of a user within this group. Introduced in GitLab 16.6: Status: Experiment.
     */
    public GroupCgBuilder pendingMembers(Consumer<PendingMemberInterfaceConnectionCgBuilder> selection) {
        return $_field("pendingMembers", new PendingMemberInterfaceConnectionCgBuilder(), selection);
    }

    /**
     * A pending membership of a user within this group. Introduced in GitLab 16.6: Status: Experiment.
     */
    public GroupCgBuilder pendingMembers(PendingMemberInterfaceConnectionCgBuilder selection) {
        return $_field("pendingMembers", selection);
    }

    /**
     * A pending membership of a user within this group. Introduced in GitLab 16.6: Status: Experiment.
     */
    public GroupCgBuilder pendingMembers(Consumer<PendingMemberInterfaceConnectionCgBuilder> selection, Consumer<PendingMembersArgs> options) {
        return $_field("pendingMembers", new PendingMemberInterfaceConnectionCgBuilder(), selection, new PendingMembersArgs(), options);
    }

    /**
     * A pending membership of a user within this group. Introduced in GitLab 16.6: Status: Experiment.
     */
    public GroupCgBuilder pendingMembers(PendingMemberInterfaceConnectionCgBuilder selection, Consumer<PendingMembersArgs> options) {
        return $_field("pendingMembers", selection, new PendingMembersArgs(), options);
    }

    /**
     * For groups pending deletion, returns the group's scheduled deletion date. For groups not pending deletion, returns a theoretical date based on current settings if marked for deletion today. Introduced in GitLab 16.11: Status: Experiment.
     */
    public GroupCgBuilder permanentDeletionDate() {
        return $_field("permanentDeletionDate");
    }

    /**
     * For groups pending deletion, returns the group's scheduled deletion date. For groups not pending deletion, returns a theoretical date based on current settings if marked for deletion today. Introduced in GitLab 16.11: Status: Experiment.
     */
    public GroupCgBuilder permanentDeletionDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("permanentDeletionDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline analytics.
     */
    public GroupCgBuilder pipelineAnalytics(Consumer<PipelineAnalyticsCgBuilder> selection) {
        return $_field("pipelineAnalytics", new PipelineAnalyticsCgBuilder(), selection);
    }

    /**
     * Pipeline analytics.
     */
    public GroupCgBuilder pipelineAnalytics(PipelineAnalyticsCgBuilder selection) {
        return $_field("pipelineAnalytics", selection);
    }

    /**
     * Pipeline analytics.
     */
    public GroupCgBuilder pipelineAnalytics(Consumer<PipelineAnalyticsCgBuilder> selection, Consumer<PipelineAnalyticsArgs> options) {
        return $_field("pipelineAnalytics", new PipelineAnalyticsCgBuilder(), selection, new PipelineAnalyticsArgs(), options);
    }

    /**
     * Pipeline analytics.
     */
    public GroupCgBuilder pipelineAnalytics(PipelineAnalyticsCgBuilder selection, Consumer<PipelineAnalyticsArgs> options) {
        return $_field("pipelineAnalytics", selection, new PipelineAnalyticsArgs(), options);
    }

    /**
     * Pipeline Execution Policies of the namespace.
     */
    public GroupCgBuilder pipelineExecutionPolicies(Consumer<PipelineExecutionPolicyConnectionCgBuilder> selection) {
        return $_field("pipelineExecutionPolicies", new PipelineExecutionPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline Execution Policies of the namespace.
     */
    public GroupCgBuilder pipelineExecutionPolicies(PipelineExecutionPolicyConnectionCgBuilder selection) {
        return $_field("pipelineExecutionPolicies", selection);
    }

    /**
     * Pipeline Execution Policies of the namespace.
     */
    public GroupCgBuilder pipelineExecutionPolicies(Consumer<PipelineExecutionPolicyConnectionCgBuilder> selection, Consumer<PipelineExecutionPoliciesArgs> options) {
        return $_field("pipelineExecutionPolicies", new PipelineExecutionPolicyConnectionCgBuilder(), selection, new PipelineExecutionPoliciesArgs(), options);
    }

    /**
     * Pipeline Execution Policies of the namespace.
     */
    public GroupCgBuilder pipelineExecutionPolicies(PipelineExecutionPolicyConnectionCgBuilder selection, Consumer<PipelineExecutionPoliciesArgs> options) {
        return $_field("pipelineExecutionPolicies", selection, new PipelineExecutionPoliciesArgs(), options);
    }

    /**
     * Pipeline Execution Schedule Policies of the namespace.
     */
    public GroupCgBuilder pipelineExecutionSchedulePolicies(Consumer<PipelineExecutionSchedulePolicyConnectionCgBuilder> selection) {
        return $_field("pipelineExecutionSchedulePolicies", new PipelineExecutionSchedulePolicyConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline Execution Schedule Policies of the namespace.
     */
    public GroupCgBuilder pipelineExecutionSchedulePolicies(PipelineExecutionSchedulePolicyConnectionCgBuilder selection) {
        return $_field("pipelineExecutionSchedulePolicies", selection);
    }

    /**
     * Pipeline Execution Schedule Policies of the namespace.
     */
    public GroupCgBuilder pipelineExecutionSchedulePolicies(Consumer<PipelineExecutionSchedulePolicyConnectionCgBuilder> selection, Consumer<PipelineExecutionSchedulePoliciesArgs> options) {
        return $_field("pipelineExecutionSchedulePolicies", new PipelineExecutionSchedulePolicyConnectionCgBuilder(), selection, new PipelineExecutionSchedulePoliciesArgs(), options);
    }

    /**
     * Pipeline Execution Schedule Policies of the namespace.
     */
    public GroupCgBuilder pipelineExecutionSchedulePolicies(PipelineExecutionSchedulePolicyConnectionCgBuilder selection, Consumer<PipelineExecutionSchedulePoliciesArgs> options) {
        return $_field("pipelineExecutionSchedulePolicies", selection, new PipelineExecutionSchedulePoliciesArgs(), options);
    }

    /**
     * Subscription plan associated with the namespace. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder plan(Consumer<NamespacePlanCgBuilder> selection) {
        return $_field("plan", new NamespacePlanCgBuilder(), selection);
    }

    /**
     * Subscription plan associated with the namespace. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder plan(NamespacePlanCgBuilder selection) {
        return $_field("plan", selection);
    }

    /**
     * Subscription plan associated with the namespace. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder plan(Consumer<NamespacePlanCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("plan", new NamespacePlanCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Subscription plan associated with the namespace. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder plan(NamespacePlanCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("plan", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Policy store catalogs. Returns `null` when the policy store experiment is not active for the group. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupCgBuilder policyStore(Consumer<PolicyStoreCgBuilder> selection) {
        return $_field("policyStore", new PolicyStoreCgBuilder(), selection);
    }

    /**
     * Policy store catalogs. Returns `null` when the policy store experiment is not active for the group. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupCgBuilder policyStore(PolicyStoreCgBuilder selection) {
        return $_field("policyStore", selection);
    }

    /**
     * Policy store catalogs. Returns `null` when the policy store experiment is not active for the group. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupCgBuilder policyStore(Consumer<PolicyStoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyStore", new PolicyStoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Policy store catalogs. Returns `null` when the policy store experiment is not active for the group. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupCgBuilder policyStore(PolicyStoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyStore", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance statuses for the projects in a group and its subgroups. Introduced in GitLab 17.10: Status: Experiment.
     */
    public GroupCgBuilder projectComplianceRequirementsStatus(Consumer<ProjectComplianceRequirementStatusConnectionCgBuilder> selection) {
        return $_field("projectComplianceRequirementsStatus", new ProjectComplianceRequirementStatusConnectionCgBuilder(), selection);
    }

    /**
     * Compliance statuses for the projects in a group and its subgroups. Introduced in GitLab 17.10: Status: Experiment.
     */
    public GroupCgBuilder projectComplianceRequirementsStatus(ProjectComplianceRequirementStatusConnectionCgBuilder selection) {
        return $_field("projectComplianceRequirementsStatus", selection);
    }

    /**
     * Compliance statuses for the projects in a group and its subgroups. Introduced in GitLab 17.10: Status: Experiment.
     */
    public GroupCgBuilder projectComplianceRequirementsStatus(Consumer<ProjectComplianceRequirementStatusConnectionCgBuilder> selection, Consumer<ProjectComplianceRequirementsStatusArgs> options) {
        return $_field("projectComplianceRequirementsStatus", new ProjectComplianceRequirementStatusConnectionCgBuilder(), selection, new ProjectComplianceRequirementsStatusArgs(), options);
    }

    /**
     * Compliance statuses for the projects in a group and its subgroups. Introduced in GitLab 17.10: Status: Experiment.
     */
    public GroupCgBuilder projectComplianceRequirementsStatus(ProjectComplianceRequirementStatusConnectionCgBuilder selection, Consumer<ProjectComplianceRequirementsStatusArgs> options) {
        return $_field("projectComplianceRequirementsStatus", selection, new ProjectComplianceRequirementsStatusArgs(), options);
    }

    /**
     * Compliance standards adherence for the projects in a group and its subgroups.
     */
    public GroupCgBuilder projectComplianceStandardsAdherence(Consumer<ComplianceStandardsAdherenceConnectionCgBuilder> selection) {
        return $_field("projectComplianceStandardsAdherence", new ComplianceStandardsAdherenceConnectionCgBuilder(), selection);
    }

    /**
     * Compliance standards adherence for the projects in a group and its subgroups.
     */
    public GroupCgBuilder projectComplianceStandardsAdherence(ComplianceStandardsAdherenceConnectionCgBuilder selection) {
        return $_field("projectComplianceStandardsAdherence", selection);
    }

    /**
     * Compliance standards adherence for the projects in a group and its subgroups.
     */
    public GroupCgBuilder projectComplianceStandardsAdherence(Consumer<ComplianceStandardsAdherenceConnectionCgBuilder> selection, Consumer<ProjectComplianceStandardsAdherenceArgs> options) {
        return $_field("projectComplianceStandardsAdherence", new ComplianceStandardsAdherenceConnectionCgBuilder(), selection, new ProjectComplianceStandardsAdherenceArgs(), options);
    }

    /**
     * Compliance standards adherence for the projects in a group and its subgroups.
     */
    public GroupCgBuilder projectComplianceStandardsAdherence(ComplianceStandardsAdherenceConnectionCgBuilder selection, Consumer<ProjectComplianceStandardsAdherenceArgs> options) {
        return $_field("projectComplianceStandardsAdherence", selection, new ProjectComplianceStandardsAdherenceArgs(), options);
    }

    /**
     * Compliance violations for the projects in a group and its subgroups. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder projectComplianceViolations(Consumer<ProjectComplianceViolationConnectionCgBuilder> selection) {
        return $_field("projectComplianceViolations", new ProjectComplianceViolationConnectionCgBuilder(), selection);
    }

    /**
     * Compliance violations for the projects in a group and its subgroups. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder projectComplianceViolations(ProjectComplianceViolationConnectionCgBuilder selection) {
        return $_field("projectComplianceViolations", selection);
    }

    /**
     * Compliance violations for the projects in a group and its subgroups. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder projectComplianceViolations(Consumer<ProjectComplianceViolationConnectionCgBuilder> selection, Consumer<ProjectComplianceViolationsArgs> options) {
        return $_field("projectComplianceViolations", new ProjectComplianceViolationConnectionCgBuilder(), selection, new ProjectComplianceViolationsArgs(), options);
    }

    /**
     * Compliance violations for the projects in a group and its subgroups. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder projectComplianceViolations(ProjectComplianceViolationConnectionCgBuilder selection, Consumer<ProjectComplianceViolationsArgs> options) {
        return $_field("projectComplianceViolations", selection, new ProjectComplianceViolationsArgs(), options);
    }

    /**
     * Permission level required to create projects in the group.
     */
    public GroupCgBuilder projectCreationLevel() {
        return $_field("projectCreationLevel");
    }

    /**
     * Permission level required to create projects in the group.
     */
    public GroupCgBuilder projectCreationLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectCreationLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Statistics of the projects in the group. Only available from `Query.groups`. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder projectStatistics(Consumer<NamespaceProjectStatisticsCgBuilder> selection) {
        return $_field("projectStatistics", new NamespaceProjectStatisticsCgBuilder(), selection);
    }

    /**
     * Statistics of the projects in the group. Only available from `Query.groups`. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder projectStatistics(NamespaceProjectStatisticsCgBuilder selection) {
        return $_field("projectStatistics", selection);
    }

    /**
     * Statistics of the projects in the group. Only available from `Query.groups`. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder projectStatistics(Consumer<NamespaceProjectStatisticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectStatistics", new NamespaceProjectStatisticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Statistics of the projects in the group. Only available from `Query.groups`. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder projectStatistics(NamespaceProjectStatisticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectStatistics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Projects within this namespace. Returns projects from the parent group if namespace is project.
     */
    public GroupCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects within this namespace. Returns projects from the parent group if namespace is project.
     */
    public GroupCgBuilder projects(ProjectConnectionCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Projects within this namespace. Returns projects from the parent group if namespace is project.
     */
    public GroupCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection, new ProjectsArgs(), options);
    }

    /**
     * Projects within this namespace. Returns projects from the parent group if namespace is project.
     */
    public GroupCgBuilder projects(ProjectConnectionCgBuilder selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", selection, new ProjectsArgs(), options);
    }

    /**
     * Count of direct projects in the group.
     */
    public GroupCgBuilder projectsCount() {
        return $_field("projectsCount");
    }

    /**
     * Count of direct projects in the group.
     */
    public GroupCgBuilder projectsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of recently visited boards of the group. Maximum size is 4.
     */
    public GroupCgBuilder recentIssueBoards(Consumer<BoardConnectionCgBuilder> selection) {
        return $_field("recentIssueBoards", new BoardConnectionCgBuilder(), selection);
    }

    /**
     * List of recently visited boards of the group. Maximum size is 4.
     */
    public GroupCgBuilder recentIssueBoards(BoardConnectionCgBuilder selection) {
        return $_field("recentIssueBoards", selection);
    }

    /**
     * List of recently visited boards of the group. Maximum size is 4.
     */
    public GroupCgBuilder recentIssueBoards(Consumer<BoardConnectionCgBuilder> selection, Consumer<RecentIssueBoardsArgs> options) {
        return $_field("recentIssueBoards", new BoardConnectionCgBuilder(), selection, new RecentIssueBoardsArgs(), options);
    }

    /**
     * List of recently visited boards of the group. Maximum size is 4.
     */
    public GroupCgBuilder recentIssueBoards(BoardConnectionCgBuilder selection, Consumer<RecentIssueBoardsArgs> options) {
        return $_field("recentIssueBoards", selection, new RecentIssueBoardsArgs(), options);
    }

    /**
     * Releases belonging to projects in the group.
     */
    public GroupCgBuilder releases(Consumer<ReleaseConnectionCgBuilder> selection) {
        return $_field("releases", new ReleaseConnectionCgBuilder(), selection);
    }

    /**
     * Releases belonging to projects in the group.
     */
    public GroupCgBuilder releases(ReleaseConnectionCgBuilder selection) {
        return $_field("releases", selection);
    }

    /**
     * Releases belonging to projects in the group.
     */
    public GroupCgBuilder releases(Consumer<ReleaseConnectionCgBuilder> selection, Consumer<ReleasesArgs> options) {
        return $_field("releases", new ReleaseConnectionCgBuilder(), selection, new ReleasesArgs(), options);
    }

    /**
     * Releases belonging to projects in the group.
     */
    public GroupCgBuilder releases(ReleaseConnectionCgBuilder selection, Consumer<ReleasesArgs> options) {
        return $_field("releases", selection, new ReleasesArgs(), options);
    }

    /**
     * Cluster agents in the namespace with remote development capabilities Deprecated in GitLab 17.8: Use `workspacesClusterAgents`.
     *
     * @deprecated Use `workspacesClusterAgents`. Deprecated in GitLab 17.8.
     */
    @Deprecated
    public GroupCgBuilder remoteDevelopmentClusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection) {
        return $_field("remoteDevelopmentClusterAgents", new ClusterAgentConnectionCgBuilder(), selection);
    }

    /**
     * Cluster agents in the namespace with remote development capabilities Deprecated in GitLab 17.8: Use `workspacesClusterAgents`.
     *
     * @deprecated Use `workspacesClusterAgents`. Deprecated in GitLab 17.8.
     */
    @Deprecated
    public GroupCgBuilder remoteDevelopmentClusterAgents(ClusterAgentConnectionCgBuilder selection) {
        return $_field("remoteDevelopmentClusterAgents", selection);
    }

    /**
     * Cluster agents in the namespace with remote development capabilities Deprecated in GitLab 17.8: Use `workspacesClusterAgents`.
     *
     * @deprecated Use `workspacesClusterAgents`. Deprecated in GitLab 17.8.
     */
    @Deprecated
    public GroupCgBuilder remoteDevelopmentClusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection, Consumer<RemoteDevelopmentClusterAgentsArgs> options) {
        return $_field("remoteDevelopmentClusterAgents", new ClusterAgentConnectionCgBuilder(), selection, new RemoteDevelopmentClusterAgentsArgs(), options);
    }

    /**
     * Cluster agents in the namespace with remote development capabilities Deprecated in GitLab 17.8: Use `workspacesClusterAgents`.
     *
     * @deprecated Use `workspacesClusterAgents`. Deprecated in GitLab 17.8.
     */
    @Deprecated
    public GroupCgBuilder remoteDevelopmentClusterAgents(ClusterAgentConnectionCgBuilder selection, Consumer<RemoteDevelopmentClusterAgentsArgs> options) {
        return $_field("remoteDevelopmentClusterAgents", selection, new RemoteDevelopmentClusterAgentsArgs(), options);
    }

    /**
     * Number of projects in the root namespace where the repository size exceeds the limit. This only applies to namespaces under Project limit enforcement.
     */
    public GroupCgBuilder repositorySizeExcessProjectCount() {
        return $_field("repositorySizeExcessProjectCount");
    }

    /**
     * Number of projects in the root namespace where the repository size exceeds the limit. This only applies to namespaces under Project limit enforcement.
     */
    public GroupCgBuilder repositorySizeExcessProjectCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repositorySizeExcessProjectCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if users can request access to namespace.
     */
    public GroupCgBuilder requestAccessEnabled() {
        return $_field("requestAccessEnabled");
    }

    /**
     * Indicates if users can request access to namespace.
     */
    public GroupCgBuilder requestAccessEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestAccessEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if all users in the group are required to set up two-factor authentication.
     */
    public GroupCgBuilder requireTwoFactorAuthentication() {
        return $_field("requireTwoFactorAuthentication");
    }

    /**
     * Indicates if all users in the group are required to set up two-factor authentication.
     */
    public GroupCgBuilder requireTwoFactorAuthentication(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requireTwoFactorAuthentication", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Top-level namespace of the namespace.
     */
    public GroupCgBuilder rootNamespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("rootNamespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Top-level namespace of the namespace.
     */
    public GroupCgBuilder rootNamespace(NamespaceCgBuilder selection) {
        return $_field("rootNamespace", selection);
    }

    /**
     * Top-level namespace of the namespace.
     */
    public GroupCgBuilder rootNamespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootNamespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Top-level namespace of the namespace.
     */
    public GroupCgBuilder rootNamespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootNamespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated storage statistics of the namespace. Only available for root namespaces.
     */
    public GroupCgBuilder rootStorageStatistics(Consumer<RootStorageStatisticsCgBuilder> selection) {
        return $_field("rootStorageStatistics", new RootStorageStatisticsCgBuilder(), selection);
    }

    /**
     * Aggregated storage statistics of the namespace. Only available for root namespaces.
     */
    public GroupCgBuilder rootStorageStatistics(RootStorageStatisticsCgBuilder selection) {
        return $_field("rootStorageStatistics", selection);
    }

    /**
     * Aggregated storage statistics of the namespace. Only available for root namespaces.
     */
    public GroupCgBuilder rootStorageStatistics(Consumer<RootStorageStatisticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootStorageStatistics", new RootStorageStatisticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated storage statistics of the namespace. Only available for root namespaces.
     */
    public GroupCgBuilder rootStorageStatistics(RootStorageStatisticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootStorageStatistics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information used for provisioning the runner on a cloud provider. Returns `null` if the GitLab instance is not a SaaS instance. Introduced in GitLab 16.10: Status: Experiment.
     */
    public GroupCgBuilder runnerCloudProvisioning(Consumer<CiRunnerCloudProvisioningCgBuilder> selection) {
        return $_field("runnerCloudProvisioning", new CiRunnerCloudProvisioningCgBuilder(), selection);
    }

    /**
     * Information used for provisioning the runner on a cloud provider. Returns `null` if the GitLab instance is not a SaaS instance. Introduced in GitLab 16.10: Status: Experiment.
     */
    public GroupCgBuilder runnerCloudProvisioning(CiRunnerCloudProvisioningCgBuilder selection) {
        return $_field("runnerCloudProvisioning", selection);
    }

    /**
     * Information used for provisioning the runner on a cloud provider. Returns `null` if the GitLab instance is not a SaaS instance. Introduced in GitLab 16.10: Status: Experiment.
     */
    public GroupCgBuilder runnerCloudProvisioning(Consumer<CiRunnerCloudProvisioningCgBuilder> selection, Consumer<RunnerCloudProvisioningArgs> options) {
        return $_field("runnerCloudProvisioning", new CiRunnerCloudProvisioningCgBuilder(), selection, new RunnerCloudProvisioningArgs(), options);
    }

    /**
     * Information used for provisioning the runner on a cloud provider. Returns `null` if the GitLab instance is not a SaaS instance. Introduced in GitLab 16.10: Status: Experiment.
     */
    public GroupCgBuilder runnerCloudProvisioning(CiRunnerCloudProvisioningCgBuilder selection, Consumer<RunnerCloudProvisioningArgs> options) {
        return $_field("runnerCloudProvisioning", selection, new RunnerCloudProvisioningArgs(), options);
    }

    /**
     * Find runners visible to the current user.
     */
    public GroupCgBuilder runners(Consumer<CiRunnerConnectionCgBuilder> selection) {
        return $_field("runners", new CiRunnerConnectionCgBuilder(), selection);
    }

    /**
     * Find runners visible to the current user.
     */
    public GroupCgBuilder runners(CiRunnerConnectionCgBuilder selection) {
        return $_field("runners", selection);
    }

    /**
     * Find runners visible to the current user.
     */
    public GroupCgBuilder runners(Consumer<CiRunnerConnectionCgBuilder> selection, Consumer<RunnersArgs> options) {
        return $_field("runners", new CiRunnerConnectionCgBuilder(), selection, new RunnersArgs(), options);
    }

    /**
     * Find runners visible to the current user.
     */
    public GroupCgBuilder runners(CiRunnerConnectionCgBuilder selection, Consumer<RunnersArgs> options) {
        return $_field("runners", selection, new RunnersArgs(), options);
    }

    /**
     * Saved replies available to the group. This field can only be resolved for one group in any single request.
     */
    public GroupCgBuilder savedReplies(Consumer<GroupSavedReplyConnectionCgBuilder> selection) {
        return $_field("savedReplies", new GroupSavedReplyConnectionCgBuilder(), selection);
    }

    /**
     * Saved replies available to the group. This field can only be resolved for one group in any single request.
     */
    public GroupCgBuilder savedReplies(GroupSavedReplyConnectionCgBuilder selection) {
        return $_field("savedReplies", selection);
    }

    /**
     * Saved replies available to the group. This field can only be resolved for one group in any single request.
     */
    public GroupCgBuilder savedReplies(Consumer<GroupSavedReplyConnectionCgBuilder> selection, Consumer<SavedRepliesArgs> options) {
        return $_field("savedReplies", new GroupSavedReplyConnectionCgBuilder(), selection, new SavedRepliesArgs(), options);
    }

    /**
     * Saved replies available to the group. This field can only be resolved for one group in any single request.
     */
    public GroupCgBuilder savedReplies(GroupSavedReplyConnectionCgBuilder selection, Consumer<SavedRepliesArgs> options) {
        return $_field("savedReplies", selection, new SavedRepliesArgs(), options);
    }

    /**
     * Saved reply in the group. This field can only be resolved for one group in any single request.
     */
    public GroupCgBuilder savedReply(Consumer<GroupSavedReplyCgBuilder> selection) {
        return $_field("savedReply", new GroupSavedReplyCgBuilder(), selection);
    }

    /**
     * Saved reply in the group. This field can only be resolved for one group in any single request.
     */
    public GroupCgBuilder savedReply(GroupSavedReplyCgBuilder selection) {
        return $_field("savedReply", selection);
    }

    /**
     * Saved reply in the group. This field can only be resolved for one group in any single request.
     */
    public GroupCgBuilder savedReply(Consumer<GroupSavedReplyCgBuilder> selection, Consumer<SavedReplyArgs> options) {
        return $_field("savedReply", new GroupSavedReplyCgBuilder(), selection, new SavedReplyArgs(), options);
    }

    /**
     * Saved reply in the group. This field can only be resolved for one group in any single request.
     */
    public GroupCgBuilder savedReply(GroupSavedReplyCgBuilder selection, Consumer<SavedReplyArgs> options) {
        return $_field("savedReply", selection, new SavedReplyArgs(), options);
    }

    /**
     * Saved views associated with the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder savedViews(Consumer<WorkItemSavedViewTypeConnectionCgBuilder> selection) {
        return $_field("savedViews", new WorkItemSavedViewTypeConnectionCgBuilder(), selection);
    }

    /**
     * Saved views associated with the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder savedViews(WorkItemSavedViewTypeConnectionCgBuilder selection) {
        return $_field("savedViews", selection);
    }

    /**
     * Saved views associated with the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder savedViews(Consumer<WorkItemSavedViewTypeConnectionCgBuilder> selection, Consumer<SavedViewsArgs> options) {
        return $_field("savedViews", new WorkItemSavedViewTypeConnectionCgBuilder(), selection, new SavedViewsArgs(), options);
    }

    /**
     * Saved views associated with the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder savedViews(WorkItemSavedViewTypeConnectionCgBuilder selection, Consumer<SavedViewsArgs> options) {
        return $_field("savedViews", selection, new SavedViewsArgs(), options);
    }

    /**
     * Scan Execution Policies of the namespace.
     */
    public GroupCgBuilder scanExecutionPolicies(Consumer<ScanExecutionPolicyConnectionCgBuilder> selection) {
        return $_field("scanExecutionPolicies", new ScanExecutionPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Scan Execution Policies of the namespace.
     */
    public GroupCgBuilder scanExecutionPolicies(ScanExecutionPolicyConnectionCgBuilder selection) {
        return $_field("scanExecutionPolicies", selection);
    }

    /**
     * Scan Execution Policies of the namespace.
     */
    public GroupCgBuilder scanExecutionPolicies(Consumer<ScanExecutionPolicyConnectionCgBuilder> selection, Consumer<ScanExecutionPoliciesArgs> options) {
        return $_field("scanExecutionPolicies", new ScanExecutionPolicyConnectionCgBuilder(), selection, new ScanExecutionPoliciesArgs(), options);
    }

    /**
     * Scan Execution Policies of the namespace.
     */
    public GroupCgBuilder scanExecutionPolicies(ScanExecutionPolicyConnectionCgBuilder selection, Consumer<ScanExecutionPoliciesArgs> options) {
        return $_field("scanExecutionPolicies", selection, new ScanExecutionPoliciesArgs(), options);
    }

    /**
     * Scan Result Policies of the project Deprecated in GitLab 16.9: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 16.9.
     */
    @Deprecated
    public GroupCgBuilder scanResultPolicies(Consumer<ScanResultPolicyConnectionCgBuilder> selection) {
        return $_field("scanResultPolicies", new ScanResultPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Scan Result Policies of the project Deprecated in GitLab 16.9: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 16.9.
     */
    @Deprecated
    public GroupCgBuilder scanResultPolicies(ScanResultPolicyConnectionCgBuilder selection) {
        return $_field("scanResultPolicies", selection);
    }

    /**
     * Scan Result Policies of the project Deprecated in GitLab 16.9: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 16.9.
     */
    @Deprecated
    public GroupCgBuilder scanResultPolicies(Consumer<ScanResultPolicyConnectionCgBuilder> selection, Consumer<ScanResultPoliciesArgs> options) {
        return $_field("scanResultPolicies", new ScanResultPolicyConnectionCgBuilder(), selection, new ScanResultPoliciesArgs(), options);
    }

    /**
     * Scan Result Policies of the project Deprecated in GitLab 16.9: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 16.9.
     */
    @Deprecated
    public GroupCgBuilder scanResultPolicies(ScanResultPolicyConnectionCgBuilder selection, Consumer<ScanResultPoliciesArgs> options) {
        return $_field("scanResultPolicies", selection, new ScanResultPoliciesArgs(), options);
    }

    /**
     * Secrets Manager entitlement for the top-level group. Returns null for non-root groups, INELIGIBLE when unresolvable. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GroupCgBuilder secretsManagerEntitlement(Consumer<SecretsManagerEntitlementCgBuilder> selection) {
        return $_field("secretsManagerEntitlement", new SecretsManagerEntitlementCgBuilder(), selection);
    }

    /**
     * Secrets Manager entitlement for the top-level group. Returns null for non-root groups, INELIGIBLE when unresolvable. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GroupCgBuilder secretsManagerEntitlement(SecretsManagerEntitlementCgBuilder selection) {
        return $_field("secretsManagerEntitlement", selection);
    }

    /**
     * Secrets Manager entitlement for the top-level group. Returns null for non-root groups, INELIGIBLE when unresolvable. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GroupCgBuilder secretsManagerEntitlement(Consumer<SecretsManagerEntitlementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretsManagerEntitlement", new SecretsManagerEntitlementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Secrets Manager entitlement for the top-level group. Returns null for non-root groups, INELIGIBLE when unresolvable. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GroupCgBuilder secretsManagerEntitlement(SecretsManagerEntitlementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretsManagerEntitlement", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security categories for the group.
     */
    public GroupCgBuilder securityCategories(Consumer<SecurityCategoryCgBuilder> selection) {
        return $_field("securityCategories", new SecurityCategoryCgBuilder(), selection);
    }

    /**
     * Security categories for the group.
     */
    public GroupCgBuilder securityCategories(SecurityCategoryCgBuilder selection) {
        return $_field("securityCategories", selection);
    }

    /**
     * Security categories for the group.
     */
    public GroupCgBuilder securityCategories(Consumer<SecurityCategoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityCategories", new SecurityCategoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security categories for the group.
     */
    public GroupCgBuilder securityCategories(SecurityCategoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityCategories", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security metrics.This feature is currently under development and not yet available for general use. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder securityMetrics(Consumer<SecurityMetricsCgBuilder> selection) {
        return $_field("securityMetrics", new SecurityMetricsCgBuilder(), selection);
    }

    /**
     * Security metrics.This feature is currently under development and not yet available for general use. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder securityMetrics(SecurityMetricsCgBuilder selection) {
        return $_field("securityMetrics", selection);
    }

    /**
     * Security metrics.This feature is currently under development and not yet available for general use. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder securityMetrics(Consumer<SecurityMetricsCgBuilder> selection, Consumer<SecurityMetricsArgs> options) {
        return $_field("securityMetrics", new SecurityMetricsCgBuilder(), selection, new SecurityMetricsArgs(), options);
    }

    /**
     * Security metrics.This feature is currently under development and not yet available for general use. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder securityMetrics(SecurityMetricsCgBuilder selection, Consumer<SecurityMetricsArgs> options) {
        return $_field("securityMetrics", selection, new SecurityMetricsArgs(), options);
    }

    /**
     * List of security policies configured for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder securityPolicies(Consumer<SecurityPolicyTypeConnectionCgBuilder> selection) {
        return $_field("securityPolicies", new SecurityPolicyTypeConnectionCgBuilder(), selection);
    }

    /**
     * List of security policies configured for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder securityPolicies(SecurityPolicyTypeConnectionCgBuilder selection) {
        return $_field("securityPolicies", selection);
    }

    /**
     * List of security policies configured for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder securityPolicies(Consumer<SecurityPolicyTypeConnectionCgBuilder> selection, Consumer<SecurityPoliciesArgs> options) {
        return $_field("securityPolicies", new SecurityPolicyTypeConnectionCgBuilder(), selection, new SecurityPoliciesArgs(), options);
    }

    /**
     * List of security policies configured for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder securityPolicies(SecurityPolicyTypeConnectionCgBuilder selection, Consumer<SecurityPoliciesArgs> options) {
        return $_field("securityPolicies", selection, new SecurityPoliciesArgs(), options);
    }

    /**
     * Security policy project assigned to the namespace.
     */
    public GroupCgBuilder securityPolicyProject(Consumer<ProjectCgBuilder> selection) {
        return $_field("securityPolicyProject", new ProjectCgBuilder(), selection);
    }

    /**
     * Security policy project assigned to the namespace.
     */
    public GroupCgBuilder securityPolicyProject(ProjectCgBuilder selection) {
        return $_field("securityPolicyProject", selection);
    }

    /**
     * Security policy project assigned to the namespace.
     */
    public GroupCgBuilder securityPolicyProject(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityPolicyProject", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security policy project assigned to the namespace.
     */
    public GroupCgBuilder securityPolicyProject(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityPolicyProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security policy project suggestions
     */
    public GroupCgBuilder securityPolicyProjectSuggestions(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("securityPolicyProjectSuggestions", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Security policy project suggestions
     */
    public GroupCgBuilder securityPolicyProjectSuggestions(ProjectConnectionCgBuilder selection) {
        return $_field("securityPolicyProjectSuggestions", selection);
    }

    /**
     * Security policy project suggestions
     */
    public GroupCgBuilder securityPolicyProjectSuggestions(Consumer<ProjectConnectionCgBuilder> selection, Consumer<SecurityPolicyProjectSuggestionsArgs> options) {
        return $_field("securityPolicyProjectSuggestions", new ProjectConnectionCgBuilder(), selection, new SecurityPolicyProjectSuggestionsArgs(), options);
    }

    /**
     * Security policy project suggestions
     */
    public GroupCgBuilder securityPolicyProjectSuggestions(ProjectConnectionCgBuilder selection, Consumer<SecurityPolicyProjectSuggestionsArgs> options) {
        return $_field("securityPolicyProjectSuggestions", selection, new SecurityPolicyProjectSuggestionsArgs(), options);
    }

    /**
     * Security posture counters for the group. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder securityPostureCounters(Consumer<SecurityPostureCountersCgBuilder> selection) {
        return $_field("securityPostureCounters", new SecurityPostureCountersCgBuilder(), selection);
    }

    /**
     * Security posture counters for the group. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder securityPostureCounters(SecurityPostureCountersCgBuilder selection) {
        return $_field("securityPostureCounters", selection);
    }

    /**
     * Security posture counters for the group. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder securityPostureCounters(Consumer<SecurityPostureCountersCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityPostureCounters", new SecurityPostureCountersCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security posture counters for the group. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder securityPostureCounters(SecurityPostureCountersCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityPostureCounters", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if sharing a project with another group within the group is prevented.
     */
    public GroupCgBuilder shareWithGroupLock() {
        return $_field("shareWithGroupLock");
    }

    /**
     * Indicates if sharing a project with another group within the group is prevented.
     */
    public GroupCgBuilder shareWithGroupLock(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shareWithGroupLock", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of shared groups this group was invited to.
     */
    public GroupCgBuilder sharedGroups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("sharedGroups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * List of shared groups this group was invited to.
     */
    public GroupCgBuilder sharedGroups(GroupConnectionCgBuilder selection) {
        return $_field("sharedGroups", selection);
    }

    /**
     * List of shared groups this group was invited to.
     */
    public GroupCgBuilder sharedGroups(Consumer<GroupConnectionCgBuilder> selection, Consumer<SharedGroupsArgs> options) {
        return $_field("sharedGroups", new GroupConnectionCgBuilder(), selection, new SharedGroupsArgs(), options);
    }

    /**
     * List of shared groups this group was invited to.
     */
    public GroupCgBuilder sharedGroups(GroupConnectionCgBuilder selection, Consumer<SharedGroupsArgs> options) {
        return $_field("sharedGroups", selection, new SharedGroupsArgs(), options);
    }

    /**
     * List of shared projects this group was invited to.
     */
    public GroupCgBuilder sharedProjects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("sharedProjects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * List of shared projects this group was invited to.
     */
    public GroupCgBuilder sharedProjects(ProjectConnectionCgBuilder selection) {
        return $_field("sharedProjects", selection);
    }

    /**
     * List of shared projects this group was invited to.
     */
    public GroupCgBuilder sharedProjects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<SharedProjectsArgs> options) {
        return $_field("sharedProjects", new ProjectConnectionCgBuilder(), selection, new SharedProjectsArgs(), options);
    }

    /**
     * List of shared projects this group was invited to.
     */
    public GroupCgBuilder sharedProjects(ProjectConnectionCgBuilder selection, Consumer<SharedProjectsArgs> options) {
        return $_field("sharedProjects", selection, new SharedProjectsArgs(), options);
    }

    /**
     * Shared runners availability for the namespace and its descendants.
     */
    public GroupCgBuilder sharedRunnersSetting() {
        return $_field("sharedRunnersSetting");
    }

    /**
     * Shared runners availability for the namespace and its descendants.
     */
    public GroupCgBuilder sharedRunnersSetting(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sharedRunnersSetting", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Data needed to render the sidebar for the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder sidebar(Consumer<NamespaceSidebarCgBuilder> selection) {
        return $_field("sidebar", new NamespaceSidebarCgBuilder(), selection);
    }

    /**
     * Data needed to render the sidebar for the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder sidebar(NamespaceSidebarCgBuilder selection) {
        return $_field("sidebar", selection);
    }

    /**
     * Data needed to render the sidebar for the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder sidebar(Consumer<NamespaceSidebarCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sidebar", new NamespaceSidebarCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Data needed to render the sidebar for the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder sidebar(NamespaceSidebarCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sidebar", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Finds a single default role for the group. Available only for SaaS. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder standardRole(Consumer<StandardRoleCgBuilder> selection) {
        return $_field("standardRole", new StandardRoleCgBuilder(), selection);
    }

    /**
     * Finds a single default role for the group. Available only for SaaS. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder standardRole(StandardRoleCgBuilder selection) {
        return $_field("standardRole", selection);
    }

    /**
     * Finds a single default role for the group. Available only for SaaS. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder standardRole(Consumer<StandardRoleCgBuilder> selection, Consumer<StandardRoleArgs> options) {
        return $_field("standardRole", new StandardRoleCgBuilder(), selection, new StandardRoleArgs(), options);
    }

    /**
     * Finds a single default role for the group. Available only for SaaS. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder standardRole(StandardRoleCgBuilder selection, Consumer<StandardRoleArgs> options) {
        return $_field("standardRole", selection, new StandardRoleArgs(), options);
    }

    /**
     * Default roles available for the group. Available only for SaaS. Introduced in GitLab 17.4: Status: Experiment.
     */
    public GroupCgBuilder standardRoles(Consumer<StandardRoleConnectionCgBuilder> selection) {
        return $_field("standardRoles", new StandardRoleConnectionCgBuilder(), selection);
    }

    /**
     * Default roles available for the group. Available only for SaaS. Introduced in GitLab 17.4: Status: Experiment.
     */
    public GroupCgBuilder standardRoles(StandardRoleConnectionCgBuilder selection) {
        return $_field("standardRoles", selection);
    }

    /**
     * Default roles available for the group. Available only for SaaS. Introduced in GitLab 17.4: Status: Experiment.
     */
    public GroupCgBuilder standardRoles(Consumer<StandardRoleConnectionCgBuilder> selection, Consumer<StandardRolesArgs> options) {
        return $_field("standardRoles", new StandardRoleConnectionCgBuilder(), selection, new StandardRolesArgs(), options);
    }

    /**
     * Default roles available for the group. Available only for SaaS. Introduced in GitLab 17.4: Status: Experiment.
     */
    public GroupCgBuilder standardRoles(StandardRoleConnectionCgBuilder selection, Consumer<StandardRolesArgs> options) {
        return $_field("standardRoles", selection, new StandardRolesArgs(), options);
    }

    /**
     * Group statistics.
     */
    public GroupCgBuilder stats(Consumer<GroupStatsCgBuilder> selection) {
        return $_field("stats", new GroupStatsCgBuilder(), selection);
    }

    /**
     * Group statistics.
     */
    public GroupCgBuilder stats(GroupStatsCgBuilder selection) {
        return $_field("stats", selection);
    }

    /**
     * Group statistics.
     */
    public GroupCgBuilder stats(Consumer<GroupStatsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stats", new GroupStatsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group statistics.
     */
    public GroupCgBuilder stats(GroupStatsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stats", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Statuses of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder statuses(Consumer<WorkItemStatusConnectionCgBuilder> selection) {
        return $_field("statuses", new WorkItemStatusConnectionCgBuilder(), selection);
    }

    /**
     * Statuses of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder statuses(WorkItemStatusConnectionCgBuilder selection) {
        return $_field("statuses", selection);
    }

    /**
     * Statuses of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder statuses(Consumer<WorkItemStatusConnectionCgBuilder> selection, Consumer<StatusesArgs> options) {
        return $_field("statuses", new WorkItemStatusConnectionCgBuilder(), selection, new StatusesArgs(), options);
    }

    /**
     * Statuses of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public GroupCgBuilder statuses(WorkItemStatusConnectionCgBuilder selection, Consumer<StatusesArgs> options) {
        return $_field("statuses", selection, new StatusesArgs(), options);
    }

    /**
     * The storage limit (in bytes) included with the root namespace plan. This limit only applies to namespaces under namespace limit enforcement.
     */
    public GroupCgBuilder storageSizeLimit() {
        return $_field("storageSizeLimit");
    }

    /**
     * The storage limit (in bytes) included with the root namespace plan. This limit only applies to namespaces under namespace limit enforcement.
     */
    public GroupCgBuilder storageSizeLimit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("storageSizeLimit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permission level required to create subgroups within the group.
     */
    public GroupCgBuilder subgroupCreationLevel() {
        return $_field("subgroupCreationLevel");
    }

    /**
     * Permission level required to create subgroups within the group.
     */
    public GroupCgBuilder subgroupCreationLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subgroupCreationLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum number of subscribed saved views allowed on the namespace. Introduced in GitLab 18.8: Status: Experiment.
     */
    public GroupCgBuilder subscribedSavedViewLimit() {
        return $_field("subscribedSavedViewLimit");
    }

    /**
     * Maximum number of subscribed saved views allowed on the namespace. Introduced in GitLab 18.8: Status: Experiment.
     */
    public GroupCgBuilder subscribedSavedViewLimit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subscribedSavedViewLimit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find subscription history records. Introduced in GitLab 17.3: Status: Experiment.
     */
    public GroupCgBuilder subscriptionHistory(Consumer<GitlabSubscriptionHistoryConnectionCgBuilder> selection) {
        return $_field("subscriptionHistory", new GitlabSubscriptionHistoryConnectionCgBuilder(), selection);
    }

    /**
     * Find subscription history records. Introduced in GitLab 17.3: Status: Experiment.
     */
    public GroupCgBuilder subscriptionHistory(GitlabSubscriptionHistoryConnectionCgBuilder selection) {
        return $_field("subscriptionHistory", selection);
    }

    /**
     * Find subscription history records. Introduced in GitLab 17.3: Status: Experiment.
     */
    public GroupCgBuilder subscriptionHistory(Consumer<GitlabSubscriptionHistoryConnectionCgBuilder> selection, Consumer<SubscriptionHistoryArgs> options) {
        return $_field("subscriptionHistory", new GitlabSubscriptionHistoryConnectionCgBuilder(), selection, new SubscriptionHistoryArgs(), options);
    }

    /**
     * Find subscription history records. Introduced in GitLab 17.3: Status: Experiment.
     */
    public GroupCgBuilder subscriptionHistory(GitlabSubscriptionHistoryConnectionCgBuilder selection, Consumer<SubscriptionHistoryArgs> options) {
        return $_field("subscriptionHistory", selection, new SubscriptionHistoryArgs(), options);
    }

    /**
     * Targeted messages for the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder targetedMessages(Consumer<TargetedMessageCgBuilder> selection) {
        return $_field("targetedMessages", new TargetedMessageCgBuilder(), selection);
    }

    /**
     * Targeted messages for the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder targetedMessages(TargetedMessageCgBuilder selection) {
        return $_field("targetedMessages", selection);
    }

    /**
     * Targeted messages for the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder targetedMessages(Consumer<TargetedMessageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetedMessages", new TargetedMessageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Targeted messages for the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder targetedMessages(TargetedMessageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetedMessages", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timelog categories for the namespace. Introduced in GitLab 15.3: Status: Experiment.
     */
    public GroupCgBuilder timelogCategories(Consumer<TimeTrackingTimelogCategoryConnectionCgBuilder> selection) {
        return $_field("timelogCategories", new TimeTrackingTimelogCategoryConnectionCgBuilder(), selection);
    }

    /**
     * Timelog categories for the namespace. Introduced in GitLab 15.3: Status: Experiment.
     */
    public GroupCgBuilder timelogCategories(TimeTrackingTimelogCategoryConnectionCgBuilder selection) {
        return $_field("timelogCategories", selection);
    }

    /**
     * Timelog categories for the namespace. Introduced in GitLab 15.3: Status: Experiment.
     */
    public GroupCgBuilder timelogCategories(Consumer<TimeTrackingTimelogCategoryConnectionCgBuilder> selection, Consumer<TimelogCategoriesArgs> options) {
        return $_field("timelogCategories", new TimeTrackingTimelogCategoryConnectionCgBuilder(), selection, new TimelogCategoriesArgs(), options);
    }

    /**
     * Timelog categories for the namespace. Introduced in GitLab 15.3: Status: Experiment.
     */
    public GroupCgBuilder timelogCategories(TimeTrackingTimelogCategoryConnectionCgBuilder selection, Consumer<TimelogCategoriesArgs> options) {
        return $_field("timelogCategories", selection, new TimelogCategoriesArgs(), options);
    }

    /**
     * Time logged on issues and merge requests in the group and its subgroups.
     */
    public GroupCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection);
    }

    /**
     * Time logged on issues and merge requests in the group and its subgroups.
     */
    public GroupCgBuilder timelogs(TimelogConnectionCgBuilder selection) {
        return $_field("timelogs", selection);
    }

    /**
     * Time logged on issues and merge requests in the group and its subgroups.
     */
    public GroupCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection, new TimelogsArgs(), options);
    }

    /**
     * Time logged on issues and merge requests in the group and its subgroups.
     */
    public GroupCgBuilder timelogs(TimelogConnectionCgBuilder selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", selection, new TimelogsArgs(), options);
    }

    /**
     * Indicates whether tool approval for session is enabled for the group. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder toolApprovalForSessionEnabled() {
        return $_field("toolApprovalForSessionEnabled");
    }

    /**
     * Indicates whether tool approval for session is enabled for the group. Introduced in GitLab 18.11: Status: Experiment.
     */
    public GroupCgBuilder toolApprovalForSessionEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolApprovalForSessionEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total repository size of all projects in the root namespace in bytes.
     */
    public GroupCgBuilder totalRepositorySize() {
        return $_field("totalRepositorySize");
    }

    /**
     * Total repository size of all projects in the root namespace in bytes.
     */
    public GroupCgBuilder totalRepositorySize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalRepositorySize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total excess repository size of all projects in the root namespace in bytes. This only applies to namespaces under Project limit enforcement.
     */
    public GroupCgBuilder totalRepositorySizeExcess() {
        return $_field("totalRepositorySizeExcess");
    }

    /**
     * Total excess repository size of all projects in the root namespace in bytes. This only applies to namespaces under Project limit enforcement.
     */
    public GroupCgBuilder totalRepositorySizeExcess(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalRepositorySizeExcess", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the group is currently being transferred. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder transferInProgress() {
        return $_field("transferInProgress");
    }

    /**
     * Indicates if the group is currently being transferred. Introduced in GitLab 19.3: Status: Experiment.
     */
    public GroupCgBuilder transferInProgress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("transferInProgress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Triage and remediation coverage counters for the group, for a given trigger type. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder triageAndRemediationCoverageCounters(Consumer<TriageAndRemediationCoverageCountersCgBuilder> selection) {
        return $_field("triageAndRemediationCoverageCounters", new TriageAndRemediationCoverageCountersCgBuilder(), selection);
    }

    /**
     * Triage and remediation coverage counters for the group, for a given trigger type. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder triageAndRemediationCoverageCounters(TriageAndRemediationCoverageCountersCgBuilder selection) {
        return $_field("triageAndRemediationCoverageCounters", selection);
    }

    /**
     * Triage and remediation coverage counters for the group, for a given trigger type. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder triageAndRemediationCoverageCounters(Consumer<TriageAndRemediationCoverageCountersCgBuilder> selection, Consumer<TriageAndRemediationCoverageCountersArgs> options) {
        return $_field("triageAndRemediationCoverageCounters", new TriageAndRemediationCoverageCountersCgBuilder(), selection, new TriageAndRemediationCoverageCountersArgs(), options);
    }

    /**
     * Triage and remediation coverage counters for the group, for a given trigger type. Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupCgBuilder triageAndRemediationCoverageCounters(TriageAndRemediationCoverageCountersCgBuilder selection, Consumer<TriageAndRemediationCoverageCountersArgs> options) {
        return $_field("triageAndRemediationCoverageCounters", selection, new TriageAndRemediationCoverageCountersArgs(), options);
    }

    /**
     * Time before two-factor authentication is enforced.
     */
    public GroupCgBuilder twoFactorGracePeriod() {
        return $_field("twoFactorGracePeriod");
    }

    /**
     * Time before two-factor authentication is enforced.
     */
    public GroupCgBuilder twoFactorGracePeriod(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("twoFactorGracePeriod", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the group was last updated.
     */
    public GroupCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the group was last updated.
     */
    public GroupCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupCgBuilder userPermissions(Consumer<GroupPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new GroupPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupCgBuilder userPermissions(GroupPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupCgBuilder userPermissions(Consumer<GroupPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new GroupPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public GroupCgBuilder userPermissions(GroupPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about Value Stream Analytics within the group.
     */
    public GroupCgBuilder valueStreamAnalytics(Consumer<ValueStreamAnalyticsCgBuilder> selection) {
        return $_field("valueStreamAnalytics", new ValueStreamAnalyticsCgBuilder(), selection);
    }

    /**
     * Information about Value Stream Analytics within the group.
     */
    public GroupCgBuilder valueStreamAnalytics(ValueStreamAnalyticsCgBuilder selection) {
        return $_field("valueStreamAnalytics", selection);
    }

    /**
     * Information about Value Stream Analytics within the group.
     */
    public GroupCgBuilder valueStreamAnalytics(Consumer<ValueStreamAnalyticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("valueStreamAnalytics", new ValueStreamAnalyticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about Value Stream Analytics within the group.
     */
    public GroupCgBuilder valueStreamAnalytics(ValueStreamAnalyticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("valueStreamAnalytics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated usage counts within the group Introduced in GitLab 16.4: Status: Experiment.
     */
    public GroupCgBuilder valueStreamDashboardUsageOverview(Consumer<ValueStreamDashboardCountCgBuilder> selection) {
        return $_field("valueStreamDashboardUsageOverview", new ValueStreamDashboardCountCgBuilder(), selection);
    }

    /**
     * Aggregated usage counts within the group Introduced in GitLab 16.4: Status: Experiment.
     */
    public GroupCgBuilder valueStreamDashboardUsageOverview(ValueStreamDashboardCountCgBuilder selection) {
        return $_field("valueStreamDashboardUsageOverview", selection);
    }

    /**
     * Aggregated usage counts within the group Introduced in GitLab 16.4: Status: Experiment.
     */
    public GroupCgBuilder valueStreamDashboardUsageOverview(Consumer<ValueStreamDashboardCountCgBuilder> selection, Consumer<ValueStreamDashboardUsageOverviewArgs> options) {
        return $_field("valueStreamDashboardUsageOverview", new ValueStreamDashboardCountCgBuilder(), selection, new ValueStreamDashboardUsageOverviewArgs(), options);
    }

    /**
     * Aggregated usage counts within the group Introduced in GitLab 16.4: Status: Experiment.
     */
    public GroupCgBuilder valueStreamDashboardUsageOverview(ValueStreamDashboardCountCgBuilder selection, Consumer<ValueStreamDashboardUsageOverviewArgs> options) {
        return $_field("valueStreamDashboardUsageOverview", selection, new ValueStreamDashboardUsageOverviewArgs(), options);
    }

    /**
     * Value streams available to the group.
     */
    public GroupCgBuilder valueStreams(Consumer<ValueStreamConnectionCgBuilder> selection) {
        return $_field("valueStreams", new ValueStreamConnectionCgBuilder(), selection);
    }

    /**
     * Value streams available to the group.
     */
    public GroupCgBuilder valueStreams(ValueStreamConnectionCgBuilder selection) {
        return $_field("valueStreams", selection);
    }

    /**
     * Value streams available to the group.
     */
    public GroupCgBuilder valueStreams(Consumer<ValueStreamConnectionCgBuilder> selection, Consumer<ValueStreamsArgs> options) {
        return $_field("valueStreams", new ValueStreamConnectionCgBuilder(), selection, new ValueStreamsArgs(), options);
    }

    /**
     * Value streams available to the group.
     */
    public GroupCgBuilder valueStreams(ValueStreamConnectionCgBuilder selection, Consumer<ValueStreamsArgs> options) {
        return $_field("valueStreams", selection, new ValueStreamsArgs(), options);
    }

    /**
     * Virtual registries cleanup policy of the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesCleanupPolicy(Consumer<VirtualRegistryCleanupPolicyCgBuilder> selection) {
        return $_field("virtualRegistriesCleanupPolicy", new VirtualRegistryCleanupPolicyCgBuilder(), selection);
    }

    /**
     * Virtual registries cleanup policy of the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesCleanupPolicy(VirtualRegistryCleanupPolicyCgBuilder selection) {
        return $_field("virtualRegistriesCleanupPolicy", selection);
    }

    /**
     * Virtual registries cleanup policy of the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesCleanupPolicy(Consumer<VirtualRegistryCleanupPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("virtualRegistriesCleanupPolicy", new VirtualRegistryCleanupPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Virtual registries cleanup policy of the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesCleanupPolicy(VirtualRegistryCleanupPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("virtualRegistriesCleanupPolicy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container virtual registries registered to the group. Returns null if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesContainerRegistries(Consumer<ContainerRegistryConnectionCgBuilder> selection) {
        return $_field("virtualRegistriesContainerRegistries", new ContainerRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Container virtual registries registered to the group. Returns null if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesContainerRegistries(ContainerRegistryConnectionCgBuilder selection) {
        return $_field("virtualRegistriesContainerRegistries", selection);
    }

    /**
     * Container virtual registries registered to the group. Returns null if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesContainerRegistries(Consumer<ContainerRegistryConnectionCgBuilder> selection, Consumer<VirtualRegistriesContainerRegistriesArgs> options) {
        return $_field("virtualRegistriesContainerRegistries", new ContainerRegistryConnectionCgBuilder(), selection, new VirtualRegistriesContainerRegistriesArgs(), options);
    }

    /**
     * Container virtual registries registered to the group. Returns null if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesContainerRegistries(ContainerRegistryConnectionCgBuilder selection, Consumer<VirtualRegistriesContainerRegistriesArgs> options) {
        return $_field("virtualRegistriesContainerRegistries", selection, new VirtualRegistriesContainerRegistriesArgs(), options);
    }

    /**
     * Container upstreams registered to the group. Returns null if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesContainerUpstreams(Consumer<ContainerUpstreamConnectionCgBuilder> selection) {
        return $_field("virtualRegistriesContainerUpstreams", new ContainerUpstreamConnectionCgBuilder(), selection);
    }

    /**
     * Container upstreams registered to the group. Returns null if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesContainerUpstreams(ContainerUpstreamConnectionCgBuilder selection) {
        return $_field("virtualRegistriesContainerUpstreams", selection);
    }

    /**
     * Container upstreams registered to the group. Returns null if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesContainerUpstreams(Consumer<ContainerUpstreamConnectionCgBuilder> selection, Consumer<VirtualRegistriesContainerUpstreamsArgs> options) {
        return $_field("virtualRegistriesContainerUpstreams", new ContainerUpstreamConnectionCgBuilder(), selection, new VirtualRegistriesContainerUpstreamsArgs(), options);
    }

    /**
     * Container upstreams registered to the group. Returns null if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesContainerUpstreams(ContainerUpstreamConnectionCgBuilder selection, Consumer<VirtualRegistriesContainerUpstreamsArgs> options) {
        return $_field("virtualRegistriesContainerUpstreams", selection, new VirtualRegistriesContainerUpstreamsArgs(), options);
    }

    /**
     * Maven virtual registries registered to the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesPackagesMavenRegistries(Consumer<MavenRegistryConnectionCgBuilder> selection) {
        return $_field("virtualRegistriesPackagesMavenRegistries", new MavenRegistryConnectionCgBuilder(), selection);
    }

    /**
     * Maven virtual registries registered to the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesPackagesMavenRegistries(MavenRegistryConnectionCgBuilder selection) {
        return $_field("virtualRegistriesPackagesMavenRegistries", selection);
    }

    /**
     * Maven virtual registries registered to the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesPackagesMavenRegistries(Consumer<MavenRegistryConnectionCgBuilder> selection, Consumer<VirtualRegistriesPackagesMavenRegistriesArgs> options) {
        return $_field("virtualRegistriesPackagesMavenRegistries", new MavenRegistryConnectionCgBuilder(), selection, new VirtualRegistriesPackagesMavenRegistriesArgs(), options);
    }

    /**
     * Maven virtual registries registered to the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesPackagesMavenRegistries(MavenRegistryConnectionCgBuilder selection, Consumer<VirtualRegistriesPackagesMavenRegistriesArgs> options) {
        return $_field("virtualRegistriesPackagesMavenRegistries", selection, new VirtualRegistriesPackagesMavenRegistriesArgs(), options);
    }

    /**
     * Maven upstream registries registered to the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesPackagesMavenUpstreams(Consumer<MavenUpstreamConnectionCgBuilder> selection) {
        return $_field("virtualRegistriesPackagesMavenUpstreams", new MavenUpstreamConnectionCgBuilder(), selection);
    }

    /**
     * Maven upstream registries registered to the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesPackagesMavenUpstreams(MavenUpstreamConnectionCgBuilder selection) {
        return $_field("virtualRegistriesPackagesMavenUpstreams", selection);
    }

    /**
     * Maven upstream registries registered to the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesPackagesMavenUpstreams(Consumer<MavenUpstreamConnectionCgBuilder> selection, Consumer<VirtualRegistriesPackagesMavenUpstreamsArgs> options) {
        return $_field("virtualRegistriesPackagesMavenUpstreams", new MavenUpstreamConnectionCgBuilder(), selection, new VirtualRegistriesPackagesMavenUpstreamsArgs(), options);
    }

    /**
     * Maven upstream registries registered to the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesPackagesMavenUpstreams(MavenUpstreamConnectionCgBuilder selection, Consumer<VirtualRegistriesPackagesMavenUpstreamsArgs> options) {
        return $_field("virtualRegistriesPackagesMavenUpstreams", selection, new VirtualRegistriesPackagesMavenUpstreamsArgs(), options);
    }

    /**
     * Virtual registries settings for the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.5: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesSetting(Consumer<VirtualRegistriesSettingCgBuilder> selection) {
        return $_field("virtualRegistriesSetting", new VirtualRegistriesSettingCgBuilder(), selection);
    }

    /**
     * Virtual registries settings for the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.5: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesSetting(VirtualRegistriesSettingCgBuilder selection) {
        return $_field("virtualRegistriesSetting", selection);
    }

    /**
     * Virtual registries settings for the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.5: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesSetting(Consumer<VirtualRegistriesSettingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("virtualRegistriesSetting", new VirtualRegistriesSettingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Virtual registries settings for the group. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.5: Status: Experiment.
     */
    public GroupCgBuilder virtualRegistriesSetting(VirtualRegistriesSettingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("virtualRegistriesSetting", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visibility of the namespace.
     */
    public GroupCgBuilder visibility() {
        return $_field("visibility");
    }

    /**
     * Visibility of the namespace.
     */
    public GroupCgBuilder visibility(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibility", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerabilities reported on the projects in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection) {
        return $_field("vulnerabilities", new VulnerabilityConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerabilities reported on the projects in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilities(VulnerabilityConnectionCgBuilder selection) {
        return $_field("vulnerabilities", selection);
    }

    /**
     * Vulnerabilities reported on the projects in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection, Consumer<VulnerabilitiesArgs> options) {
        return $_field("vulnerabilities", new VulnerabilityConnectionCgBuilder(), selection, new VulnerabilitiesArgs(), options);
    }

    /**
     * Vulnerabilities reported on the projects in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilities(VulnerabilityConnectionCgBuilder selection, Consumer<VulnerabilitiesArgs> options) {
        return $_field("vulnerabilities", selection, new VulnerabilitiesArgs(), options);
    }

    /**
     * The historical number of vulnerabilities per day for the projects in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilitiesCountByDay(Consumer<VulnerabilitiesCountByDayConnectionCgBuilder> selection) {
        return $_field("vulnerabilitiesCountByDay", new VulnerabilitiesCountByDayConnectionCgBuilder(), selection);
    }

    /**
     * The historical number of vulnerabilities per day for the projects in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilitiesCountByDay(VulnerabilitiesCountByDayConnectionCgBuilder selection) {
        return $_field("vulnerabilitiesCountByDay", selection);
    }

    /**
     * The historical number of vulnerabilities per day for the projects in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilitiesCountByDay(Consumer<VulnerabilitiesCountByDayConnectionCgBuilder> selection, Consumer<VulnerabilitiesCountByDayArgs> options) {
        return $_field("vulnerabilitiesCountByDay", new VulnerabilitiesCountByDayConnectionCgBuilder(), selection, new VulnerabilitiesCountByDayArgs(), options);
    }

    /**
     * The historical number of vulnerabilities per day for the projects in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilitiesCountByDay(VulnerabilitiesCountByDayConnectionCgBuilder selection, Consumer<VulnerabilitiesCountByDayArgs> options) {
        return $_field("vulnerabilitiesCountByDay", selection, new VulnerabilitiesCountByDayArgs(), options);
    }

    /**
     * Represents vulnerable project counts for each grade.
     */
    public GroupCgBuilder vulnerabilityGrades(Consumer<VulnerableProjectsByGradeCgBuilder> selection) {
        return $_field("vulnerabilityGrades", new VulnerableProjectsByGradeCgBuilder(), selection);
    }

    /**
     * Represents vulnerable project counts for each grade.
     */
    public GroupCgBuilder vulnerabilityGrades(VulnerableProjectsByGradeCgBuilder selection) {
        return $_field("vulnerabilityGrades", selection);
    }

    /**
     * Represents vulnerable project counts for each grade.
     */
    public GroupCgBuilder vulnerabilityGrades(Consumer<VulnerableProjectsByGradeCgBuilder> selection, Consumer<VulnerabilityGradesArgs> options) {
        return $_field("vulnerabilityGrades", new VulnerableProjectsByGradeCgBuilder(), selection, new VulnerabilityGradesArgs(), options);
    }

    /**
     * Represents vulnerable project counts for each grade.
     */
    public GroupCgBuilder vulnerabilityGrades(VulnerableProjectsByGradeCgBuilder selection, Consumer<VulnerabilityGradesArgs> options) {
        return $_field("vulnerabilityGrades", selection, new VulnerabilityGradesArgs(), options);
    }

    /**
     * Search for vulnerabilities by identifier.
     */
    public GroupCgBuilder vulnerabilityIdentifierSearch() {
        return $_field("vulnerabilityIdentifierSearch");
    }

    /**
     * Search for vulnerabilities by identifier.
     */
    public GroupCgBuilder vulnerabilityIdentifierSearch(Consumer<VulnerabilityIdentifierSearchArgs> options) {
        return $_field("vulnerabilityIdentifierSearch", new VulnerabilityIdentifierSearchArgs(), options);
    }

    /**
     * Vulnerability Management Policies of the project. Introduced in GitLab 17.7: Status: Experiment.
     */
    public GroupCgBuilder vulnerabilityManagementPolicies(Consumer<VulnerabilityManagementPolicyConnectionCgBuilder> selection) {
        return $_field("vulnerabilityManagementPolicies", new VulnerabilityManagementPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerability Management Policies of the project. Introduced in GitLab 17.7: Status: Experiment.
     */
    public GroupCgBuilder vulnerabilityManagementPolicies(VulnerabilityManagementPolicyConnectionCgBuilder selection) {
        return $_field("vulnerabilityManagementPolicies", selection);
    }

    /**
     * Vulnerability Management Policies of the project. Introduced in GitLab 17.7: Status: Experiment.
     */
    public GroupCgBuilder vulnerabilityManagementPolicies(Consumer<VulnerabilityManagementPolicyConnectionCgBuilder> selection, Consumer<VulnerabilityManagementPoliciesArgs> options) {
        return $_field("vulnerabilityManagementPolicies", new VulnerabilityManagementPolicyConnectionCgBuilder(), selection, new VulnerabilityManagementPoliciesArgs(), options);
    }

    /**
     * Vulnerability Management Policies of the project. Introduced in GitLab 17.7: Status: Experiment.
     */
    public GroupCgBuilder vulnerabilityManagementPolicies(VulnerabilityManagementPolicyConnectionCgBuilder selection, Consumer<VulnerabilityManagementPoliciesArgs> options) {
        return $_field("vulnerabilityManagementPolicies", selection, new VulnerabilityManagementPoliciesArgs(), options);
    }

    /**
     * Counts for each vulnerability severity in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilityNamespaceStatistic(Consumer<VulnerabilityNamespaceStatisticTypeCgBuilder> selection) {
        return $_field("vulnerabilityNamespaceStatistic", new VulnerabilityNamespaceStatisticTypeCgBuilder(), selection);
    }

    /**
     * Counts for each vulnerability severity in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilityNamespaceStatistic(VulnerabilityNamespaceStatisticTypeCgBuilder selection) {
        return $_field("vulnerabilityNamespaceStatistic", selection);
    }

    /**
     * Counts for each vulnerability severity in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilityNamespaceStatistic(Consumer<VulnerabilityNamespaceStatisticTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilityNamespaceStatistic", new VulnerabilityNamespaceStatisticTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Counts for each vulnerability severity in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilityNamespaceStatistic(VulnerabilityNamespaceStatisticTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilityNamespaceStatistic", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability scanners reported on the project vulnerabilities of the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilityScanners(Consumer<VulnerabilityScannerConnectionCgBuilder> selection) {
        return $_field("vulnerabilityScanners", new VulnerabilityScannerConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerability scanners reported on the project vulnerabilities of the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilityScanners(VulnerabilityScannerConnectionCgBuilder selection) {
        return $_field("vulnerabilityScanners", selection);
    }

    /**
     * Vulnerability scanners reported on the project vulnerabilities of the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilityScanners(Consumer<VulnerabilityScannerConnectionCgBuilder> selection, Consumer<VulnerabilityScannersArgs> options) {
        return $_field("vulnerabilityScanners", new VulnerabilityScannerConnectionCgBuilder(), selection, new VulnerabilityScannersArgs(), options);
    }

    /**
     * Vulnerability scanners reported on the project vulnerabilities of the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilityScanners(VulnerabilityScannerConnectionCgBuilder selection, Consumer<VulnerabilityScannersArgs> options) {
        return $_field("vulnerabilityScanners", selection, new VulnerabilityScannersArgs(), options);
    }

    /**
     * Counts for each vulnerability severity in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilitySeveritiesCount(Consumer<VulnerabilitySeveritiesCountCgBuilder> selection) {
        return $_field("vulnerabilitySeveritiesCount", new VulnerabilitySeveritiesCountCgBuilder(), selection);
    }

    /**
     * Counts for each vulnerability severity in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilitySeveritiesCount(VulnerabilitySeveritiesCountCgBuilder selection) {
        return $_field("vulnerabilitySeveritiesCount", selection);
    }

    /**
     * Counts for each vulnerability severity in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilitySeveritiesCount(Consumer<VulnerabilitySeveritiesCountCgBuilder> selection, Consumer<VulnerabilitySeveritiesCountArgs> options) {
        return $_field("vulnerabilitySeveritiesCount", new VulnerabilitySeveritiesCountCgBuilder(), selection, new VulnerabilitySeveritiesCountArgs(), options);
    }

    /**
     * Counts for each vulnerability severity in the group and its subgroups.
     */
    public GroupCgBuilder vulnerabilitySeveritiesCount(VulnerabilitySeveritiesCountCgBuilder selection, Consumer<VulnerabilitySeveritiesCountArgs> options) {
        return $_field("vulnerabilitySeveritiesCount", selection, new VulnerabilitySeveritiesCountArgs(), options);
    }

    /**
     * Indicates whether web-based commit signing is enabled for the group. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder webBasedCommitSigningEnabled() {
        return $_field("webBasedCommitSigningEnabled");
    }

    /**
     * Indicates whether web-based commit signing is enabled for the group. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder webBasedCommitSigningEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webBasedCommitSigningEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the group.
     */
    public GroupCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the group.
     */
    public GroupCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the group.
     */
    public GroupCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the group.
     */
    public GroupCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A single group webhook. Introduced in GitLab 18.5: Status: Experiment.
     */
    public GroupCgBuilder webhook(Consumer<GroupHookCgBuilder> selection) {
        return $_field("webhook", new GroupHookCgBuilder(), selection);
    }

    /**
     * A single group webhook. Introduced in GitLab 18.5: Status: Experiment.
     */
    public GroupCgBuilder webhook(GroupHookCgBuilder selection) {
        return $_field("webhook", selection);
    }

    /**
     * A single group webhook. Introduced in GitLab 18.5: Status: Experiment.
     */
    public GroupCgBuilder webhook(Consumer<GroupHookCgBuilder> selection, Consumer<WebhookArgs> options) {
        return $_field("webhook", new GroupHookCgBuilder(), selection, new WebhookArgs(), options);
    }

    /**
     * A single group webhook. Introduced in GitLab 18.5: Status: Experiment.
     */
    public GroupCgBuilder webhook(GroupHookCgBuilder selection, Consumer<WebhookArgs> options) {
        return $_field("webhook", selection, new WebhookArgs(), options);
    }

    /**
     * Wiki pages of the group. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GroupCgBuilder wikiPages(Consumer<WikiPageConnectionCgBuilder> selection) {
        return $_field("wikiPages", new WikiPageConnectionCgBuilder(), selection);
    }

    /**
     * Wiki pages of the group. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GroupCgBuilder wikiPages(WikiPageConnectionCgBuilder selection) {
        return $_field("wikiPages", selection);
    }

    /**
     * Wiki pages of the group. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GroupCgBuilder wikiPages(Consumer<WikiPageConnectionCgBuilder> selection, Consumer<WikiPagesArgs> options) {
        return $_field("wikiPages", new WikiPageConnectionCgBuilder(), selection, new WikiPagesArgs(), options);
    }

    /**
     * Wiki pages of the group. Introduced in GitLab 19.2: Status: Experiment.
     */
    public GroupCgBuilder wikiPages(WikiPageConnectionCgBuilder selection, Consumer<WikiPagesArgs> options) {
        return $_field("wikiPages", selection, new WikiPagesArgs(), options);
    }

    /**
     * Find a work item by IID directly associated with the group.
     */
    public GroupCgBuilder workItem(Consumer<WorkItemCgBuilder> selection) {
        return $_field("workItem", new WorkItemCgBuilder(), selection);
    }

    /**
     * Find a work item by IID directly associated with the group.
     */
    public GroupCgBuilder workItem(WorkItemCgBuilder selection) {
        return $_field("workItem", selection);
    }

    /**
     * Find a work item by IID directly associated with the group.
     */
    public GroupCgBuilder workItem(Consumer<WorkItemCgBuilder> selection, Consumer<WorkItemArgs> options) {
        return $_field("workItem", new WorkItemCgBuilder(), selection, new WorkItemArgs(), options);
    }

    /**
     * Find a work item by IID directly associated with the group.
     */
    public GroupCgBuilder workItem(WorkItemCgBuilder selection, Consumer<WorkItemArgs> options) {
        return $_field("workItem", selection, new WorkItemArgs(), options);
    }

    /**
     * Work item description templates available to the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder workItemDescriptionTemplates(Consumer<WorkItemDescriptionTemplateConnectionCgBuilder> selection) {
        return $_field("workItemDescriptionTemplates", new WorkItemDescriptionTemplateConnectionCgBuilder(), selection);
    }

    /**
     * Work item description templates available to the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder workItemDescriptionTemplates(WorkItemDescriptionTemplateConnectionCgBuilder selection) {
        return $_field("workItemDescriptionTemplates", selection);
    }

    /**
     * Work item description templates available to the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder workItemDescriptionTemplates(Consumer<WorkItemDescriptionTemplateConnectionCgBuilder> selection, Consumer<WorkItemDescriptionTemplatesArgs> options) {
        return $_field("workItemDescriptionTemplates", new WorkItemDescriptionTemplateConnectionCgBuilder(), selection, new WorkItemDescriptionTemplatesArgs(), options);
    }

    /**
     * Work item description templates available to the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public GroupCgBuilder workItemDescriptionTemplates(WorkItemDescriptionTemplateConnectionCgBuilder selection, Consumer<WorkItemDescriptionTemplatesArgs> options) {
        return $_field("workItemDescriptionTemplates", selection, new WorkItemDescriptionTemplatesArgs(), options);
    }

    /**
     * Valid target work item types and a suggested default for moving work items of given source types into this namespace. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GroupCgBuilder workItemMoveTargets(Consumer<WorkItemMoveTargetCgBuilder> selection) {
        return $_field("workItemMoveTargets", new WorkItemMoveTargetCgBuilder(), selection);
    }

    /**
     * Valid target work item types and a suggested default for moving work items of given source types into this namespace. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GroupCgBuilder workItemMoveTargets(WorkItemMoveTargetCgBuilder selection) {
        return $_field("workItemMoveTargets", selection);
    }

    /**
     * Valid target work item types and a suggested default for moving work items of given source types into this namespace. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GroupCgBuilder workItemMoveTargets(Consumer<WorkItemMoveTargetCgBuilder> selection, Consumer<WorkItemMoveTargetsArgs> options) {
        return $_field("workItemMoveTargets", new WorkItemMoveTargetCgBuilder(), selection, new WorkItemMoveTargetsArgs(), options);
    }

    /**
     * Valid target work item types and a suggested default for moving work items of given source types into this namespace. Introduced in GitLab 19.1: Status: Experiment.
     */
    public GroupCgBuilder workItemMoveTargets(WorkItemMoveTargetCgBuilder selection, Consumer<WorkItemMoveTargetsArgs> options) {
        return $_field("workItemMoveTargets", selection, new WorkItemMoveTargetsArgs(), options);
    }

    /**
     * Work item settings for the group. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder workItemSettings(Consumer<WorkItemSettingsCgBuilder> selection) {
        return $_field("workItemSettings", new WorkItemSettingsCgBuilder(), selection);
    }

    /**
     * Work item settings for the group. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder workItemSettings(WorkItemSettingsCgBuilder selection) {
        return $_field("workItemSettings", selection);
    }

    /**
     * Work item settings for the group. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder workItemSettings(Consumer<WorkItemSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemSettings", new WorkItemSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item settings for the group. Introduced in GitLab 19.0: Status: Experiment.
     */
    public GroupCgBuilder workItemSettings(WorkItemSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Counts of work items by state for the namespace.
     */
    public GroupCgBuilder workItemStateCounts(Consumer<WorkItemStateCountsTypeCgBuilder> selection) {
        return $_field("workItemStateCounts", new WorkItemStateCountsTypeCgBuilder(), selection);
    }

    /**
     * Counts of work items by state for the namespace.
     */
    public GroupCgBuilder workItemStateCounts(WorkItemStateCountsTypeCgBuilder selection) {
        return $_field("workItemStateCounts", selection);
    }

    /**
     * Counts of work items by state for the namespace.
     */
    public GroupCgBuilder workItemStateCounts(Consumer<WorkItemStateCountsTypeCgBuilder> selection, Consumer<WorkItemStateCountsArgs> options) {
        return $_field("workItemStateCounts", new WorkItemStateCountsTypeCgBuilder(), selection, new WorkItemStateCountsArgs(), options);
    }

    /**
     * Counts of work items by state for the namespace.
     */
    public GroupCgBuilder workItemStateCounts(WorkItemStateCountsTypeCgBuilder selection, Consumer<WorkItemStateCountsArgs> options) {
        return $_field("workItemStateCounts", selection, new WorkItemStateCountsArgs(), options);
    }

    /**
     * Work item types available to the group.
     */
    public GroupCgBuilder workItemTypes(Consumer<WorkItemTypeConnectionCgBuilder> selection) {
        return $_field("workItemTypes", new WorkItemTypeConnectionCgBuilder(), selection);
    }

    /**
     * Work item types available to the group.
     */
    public GroupCgBuilder workItemTypes(WorkItemTypeConnectionCgBuilder selection) {
        return $_field("workItemTypes", selection);
    }

    /**
     * Work item types available to the group.
     */
    public GroupCgBuilder workItemTypes(Consumer<WorkItemTypeConnectionCgBuilder> selection, Consumer<WorkItemTypesArgs> options) {
        return $_field("workItemTypes", new WorkItemTypeConnectionCgBuilder(), selection, new WorkItemTypesArgs(), options);
    }

    /**
     * Work item types available to the group.
     */
    public GroupCgBuilder workItemTypes(WorkItemTypeConnectionCgBuilder selection, Consumer<WorkItemTypesArgs> options) {
        return $_field("workItemTypes", selection, new WorkItemTypesArgs(), options);
    }

    /**
     * Work items that belong to the namespace.
     */
    public GroupCgBuilder workItems(Consumer<WorkItemConnectionCgBuilder> selection) {
        return $_field("workItems", new WorkItemConnectionCgBuilder(), selection);
    }

    /**
     * Work items that belong to the namespace.
     */
    public GroupCgBuilder workItems(WorkItemConnectionCgBuilder selection) {
        return $_field("workItems", selection);
    }

    /**
     * Work items that belong to the namespace.
     */
    public GroupCgBuilder workItems(Consumer<WorkItemConnectionCgBuilder> selection, Consumer<WorkItemsArgs> options) {
        return $_field("workItems", new WorkItemConnectionCgBuilder(), selection, new WorkItemsArgs(), options);
    }

    /**
     * Work items that belong to the namespace.
     */
    public GroupCgBuilder workItems(WorkItemConnectionCgBuilder selection, Consumer<WorkItemsArgs> options) {
        return $_field("workItems", selection, new WorkItemsArgs(), options);
    }

    /**
     * List of available widgets for the given work items. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder workItemsWidgets() {
        return $_field("workItemsWidgets");
    }

    /**
     * List of available widgets for the given work items. Introduced in GitLab 18.2: Status: Experiment.
     */
    public GroupCgBuilder workItemsWidgets(Consumer<WorkItemsWidgetsArgs> options) {
        return $_field("workItemsWidgets", new WorkItemsWidgetsArgs(), options);
    }

    /**
     * Cluster agents in the namespace with workspaces capabilities Introduced in GitLab 17.8: Status: Experiment.
     */
    public GroupCgBuilder workspacesClusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection) {
        return $_field("workspacesClusterAgents", new ClusterAgentConnectionCgBuilder(), selection);
    }

    /**
     * Cluster agents in the namespace with workspaces capabilities Introduced in GitLab 17.8: Status: Experiment.
     */
    public GroupCgBuilder workspacesClusterAgents(ClusterAgentConnectionCgBuilder selection) {
        return $_field("workspacesClusterAgents", selection);
    }

    /**
     * Cluster agents in the namespace with workspaces capabilities Introduced in GitLab 17.8: Status: Experiment.
     */
    public GroupCgBuilder workspacesClusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection, Consumer<WorkspacesClusterAgentsArgs> options) {
        return $_field("workspacesClusterAgents", new ClusterAgentConnectionCgBuilder(), selection, new WorkspacesClusterAgentsArgs(), options);
    }

    /**
     * Cluster agents in the namespace with workspaces capabilities Introduced in GitLab 17.8: Status: Experiment.
     */
    public GroupCgBuilder workspacesClusterAgents(ClusterAgentConnectionCgBuilder selection, Consumer<WorkspacesClusterAgentsArgs> options) {
        return $_field("workspacesClusterAgents", selection, new WorkspacesClusterAgentsArgs(), options);
    }

    /**
     * Arguments of <code>achievements</code>. The required ones are always parameters of the method.
     */
    public static class AchievementsArgs extends CgFieldBuilder<AchievementsArgs> {

        public AchievementsArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter achievements by IDs.
         */
        public AchievementsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter achievements by IDs.
         */
        public AchievementsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AchievementsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AchievementsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AchievementsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AchievementsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AchievementsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AchievementsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AchievementsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AchievementsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>addOnEligibleUsers</code>. The required ones are always parameters of the method.
     */
    public static class AddOnEligibleUsersArgs extends CgFieldBuilder<AddOnEligibleUsersArgs> {

        public AddOnEligibleUsersArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("search");
            $_arg("addOnType");
            $_arg("addOnPurchaseIds");
            $_arg("filterByAssignedSeat");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Sort the user list.
         */
        public AddOnEligibleUsersArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort the user list.
         */
        public AddOnEligibleUsersArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Search the user list.
         */
        public AddOnEligibleUsersArgs search() {
            return $_arg("search");
        }

        /**
         * Search the user list.
         */
        public AddOnEligibleUsersArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Type of add on to filter the eligible users by.
         */
        public AddOnEligibleUsersArgs addOnType() {
            return $_arg("addOnType");
        }

        /**
         * Type of add on to filter the eligible users by.
         */
        public AddOnEligibleUsersArgs addOnType(Consumer<CgArgBuilder> options) {
            return $_arg("addOnType", options);
        }

        /**
         * Global IDs of the add on purchases to find assignments for.
         */
        public AddOnEligibleUsersArgs addOnPurchaseIds() {
            return $_arg("addOnPurchaseIds");
        }

        /**
         * Global IDs of the add on purchases to find assignments for.
         */
        public AddOnEligibleUsersArgs addOnPurchaseIds(Consumer<CgArgBuilder> options) {
            return $_arg("addOnPurchaseIds", options);
        }

        /**
         * Filter users list by assigned seat.
         */
        public AddOnEligibleUsersArgs filterByAssignedSeat() {
            return $_arg("filterByAssignedSeat");
        }

        /**
         * Filter users list by assigned seat.
         */
        public AddOnEligibleUsersArgs filterByAssignedSeat(Consumer<CgArgBuilder> options) {
            return $_arg("filterByAssignedSeat", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AddOnEligibleUsersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AddOnEligibleUsersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AddOnEligibleUsersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AddOnEligibleUsersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AddOnEligibleUsersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AddOnEligibleUsersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AddOnEligibleUsersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AddOnEligibleUsersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiDomainSettings</code>. The required ones are always parameters of the method.
     */
    public static class AiDomainSettingsArgs extends CgFieldBuilder<AiDomainSettingsArgs> {

        public AiDomainSettingsArgs $_addAllArgs() {
            $_arg("domainSettingType");
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Type of domain setting to retrieve.
         */
        public AiDomainSettingsArgs domainSettingType() {
            return $_arg("domainSettingType");
        }

        /**
         * Type of domain setting to retrieve.
         */
        public AiDomainSettingsArgs domainSettingType(Consumer<CgArgBuilder> options) {
            return $_arg("domainSettingType", options);
        }

        /**
         * Filter domains by substring match.
         */
        public AiDomainSettingsArgs search() {
            return $_arg("search");
        }

        /**
         * Filter domains by substring match.
         */
        public AiDomainSettingsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiDomainSettingsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiDomainSettingsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiDomainSettingsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiDomainSettingsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiDomainSettingsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiDomainSettingsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiDomainSettingsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiDomainSettingsArgs last(Consumer<CgArgBuilder> options) {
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
            $_arg("projectPath");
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
         * Filter by project full path.
         */
        public AiGovernanceSessionsArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Filter by project full path.
         */
        public AiGovernanceSessionsArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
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
     * Arguments of <code>amazonS3Configurations</code>. The required ones are always parameters of the method.
     */
    public static class AmazonS3ConfigurationsArgs extends CgFieldBuilder<AmazonS3ConfigurationsArgs> {

        public AmazonS3ConfigurationsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AmazonS3ConfigurationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AmazonS3ConfigurationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AmazonS3ConfigurationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AmazonS3ConfigurationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AmazonS3ConfigurationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AmazonS3ConfigurationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AmazonS3ConfigurationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AmazonS3ConfigurationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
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
     * Arguments of <code>availableSecurityScanProfiles</code>. The required ones are always parameters of the method.
     */
    public static class AvailableSecurityScanProfilesArgs extends CgFieldBuilder<AvailableSecurityScanProfilesArgs> {

        public AvailableSecurityScanProfilesArgs $_addAllArgs() {
            $_arg("type");
            $_arg("gitlabRecommended");
            return this;
        }

        /**
         * Filter scan profiles by type.
         */
        public AvailableSecurityScanProfilesArgs type() {
            return $_arg("type");
        }

        /**
         * Filter scan profiles by type.
         */
        public AvailableSecurityScanProfilesArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Filter scan profiles by GitLab Recommended.
         */
        public AvailableSecurityScanProfilesArgs gitlabRecommended() {
            return $_arg("gitlabRecommended");
        }

        /**
         * Filter scan profiles by GitLab Recommended.
         */
        public AvailableSecurityScanProfilesArgs gitlabRecommended(Consumer<CgArgBuilder> options) {
            return $_arg("gitlabRecommended", options);
        }
    }

    /**
     * Arguments of <code>billableMembersCount</code>. The required ones are always parameters of the method.
     */
    public static class BillableMembersCountArgs extends CgFieldBuilder<BillableMembersCountArgs> {

        public BillableMembersCountArgs $_addAllArgs() {
            $_arg("requestedHostedPlan");
            return this;
        }

        /**
         * Plan from which to get billable members.
         */
        public BillableMembersCountArgs requestedHostedPlan() {
            return $_arg("requestedHostedPlan");
        }

        /**
         * Plan from which to get billable members.
         */
        public BillableMembersCountArgs requestedHostedPlan(Consumer<CgArgBuilder> options) {
            return $_arg("requestedHostedPlan", options);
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
     * Arguments of <code>ciQueueingHistory</code>. The required ones are always parameters of the method.
     */
    public static class CiQueueingHistoryArgs extends CgFieldBuilder<CiQueueingHistoryArgs> {

        public CiQueueingHistoryArgs $_addAllArgs() {
            $_arg("fromTime");
            $_arg("toTime");
            return this;
        }

        /**
         * Start of the requested time. Defaults to three hours ago.
         */
        public CiQueueingHistoryArgs fromTime() {
            return $_arg("fromTime");
        }

        /**
         * Start of the requested time. Defaults to three hours ago.
         */
        public CiQueueingHistoryArgs fromTime(Consumer<CgArgBuilder> options) {
            return $_arg("fromTime", options);
        }

        /**
         * End of the requested time. Defaults to the current time.
         */
        public CiQueueingHistoryArgs toTime() {
            return $_arg("toTime");
        }

        /**
         * End of the requested time. Defaults to the current time.
         */
        public CiQueueingHistoryArgs toTime(Consumer<CgArgBuilder> options) {
            return $_arg("toTime", options);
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
     * Arguments of <code>codeCoverageActivities</code>. The required ones are always parameters of the method.
     */
    public static class CodeCoverageActivitiesArgs extends CgFieldBuilder<CodeCoverageActivitiesArgs> {

        public CodeCoverageActivitiesArgs $_addAllArgs() {
            $_arg("startDate");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * First day for which to fetch code coverage activity (maximum time window is set to 90 days).
         */
        public CodeCoverageActivitiesArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * First day for which to fetch code coverage activity (maximum time window is set to 90 days).
         */
        public CodeCoverageActivitiesArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CodeCoverageActivitiesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CodeCoverageActivitiesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CodeCoverageActivitiesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CodeCoverageActivitiesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CodeCoverageActivitiesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CodeCoverageActivitiesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CodeCoverageActivitiesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CodeCoverageActivitiesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>complianceFrameworks</code>. The required ones are always parameters of the method.
     */
    public static class ComplianceFrameworksArgs extends CgFieldBuilder<ComplianceFrameworksArgs> {

        public ComplianceFrameworksArgs $_addAllArgs() {
            $_arg("id");
            $_arg("search");
            $_arg("sort");
            $_arg("ids");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Global ID of a specific compliance framework to return.
         */
        public ComplianceFrameworksArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of a specific compliance framework to return.
         */
        public ComplianceFrameworksArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Search framework with most similar names.
         */
        public ComplianceFrameworksArgs search() {
            return $_arg("search");
        }

        /**
         * Search framework with most similar names.
         */
        public ComplianceFrameworksArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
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

        /**
         * List of Global IDs of compliance frameworks to return.
         */
        public ComplianceFrameworksArgs ids() {
            return $_arg("ids");
        }

        /**
         * List of Global IDs of compliance frameworks to return.
         */
        public ComplianceFrameworksArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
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
    }

    /**
     * Arguments of <code>complianceFrameworksCoverageDetails</code>. The required ones are always parameters of the method.
     */
    public static class ComplianceFrameworksCoverageDetailsArgs extends CgFieldBuilder<ComplianceFrameworksCoverageDetailsArgs> {

        public ComplianceFrameworksCoverageDetailsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceFrameworksCoverageDetailsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceFrameworksCoverageDetailsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceFrameworksCoverageDetailsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceFrameworksCoverageDetailsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceFrameworksCoverageDetailsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceFrameworksCoverageDetailsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceFrameworksCoverageDetailsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceFrameworksCoverageDetailsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>complianceFrameworksNeedingAttention</code>. The required ones are always parameters of the method.
     */
    public static class ComplianceFrameworksNeedingAttentionArgs extends CgFieldBuilder<ComplianceFrameworksNeedingAttentionArgs> {

        public ComplianceFrameworksNeedingAttentionArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceFrameworksNeedingAttentionArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComplianceFrameworksNeedingAttentionArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceFrameworksNeedingAttentionArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComplianceFrameworksNeedingAttentionArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceFrameworksNeedingAttentionArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComplianceFrameworksNeedingAttentionArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceFrameworksNeedingAttentionArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComplianceFrameworksNeedingAttentionArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>contactStateCounts</code>. The required ones are always parameters of the method.
     */
    public static class ContactStateCountsArgs extends CgFieldBuilder<ContactStateCountsArgs> {

        public ContactStateCountsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("state");
            return this;
        }

        /**
         * Search term to find contacts with.
         */
        public ContactStateCountsArgs search() {
            return $_arg("search");
        }

        /**
         * Search term to find contacts with.
         */
        public ContactStateCountsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * State of the contacts to search for.
         */
        public ContactStateCountsArgs state() {
            return $_arg("state");
        }

        /**
         * State of the contacts to search for.
         */
        public ContactStateCountsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }
    }

    /**
     * Arguments of <code>contacts</code>. The required ones are always parameters of the method.
     */
    public static class ContactsArgs extends CgFieldBuilder<ContactsArgs> {

        public ContactsArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("search");
            $_arg("state");
            $_arg("ids");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Criteria to sort contacts by.
         */
        public ContactsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Criteria to sort contacts by.
         */
        public ContactsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Search term to find contacts with.
         */
        public ContactsArgs search() {
            return $_arg("search");
        }

        /**
         * Search term to find contacts with.
         */
        public ContactsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * State of the contacts to search for.
         */
        public ContactsArgs state() {
            return $_arg("state");
        }

        /**
         * State of the contacts to search for.
         */
        public ContactsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Filter contacts by IDs.
         */
        public ContactsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter contacts by IDs.
         */
        public ContactsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContactsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContactsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContactsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContactsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContactsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContactsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContactsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContactsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>contributions</code>. The required ones are always parameters of the method.
     */
    public static class ContributionsArgs extends CgFieldBuilder<ContributionsArgs> {

        public ContributionsArgs $_addAllArgs() {
            $_arg("from");
            $_arg("to");
            $_arg("after");
            $_arg("first");
            return this;
        }

        /**
         * Start date of the reporting time range.
         */
        public ContributionsArgs from() {
            return $_arg("from");
        }

        /**
         * Start date of the reporting time range.
         */
        public ContributionsArgs from(Consumer<CgArgBuilder> options) {
            return $_arg("from", options);
        }

        /**
         * End date of the reporting time range. The end date must be within 93 days after the start date.
         */
        public ContributionsArgs to() {
            return $_arg("to");
        }

        /**
         * End date of the reporting time range. The end date must be within 93 days after the start date.
         */
        public ContributionsArgs to(Consumer<CgArgBuilder> options) {
            return $_arg("to", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContributionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContributionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContributionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContributionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }
    }

    /**
     * Arguments of <code>customEmoji</code>. The required ones are always parameters of the method.
     */
    public static class CustomEmojiArgs extends CgFieldBuilder<CustomEmojiArgs> {

        public CustomEmojiArgs $_addAllArgs() {
            $_arg("includeAncestorGroups");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Includes custom emoji from parent groups.
         */
        public CustomEmojiArgs includeAncestorGroups() {
            return $_arg("includeAncestorGroups");
        }

        /**
         * Includes custom emoji from parent groups.
         */
        public CustomEmojiArgs includeAncestorGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestorGroups", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CustomEmojiArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CustomEmojiArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CustomEmojiArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CustomEmojiArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CustomEmojiArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CustomEmojiArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CustomEmojiArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CustomEmojiArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>customField</code>. The required ones are always parameters of the method.
     */
    public static class CustomFieldArgs extends CgFieldBuilder<CustomFieldArgs> {

        public CustomFieldArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the custom field.
         */
        public CustomFieldArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the custom field.
         */
        public CustomFieldArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>customFields</code>. The required ones are always parameters of the method.
     */
    public static class CustomFieldsArgs extends CgFieldBuilder<CustomFieldsArgs> {

        public CustomFieldsArgs $_addAllArgs() {
            $_arg("active");
            $_arg("fieldType");
            $_arg("search");
            $_arg("workItemTypeId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter for active fields. If `false`, excludes active fields. If `true`, returns only active fields.
         */
        public CustomFieldsArgs active() {
            return $_arg("active");
        }

        /**
         * Filter for active fields. If `false`, excludes active fields. If `true`, returns only active fields.
         */
        public CustomFieldsArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Filter for selected field type.
         */
        public CustomFieldsArgs fieldType() {
            return $_arg("fieldType");
        }

        /**
         * Filter for selected field type.
         */
        public CustomFieldsArgs fieldType(Consumer<CgArgBuilder> options) {
            return $_arg("fieldType", options);
        }

        /**
         * Search query for custom field name.
         */
        public CustomFieldsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for custom field name.
         */
        public CustomFieldsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Filter custom fields associated to the given work item type.
         */
        public CustomFieldsArgs workItemTypeId() {
            return $_arg("workItemTypeId");
        }

        /**
         * Filter custom fields associated to the given work item type.
         */
        public CustomFieldsArgs workItemTypeId(Consumer<CgArgBuilder> options) {
            return $_arg("workItemTypeId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CustomFieldsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CustomFieldsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CustomFieldsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CustomFieldsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CustomFieldsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CustomFieldsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CustomFieldsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CustomFieldsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>dependencyAggregations</code>. The required ones are always parameters of the method.
     */
    public static class DependencyAggregationsArgs extends CgFieldBuilder<DependencyAggregationsArgs> {

        public DependencyAggregationsArgs $_addAllArgs() {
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
            $_arg("projectCountMin");
            $_arg("projectCountMax");
            $_arg("projectIds");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Sort dependencies by given criteria.
         */
        public DependencyAggregationsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort dependencies by given criteria.
         */
        public DependencyAggregationsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter dependencies by package managers.
         */
        public DependencyAggregationsArgs packageManagers() {
            return $_arg("packageManagers");
        }

        /**
         * Filter dependencies by package managers.
         */
        public DependencyAggregationsArgs packageManagers(Consumer<CgArgBuilder> options) {
            return $_arg("packageManagers", options);
        }

        /**
         * Filter dependencies by component names.
         */
        public DependencyAggregationsArgs componentNames() {
            return $_arg("componentNames");
        }

        /**
         * Filter dependencies by component names.
         */
        public DependencyAggregationsArgs componentNames(Consumer<CgArgBuilder> options) {
            return $_arg("componentNames", options);
        }

        /**
         * Filter dependencies by component IDs.
         */
        public DependencyAggregationsArgs componentIds() {
            return $_arg("componentIds");
        }

        /**
         * Filter dependencies by component IDs.
         */
        public DependencyAggregationsArgs componentIds(Consumer<CgArgBuilder> options) {
            return $_arg("componentIds", options);
        }

        /**
         * Filter dependencies by source type.
         */
        public DependencyAggregationsArgs sourceTypes() {
            return $_arg("sourceTypes");
        }

        /**
         * Filter dependencies by source type.
         */
        public DependencyAggregationsArgs sourceTypes(Consumer<CgArgBuilder> options) {
            return $_arg("sourceTypes", options);
        }

        /**
         * Filter dependencies by component versions.
         */
        public DependencyAggregationsArgs componentVersions() {
            return $_arg("componentVersions");
        }

        /**
         * Filter dependencies by component versions.
         */
        public DependencyAggregationsArgs componentVersions(Consumer<CgArgBuilder> options) {
            return $_arg("componentVersions", options);
        }

        /**
         * Filter dependencies by SPDX license identifiers. Introduced in GitLab 19.2: Status: Experiment.
         */
        public DependencyAggregationsArgs licenses() {
            return $_arg("licenses");
        }

        /**
         * Filter dependencies by SPDX license identifiers. Introduced in GitLab 19.2: Status: Experiment.
         */
        public DependencyAggregationsArgs licenses(Consumer<CgArgBuilder> options) {
            return $_arg("licenses", options);
        }

        /**
         * Filter dependencies to exclude the specified component versions. Introduced in GitLab 18.1: Status: Experiment.
         */
        public DependencyAggregationsArgs notComponentVersions() {
            return $_arg("notComponentVersions");
        }

        /**
         * Filter dependencies to exclude the specified component versions. Introduced in GitLab 18.1: Status: Experiment.
         */
        public DependencyAggregationsArgs notComponentVersions(Consumer<CgArgBuilder> options) {
            return $_arg("notComponentVersions", options);
        }

        /**
         * Filter by security policy violations. Cannot be combined with the `malware` argument. Introduced in GitLab 18.7: Status: Experiment.
         */
        public DependencyAggregationsArgs policyViolations() {
            return $_arg("policyViolations");
        }

        /**
         * Filter by security policy violations. Cannot be combined with the `malware` argument. Introduced in GitLab 18.7: Status: Experiment.
         */
        public DependencyAggregationsArgs policyViolations(Consumer<CgArgBuilder> options) {
            return $_arg("policyViolations", options);
        }

        /**
         * Filter dependencies by tracked ref IDs. Only available when the vulnerabilities_across_contexts feature flag is enabled. Introduced in GitLab 19.0: Status: Experiment.
         */
        public DependencyAggregationsArgs trackedRefIds() {
            return $_arg("trackedRefIds");
        }

        /**
         * Filter dependencies by tracked ref IDs. Only available when the vulnerabilities_across_contexts feature flag is enabled. Introduced in GitLab 19.0: Status: Experiment.
         */
        public DependencyAggregationsArgs trackedRefIds(Consumer<CgArgBuilder> options) {
            return $_arg("trackedRefIds", options);
        }

        /**
         * Filter dependencies by tracked ref scope. Only available when the vulnerabilities_across_contexts feature flag is enabled. Introduced in GitLab 19.0: Status: Experiment.
         */
        public DependencyAggregationsArgs trackedRefsScope() {
            return $_arg("trackedRefsScope");
        }

        /**
         * Filter dependencies by tracked ref scope. Only available when the vulnerabilities_across_contexts feature flag is enabled. Introduced in GitLab 19.0: Status: Experiment.
         */
        public DependencyAggregationsArgs trackedRefsScope(Consumer<CgArgBuilder> options) {
            return $_arg("trackedRefsScope", options);
        }

        /**
         * Filter dependencies by malware status. Cannot be combined with `trackedRefsScope: ALL_REFS` or with `trackedRefIds` referring to a non-default-branch ref.
         */
        public DependencyAggregationsArgs malware() {
            return $_arg("malware");
        }

        /**
         * Filter dependencies by malware status. Cannot be combined with `trackedRefsScope: ALL_REFS` or with `trackedRefIds` referring to a non-default-branch ref.
         */
        public DependencyAggregationsArgs malware(Consumer<CgArgBuilder> options) {
            return $_arg("malware", options);
        }

        /**
         * Filter dependencies by minimum project count.
         */
        public DependencyAggregationsArgs projectCountMin() {
            return $_arg("projectCountMin");
        }

        /**
         * Filter dependencies by minimum project count.
         */
        public DependencyAggregationsArgs projectCountMin(Consumer<CgArgBuilder> options) {
            return $_arg("projectCountMin", options);
        }

        /**
         * Filter dependencies by maximum project count.
         */
        public DependencyAggregationsArgs projectCountMax() {
            return $_arg("projectCountMax");
        }

        /**
         * Filter dependencies by maximum project count.
         */
        public DependencyAggregationsArgs projectCountMax(Consumer<CgArgBuilder> options) {
            return $_arg("projectCountMax", options);
        }

        /**
         * Filter dependencies by projects within the group. Introduced in GitLab 19.2: Status: Experiment.
         */
        public DependencyAggregationsArgs projectIds() {
            return $_arg("projectIds");
        }

        /**
         * Filter dependencies by projects within the group. Introduced in GitLab 19.2: Status: Experiment.
         */
        public DependencyAggregationsArgs projectIds(Consumer<CgArgBuilder> options) {
            return $_arg("projectIds", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyAggregationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyAggregationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyAggregationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyAggregationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyAggregationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyAggregationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyAggregationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyAggregationsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>dependencyLocations</code>. The required ones are always parameters of the method.
     */
    public static class DependencyLocationsArgs extends CgFieldBuilder<DependencyLocationsArgs> {

        public DependencyLocationsArgs $_addAllArgs() {
            $_arg("componentVersionId");
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Global ID of the component version to find locations for.
         */
        public DependencyLocationsArgs componentVersionId() {
            return $_arg("componentVersionId");
        }

        /**
         * Global ID of the component version to find locations for.
         */
        public DependencyLocationsArgs componentVersionId(Consumer<CgArgBuilder> options) {
            return $_arg("componentVersionId", options);
        }

        /**
         * Filter locations by file path.
         */
        public DependencyLocationsArgs search() {
            return $_arg("search");
        }

        /**
         * Filter locations by file path.
         */
        public DependencyLocationsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyLocationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyLocationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyLocationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyLocationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyLocationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyLocationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyLocationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyLocationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>dependencyProxyBlobs</code>. The required ones are always parameters of the method.
     */
    public static class DependencyProxyBlobsArgs extends CgFieldBuilder<DependencyProxyBlobsArgs> {

        public DependencyProxyBlobsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyProxyBlobsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyProxyBlobsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyProxyBlobsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyProxyBlobsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyProxyBlobsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyProxyBlobsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyProxyBlobsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyProxyBlobsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>dependencyProxyManifests</code>. The required ones are always parameters of the method.
     */
    public static class DependencyProxyManifestsArgs extends CgFieldBuilder<DependencyProxyManifestsArgs> {

        public DependencyProxyManifestsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyProxyManifestsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DependencyProxyManifestsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyProxyManifestsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DependencyProxyManifestsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyProxyManifestsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DependencyProxyManifestsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyProxyManifestsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DependencyProxyManifestsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>descendantGroups</code>. The required ones are always parameters of the method.
     */
    public static class DescendantGroupsArgs extends CgFieldBuilder<DescendantGroupsArgs> {

        public DescendantGroupsArgs $_addAllArgs() {
            $_arg("includeParentDescendants");
            $_arg("owned");
            $_arg("search");
            $_arg("ids");
            $_arg("archived");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * List of descendant groups of the parent group.
         */
        public DescendantGroupsArgs includeParentDescendants() {
            return $_arg("includeParentDescendants");
        }

        /**
         * List of descendant groups of the parent group.
         */
        public DescendantGroupsArgs includeParentDescendants(Consumer<CgArgBuilder> options) {
            return $_arg("includeParentDescendants", options);
        }

        /**
         * Limit result to groups owned by authenticated user.
         */
        public DescendantGroupsArgs owned() {
            return $_arg("owned");
        }

        /**
         * Limit result to groups owned by authenticated user.
         */
        public DescendantGroupsArgs owned(Consumer<CgArgBuilder> options) {
            return $_arg("owned", options);
        }

        /**
         * Search query for group name or group full path.
         */
        public DescendantGroupsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for group name or group full path.
         */
        public DescendantGroupsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Filter groups by IDs.
         */
        public DescendantGroupsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter groups by IDs.
         */
        public DescendantGroupsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filters archived groups.
         */
        public DescendantGroupsArgs archived() {
            return $_arg("archived");
        }

        /**
         * Filters archived groups.
         */
        public DescendantGroupsArgs archived(Consumer<CgArgBuilder> options) {
            return $_arg("archived", options);
        }

        /**
         * Sort groups by given criteria.
         */
        public DescendantGroupsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort groups by given criteria.
         */
        public DescendantGroupsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DescendantGroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DescendantGroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DescendantGroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DescendantGroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DescendantGroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DescendantGroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DescendantGroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DescendantGroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>doraPerformanceScoreCounts</code>. The required ones are always parameters of the method.
     */
    public static class DoraPerformanceScoreCountsArgs extends CgFieldBuilder<DoraPerformanceScoreCountsArgs> {

        public DoraPerformanceScoreCountsArgs $_addAllArgs() {
            $_arg("projectFilters");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter DORA metric results by project attributes.
         */
        public DoraPerformanceScoreCountsArgs projectFilters() {
            return $_arg("projectFilters");
        }

        /**
         * Filter DORA metric results by project attributes.
         */
        public DoraPerformanceScoreCountsArgs projectFilters(Consumer<DoraProjectFilterInputCgBuilder> selection) {
            return $_arg("projectFilters", new DoraProjectFilterInputCgBuilder(), selection);
        }

        /**
         * Filter DORA metric results by project attributes.
         */
        public DoraPerformanceScoreCountsArgs projectFilters(Consumer<DoraProjectFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("projectFilters", new DoraProjectFilterInputCgBuilder(), selection, options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DoraPerformanceScoreCountsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DoraPerformanceScoreCountsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DoraPerformanceScoreCountsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DoraPerformanceScoreCountsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DoraPerformanceScoreCountsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DoraPerformanceScoreCountsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DoraPerformanceScoreCountsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DoraPerformanceScoreCountsArgs last(Consumer<CgArgBuilder> options) {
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
            $_arg("projectPath");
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
         * Filter by project full path.
         */
        public DuoWorkflowSessionArtifactsArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Filter by project full path.
         */
        public DuoWorkflowSessionArtifactsArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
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
     * Arguments of <code>environmentScopes</code>. The required ones are always parameters of the method.
     */
    public static class EnvironmentScopesArgs extends CgFieldBuilder<EnvironmentScopesArgs> {

        public EnvironmentScopesArgs $_addAllArgs() {
            $_arg("name");
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Name of the environment scope.
         */
        public EnvironmentScopesArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the environment scope.
         */
        public EnvironmentScopesArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Search query for environment scope name.
         */
        public EnvironmentScopesArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for environment scope name.
         */
        public EnvironmentScopesArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EnvironmentScopesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EnvironmentScopesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EnvironmentScopesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EnvironmentScopesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EnvironmentScopesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EnvironmentScopesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EnvironmentScopesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EnvironmentScopesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>epic</code>. The required ones are always parameters of the method.
     */
    public static class EpicArgs extends CgFieldBuilder<EpicArgs> {

        public EpicArgs $_addAllArgs() {
            $_arg("timeframe");
            $_arg("search");
            $_arg("in");
            $_arg("iid");
            $_arg("iids");
            $_arg("state");
            $_arg("sort");
            $_arg("authorUsername");
            $_arg("labelName");
            $_arg("milestoneTitle");
            $_arg("iidStartsWith");
            $_arg("includeAncestorGroups");
            $_arg("includeDescendantGroups");
            $_arg("confidential");
            $_arg("myReactionEmoji");
            $_arg("subscribed");
            $_arg("customField");
            $_arg("createdAfter");
            $_arg("createdBefore");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("not");
            $_arg("or");
            $_arg("topLevelHierarchyOnly");
            return this;
        }

        /**
         * List items overlapping the given timeframe.
         */
        public EpicArgs timeframe() {
            return $_arg("timeframe");
        }

        /**
         * List items overlapping the given timeframe.
         */
        public EpicArgs timeframe(Consumer<TimeframeCgBuilder> selection) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection);
        }

        /**
         * List items overlapping the given timeframe.
         */
        public EpicArgs timeframe(Consumer<TimeframeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection, options);
        }

        /**
         * Search query for title or description.
         */
        public EpicArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public EpicArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public EpicArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public EpicArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * IID of the epic, e.g., "1".
         */
        public EpicArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the epic, e.g., "1".
         */
        public EpicArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * List of IIDs of epics, e.g., `[1, 2]`.
         */
        public EpicArgs iids() {
            return $_arg("iids");
        }

        /**
         * List of IIDs of epics, e.g., `[1, 2]`.
         */
        public EpicArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Filter epics by state.
         */
        public EpicArgs state() {
            return $_arg("state");
        }

        /**
         * Filter epics by state.
         */
        public EpicArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * List epics by sort order.
         */
        public EpicArgs sort() {
            return $_arg("sort");
        }

        /**
         * List epics by sort order.
         */
        public EpicArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter epics by author.
         */
        public EpicArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Filter epics by author.
         */
        public EpicArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Filter epics by labels.
         */
        public EpicArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Filter epics by labels.
         */
        public EpicArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Filter epics by milestone title, computed from epic's issues.
         */
        public EpicArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Filter epics by milestone title, computed from epic's issues.
         */
        public EpicArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter epics by IID for autocomplete.
         */
        public EpicArgs iidStartsWith() {
            return $_arg("iidStartsWith");
        }

        /**
         * Filter epics by IID for autocomplete.
         */
        public EpicArgs iidStartsWith(Consumer<CgArgBuilder> options) {
            return $_arg("iidStartsWith", options);
        }

        /**
         * Include epics from ancestor groups.
         */
        public EpicArgs includeAncestorGroups() {
            return $_arg("includeAncestorGroups");
        }

        /**
         * Include epics from ancestor groups.
         */
        public EpicArgs includeAncestorGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestorGroups", options);
        }

        /**
         * Include epics from descendant groups.
         */
        public EpicArgs includeDescendantGroups() {
            return $_arg("includeDescendantGroups");
        }

        /**
         * Include epics from descendant groups.
         */
        public EpicArgs includeDescendantGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendantGroups", options);
        }

        /**
         * Filter epics by given confidentiality.
         */
        public EpicArgs confidential() {
            return $_arg("confidential");
        }

        /**
         * Filter epics by given confidentiality.
         */
        public EpicArgs confidential(Consumer<CgArgBuilder> options) {
            return $_arg("confidential", options);
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public EpicArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public EpicArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * Epics the current user is subscribed to.
         */
        public EpicArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Epics the current user is subscribed to.
         */
        public EpicArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public EpicArgs customField() {
            return $_arg("customField");
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public EpicArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public EpicArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
        }

        /**
         * Epics created after the date.
         */
        public EpicArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Epics created after the date.
         */
        public EpicArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Epics created before the date.
         */
        public EpicArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Epics created before the date.
         */
        public EpicArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Epics updated after the date.
         */
        public EpicArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Epics updated after the date.
         */
        public EpicArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Epics updated before the date.
         */
        public EpicArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Epics updated before the date.
         */
        public EpicArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Negated epic arguments.
         */
        public EpicArgs not() {
            return $_arg("not");
        }

        /**
         * Negated epic arguments.
         */
        public EpicArgs not(Consumer<NegatedEpicFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedEpicFilterInputCgBuilder(), selection);
        }

        /**
         * Negated epic arguments.
         */
        public EpicArgs not(Consumer<NegatedEpicFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedEpicFilterInputCgBuilder(), selection, options);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public EpicArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive OR.
         */
        public EpicArgs or(Consumer<UnionedEpicFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedEpicFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public EpicArgs or(Consumer<UnionedEpicFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedEpicFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter epics with a top-level hierarchy.
         */
        public EpicArgs topLevelHierarchyOnly() {
            return $_arg("topLevelHierarchyOnly");
        }

        /**
         * Filter epics with a top-level hierarchy.
         */
        public EpicArgs topLevelHierarchyOnly(Consumer<CgArgBuilder> options) {
            return $_arg("topLevelHierarchyOnly", options);
        }
    }

    /**
     * Arguments of <code>epicBoard</code>. The required ones are always parameters of the method.
     */
    public static class EpicBoardArgs extends CgFieldBuilder<EpicBoardArgs> {

        public EpicBoardArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Find an epic board by ID.
         */
        public EpicBoardArgs id() {
            return $_arg("id");
        }

        /**
         * Find an epic board by ID.
         */
        public EpicBoardArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>epicBoards</code>. The required ones are always parameters of the method.
     */
    public static class EpicBoardsArgs extends CgFieldBuilder<EpicBoardsArgs> {

        public EpicBoardsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EpicBoardsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EpicBoardsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EpicBoardsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EpicBoardsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EpicBoardsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EpicBoardsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EpicBoardsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EpicBoardsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>epics</code>. The required ones are always parameters of the method.
     */
    public static class EpicsArgs extends CgFieldBuilder<EpicsArgs> {

        public EpicsArgs $_addAllArgs() {
            $_arg("timeframe");
            $_arg("search");
            $_arg("in");
            $_arg("iid");
            $_arg("iids");
            $_arg("state");
            $_arg("sort");
            $_arg("authorUsername");
            $_arg("labelName");
            $_arg("milestoneTitle");
            $_arg("iidStartsWith");
            $_arg("includeAncestorGroups");
            $_arg("includeDescendantGroups");
            $_arg("confidential");
            $_arg("myReactionEmoji");
            $_arg("subscribed");
            $_arg("customField");
            $_arg("createdAfter");
            $_arg("createdBefore");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("not");
            $_arg("or");
            $_arg("topLevelHierarchyOnly");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * List items overlapping the given timeframe.
         */
        public EpicsArgs timeframe() {
            return $_arg("timeframe");
        }

        /**
         * List items overlapping the given timeframe.
         */
        public EpicsArgs timeframe(Consumer<TimeframeCgBuilder> selection) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection);
        }

        /**
         * List items overlapping the given timeframe.
         */
        public EpicsArgs timeframe(Consumer<TimeframeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection, options);
        }

        /**
         * Search query for title or description.
         */
        public EpicsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public EpicsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public EpicsArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public EpicsArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * IID of the epic, e.g., "1".
         */
        public EpicsArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the epic, e.g., "1".
         */
        public EpicsArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * List of IIDs of epics, e.g., `[1, 2]`.
         */
        public EpicsArgs iids() {
            return $_arg("iids");
        }

        /**
         * List of IIDs of epics, e.g., `[1, 2]`.
         */
        public EpicsArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Filter epics by state.
         */
        public EpicsArgs state() {
            return $_arg("state");
        }

        /**
         * Filter epics by state.
         */
        public EpicsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * List epics by sort order.
         */
        public EpicsArgs sort() {
            return $_arg("sort");
        }

        /**
         * List epics by sort order.
         */
        public EpicsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter epics by author.
         */
        public EpicsArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Filter epics by author.
         */
        public EpicsArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Filter epics by labels.
         */
        public EpicsArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Filter epics by labels.
         */
        public EpicsArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Filter epics by milestone title, computed from epic's issues.
         */
        public EpicsArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Filter epics by milestone title, computed from epic's issues.
         */
        public EpicsArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter epics by IID for autocomplete.
         */
        public EpicsArgs iidStartsWith() {
            return $_arg("iidStartsWith");
        }

        /**
         * Filter epics by IID for autocomplete.
         */
        public EpicsArgs iidStartsWith(Consumer<CgArgBuilder> options) {
            return $_arg("iidStartsWith", options);
        }

        /**
         * Include epics from ancestor groups.
         */
        public EpicsArgs includeAncestorGroups() {
            return $_arg("includeAncestorGroups");
        }

        /**
         * Include epics from ancestor groups.
         */
        public EpicsArgs includeAncestorGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestorGroups", options);
        }

        /**
         * Include epics from descendant groups.
         */
        public EpicsArgs includeDescendantGroups() {
            return $_arg("includeDescendantGroups");
        }

        /**
         * Include epics from descendant groups.
         */
        public EpicsArgs includeDescendantGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendantGroups", options);
        }

        /**
         * Filter epics by given confidentiality.
         */
        public EpicsArgs confidential() {
            return $_arg("confidential");
        }

        /**
         * Filter epics by given confidentiality.
         */
        public EpicsArgs confidential(Consumer<CgArgBuilder> options) {
            return $_arg("confidential", options);
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public EpicsArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user.
         */
        public EpicsArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * Epics the current user is subscribed to.
         */
        public EpicsArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Epics the current user is subscribed to.
         */
        public EpicsArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public EpicsArgs customField() {
            return $_arg("customField");
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public EpicsArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection);
        }

        /**
         * Filter by custom fields. Introduced in GitLab 17.10: Status: Experiment.
         */
        public EpicsArgs customField(Consumer<WorkItemWidgetCustomFieldFilterInputTypeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("customField", new WorkItemWidgetCustomFieldFilterInputTypeCgBuilder(), selection, options);
        }

        /**
         * Epics created after the date.
         */
        public EpicsArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Epics created after the date.
         */
        public EpicsArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Epics created before the date.
         */
        public EpicsArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Epics created before the date.
         */
        public EpicsArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Epics updated after the date.
         */
        public EpicsArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Epics updated after the date.
         */
        public EpicsArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Epics updated before the date.
         */
        public EpicsArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Epics updated before the date.
         */
        public EpicsArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Negated epic arguments.
         */
        public EpicsArgs not() {
            return $_arg("not");
        }

        /**
         * Negated epic arguments.
         */
        public EpicsArgs not(Consumer<NegatedEpicFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedEpicFilterInputCgBuilder(), selection);
        }

        /**
         * Negated epic arguments.
         */
        public EpicsArgs not(Consumer<NegatedEpicFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedEpicFilterInputCgBuilder(), selection, options);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public EpicsArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive OR.
         */
        public EpicsArgs or(Consumer<UnionedEpicFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedEpicFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public EpicsArgs or(Consumer<UnionedEpicFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedEpicFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter epics with a top-level hierarchy.
         */
        public EpicsArgs topLevelHierarchyOnly() {
            return $_arg("topLevelHierarchyOnly");
        }

        /**
         * Filter epics with a top-level hierarchy.
         */
        public EpicsArgs topLevelHierarchyOnly(Consumer<CgArgBuilder> options) {
            return $_arg("topLevelHierarchyOnly", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EpicsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EpicsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EpicsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EpicsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EpicsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EpicsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EpicsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EpicsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>externalAuditEventDestinations</code>. The required ones are always parameters of the method.
     */
    public static class ExternalAuditEventDestinationsArgs extends CgFieldBuilder<ExternalAuditEventDestinationsArgs> {

        public ExternalAuditEventDestinationsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExternalAuditEventDestinationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExternalAuditEventDestinationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExternalAuditEventDestinationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExternalAuditEventDestinationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExternalAuditEventDestinationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExternalAuditEventDestinationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExternalAuditEventDestinationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExternalAuditEventDestinationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>externalAuditEventStreamingDestinations</code>. The required ones are always parameters of the method.
     */
    public static class ExternalAuditEventStreamingDestinationsArgs extends CgFieldBuilder<ExternalAuditEventStreamingDestinationsArgs> {

        public ExternalAuditEventStreamingDestinationsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExternalAuditEventStreamingDestinationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ExternalAuditEventStreamingDestinationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExternalAuditEventStreamingDestinationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ExternalAuditEventStreamingDestinationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExternalAuditEventStreamingDestinationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ExternalAuditEventStreamingDestinationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExternalAuditEventStreamingDestinationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ExternalAuditEventStreamingDestinationsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>googleCloudLoggingConfigurations</code>. The required ones are always parameters of the method.
     */
    public static class GoogleCloudLoggingConfigurationsArgs extends CgFieldBuilder<GoogleCloudLoggingConfigurationsArgs> {

        public GoogleCloudLoggingConfigurationsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GoogleCloudLoggingConfigurationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GoogleCloudLoggingConfigurationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GoogleCloudLoggingConfigurationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GoogleCloudLoggingConfigurationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GoogleCloudLoggingConfigurationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GoogleCloudLoggingConfigurationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GoogleCloudLoggingConfigurationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GoogleCloudLoggingConfigurationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>groupMembers</code>. The required ones are always parameters of the method.
     */
    public static class GroupMembersArgs extends CgFieldBuilder<GroupMembersArgs> {

        public GroupMembersArgs $_addAllArgs() {
            $_arg("search");
            $_arg("sort");
            $_arg("relations");
            $_arg("accessLevels");
            $_arg("enterprise");
            $_arg("ids");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query.
         */
        public GroupMembersArgs search() {
            return $_arg("search");
        }

        /**
         * Search query.
         */
        public GroupMembersArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * sort query.
         */
        public GroupMembersArgs sort() {
            return $_arg("sort");
        }

        /**
         * sort query.
         */
        public GroupMembersArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter members by the given member relations.
         */
        public GroupMembersArgs relations() {
            return $_arg("relations");
        }

        /**
         * Filter members by the given member relations.
         */
        public GroupMembersArgs relations(Consumer<CgArgBuilder> options) {
            return $_arg("relations", options);
        }

        /**
         * Filter members by the given access levels.
         */
        public GroupMembersArgs accessLevels() {
            return $_arg("accessLevels");
        }

        /**
         * Filter members by the given access levels.
         */
        public GroupMembersArgs accessLevels(Consumer<CgArgBuilder> options) {
            return $_arg("accessLevels", options);
        }

        /**
         * Filter members by enterprise users.
         */
        public GroupMembersArgs enterprise() {
            return $_arg("enterprise");
        }

        /**
         * Filter members by enterprise users.
         */
        public GroupMembersArgs enterprise(Consumer<CgArgBuilder> options) {
            return $_arg("enterprise", options);
        }

        /**
         * List of group members IDs.
         */
        public GroupMembersArgs ids() {
            return $_arg("ids");
        }

        /**
         * List of group members IDs.
         */
        public GroupMembersArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupMembersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupMembersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupMembersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupMembersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupMembersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupMembersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupMembersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupMembersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>importSourceUsers</code>. The required ones are always parameters of the method.
     */
    public static class ImportSourceUsersArgs extends CgFieldBuilder<ImportSourceUsersArgs> {

        public ImportSourceUsersArgs $_addAllArgs() {
            $_arg("statuses");
            $_arg("search");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter mapping of users on source instance to users on destination instance by status.
         */
        public ImportSourceUsersArgs statuses() {
            return $_arg("statuses");
        }

        /**
         * Filter mapping of users on source instance to users on destination instance by status.
         */
        public ImportSourceUsersArgs statuses(Consumer<CgArgBuilder> options) {
            return $_arg("statuses", options);
        }

        /**
         * Query to search mappings by name or username of users on source instance.
         */
        public ImportSourceUsersArgs search() {
            return $_arg("search");
        }

        /**
         * Query to search mappings by name or username of users on source instance.
         */
        public ImportSourceUsersArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort mapping of users on source instance to users on destination instance by the criteria.
         */
        public ImportSourceUsersArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort mapping of users on source instance to users on destination instance by the criteria.
         */
        public ImportSourceUsersArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ImportSourceUsersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ImportSourceUsersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ImportSourceUsersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ImportSourceUsersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ImportSourceUsersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ImportSourceUsersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ImportSourceUsersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ImportSourceUsersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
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
            $_arg("includeSubgroups");
            $_arg("includeArchived");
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
         * Include issues belonging to subgroups
         */
        public IssuesArgs includeSubgroups() {
            return $_arg("includeSubgroups");
        }

        /**
         * Include issues belonging to subgroups
         */
        public IssuesArgs includeSubgroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeSubgroups", options);
        }

        /**
         * Return issues from archived projects
         */
        public IssuesArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Return issues from archived projects
         */
        public IssuesArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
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
            $_arg("includeDescendantGroups");
            $_arg("onlyGroupLabels");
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
         * Include labels from descendant groups.
         */
        public LabelsArgs includeDescendantGroups() {
            return $_arg("includeDescendantGroups");
        }

        /**
         * Include labels from descendant groups.
         */
        public LabelsArgs includeDescendantGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendantGroups", options);
        }

        /**
         * Include only group level labels.
         */
        public LabelsArgs onlyGroupLabels() {
            return $_arg("onlyGroupLabels");
        }

        /**
         * Include only group level labels.
         */
        public LabelsArgs onlyGroupLabels(Consumer<CgArgBuilder> options) {
            return $_arg("onlyGroupLabels", options);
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
         * Feature to check availability for (for example, EPICS).
         */
        public LicensedFeatureAvailabilityArgs feature() {
            return $_arg("feature");
        }

        /**
         * Feature to check availability for (for example, EPICS).
         */
        public LicensedFeatureAvailabilityArgs feature(Consumer<CgArgBuilder> options) {
            return $_arg("feature", options);
        }
    }

    /**
     * Arguments of <code>lifecycles</code>. The required ones are always parameters of the method.
     */
    public static class LifecyclesArgs extends CgFieldBuilder<LifecyclesArgs> {

        public LifecyclesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LifecyclesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LifecyclesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LifecyclesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LifecyclesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LifecyclesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LifecyclesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LifecyclesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LifecyclesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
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
        public MergeRequestViolationsArgs filters(Consumer<ComplianceViolationInputCgBuilder> selection) {
            return $_arg("filters", new ComplianceViolationInputCgBuilder(), selection);
        }

        /**
         * Filters applied when retrieving compliance violations.
         */
        public MergeRequestViolationsArgs filters(Consumer<ComplianceViolationInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filters", new ComplianceViolationInputCgBuilder(), selection, options);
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
            $_arg("includeSubgroups");
            $_arg("includeArchived");
            $_arg("assigneeUsername");
            $_arg("assigneeUsernames");
            $_arg("assigneeWildcardId");
            $_arg("reviewerUsername");
            $_arg("reviewerWildcardId");
            $_arg("authorUsername");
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
         * Include merge requests belonging to subgroups
         */
        public MergeRequestsArgs includeSubgroups() {
            return $_arg("includeSubgroups");
        }

        /**
         * Include merge requests belonging to subgroups
         */
        public MergeRequestsArgs includeSubgroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeSubgroups", options);
        }

        /**
         * Return merge requests from archived projects
         */
        public MergeRequestsArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Return merge requests from archived projects
         */
        public MergeRequestsArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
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
            $_arg("includeDescendants");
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
         * Include milestones from all parent groups.
         */
        public MilestonesArgs includeAncestors() {
            return $_arg("includeAncestors");
        }

        /**
         * Include milestones from all parent groups.
         */
        public MilestonesArgs includeAncestors(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestors", options);
        }

        /**
         * Include milestones from all subgroups and subprojects.
         */
        public MilestonesArgs includeDescendants() {
            return $_arg("includeDescendants");
        }

        /**
         * Include milestones from all subgroups and subprojects.
         */
        public MilestonesArgs includeDescendants(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendants", options);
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
     * Arguments of <code>organizationStateCounts</code>. The required ones are always parameters of the method.
     */
    public static class OrganizationStateCountsArgs extends CgFieldBuilder<OrganizationStateCountsArgs> {

        public OrganizationStateCountsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("state");
            return this;
        }

        /**
         * Search term to find organizations with.
         */
        public OrganizationStateCountsArgs search() {
            return $_arg("search");
        }

        /**
         * Search term to find organizations with.
         */
        public OrganizationStateCountsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * State of the organizations to search for.
         */
        public OrganizationStateCountsArgs state() {
            return $_arg("state");
        }

        /**
         * State of the organizations to search for.
         */
        public OrganizationStateCountsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }
    }

    /**
     * Arguments of <code>organizations</code>. The required ones are always parameters of the method.
     */
    public static class OrganizationsArgs extends CgFieldBuilder<OrganizationsArgs> {

        public OrganizationsArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("search");
            $_arg("state");
            $_arg("ids");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Criteria to sort organizations by.
         */
        public OrganizationsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Criteria to sort organizations by.
         */
        public OrganizationsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Search term used to find organizations with.
         */
        public OrganizationsArgs search() {
            return $_arg("search");
        }

        /**
         * Search term used to find organizations with.
         */
        public OrganizationsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * State of the organization to search for.
         */
        public OrganizationsArgs state() {
            return $_arg("state");
        }

        /**
         * State of the organization to search for.
         */
        public OrganizationsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Filter organizations by IDs.
         */
        public OrganizationsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter organizations by IDs.
         */
        public OrganizationsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OrganizationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OrganizationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OrganizationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OrganizationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OrganizationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OrganizationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OrganizationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OrganizationsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>pendingMembers</code>. The required ones are always parameters of the method.
     */
    public static class PendingMembersArgs extends CgFieldBuilder<PendingMembersArgs> {

        public PendingMembersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PendingMembersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PendingMembersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PendingMembersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PendingMembersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PendingMembersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PendingMembersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PendingMembersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PendingMembersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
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
     * Arguments of <code>projectComplianceRequirementsStatus</code>. The required ones are always parameters of the method.
     */
    public static class ProjectComplianceRequirementsStatusArgs extends CgFieldBuilder<ProjectComplianceRequirementsStatusArgs> {

        public ProjectComplianceRequirementsStatusArgs $_addAllArgs() {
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
        public ProjectComplianceRequirementsStatusArgs filters() {
            return $_arg("filters");
        }

        /**
         * Filters applied when retrieving compliance requirement statuses.
         */
        public ProjectComplianceRequirementsStatusArgs filters(Consumer<GroupProjectRequirementComplianceStatusInputCgBuilder> selection) {
            return $_arg("filters", new GroupProjectRequirementComplianceStatusInputCgBuilder(), selection);
        }

        /**
         * Filters applied when retrieving compliance requirement statuses.
         */
        public ProjectComplianceRequirementsStatusArgs filters(Consumer<GroupProjectRequirementComplianceStatusInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filters", new GroupProjectRequirementComplianceStatusInputCgBuilder(), selection, options);
        }

        /**
         * Field used to sort compliance requirement statuses.
         */
        public ProjectComplianceRequirementsStatusArgs orderBy() {
            return $_arg("orderBy");
        }

        /**
         * Field used to sort compliance requirement statuses.
         */
        public ProjectComplianceRequirementsStatusArgs orderBy(Consumer<CgArgBuilder> options) {
            return $_arg("orderBy", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectComplianceRequirementsStatusArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectComplianceRequirementsStatusArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectComplianceRequirementsStatusArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectComplianceRequirementsStatusArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectComplianceRequirementsStatusArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectComplianceRequirementsStatusArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectComplianceRequirementsStatusArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectComplianceRequirementsStatusArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projectComplianceStandardsAdherence</code>. The required ones are always parameters of the method.
     */
    public static class ProjectComplianceStandardsAdherenceArgs extends CgFieldBuilder<ProjectComplianceStandardsAdherenceArgs> {

        public ProjectComplianceStandardsAdherenceArgs $_addAllArgs() {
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
        public ProjectComplianceStandardsAdherenceArgs filters() {
            return $_arg("filters");
        }

        /**
         * Filters applied when retrieving compliance standards adherence.
         */
        public ProjectComplianceStandardsAdherenceArgs filters(Consumer<ComplianceStandardsAdherenceInputCgBuilder> selection) {
            return $_arg("filters", new ComplianceStandardsAdherenceInputCgBuilder(), selection);
        }

        /**
         * Filters applied when retrieving compliance standards adherence.
         */
        public ProjectComplianceStandardsAdherenceArgs filters(Consumer<ComplianceStandardsAdherenceInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filters", new ComplianceStandardsAdherenceInputCgBuilder(), selection, options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectComplianceStandardsAdherenceArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectComplianceStandardsAdherenceArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectComplianceStandardsAdherenceArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectComplianceStandardsAdherenceArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectComplianceStandardsAdherenceArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectComplianceStandardsAdherenceArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectComplianceStandardsAdherenceArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectComplianceStandardsAdherenceArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projectComplianceViolations</code>. The required ones are always parameters of the method.
     */
    public static class ProjectComplianceViolationsArgs extends CgFieldBuilder<ProjectComplianceViolationsArgs> {

        public ProjectComplianceViolationsArgs $_addAllArgs() {
            $_arg("filters");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filters applied when retrieving compliance violations.
         */
        public ProjectComplianceViolationsArgs filters() {
            return $_arg("filters");
        }

        /**
         * Filters applied when retrieving compliance violations.
         */
        public ProjectComplianceViolationsArgs filters(Consumer<ProjectComplianceViolationFilterInputCgBuilder> selection) {
            return $_arg("filters", new ProjectComplianceViolationFilterInputCgBuilder(), selection);
        }

        /**
         * Filters applied when retrieving compliance violations.
         */
        public ProjectComplianceViolationsArgs filters(Consumer<ProjectComplianceViolationFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("filters", new ProjectComplianceViolationFilterInputCgBuilder(), selection, options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectComplianceViolationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectComplianceViolationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectComplianceViolationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectComplianceViolationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectComplianceViolationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectComplianceViolationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectComplianceViolationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectComplianceViolationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projects</code>. The required ones are always parameters of the method.
     */
    public static class ProjectsArgs extends CgFieldBuilder<ProjectsArgs> {

        public ProjectsArgs $_addAllArgs() {
            $_arg("includeSubgroups");
            $_arg("includeSiblingProjects");
            $_arg("includeArchived");
            $_arg("notAimedForDeletion");
            $_arg("search");
            $_arg("sort");
            $_arg("ids");
            $_arg("withIssuesEnabled");
            $_arg("withMergeRequestsEnabled");
            $_arg("withNamespaceDomainPages");
            $_arg("archivedOnly");
            $_arg("complianceFrameworkFilters");
            $_arg("hasCodeCoverage");
            $_arg("hasVulnerabilities");
            $_arg("sbomComponentId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Include also subgroup projects.
         */
        public ProjectsArgs includeSubgroups() {
            return $_arg("includeSubgroups");
        }

        /**
         * Include also subgroup projects.
         */
        public ProjectsArgs includeSubgroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeSubgroups", options);
        }

        /**
         * Include also projects from parent group. Introduced in GitLab 17.2: Status: Experiment.
         */
        public ProjectsArgs includeSiblingProjects() {
            return $_arg("includeSiblingProjects");
        }

        /**
         * Include also projects from parent group. Introduced in GitLab 17.2: Status: Experiment.
         */
        public ProjectsArgs includeSiblingProjects(Consumer<CgArgBuilder> options) {
            return $_arg("includeSiblingProjects", options);
        }

        /**
         * Include also archived projects.
         */
        public ProjectsArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Include also archived projects.
         */
        public ProjectsArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
        }

        /**
         * Include projects that are not aimed for deletion.
         */
        public ProjectsArgs notAimedForDeletion() {
            return $_arg("notAimedForDeletion");
        }

        /**
         * Include projects that are not aimed for deletion.
         */
        public ProjectsArgs notAimedForDeletion(Consumer<CgArgBuilder> options) {
            return $_arg("notAimedForDeletion", options);
        }

        /**
         * Search project with most similar names or paths.
         */
        public ProjectsArgs search() {
            return $_arg("search");
        }

        /**
         * Search project with most similar names or paths.
         */
        public ProjectsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort projects by the criteria.
         */
        public ProjectsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort projects by the criteria.
         */
        public ProjectsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter projects by IDs.
         */
        public ProjectsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter projects by IDs.
         */
        public ProjectsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Return only projects with issues enabled.
         */
        public ProjectsArgs withIssuesEnabled() {
            return $_arg("withIssuesEnabled");
        }

        /**
         * Return only projects with issues enabled.
         */
        public ProjectsArgs withIssuesEnabled(Consumer<CgArgBuilder> options) {
            return $_arg("withIssuesEnabled", options);
        }

        /**
         * Return only projects with merge requests enabled.
         */
        public ProjectsArgs withMergeRequestsEnabled() {
            return $_arg("withMergeRequestsEnabled");
        }

        /**
         * Return only projects with merge requests enabled.
         */
        public ProjectsArgs withMergeRequestsEnabled(Consumer<CgArgBuilder> options) {
            return $_arg("withMergeRequestsEnabled", options);
        }

        /**
         * Return only projects that use the namespace domain for pages projects.
         */
        public ProjectsArgs withNamespaceDomainPages() {
            return $_arg("withNamespaceDomainPages");
        }

        /**
         * Return only projects that use the namespace domain for pages projects.
         */
        public ProjectsArgs withNamespaceDomainPages(Consumer<CgArgBuilder> options) {
            return $_arg("withNamespaceDomainPages", options);
        }

        /**
         * Return only archived projects.
         */
        public ProjectsArgs archivedOnly() {
            return $_arg("archivedOnly");
        }

        /**
         * Return only archived projects.
         */
        public ProjectsArgs archivedOnly(Consumer<CgArgBuilder> options) {
            return $_arg("archivedOnly", options);
        }

        /**
         * Filters applied when selecting a compliance framework.
         */
        public ProjectsArgs complianceFrameworkFilters() {
            return $_arg("complianceFrameworkFilters");
        }

        /**
         * Filters applied when selecting a compliance framework.
         */
        public ProjectsArgs complianceFrameworkFilters(Consumer<ComplianceFrameworkFiltersCgBuilder> selection) {
            return $_arg("complianceFrameworkFilters", new ComplianceFrameworkFiltersCgBuilder(), selection);
        }

        /**
         * Filters applied when selecting a compliance framework.
         */
        public ProjectsArgs complianceFrameworkFilters(Consumer<ComplianceFrameworkFiltersCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("complianceFrameworkFilters", new ComplianceFrameworkFiltersCgBuilder(), selection, options);
        }

        /**
         * Returns only the projects which have code coverage.
         */
        public ProjectsArgs hasCodeCoverage() {
            return $_arg("hasCodeCoverage");
        }

        /**
         * Returns only the projects which have code coverage.
         */
        public ProjectsArgs hasCodeCoverage(Consumer<CgArgBuilder> options) {
            return $_arg("hasCodeCoverage", options);
        }

        /**
         * Returns only the projects which have vulnerabilities.
         */
        public ProjectsArgs hasVulnerabilities() {
            return $_arg("hasVulnerabilities");
        }

        /**
         * Returns only the projects which have vulnerabilities.
         */
        public ProjectsArgs hasVulnerabilities(Consumer<CgArgBuilder> options) {
            return $_arg("hasVulnerabilities", options);
        }

        /**
         * Return only the projects related to the specified SBOM component.
         */
        public ProjectsArgs sbomComponentId() {
            return $_arg("sbomComponentId");
        }

        /**
         * Return only the projects related to the specified SBOM component.
         */
        public ProjectsArgs sbomComponentId(Consumer<CgArgBuilder> options) {
            return $_arg("sbomComponentId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectsArgs last(Consumer<CgArgBuilder> options) {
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
         * Sort group releases by given criteria.
         */
        public ReleasesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort group releases by given criteria.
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
     * Arguments of <code>remoteDevelopmentClusterAgents</code>. The required ones are always parameters of the method.
     */
    public static class RemoteDevelopmentClusterAgentsArgs extends CgFieldBuilder<RemoteDevelopmentClusterAgentsArgs> {

        public RemoteDevelopmentClusterAgentsArgs $_addAllArgs() {
            $_arg("filter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter the types of cluster agents to return.
         */
        public RemoteDevelopmentClusterAgentsArgs filter() {
            return $_arg("filter");
        }

        /**
         * Filter the types of cluster agents to return.
         */
        public RemoteDevelopmentClusterAgentsArgs filter(Consumer<CgArgBuilder> options) {
            return $_arg("filter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RemoteDevelopmentClusterAgentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RemoteDevelopmentClusterAgentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RemoteDevelopmentClusterAgentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RemoteDevelopmentClusterAgentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RemoteDevelopmentClusterAgentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RemoteDevelopmentClusterAgentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RemoteDevelopmentClusterAgentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RemoteDevelopmentClusterAgentsArgs last(Consumer<CgArgBuilder> options) {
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
            $_arg("membership");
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
         * Control which runners to include in the results.
         */
        public RunnersArgs membership() {
            return $_arg("membership");
        }

        /**
         * Control which runners to include in the results.
         */
        public RunnersArgs membership(Consumer<CgArgBuilder> options) {
            return $_arg("membership", options);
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
            $_arg("includeAncestorGroups");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Include saved replies from parent groups.
         */
        public SavedRepliesArgs includeAncestorGroups() {
            return $_arg("includeAncestorGroups");
        }

        /**
         * Include saved replies from parent groups.
         */
        public SavedRepliesArgs includeAncestorGroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestorGroups", options);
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
     * Arguments of <code>savedViews</code>. The required ones are always parameters of the method.
     */
    public static class SavedViewsArgs extends CgFieldBuilder<SavedViewsArgs> {

        public SavedViewsArgs $_addAllArgs() {
            $_arg("id");
            $_arg("search");
            $_arg("subscribedOnly");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * ID of the saved view. Required when requesting work_items, filters, or filter_warnings fields.
         */
        public SavedViewsArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the saved view. Required when requesting work_items, filters, or filter_warnings fields.
         */
        public SavedViewsArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Search query for saved view name or description.
         */
        public SavedViewsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for saved view name or description.
         */
        public SavedViewsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Whether to return only saved views subscribed to by the current user.
         */
        public SavedViewsArgs subscribedOnly() {
            return $_arg("subscribedOnly");
        }

        /**
         * Whether to return only saved views subscribed to by the current user.
         */
        public SavedViewsArgs subscribedOnly(Consumer<CgArgBuilder> options) {
            return $_arg("subscribedOnly", options);
        }

        /**
         * Sort work items by criteria. Default is ID.
         */
        public SavedViewsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort work items by criteria. Default is ID.
         */
        public SavedViewsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SavedViewsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SavedViewsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SavedViewsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SavedViewsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SavedViewsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SavedViewsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SavedViewsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SavedViewsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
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
     * Arguments of <code>sharedGroups</code>. The required ones are always parameters of the method.
     */
    public static class SharedGroupsArgs extends CgFieldBuilder<SharedGroupsArgs> {

        public SharedGroupsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search for a specific group.
         */
        public SharedGroupsArgs search() {
            return $_arg("search");
        }

        /**
         * Search for a specific group.
         */
        public SharedGroupsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Order by name, created at, updated at, path, id or similarity if searching.
         */
        public SharedGroupsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Order by name, created at, updated at, path, id or similarity if searching.
         */
        public SharedGroupsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SharedGroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SharedGroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SharedGroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SharedGroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SharedGroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SharedGroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SharedGroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SharedGroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>sharedProjects</code>. The required ones are always parameters of the method.
     */
    public static class SharedProjectsArgs extends CgFieldBuilder<SharedProjectsArgs> {

        public SharedProjectsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("sort");
            $_arg("minAccessLevel");
            $_arg("programmingLanguageName");
            $_arg("active");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query, which can be for the project name, a path, or a description.
         */
        public SharedProjectsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query, which can be for the project name, a path, or a description.
         */
        public SharedProjectsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Defaults to `id_desc`, or `similarity` if search used.
         */
        public SharedProjectsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Defaults to `id_desc`, or `similarity` if search used.
         */
        public SharedProjectsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Return only projects where current user has at least the specified access level.
         */
        public SharedProjectsArgs minAccessLevel() {
            return $_arg("minAccessLevel");
        }

        /**
         * Return only projects where current user has at least the specified access level.
         */
        public SharedProjectsArgs minAccessLevel(Consumer<CgArgBuilder> options) {
            return $_arg("minAccessLevel", options);
        }

        /**
         * Filter projects by programming language name (case insensitive). For example: `css` or `ruby`.
         */
        public SharedProjectsArgs programmingLanguageName() {
            return $_arg("programmingLanguageName");
        }

        /**
         * Filter projects by programming language name (case insensitive). For example: `css` or `ruby`.
         */
        public SharedProjectsArgs programmingLanguageName(Consumer<CgArgBuilder> options) {
            return $_arg("programmingLanguageName", options);
        }

        /**
         * Filters by projects that are not archived and not marked for deletion.
         */
        public SharedProjectsArgs active() {
            return $_arg("active");
        }

        /**
         * Filters by projects that are not archived and not marked for deletion.
         */
        public SharedProjectsArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SharedProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SharedProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SharedProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SharedProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SharedProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SharedProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SharedProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SharedProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>standardRole</code>. The required ones are always parameters of the method.
     */
    public static class StandardRoleArgs extends CgFieldBuilder<StandardRoleArgs> {

        public StandardRoleArgs $_addAllArgs() {
            $_arg("accessLevel");
            return this;
        }

        /**
         * Access level or levels to filter by.
         */
        public StandardRoleArgs accessLevel() {
            return $_arg("accessLevel");
        }

        /**
         * Access level or levels to filter by.
         */
        public StandardRoleArgs accessLevel(Consumer<CgArgBuilder> options) {
            return $_arg("accessLevel", options);
        }
    }

    /**
     * Arguments of <code>standardRoles</code>. The required ones are always parameters of the method.
     */
    public static class StandardRolesArgs extends CgFieldBuilder<StandardRolesArgs> {

        public StandardRolesArgs $_addAllArgs() {
            $_arg("accessLevel");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Access level or levels to filter by.
         */
        public StandardRolesArgs accessLevel() {
            return $_arg("accessLevel");
        }

        /**
         * Access level or levels to filter by.
         */
        public StandardRolesArgs accessLevel(Consumer<CgArgBuilder> options) {
            return $_arg("accessLevel", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public StandardRolesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public StandardRolesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public StandardRolesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public StandardRolesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public StandardRolesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public StandardRolesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public StandardRolesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public StandardRolesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>statuses</code>. The required ones are always parameters of the method.
     */
    public static class StatusesArgs extends CgFieldBuilder<StatusesArgs> {

        public StatusesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter statuses by ID. A max of 70 can be provided.
         */
        public StatusesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter statuses by ID. A max of 70 can be provided.
         */
        public StatusesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public StatusesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public StatusesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public StatusesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public StatusesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public StatusesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public StatusesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public StatusesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public StatusesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>subscriptionHistory</code>. The required ones are always parameters of the method.
     */
    public static class SubscriptionHistoryArgs extends CgFieldBuilder<SubscriptionHistoryArgs> {

        public SubscriptionHistoryArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SubscriptionHistoryArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SubscriptionHistoryArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SubscriptionHistoryArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SubscriptionHistoryArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SubscriptionHistoryArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SubscriptionHistoryArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SubscriptionHistoryArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SubscriptionHistoryArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>triageAndRemediationCoverageCounters</code>. The required ones are always parameters of the method.
     */
    public static class TriageAndRemediationCoverageCountersArgs extends CgFieldBuilder<TriageAndRemediationCoverageCountersArgs> {

        public TriageAndRemediationCoverageCountersArgs $_addAllArgs() {
            $_arg("triggerType");
            return this;
        }

        /**
         * Trigger type to count coverage for.
         */
        public TriageAndRemediationCoverageCountersArgs triggerType() {
            return $_arg("triggerType");
        }

        /**
         * Trigger type to count coverage for.
         */
        public TriageAndRemediationCoverageCountersArgs triggerType(Consumer<CgArgBuilder> options) {
            return $_arg("triggerType", options);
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
     * Arguments of <code>virtualRegistriesContainerRegistries</code>. The required ones are always parameters of the method.
     */
    public static class VirtualRegistriesContainerRegistriesArgs extends CgFieldBuilder<VirtualRegistriesContainerRegistriesArgs> {

        public VirtualRegistriesContainerRegistriesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VirtualRegistriesContainerRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VirtualRegistriesContainerRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VirtualRegistriesContainerRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VirtualRegistriesContainerRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VirtualRegistriesContainerRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VirtualRegistriesContainerRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VirtualRegistriesContainerRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VirtualRegistriesContainerRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>virtualRegistriesContainerUpstreams</code>. The required ones are always parameters of the method.
     */
    public static class VirtualRegistriesContainerUpstreamsArgs extends CgFieldBuilder<VirtualRegistriesContainerUpstreamsArgs> {

        public VirtualRegistriesContainerUpstreamsArgs $_addAllArgs() {
            $_arg("upstreamName");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search upstreams by name.
         */
        public VirtualRegistriesContainerUpstreamsArgs upstreamName() {
            return $_arg("upstreamName");
        }

        /**
         * Search upstreams by name.
         */
        public VirtualRegistriesContainerUpstreamsArgs upstreamName(Consumer<CgArgBuilder> options) {
            return $_arg("upstreamName", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VirtualRegistriesContainerUpstreamsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VirtualRegistriesContainerUpstreamsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VirtualRegistriesContainerUpstreamsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VirtualRegistriesContainerUpstreamsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VirtualRegistriesContainerUpstreamsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VirtualRegistriesContainerUpstreamsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VirtualRegistriesContainerUpstreamsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VirtualRegistriesContainerUpstreamsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>virtualRegistriesPackagesMavenRegistries</code>. The required ones are always parameters of the method.
     */
    public static class VirtualRegistriesPackagesMavenRegistriesArgs extends CgFieldBuilder<VirtualRegistriesPackagesMavenRegistriesArgs> {

        public VirtualRegistriesPackagesMavenRegistriesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VirtualRegistriesPackagesMavenRegistriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VirtualRegistriesPackagesMavenRegistriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VirtualRegistriesPackagesMavenRegistriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VirtualRegistriesPackagesMavenRegistriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VirtualRegistriesPackagesMavenRegistriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VirtualRegistriesPackagesMavenRegistriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VirtualRegistriesPackagesMavenRegistriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VirtualRegistriesPackagesMavenRegistriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>virtualRegistriesPackagesMavenUpstreams</code>. The required ones are always parameters of the method.
     */
    public static class VirtualRegistriesPackagesMavenUpstreamsArgs extends CgFieldBuilder<VirtualRegistriesPackagesMavenUpstreamsArgs> {

        public VirtualRegistriesPackagesMavenUpstreamsArgs $_addAllArgs() {
            $_arg("upstreamName");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search upstreams by name.
         */
        public VirtualRegistriesPackagesMavenUpstreamsArgs upstreamName() {
            return $_arg("upstreamName");
        }

        /**
         * Search upstreams by name.
         */
        public VirtualRegistriesPackagesMavenUpstreamsArgs upstreamName(Consumer<CgArgBuilder> options) {
            return $_arg("upstreamName", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VirtualRegistriesPackagesMavenUpstreamsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VirtualRegistriesPackagesMavenUpstreamsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VirtualRegistriesPackagesMavenUpstreamsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VirtualRegistriesPackagesMavenUpstreamsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VirtualRegistriesPackagesMavenUpstreamsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VirtualRegistriesPackagesMavenUpstreamsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VirtualRegistriesPackagesMavenUpstreamsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VirtualRegistriesPackagesMavenUpstreamsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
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
     * Arguments of <code>vulnerabilityGrades</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityGradesArgs extends CgFieldBuilder<VulnerabilityGradesArgs> {

        public VulnerabilityGradesArgs $_addAllArgs() {
            $_arg("includeSubgroups");
            $_arg("letterGrade");
            return this;
        }

        /**
         * Include grades belonging to subgroups.
         */
        public VulnerabilityGradesArgs includeSubgroups() {
            return $_arg("includeSubgroups");
        }

        /**
         * Include grades belonging to subgroups.
         */
        public VulnerabilityGradesArgs includeSubgroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeSubgroups", options);
        }

        /**
         * Filter the response by given letter grade.
         */
        public VulnerabilityGradesArgs letterGrade() {
            return $_arg("letterGrade");
        }

        /**
         * Filter the response by given letter grade.
         */
        public VulnerabilityGradesArgs letterGrade(Consumer<CgArgBuilder> options) {
            return $_arg("letterGrade", options);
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
     * Arguments of <code>webhook</code>. The required ones are always parameters of the method.
     */
    public static class WebhookArgs extends CgFieldBuilder<WebhookArgs> {

        public WebhookArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the group webhook.
         */
        public WebhookArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the group webhook.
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
     * Arguments of <code>workItem</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemArgs extends CgFieldBuilder<WorkItemArgs> {

        public WorkItemArgs $_addAllArgs() {
            $_arg("iid");
            return this;
        }

        /**
         * IID of the work item.
         */
        public WorkItemArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the work item.
         */
        public WorkItemArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }
    }

    /**
     * Arguments of <code>workItemDescriptionTemplates</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemDescriptionTemplatesArgs extends CgFieldBuilder<WorkItemDescriptionTemplatesArgs> {

        public WorkItemDescriptionTemplatesArgs $_addAllArgs() {
            $_arg("name");
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Fetches the specific DescriptionTemplate. Deprecated in GitLab 17.9: name and project ID are both required for fetching,<br>
         *                        use DescriptionTemplateContentInputType instead.
         *
         * @deprecated name and project ID are both required for fetching,<br>
         *                        use DescriptionTemplateContentInputType instead. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public WorkItemDescriptionTemplatesArgs name() {
            return $_arg("name");
        }

        /**
         * Fetches the specific DescriptionTemplate. Deprecated in GitLab 17.9: name and project ID are both required for fetching,<br>
         *                        use DescriptionTemplateContentInputType instead.
         *
         * @deprecated name and project ID are both required for fetching,<br>
         *                        use DescriptionTemplateContentInputType instead. Deprecated in GitLab 17.9.
         */
        @Deprecated
        public WorkItemDescriptionTemplatesArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Search for DescriptionTemplates by name. Deprecated in GitLab 17.8: search on template names is performed on the FE only.
         *
         * @deprecated search on template names is performed on the FE only. Deprecated in GitLab 17.8.
         */
        @Deprecated
        public WorkItemDescriptionTemplatesArgs search() {
            return $_arg("search");
        }

        /**
         * Search for DescriptionTemplates by name. Deprecated in GitLab 17.8: search on template names is performed on the FE only.
         *
         * @deprecated search on template names is performed on the FE only. Deprecated in GitLab 17.8.
         */
        @Deprecated
        public WorkItemDescriptionTemplatesArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemDescriptionTemplatesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemDescriptionTemplatesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemDescriptionTemplatesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemDescriptionTemplatesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemDescriptionTemplatesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemDescriptionTemplatesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemDescriptionTemplatesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemDescriptionTemplatesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>workItemMoveTargets</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemMoveTargetsArgs extends CgFieldBuilder<WorkItemMoveTargetsArgs> {

        public WorkItemMoveTargetsArgs $_addAllArgs() {
            $_arg("sourceFullPath");
            $_arg("sourceTypeIds");
            return this;
        }

        /**
         * Full path of the source namespace. For example, `gitlab-org/gitlab-foss`.
         */
        public WorkItemMoveTargetsArgs sourceFullPath() {
            return $_arg("sourceFullPath");
        }

        /**
         * Full path of the source namespace. For example, `gitlab-org/gitlab-foss`.
         */
        public WorkItemMoveTargetsArgs sourceFullPath(Consumer<CgArgBuilder> options) {
            return $_arg("sourceFullPath", options);
        }

        /**
         * Global IDs of the source work item types to compute move targets for. A maximum of 50 IDs can be provided.
         */
        public WorkItemMoveTargetsArgs sourceTypeIds() {
            return $_arg("sourceTypeIds");
        }

        /**
         * Global IDs of the source work item types to compute move targets for. A maximum of 50 IDs can be provided.
         */
        public WorkItemMoveTargetsArgs sourceTypeIds(Consumer<CgArgBuilder> options) {
            return $_arg("sourceTypeIds", options);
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
            $_arg("includeAncestors");
            $_arg("includeDescendants");
            $_arg("excludeProjects");
            $_arg("excludeGroupWorkItems");
            $_arg("includeArchived");
            $_arg("timeframe");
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

        /**
         * Include work items from ancestor groups. Ignored for project namespaces.
         */
        public WorkItemStateCountsArgs includeAncestors() {
            return $_arg("includeAncestors");
        }

        /**
         * Include work items from ancestor groups. Ignored for project namespaces.
         */
        public WorkItemStateCountsArgs includeAncestors(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestors", options);
        }

        /**
         * Include work items from descendant groups and projects. Ignored for project namespaces.
         */
        public WorkItemStateCountsArgs includeDescendants() {
            return $_arg("includeDescendants");
        }

        /**
         * Include work items from descendant groups and projects. Ignored for project namespaces.
         */
        public WorkItemStateCountsArgs includeDescendants(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendants", options);
        }

        /**
         * Exclude work items from projects within the group. Ignored for project namespaces. Introduced in GitLab 17.5: Status: Experiment.
         */
        public WorkItemStateCountsArgs excludeProjects() {
            return $_arg("excludeProjects");
        }

        /**
         * Exclude work items from projects within the group. Ignored for project namespaces. Introduced in GitLab 17.5: Status: Experiment.
         */
        public WorkItemStateCountsArgs excludeProjects(Consumer<CgArgBuilder> options) {
            return $_arg("excludeProjects", options);
        }

        /**
         * Exclude group-level work items within the group and its descendants. Ignored for project namespaces. Introduced in GitLab 18.4: Status: Experiment.
         */
        public WorkItemStateCountsArgs excludeGroupWorkItems() {
            return $_arg("excludeGroupWorkItems");
        }

        /**
         * Exclude group-level work items within the group and its descendants. Ignored for project namespaces. Introduced in GitLab 18.4: Status: Experiment.
         */
        public WorkItemStateCountsArgs excludeGroupWorkItems(Consumer<CgArgBuilder> options) {
            return $_arg("excludeGroupWorkItems", options);
        }

        /**
         * Return work items from archived projects. Ignored for project namespaces. Introduced in GitLab 18.5: Status: Experiment.
         */
        public WorkItemStateCountsArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Return work items from archived projects. Ignored for project namespaces. Introduced in GitLab 18.5: Status: Experiment.
         */
        public WorkItemStateCountsArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
        }

        /**
         * List items overlapping the given timeframe. Ignored for project namespaces.
         */
        public WorkItemStateCountsArgs timeframe() {
            return $_arg("timeframe");
        }

        /**
         * List items overlapping the given timeframe. Ignored for project namespaces.
         */
        public WorkItemStateCountsArgs timeframe(Consumer<TimeframeCgBuilder> selection) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection);
        }

        /**
         * List items overlapping the given timeframe. Ignored for project namespaces.
         */
        public WorkItemStateCountsArgs timeframe(Consumer<TimeframeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection, options);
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
            $_arg("includeAncestors");
            $_arg("includeDescendants");
            $_arg("excludeProjects");
            $_arg("excludeGroupWorkItems");
            $_arg("includeArchived");
            $_arg("timeframe");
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
         * Include work items from ancestor groups. Ignored for project namespaces.
         */
        public WorkItemsArgs includeAncestors() {
            return $_arg("includeAncestors");
        }

        /**
         * Include work items from ancestor groups. Ignored for project namespaces.
         */
        public WorkItemsArgs includeAncestors(Consumer<CgArgBuilder> options) {
            return $_arg("includeAncestors", options);
        }

        /**
         * Include work items from descendant groups and projects. Ignored for project namespaces.
         */
        public WorkItemsArgs includeDescendants() {
            return $_arg("includeDescendants");
        }

        /**
         * Include work items from descendant groups and projects. Ignored for project namespaces.
         */
        public WorkItemsArgs includeDescendants(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendants", options);
        }

        /**
         * Exclude work items from projects within the group. Ignored for project namespaces. Introduced in GitLab 17.5: Status: Experiment.
         */
        public WorkItemsArgs excludeProjects() {
            return $_arg("excludeProjects");
        }

        /**
         * Exclude work items from projects within the group. Ignored for project namespaces. Introduced in GitLab 17.5: Status: Experiment.
         */
        public WorkItemsArgs excludeProjects(Consumer<CgArgBuilder> options) {
            return $_arg("excludeProjects", options);
        }

        /**
         * Exclude group-level work items within the group and its descendants. Ignored for project namespaces. Introduced in GitLab 18.4: Status: Experiment.
         */
        public WorkItemsArgs excludeGroupWorkItems() {
            return $_arg("excludeGroupWorkItems");
        }

        /**
         * Exclude group-level work items within the group and its descendants. Ignored for project namespaces. Introduced in GitLab 18.4: Status: Experiment.
         */
        public WorkItemsArgs excludeGroupWorkItems(Consumer<CgArgBuilder> options) {
            return $_arg("excludeGroupWorkItems", options);
        }

        /**
         * Return work items from archived projects. Ignored for project namespaces. Introduced in GitLab 18.5: Status: Experiment.
         */
        public WorkItemsArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Return work items from archived projects. Ignored for project namespaces. Introduced in GitLab 18.5: Status: Experiment.
         */
        public WorkItemsArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
        }

        /**
         * List items overlapping the given timeframe. Ignored for project namespaces.
         */
        public WorkItemsArgs timeframe() {
            return $_arg("timeframe");
        }

        /**
         * List items overlapping the given timeframe. Ignored for project namespaces.
         */
        public WorkItemsArgs timeframe(Consumer<TimeframeCgBuilder> selection) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection);
        }

        /**
         * List items overlapping the given timeframe. Ignored for project namespaces.
         */
        public WorkItemsArgs timeframe(Consumer<TimeframeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("timeframe", new TimeframeCgBuilder(), selection, options);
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

    /**
     * Arguments of <code>workItemsWidgets</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemsWidgetsArgs extends CgFieldBuilder<WorkItemsWidgetsArgs> {

        public WorkItemsWidgetsArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("union");
            return this;
        }

        /**
         * Global ID array of work items types to fetch available widgets for. A max of 100 IDs can be provided at a time.
         */
        public WorkItemsWidgetsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Global ID array of work items types to fetch available widgets for. A max of 100 IDs can be provided at a time.
         */
        public WorkItemsWidgetsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * When true, returns the union of widgets across all work item types. When false, returns only widgets common to all work item types.
         */
        public WorkItemsWidgetsArgs union() {
            return $_arg("union");
        }

        /**
         * When true, returns the union of widgets across all work item types. When false, returns only widgets common to all work item types.
         */
        public WorkItemsWidgetsArgs union(Consumer<CgArgBuilder> options) {
            return $_arg("union", options);
        }
    }

    /**
     * Arguments of <code>workspacesClusterAgents</code>. The required ones are always parameters of the method.
     */
    public static class WorkspacesClusterAgentsArgs extends CgFieldBuilder<WorkspacesClusterAgentsArgs> {

        public WorkspacesClusterAgentsArgs $_addAllArgs() {
            $_arg("filter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter the types of cluster agents to return.
         */
        public WorkspacesClusterAgentsArgs filter() {
            return $_arg("filter");
        }

        /**
         * Filter the types of cluster agents to return.
         */
        public WorkspacesClusterAgentsArgs filter(Consumer<CgArgBuilder> options) {
            return $_arg("filter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkspacesClusterAgentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkspacesClusterAgentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkspacesClusterAgentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkspacesClusterAgentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkspacesClusterAgentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkspacesClusterAgentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkspacesClusterAgentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkspacesClusterAgentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NamespaceCgBuilder extends CgTypeBuilder<NamespaceCgBuilder> {

    public NamespaceCgBuilder() {
        super("Namespace");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NamespaceCgBuilder $_addAllFields() {
        $_field("achievementsPath");
        $_field("actualRepositorySizeLimit");
        $_field("actualSizeLimit");
        $_field("additionalPurchasedStorageSize");
        $_field("avatarUrl");
        $_field("containsLockedProjects");
        $_field("crossProjectPipelineAvailable");
        $_field("description");
        $_field("descriptionHtml");
        $_field("fullName");
        $_field("fullPath");
        $_field("id");
        $_field("lfsEnabled");
        $_field("name");
        $_field("path");
        $_field("repositorySizeExcessProjectCount");
        $_field("requestAccessEnabled");
        $_field("sharedRunnersSetting");
        $_field("storageSizeLimit");
        $_field("totalRepositorySize");
        $_field("totalRepositorySizeExcess");
        $_field("visibility");
        $_field("webPath");
        $_field("webUrl");
        return this;
    }

    /**
     * Achievements for the namespace.
     */
    public NamespaceCgBuilder achievements(Consumer<AchievementConnectionCgBuilder> selection) {
        return $_field("achievements", new AchievementConnectionCgBuilder(), selection);
    }

    /**
     * Achievements for the namespace.
     */
    public NamespaceCgBuilder achievements(AchievementConnectionCgBuilder selection) {
        return $_field("achievements", selection);
    }

    /**
     * Achievements for the namespace.
     */
    public NamespaceCgBuilder achievements(Consumer<AchievementConnectionCgBuilder> selection, Consumer<AchievementsArgs> options) {
        return $_field("achievements", new AchievementConnectionCgBuilder(), selection, new AchievementsArgs(), options);
    }

    /**
     * Achievements for the namespace.
     */
    public NamespaceCgBuilder achievements(AchievementConnectionCgBuilder selection, Consumer<AchievementsArgs> options) {
        return $_field("achievements", selection, new AchievementsArgs(), options);
    }

    /**
     * Path for the namespace's achievements. Returns `null` if the namespace is not a group.
     */
    public NamespaceCgBuilder achievementsPath() {
        return $_field("achievementsPath");
    }

    /**
     * Path for the namespace's achievements. Returns `null` if the namespace is not a group.
     */
    public NamespaceCgBuilder achievementsPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("achievementsPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size limit for repositories in the namespace in bytes. This limit only applies to namespaces under Project limit enforcement.
     */
    public NamespaceCgBuilder actualRepositorySizeLimit() {
        return $_field("actualRepositorySizeLimit");
    }

    /**
     * Size limit for repositories in the namespace in bytes. This limit only applies to namespaces under Project limit enforcement.
     */
    public NamespaceCgBuilder actualRepositorySizeLimit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actualRepositorySizeLimit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The actual storage size limit (in bytes) based on the enforcement type of either repository or namespace. This limit is agnostic of enforcement type.
     */
    public NamespaceCgBuilder actualSizeLimit() {
        return $_field("actualSizeLimit");
    }

    /**
     * The actual storage size limit (in bytes) based on the enforcement type of either repository or namespace. This limit is agnostic of enforcement type.
     */
    public NamespaceCgBuilder actualSizeLimit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("actualSizeLimit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Users in the namespace hierarchy that add-ons are applicable for. This only applies to root namespaces. Introduced in GitLab 16.5: Status: Experiment.
     */
    public NamespaceCgBuilder addOnEligibleUsers(Consumer<AddOnUserConnectionCgBuilder> selection) {
        return $_field("addOnEligibleUsers", new AddOnUserConnectionCgBuilder(), selection);
    }

    /**
     * Users in the namespace hierarchy that add-ons are applicable for. This only applies to root namespaces. Introduced in GitLab 16.5: Status: Experiment.
     */
    public NamespaceCgBuilder addOnEligibleUsers(AddOnUserConnectionCgBuilder selection) {
        return $_field("addOnEligibleUsers", selection);
    }

    /**
     * Users in the namespace hierarchy that add-ons are applicable for. This only applies to root namespaces. Introduced in GitLab 16.5: Status: Experiment.
     */
    public NamespaceCgBuilder addOnEligibleUsers(Consumer<AddOnUserConnectionCgBuilder> selection, Consumer<AddOnEligibleUsersArgs> options) {
        return $_field("addOnEligibleUsers", new AddOnUserConnectionCgBuilder(), selection, new AddOnEligibleUsersArgs(), options);
    }

    /**
     * Users in the namespace hierarchy that add-ons are applicable for. This only applies to root namespaces. Introduced in GitLab 16.5: Status: Experiment.
     */
    public NamespaceCgBuilder addOnEligibleUsers(AddOnUserConnectionCgBuilder selection, Consumer<AddOnEligibleUsersArgs> options) {
        return $_field("addOnEligibleUsers", selection, new AddOnEligibleUsersArgs(), options);
    }

    /**
     * Additional storage purchased for the root namespace in bytes.
     */
    public NamespaceCgBuilder additionalPurchasedStorageSize() {
        return $_field("additionalPurchasedStorageSize");
    }

    /**
     * Additional storage purchased for the root namespace in bytes.
     */
    public NamespaceCgBuilder additionalPurchasedStorageSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("additionalPurchasedStorageSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of allowed or denied domains for AI features. Introduced in GitLab 19.0: Status: Experiment.
     */
    public NamespaceCgBuilder aiDomainSettings(Consumer<StringConnectionCgBuilder> selection) {
        return $_field("aiDomainSettings", new StringConnectionCgBuilder(), selection);
    }

    /**
     * List of allowed or denied domains for AI features. Introduced in GitLab 19.0: Status: Experiment.
     */
    public NamespaceCgBuilder aiDomainSettings(StringConnectionCgBuilder selection) {
        return $_field("aiDomainSettings", selection);
    }

    /**
     * List of allowed or denied domains for AI features. Introduced in GitLab 19.0: Status: Experiment.
     */
    public NamespaceCgBuilder aiDomainSettings(Consumer<StringConnectionCgBuilder> selection, Consumer<AiDomainSettingsArgs> options) {
        return $_field("aiDomainSettings", new StringConnectionCgBuilder(), selection, new AiDomainSettingsArgs(), options);
    }

    /**
     * List of allowed or denied domains for AI features. Introduced in GitLab 19.0: Status: Experiment.
     */
    public NamespaceCgBuilder aiDomainSettings(StringConnectionCgBuilder selection, Consumer<AiDomainSettingsArgs> options) {
        return $_field("aiDomainSettings", selection, new AiDomainSettingsArgs(), options);
    }

    /**
     * AI settings for the namespace. Introduced in GitLab 18.8: Status: Experiment.
     */
    public NamespaceCgBuilder aiSettings(Consumer<AiNamespaceSettingsCgBuilder> selection) {
        return $_field("aiSettings", new AiNamespaceSettingsCgBuilder(), selection);
    }

    /**
     * AI settings for the namespace. Introduced in GitLab 18.8: Status: Experiment.
     */
    public NamespaceCgBuilder aiSettings(AiNamespaceSettingsCgBuilder selection) {
        return $_field("aiSettings", selection);
    }

    /**
     * AI settings for the namespace. Introduced in GitLab 18.8: Status: Experiment.
     */
    public NamespaceCgBuilder aiSettings(Consumer<AiNamespaceSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiSettings", new AiNamespaceSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI settings for the namespace. Introduced in GitLab 18.8: Status: Experiment.
     */
    public NamespaceCgBuilder aiSettings(AiNamespaceSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approval Policies of the project
     */
    public NamespaceCgBuilder approvalPolicies(Consumer<ApprovalPolicyConnectionCgBuilder> selection) {
        return $_field("approvalPolicies", new ApprovalPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Approval Policies of the project
     */
    public NamespaceCgBuilder approvalPolicies(ApprovalPolicyConnectionCgBuilder selection) {
        return $_field("approvalPolicies", selection);
    }

    /**
     * Approval Policies of the project
     */
    public NamespaceCgBuilder approvalPolicies(Consumer<ApprovalPolicyConnectionCgBuilder> selection, Consumer<ApprovalPoliciesArgs> options) {
        return $_field("approvalPolicies", new ApprovalPolicyConnectionCgBuilder(), selection, new ApprovalPoliciesArgs(), options);
    }

    /**
     * Approval Policies of the project
     */
    public NamespaceCgBuilder approvalPolicies(ApprovalPolicyConnectionCgBuilder selection, Consumer<ApprovalPoliciesArgs> options) {
        return $_field("approvalPolicies", selection, new ApprovalPoliciesArgs(), options);
    }

    /**
     * Features available on the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceCgBuilder availableFeatures(Consumer<NamespaceAvailableFeaturesCgBuilder> selection) {
        return $_field("availableFeatures", new NamespaceAvailableFeaturesCgBuilder(), selection);
    }

    /**
     * Features available on the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceCgBuilder availableFeatures(NamespaceAvailableFeaturesCgBuilder selection) {
        return $_field("availableFeatures", selection);
    }

    /**
     * Features available on the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceCgBuilder availableFeatures(Consumer<NamespaceAvailableFeaturesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableFeatures", new NamespaceAvailableFeaturesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Features available on the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceCgBuilder availableFeatures(NamespaceAvailableFeaturesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableFeatures", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to avatar image file of the namespace.
     */
    public NamespaceCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * URL to avatar image file of the namespace.
     */
    public NamespaceCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user can push the initial commit to the default branch of new projects in the namespace. Introduced in GitLab 18.11: Status: Experiment.
     */
    public NamespaceCgBuilder canPushInitialCommit() {
        return $_field("canPushInitialCommit");
    }

    /**
     * Whether the current user can push the initial commit to the default branch of new projects in the namespace. Introduced in GitLab 18.11: Status: Experiment.
     */
    public NamespaceCgBuilder canPushInitialCommit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canPushInitialCommit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace CI/CD settings for the namespace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public NamespaceCgBuilder ciCdSettings(Consumer<CiCdSettingsCgBuilder> selection) {
        return $_field("ciCdSettings", new CiCdSettingsCgBuilder(), selection);
    }

    /**
     * Namespace CI/CD settings for the namespace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public NamespaceCgBuilder ciCdSettings(CiCdSettingsCgBuilder selection) {
        return $_field("ciCdSettings", selection);
    }

    /**
     * Namespace CI/CD settings for the namespace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public NamespaceCgBuilder ciCdSettings(Consumer<CiCdSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciCdSettings", new CiCdSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace CI/CD settings for the namespace. Introduced in GitLab 17.9: Status: Experiment.
     */
    public NamespaceCgBuilder ciCdSettings(CiCdSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciCdSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance frameworks available to projects in this namespace.
     */
    public NamespaceCgBuilder complianceFrameworks(Consumer<ComplianceFrameworkConnectionCgBuilder> selection) {
        return $_field("complianceFrameworks", new ComplianceFrameworkConnectionCgBuilder(), selection);
    }

    /**
     * Compliance frameworks available to projects in this namespace.
     */
    public NamespaceCgBuilder complianceFrameworks(ComplianceFrameworkConnectionCgBuilder selection) {
        return $_field("complianceFrameworks", selection);
    }

    /**
     * Compliance frameworks available to projects in this namespace.
     */
    public NamespaceCgBuilder complianceFrameworks(Consumer<ComplianceFrameworkConnectionCgBuilder> selection, Consumer<ComplianceFrameworksArgs> options) {
        return $_field("complianceFrameworks", new ComplianceFrameworkConnectionCgBuilder(), selection, new ComplianceFrameworksArgs(), options);
    }

    /**
     * Compliance frameworks available to projects in this namespace.
     */
    public NamespaceCgBuilder complianceFrameworks(ComplianceFrameworkConnectionCgBuilder selection, Consumer<ComplianceFrameworksArgs> options) {
        return $_field("complianceFrameworks", selection, new ComplianceFrameworksArgs(), options);
    }

    /**
     * Includes at least one project where the repository size exceeds the limit. This only applies to namespaces under Project limit enforcement.
     */
    public NamespaceCgBuilder containsLockedProjects() {
        return $_field("containsLockedProjects");
    }

    /**
     * Includes at least one project where the repository size exceeds the limit. This only applies to namespaces under Project limit enforcement.
     */
    public NamespaceCgBuilder containsLockedProjects(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containsLockedProjects", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the cross_project_pipeline feature is available for the namespace.
     */
    public NamespaceCgBuilder crossProjectPipelineAvailable() {
        return $_field("crossProjectPipelineAvailable");
    }

    /**
     * Indicates if the cross_project_pipeline feature is available for the namespace.
     */
    public NamespaceCgBuilder crossProjectPipelineAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("crossProjectPipelineAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom fields configured for the namespace. Introduced in GitLab 17.10: Status: Experiment.
     */
    public NamespaceCgBuilder customFields(Consumer<CustomFieldConnectionCgBuilder> selection) {
        return $_field("customFields", new CustomFieldConnectionCgBuilder(), selection);
    }

    /**
     * Custom fields configured for the namespace. Introduced in GitLab 17.10: Status: Experiment.
     */
    public NamespaceCgBuilder customFields(CustomFieldConnectionCgBuilder selection) {
        return $_field("customFields", selection);
    }

    /**
     * Custom fields configured for the namespace. Introduced in GitLab 17.10: Status: Experiment.
     */
    public NamespaceCgBuilder customFields(Consumer<CustomFieldConnectionCgBuilder> selection, Consumer<CustomFieldsArgs> options) {
        return $_field("customFields", new CustomFieldConnectionCgBuilder(), selection, new CustomFieldsArgs(), options);
    }

    /**
     * Custom fields configured for the namespace. Introduced in GitLab 17.10: Status: Experiment.
     */
    public NamespaceCgBuilder customFields(CustomFieldConnectionCgBuilder selection, Consumer<CustomFieldsArgs> options) {
        return $_field("customFields", selection, new CustomFieldsArgs(), options);
    }

    /**
     * Description of the namespace.
     */
    public NamespaceCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the namespace.
     */
    public NamespaceCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public NamespaceCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public NamespaceCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the namespace is designated to centrally manage security policies. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder designatedAsCsp() {
        return $_field("designatedAsCsp");
    }

    /**
     * Indicates whether the namespace is designated to centrally manage security policies. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder designatedAsCsp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designatedAsCsp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full name of the namespace.
     */
    public NamespaceCgBuilder fullName() {
        return $_field("fullName");
    }

    /**
     * Full name of the namespace.
     */
    public NamespaceCgBuilder fullName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the namespace.
     */
    public NamespaceCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the namespace.
     */
    public NamespaceCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the namespace.
     */
    public NamespaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the namespace.
     */
    public NamespaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Import source users of the namespace. This field can only be resolved for one namespace in any single request. Introduced in GitLab 17.2: Status: Experiment.
     */
    public NamespaceCgBuilder importSourceUsers(Consumer<ImportSourceUserConnectionCgBuilder> selection) {
        return $_field("importSourceUsers", new ImportSourceUserConnectionCgBuilder(), selection);
    }

    /**
     * Import source users of the namespace. This field can only be resolved for one namespace in any single request. Introduced in GitLab 17.2: Status: Experiment.
     */
    public NamespaceCgBuilder importSourceUsers(ImportSourceUserConnectionCgBuilder selection) {
        return $_field("importSourceUsers", selection);
    }

    /**
     * Import source users of the namespace. This field can only be resolved for one namespace in any single request. Introduced in GitLab 17.2: Status: Experiment.
     */
    public NamespaceCgBuilder importSourceUsers(Consumer<ImportSourceUserConnectionCgBuilder> selection, Consumer<ImportSourceUsersArgs> options) {
        return $_field("importSourceUsers", new ImportSourceUserConnectionCgBuilder(), selection, new ImportSourceUsersArgs(), options);
    }

    /**
     * Import source users of the namespace. This field can only be resolved for one namespace in any single request. Introduced in GitLab 17.2: Status: Experiment.
     */
    public NamespaceCgBuilder importSourceUsers(ImportSourceUserConnectionCgBuilder selection, Consumer<ImportSourceUsersArgs> options) {
        return $_field("importSourceUsers", selection, new ImportSourceUsersArgs(), options);
    }

    /**
     * Indicates if Large File Storage (LFS) is enabled for namespace.
     */
    public NamespaceCgBuilder lfsEnabled() {
        return $_field("lfsEnabled");
    }

    /**
     * Indicates if Large File Storage (LFS) is enabled for namespace.
     */
    public NamespaceCgBuilder lfsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lfsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Check whether a licensed feature is available. Introduced in GitLab 18.11: Status: Experiment.
     */
    public NamespaceCgBuilder licensedFeatureAvailability(Consumer<LicensedFeatureAvailabilityCgBuilder> selection) {
        return $_field("licensedFeatureAvailability", new LicensedFeatureAvailabilityCgBuilder(), selection);
    }

    /**
     * Check whether a licensed feature is available. Introduced in GitLab 18.11: Status: Experiment.
     */
    public NamespaceCgBuilder licensedFeatureAvailability(LicensedFeatureAvailabilityCgBuilder selection) {
        return $_field("licensedFeatureAvailability", selection);
    }

    /**
     * Check whether a licensed feature is available. Introduced in GitLab 18.11: Status: Experiment.
     */
    public NamespaceCgBuilder licensedFeatureAvailability(Consumer<LicensedFeatureAvailabilityCgBuilder> selection, Consumer<LicensedFeatureAvailabilityArgs> options) {
        return $_field("licensedFeatureAvailability", new LicensedFeatureAvailabilityCgBuilder(), selection, new LicensedFeatureAvailabilityArgs(), options);
    }

    /**
     * Check whether a licensed feature is available. Introduced in GitLab 18.11: Status: Experiment.
     */
    public NamespaceCgBuilder licensedFeatureAvailability(LicensedFeatureAvailabilityCgBuilder selection, Consumer<LicensedFeatureAvailabilityArgs> options) {
        return $_field("licensedFeatureAvailability", selection, new LicensedFeatureAvailabilityArgs(), options);
    }

    /**
     * Licensed features available on the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder licensedFeatures(Consumer<NamespaceAvailableFeaturesCgBuilder> selection) {
        return $_field("licensedFeatures", new NamespaceAvailableFeaturesCgBuilder(), selection);
    }

    /**
     * Licensed features available on the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder licensedFeatures(NamespaceAvailableFeaturesCgBuilder selection) {
        return $_field("licensedFeatures", selection);
    }

    /**
     * Licensed features available on the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder licensedFeatures(Consumer<NamespaceAvailableFeaturesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licensedFeatures", new NamespaceAvailableFeaturesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Licensed features available on the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder licensedFeatures(NamespaceAvailableFeaturesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("licensedFeatures", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Lifecycle templates available to the namespace. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NamespaceCgBuilder lifecycleTemplates(Consumer<WorkItemLifecycleCgBuilder> selection) {
        return $_field("lifecycleTemplates", new WorkItemLifecycleCgBuilder(), selection);
    }

    /**
     * Lifecycle templates available to the namespace. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NamespaceCgBuilder lifecycleTemplates(WorkItemLifecycleCgBuilder selection) {
        return $_field("lifecycleTemplates", selection);
    }

    /**
     * Lifecycle templates available to the namespace. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NamespaceCgBuilder lifecycleTemplates(Consumer<WorkItemLifecycleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lifecycleTemplates", new WorkItemLifecycleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Lifecycle templates available to the namespace. Introduced in GitLab 18.4: Status: Experiment.
     */
    public NamespaceCgBuilder lifecycleTemplates(WorkItemLifecycleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lifecycleTemplates", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Lifecycles of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder lifecycles(Consumer<WorkItemLifecycleConnectionCgBuilder> selection) {
        return $_field("lifecycles", new WorkItemLifecycleConnectionCgBuilder(), selection);
    }

    /**
     * Lifecycles of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder lifecycles(WorkItemLifecycleConnectionCgBuilder selection) {
        return $_field("lifecycles", selection);
    }

    /**
     * Lifecycles of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder lifecycles(Consumer<WorkItemLifecycleConnectionCgBuilder> selection, Consumer<LifecyclesArgs> options) {
        return $_field("lifecycles", new WorkItemLifecycleConnectionCgBuilder(), selection, new LifecyclesArgs(), options);
    }

    /**
     * Lifecycles of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder lifecycles(WorkItemLifecycleConnectionCgBuilder selection, Consumer<LifecyclesArgs> options) {
        return $_field("lifecycles", selection, new LifecyclesArgs(), options);
    }

    /**
     * Namespace relevant paths to create links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder linkPaths(Consumer<NamespacesLinkPathsCgBuilder> selection) {
        return $_field("linkPaths", new NamespacesLinkPathsCgBuilder(), selection);
    }

    /**
     * Namespace relevant paths to create links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder linkPaths(NamespacesLinkPathsCgBuilder selection) {
        return $_field("linkPaths", selection);
    }

    /**
     * Namespace relevant paths to create links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder linkPaths(Consumer<NamespacesLinkPathsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkPaths", new NamespacesLinkPathsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace relevant paths to create links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder linkPaths(NamespacesLinkPathsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkPaths", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace relevant paths to create markdown links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder markdownPaths(Consumer<MarkdownPathsCgBuilder> selection) {
        return $_field("markdownPaths", new MarkdownPathsCgBuilder(), selection);
    }

    /**
     * Namespace relevant paths to create markdown links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder markdownPaths(MarkdownPathsCgBuilder selection) {
        return $_field("markdownPaths", selection);
    }

    /**
     * Namespace relevant paths to create markdown links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder markdownPaths(Consumer<MarkdownPathsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("markdownPaths", new MarkdownPathsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace relevant paths to create markdown links on the UI. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder markdownPaths(MarkdownPathsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("markdownPaths", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if merge requests are enabled for the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceCgBuilder mergeRequestsEnabled() {
        return $_field("mergeRequestsEnabled");
    }

    /**
     * Indicates if merge requests are enabled for the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceCgBuilder mergeRequestsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata information for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceCgBuilder metadata(Consumer<NamespaceMetadataCgBuilder> selection) {
        return $_field("metadata", new NamespaceMetadataCgBuilder(), selection);
    }

    /**
     * Metadata information for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceCgBuilder metadata(NamespaceMetadataCgBuilder selection) {
        return $_field("metadata", selection);
    }

    /**
     * Metadata information for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceCgBuilder metadata(Consumer<NamespaceMetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new NamespaceMetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata information for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceCgBuilder metadata(NamespaceMetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the namespace.
     */
    public NamespaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the namespace.
     */
    public NamespaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace settings for the namespace.
     */
    public NamespaceCgBuilder namespaceSettings(Consumer<NamespaceSettingsCgBuilder> selection) {
        return $_field("namespaceSettings", new NamespaceSettingsCgBuilder(), selection);
    }

    /**
     * Namespace settings for the namespace.
     */
    public NamespaceCgBuilder namespaceSettings(NamespaceSettingsCgBuilder selection) {
        return $_field("namespaceSettings", selection);
    }

    /**
     * Namespace settings for the namespace.
     */
    public NamespaceCgBuilder namespaceSettings(Consumer<NamespaceSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceSettings", new NamespaceSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace settings for the namespace.
     */
    public NamespaceCgBuilder namespaceSettings(NamespaceSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package settings for the namespace.
     */
    public NamespaceCgBuilder packageSettings(Consumer<PackageSettingsCgBuilder> selection) {
        return $_field("packageSettings", new PackageSettingsCgBuilder(), selection);
    }

    /**
     * Package settings for the namespace.
     */
    public NamespaceCgBuilder packageSettings(PackageSettingsCgBuilder selection) {
        return $_field("packageSettings", selection);
    }

    /**
     * Package settings for the namespace.
     */
    public NamespaceCgBuilder packageSettings(Consumer<PackageSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageSettings", new PackageSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package settings for the namespace.
     */
    public NamespaceCgBuilder packageSettings(PackageSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of the namespaces's Pages Deployments.
     */
    public NamespaceCgBuilder pagesDeployments(Consumer<PagesDeploymentConnectionCgBuilder> selection) {
        return $_field("pagesDeployments", new PagesDeploymentConnectionCgBuilder(), selection);
    }

    /**
     * List of the namespaces's Pages Deployments.
     */
    public NamespaceCgBuilder pagesDeployments(PagesDeploymentConnectionCgBuilder selection) {
        return $_field("pagesDeployments", selection);
    }

    /**
     * List of the namespaces's Pages Deployments.
     */
    public NamespaceCgBuilder pagesDeployments(Consumer<PagesDeploymentConnectionCgBuilder> selection, Consumer<PagesDeploymentsArgs> options) {
        return $_field("pagesDeployments", new PagesDeploymentConnectionCgBuilder(), selection, new PagesDeploymentsArgs(), options);
    }

    /**
     * List of the namespaces's Pages Deployments.
     */
    public NamespaceCgBuilder pagesDeployments(PagesDeploymentConnectionCgBuilder selection, Consumer<PagesDeploymentsArgs> options) {
        return $_field("pagesDeployments", selection, new PagesDeploymentsArgs(), options);
    }

    /**
     * Path of the namespace.
     */
    public NamespaceCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the namespace.
     */
    public NamespaceCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline Execution Policies of the namespace.
     */
    public NamespaceCgBuilder pipelineExecutionPolicies(Consumer<PipelineExecutionPolicyConnectionCgBuilder> selection) {
        return $_field("pipelineExecutionPolicies", new PipelineExecutionPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline Execution Policies of the namespace.
     */
    public NamespaceCgBuilder pipelineExecutionPolicies(PipelineExecutionPolicyConnectionCgBuilder selection) {
        return $_field("pipelineExecutionPolicies", selection);
    }

    /**
     * Pipeline Execution Policies of the namespace.
     */
    public NamespaceCgBuilder pipelineExecutionPolicies(Consumer<PipelineExecutionPolicyConnectionCgBuilder> selection, Consumer<PipelineExecutionPoliciesArgs> options) {
        return $_field("pipelineExecutionPolicies", new PipelineExecutionPolicyConnectionCgBuilder(), selection, new PipelineExecutionPoliciesArgs(), options);
    }

    /**
     * Pipeline Execution Policies of the namespace.
     */
    public NamespaceCgBuilder pipelineExecutionPolicies(PipelineExecutionPolicyConnectionCgBuilder selection, Consumer<PipelineExecutionPoliciesArgs> options) {
        return $_field("pipelineExecutionPolicies", selection, new PipelineExecutionPoliciesArgs(), options);
    }

    /**
     * Pipeline Execution Schedule Policies of the namespace.
     */
    public NamespaceCgBuilder pipelineExecutionSchedulePolicies(Consumer<PipelineExecutionSchedulePolicyConnectionCgBuilder> selection) {
        return $_field("pipelineExecutionSchedulePolicies", new PipelineExecutionSchedulePolicyConnectionCgBuilder(), selection);
    }

    /**
     * Pipeline Execution Schedule Policies of the namespace.
     */
    public NamespaceCgBuilder pipelineExecutionSchedulePolicies(PipelineExecutionSchedulePolicyConnectionCgBuilder selection) {
        return $_field("pipelineExecutionSchedulePolicies", selection);
    }

    /**
     * Pipeline Execution Schedule Policies of the namespace.
     */
    public NamespaceCgBuilder pipelineExecutionSchedulePolicies(Consumer<PipelineExecutionSchedulePolicyConnectionCgBuilder> selection, Consumer<PipelineExecutionSchedulePoliciesArgs> options) {
        return $_field("pipelineExecutionSchedulePolicies", new PipelineExecutionSchedulePolicyConnectionCgBuilder(), selection, new PipelineExecutionSchedulePoliciesArgs(), options);
    }

    /**
     * Pipeline Execution Schedule Policies of the namespace.
     */
    public NamespaceCgBuilder pipelineExecutionSchedulePolicies(PipelineExecutionSchedulePolicyConnectionCgBuilder selection, Consumer<PipelineExecutionSchedulePoliciesArgs> options) {
        return $_field("pipelineExecutionSchedulePolicies", selection, new PipelineExecutionSchedulePoliciesArgs(), options);
    }

    /**
     * Subscription plan associated with the namespace. Introduced in GitLab 18.2: Status: Experiment.
     */
    public NamespaceCgBuilder plan(Consumer<NamespacePlanCgBuilder> selection) {
        return $_field("plan", new NamespacePlanCgBuilder(), selection);
    }

    /**
     * Subscription plan associated with the namespace. Introduced in GitLab 18.2: Status: Experiment.
     */
    public NamespaceCgBuilder plan(NamespacePlanCgBuilder selection) {
        return $_field("plan", selection);
    }

    /**
     * Subscription plan associated with the namespace. Introduced in GitLab 18.2: Status: Experiment.
     */
    public NamespaceCgBuilder plan(Consumer<NamespacePlanCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("plan", new NamespacePlanCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Subscription plan associated with the namespace. Introduced in GitLab 18.2: Status: Experiment.
     */
    public NamespaceCgBuilder plan(NamespacePlanCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("plan", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Projects within this namespace. Returns projects from the parent group if namespace is project.
     */
    public NamespaceCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects within this namespace. Returns projects from the parent group if namespace is project.
     */
    public NamespaceCgBuilder projects(ProjectConnectionCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Projects within this namespace. Returns projects from the parent group if namespace is project.
     */
    public NamespaceCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection, new ProjectsArgs(), options);
    }

    /**
     * Projects within this namespace. Returns projects from the parent group if namespace is project.
     */
    public NamespaceCgBuilder projects(ProjectConnectionCgBuilder selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", selection, new ProjectsArgs(), options);
    }

    /**
     * Cluster agents in the namespace with remote development capabilities Deprecated in GitLab 17.8: Use `workspacesClusterAgents`.
     *
     * @deprecated Use `workspacesClusterAgents`. Deprecated in GitLab 17.8.
     */
    @Deprecated
    public NamespaceCgBuilder remoteDevelopmentClusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection) {
        return $_field("remoteDevelopmentClusterAgents", new ClusterAgentConnectionCgBuilder(), selection);
    }

    /**
     * Cluster agents in the namespace with remote development capabilities Deprecated in GitLab 17.8: Use `workspacesClusterAgents`.
     *
     * @deprecated Use `workspacesClusterAgents`. Deprecated in GitLab 17.8.
     */
    @Deprecated
    public NamespaceCgBuilder remoteDevelopmentClusterAgents(ClusterAgentConnectionCgBuilder selection) {
        return $_field("remoteDevelopmentClusterAgents", selection);
    }

    /**
     * Cluster agents in the namespace with remote development capabilities Deprecated in GitLab 17.8: Use `workspacesClusterAgents`.
     *
     * @deprecated Use `workspacesClusterAgents`. Deprecated in GitLab 17.8.
     */
    @Deprecated
    public NamespaceCgBuilder remoteDevelopmentClusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection, Consumer<RemoteDevelopmentClusterAgentsArgs> options) {
        return $_field("remoteDevelopmentClusterAgents", new ClusterAgentConnectionCgBuilder(), selection, new RemoteDevelopmentClusterAgentsArgs(), options);
    }

    /**
     * Cluster agents in the namespace with remote development capabilities Deprecated in GitLab 17.8: Use `workspacesClusterAgents`.
     *
     * @deprecated Use `workspacesClusterAgents`. Deprecated in GitLab 17.8.
     */
    @Deprecated
    public NamespaceCgBuilder remoteDevelopmentClusterAgents(ClusterAgentConnectionCgBuilder selection, Consumer<RemoteDevelopmentClusterAgentsArgs> options) {
        return $_field("remoteDevelopmentClusterAgents", selection, new RemoteDevelopmentClusterAgentsArgs(), options);
    }

    /**
     * Number of projects in the root namespace where the repository size exceeds the limit. This only applies to namespaces under Project limit enforcement.
     */
    public NamespaceCgBuilder repositorySizeExcessProjectCount() {
        return $_field("repositorySizeExcessProjectCount");
    }

    /**
     * Number of projects in the root namespace where the repository size exceeds the limit. This only applies to namespaces under Project limit enforcement.
     */
    public NamespaceCgBuilder repositorySizeExcessProjectCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repositorySizeExcessProjectCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if users can request access to namespace.
     */
    public NamespaceCgBuilder requestAccessEnabled() {
        return $_field("requestAccessEnabled");
    }

    /**
     * Indicates if users can request access to namespace.
     */
    public NamespaceCgBuilder requestAccessEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestAccessEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Top-level namespace of the namespace.
     */
    public NamespaceCgBuilder rootNamespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("rootNamespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Top-level namespace of the namespace.
     */
    public NamespaceCgBuilder rootNamespace(NamespaceCgBuilder selection) {
        return $_field("rootNamespace", selection);
    }

    /**
     * Top-level namespace of the namespace.
     */
    public NamespaceCgBuilder rootNamespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootNamespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Top-level namespace of the namespace.
     */
    public NamespaceCgBuilder rootNamespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootNamespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated storage statistics of the namespace. Only available for root namespaces.
     */
    public NamespaceCgBuilder rootStorageStatistics(Consumer<RootStorageStatisticsCgBuilder> selection) {
        return $_field("rootStorageStatistics", new RootStorageStatisticsCgBuilder(), selection);
    }

    /**
     * Aggregated storage statistics of the namespace. Only available for root namespaces.
     */
    public NamespaceCgBuilder rootStorageStatistics(RootStorageStatisticsCgBuilder selection) {
        return $_field("rootStorageStatistics", selection);
    }

    /**
     * Aggregated storage statistics of the namespace. Only available for root namespaces.
     */
    public NamespaceCgBuilder rootStorageStatistics(Consumer<RootStorageStatisticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootStorageStatistics", new RootStorageStatisticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated storage statistics of the namespace. Only available for root namespaces.
     */
    public NamespaceCgBuilder rootStorageStatistics(RootStorageStatisticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootStorageStatistics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Saved views associated with the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public NamespaceCgBuilder savedViews(Consumer<WorkItemSavedViewTypeConnectionCgBuilder> selection) {
        return $_field("savedViews", new WorkItemSavedViewTypeConnectionCgBuilder(), selection);
    }

    /**
     * Saved views associated with the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public NamespaceCgBuilder savedViews(WorkItemSavedViewTypeConnectionCgBuilder selection) {
        return $_field("savedViews", selection);
    }

    /**
     * Saved views associated with the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public NamespaceCgBuilder savedViews(Consumer<WorkItemSavedViewTypeConnectionCgBuilder> selection, Consumer<SavedViewsArgs> options) {
        return $_field("savedViews", new WorkItemSavedViewTypeConnectionCgBuilder(), selection, new SavedViewsArgs(), options);
    }

    /**
     * Saved views associated with the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public NamespaceCgBuilder savedViews(WorkItemSavedViewTypeConnectionCgBuilder selection, Consumer<SavedViewsArgs> options) {
        return $_field("savedViews", selection, new SavedViewsArgs(), options);
    }

    /**
     * Scan Execution Policies of the namespace.
     */
    public NamespaceCgBuilder scanExecutionPolicies(Consumer<ScanExecutionPolicyConnectionCgBuilder> selection) {
        return $_field("scanExecutionPolicies", new ScanExecutionPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Scan Execution Policies of the namespace.
     */
    public NamespaceCgBuilder scanExecutionPolicies(ScanExecutionPolicyConnectionCgBuilder selection) {
        return $_field("scanExecutionPolicies", selection);
    }

    /**
     * Scan Execution Policies of the namespace.
     */
    public NamespaceCgBuilder scanExecutionPolicies(Consumer<ScanExecutionPolicyConnectionCgBuilder> selection, Consumer<ScanExecutionPoliciesArgs> options) {
        return $_field("scanExecutionPolicies", new ScanExecutionPolicyConnectionCgBuilder(), selection, new ScanExecutionPoliciesArgs(), options);
    }

    /**
     * Scan Execution Policies of the namespace.
     */
    public NamespaceCgBuilder scanExecutionPolicies(ScanExecutionPolicyConnectionCgBuilder selection, Consumer<ScanExecutionPoliciesArgs> options) {
        return $_field("scanExecutionPolicies", selection, new ScanExecutionPoliciesArgs(), options);
    }

    /**
     * Scan Result Policies of the project Deprecated in GitLab 16.9: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 16.9.
     */
    @Deprecated
    public NamespaceCgBuilder scanResultPolicies(Consumer<ScanResultPolicyConnectionCgBuilder> selection) {
        return $_field("scanResultPolicies", new ScanResultPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Scan Result Policies of the project Deprecated in GitLab 16.9: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 16.9.
     */
    @Deprecated
    public NamespaceCgBuilder scanResultPolicies(ScanResultPolicyConnectionCgBuilder selection) {
        return $_field("scanResultPolicies", selection);
    }

    /**
     * Scan Result Policies of the project Deprecated in GitLab 16.9: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 16.9.
     */
    @Deprecated
    public NamespaceCgBuilder scanResultPolicies(Consumer<ScanResultPolicyConnectionCgBuilder> selection, Consumer<ScanResultPoliciesArgs> options) {
        return $_field("scanResultPolicies", new ScanResultPolicyConnectionCgBuilder(), selection, new ScanResultPoliciesArgs(), options);
    }

    /**
     * Scan Result Policies of the project Deprecated in GitLab 16.9: Use `approvalPolicies`.
     *
     * @deprecated Use `approvalPolicies`. Deprecated in GitLab 16.9.
     */
    @Deprecated
    public NamespaceCgBuilder scanResultPolicies(ScanResultPolicyConnectionCgBuilder selection, Consumer<ScanResultPoliciesArgs> options) {
        return $_field("scanResultPolicies", selection, new ScanResultPoliciesArgs(), options);
    }

    /**
     * List of security policies configured for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder securityPolicies(Consumer<SecurityPolicyTypeConnectionCgBuilder> selection) {
        return $_field("securityPolicies", new SecurityPolicyTypeConnectionCgBuilder(), selection);
    }

    /**
     * List of security policies configured for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder securityPolicies(SecurityPolicyTypeConnectionCgBuilder selection) {
        return $_field("securityPolicies", selection);
    }

    /**
     * List of security policies configured for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder securityPolicies(Consumer<SecurityPolicyTypeConnectionCgBuilder> selection, Consumer<SecurityPoliciesArgs> options) {
        return $_field("securityPolicies", new SecurityPolicyTypeConnectionCgBuilder(), selection, new SecurityPoliciesArgs(), options);
    }

    /**
     * List of security policies configured for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder securityPolicies(SecurityPolicyTypeConnectionCgBuilder selection, Consumer<SecurityPoliciesArgs> options) {
        return $_field("securityPolicies", selection, new SecurityPoliciesArgs(), options);
    }

    /**
     * Security policy project assigned to the namespace.
     */
    public NamespaceCgBuilder securityPolicyProject(Consumer<ProjectCgBuilder> selection) {
        return $_field("securityPolicyProject", new ProjectCgBuilder(), selection);
    }

    /**
     * Security policy project assigned to the namespace.
     */
    public NamespaceCgBuilder securityPolicyProject(ProjectCgBuilder selection) {
        return $_field("securityPolicyProject", selection);
    }

    /**
     * Security policy project assigned to the namespace.
     */
    public NamespaceCgBuilder securityPolicyProject(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityPolicyProject", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security policy project assigned to the namespace.
     */
    public NamespaceCgBuilder securityPolicyProject(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityPolicyProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Shared runners availability for the namespace and its descendants.
     */
    public NamespaceCgBuilder sharedRunnersSetting() {
        return $_field("sharedRunnersSetting");
    }

    /**
     * Shared runners availability for the namespace and its descendants.
     */
    public NamespaceCgBuilder sharedRunnersSetting(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sharedRunnersSetting", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Data needed to render the sidebar for the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public NamespaceCgBuilder sidebar(Consumer<NamespaceSidebarCgBuilder> selection) {
        return $_field("sidebar", new NamespaceSidebarCgBuilder(), selection);
    }

    /**
     * Data needed to render the sidebar for the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public NamespaceCgBuilder sidebar(NamespaceSidebarCgBuilder selection) {
        return $_field("sidebar", selection);
    }

    /**
     * Data needed to render the sidebar for the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public NamespaceCgBuilder sidebar(Consumer<NamespaceSidebarCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sidebar", new NamespaceSidebarCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Data needed to render the sidebar for the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public NamespaceCgBuilder sidebar(NamespaceSidebarCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sidebar", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Statuses of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder statuses(Consumer<WorkItemStatusConnectionCgBuilder> selection) {
        return $_field("statuses", new WorkItemStatusConnectionCgBuilder(), selection);
    }

    /**
     * Statuses of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder statuses(WorkItemStatusConnectionCgBuilder selection) {
        return $_field("statuses", selection);
    }

    /**
     * Statuses of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder statuses(Consumer<WorkItemStatusConnectionCgBuilder> selection, Consumer<StatusesArgs> options) {
        return $_field("statuses", new WorkItemStatusConnectionCgBuilder(), selection, new StatusesArgs(), options);
    }

    /**
     * Statuses of work items available to the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder statuses(WorkItemStatusConnectionCgBuilder selection, Consumer<StatusesArgs> options) {
        return $_field("statuses", selection, new StatusesArgs(), options);
    }

    /**
     * The storage limit (in bytes) included with the root namespace plan. This limit only applies to namespaces under namespace limit enforcement.
     */
    public NamespaceCgBuilder storageSizeLimit() {
        return $_field("storageSizeLimit");
    }

    /**
     * The storage limit (in bytes) included with the root namespace plan. This limit only applies to namespaces under namespace limit enforcement.
     */
    public NamespaceCgBuilder storageSizeLimit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("storageSizeLimit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum number of subscribed saved views allowed on the namespace. Introduced in GitLab 18.8: Status: Experiment.
     */
    public NamespaceCgBuilder subscribedSavedViewLimit() {
        return $_field("subscribedSavedViewLimit");
    }

    /**
     * Maximum number of subscribed saved views allowed on the namespace. Introduced in GitLab 18.8: Status: Experiment.
     */
    public NamespaceCgBuilder subscribedSavedViewLimit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subscribedSavedViewLimit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find subscription history records. Introduced in GitLab 17.3: Status: Experiment.
     */
    public NamespaceCgBuilder subscriptionHistory(Consumer<GitlabSubscriptionHistoryConnectionCgBuilder> selection) {
        return $_field("subscriptionHistory", new GitlabSubscriptionHistoryConnectionCgBuilder(), selection);
    }

    /**
     * Find subscription history records. Introduced in GitLab 17.3: Status: Experiment.
     */
    public NamespaceCgBuilder subscriptionHistory(GitlabSubscriptionHistoryConnectionCgBuilder selection) {
        return $_field("subscriptionHistory", selection);
    }

    /**
     * Find subscription history records. Introduced in GitLab 17.3: Status: Experiment.
     */
    public NamespaceCgBuilder subscriptionHistory(Consumer<GitlabSubscriptionHistoryConnectionCgBuilder> selection, Consumer<SubscriptionHistoryArgs> options) {
        return $_field("subscriptionHistory", new GitlabSubscriptionHistoryConnectionCgBuilder(), selection, new SubscriptionHistoryArgs(), options);
    }

    /**
     * Find subscription history records. Introduced in GitLab 17.3: Status: Experiment.
     */
    public NamespaceCgBuilder subscriptionHistory(GitlabSubscriptionHistoryConnectionCgBuilder selection, Consumer<SubscriptionHistoryArgs> options) {
        return $_field("subscriptionHistory", selection, new SubscriptionHistoryArgs(), options);
    }

    /**
     * Targeted messages for the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public NamespaceCgBuilder targetedMessages(Consumer<TargetedMessageCgBuilder> selection) {
        return $_field("targetedMessages", new TargetedMessageCgBuilder(), selection);
    }

    /**
     * Targeted messages for the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public NamespaceCgBuilder targetedMessages(TargetedMessageCgBuilder selection) {
        return $_field("targetedMessages", selection);
    }

    /**
     * Targeted messages for the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public NamespaceCgBuilder targetedMessages(Consumer<TargetedMessageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetedMessages", new TargetedMessageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Targeted messages for the namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public NamespaceCgBuilder targetedMessages(TargetedMessageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetedMessages", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timelog categories for the namespace. Introduced in GitLab 15.3: Status: Experiment.
     */
    public NamespaceCgBuilder timelogCategories(Consumer<TimeTrackingTimelogCategoryConnectionCgBuilder> selection) {
        return $_field("timelogCategories", new TimeTrackingTimelogCategoryConnectionCgBuilder(), selection);
    }

    /**
     * Timelog categories for the namespace. Introduced in GitLab 15.3: Status: Experiment.
     */
    public NamespaceCgBuilder timelogCategories(TimeTrackingTimelogCategoryConnectionCgBuilder selection) {
        return $_field("timelogCategories", selection);
    }

    /**
     * Timelog categories for the namespace. Introduced in GitLab 15.3: Status: Experiment.
     */
    public NamespaceCgBuilder timelogCategories(Consumer<TimeTrackingTimelogCategoryConnectionCgBuilder> selection, Consumer<TimelogCategoriesArgs> options) {
        return $_field("timelogCategories", new TimeTrackingTimelogCategoryConnectionCgBuilder(), selection, new TimelogCategoriesArgs(), options);
    }

    /**
     * Timelog categories for the namespace. Introduced in GitLab 15.3: Status: Experiment.
     */
    public NamespaceCgBuilder timelogCategories(TimeTrackingTimelogCategoryConnectionCgBuilder selection, Consumer<TimelogCategoriesArgs> options) {
        return $_field("timelogCategories", selection, new TimelogCategoriesArgs(), options);
    }

    /**
     * Total repository size of all projects in the root namespace in bytes.
     */
    public NamespaceCgBuilder totalRepositorySize() {
        return $_field("totalRepositorySize");
    }

    /**
     * Total repository size of all projects in the root namespace in bytes.
     */
    public NamespaceCgBuilder totalRepositorySize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalRepositorySize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total excess repository size of all projects in the root namespace in bytes. This only applies to namespaces under Project limit enforcement.
     */
    public NamespaceCgBuilder totalRepositorySizeExcess() {
        return $_field("totalRepositorySizeExcess");
    }

    /**
     * Total excess repository size of all projects in the root namespace in bytes. This only applies to namespaces under Project limit enforcement.
     */
    public NamespaceCgBuilder totalRepositorySizeExcess(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalRepositorySizeExcess", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public NamespaceCgBuilder userPermissions(Consumer<NamespacePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new NamespacePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public NamespaceCgBuilder userPermissions(NamespacePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public NamespaceCgBuilder userPermissions(Consumer<NamespacePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new NamespacePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public NamespaceCgBuilder userPermissions(NamespacePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visibility of the namespace.
     */
    public NamespaceCgBuilder visibility() {
        return $_field("visibility");
    }

    /**
     * Visibility of the namespace.
     */
    public NamespaceCgBuilder visibility(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibility", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability Management Policies of the project. Introduced in GitLab 17.7: Status: Experiment.
     */
    public NamespaceCgBuilder vulnerabilityManagementPolicies(Consumer<VulnerabilityManagementPolicyConnectionCgBuilder> selection) {
        return $_field("vulnerabilityManagementPolicies", new VulnerabilityManagementPolicyConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerability Management Policies of the project. Introduced in GitLab 17.7: Status: Experiment.
     */
    public NamespaceCgBuilder vulnerabilityManagementPolicies(VulnerabilityManagementPolicyConnectionCgBuilder selection) {
        return $_field("vulnerabilityManagementPolicies", selection);
    }

    /**
     * Vulnerability Management Policies of the project. Introduced in GitLab 17.7: Status: Experiment.
     */
    public NamespaceCgBuilder vulnerabilityManagementPolicies(Consumer<VulnerabilityManagementPolicyConnectionCgBuilder> selection, Consumer<VulnerabilityManagementPoliciesArgs> options) {
        return $_field("vulnerabilityManagementPolicies", new VulnerabilityManagementPolicyConnectionCgBuilder(), selection, new VulnerabilityManagementPoliciesArgs(), options);
    }

    /**
     * Vulnerability Management Policies of the project. Introduced in GitLab 17.7: Status: Experiment.
     */
    public NamespaceCgBuilder vulnerabilityManagementPolicies(VulnerabilityManagementPolicyConnectionCgBuilder selection, Consumer<VulnerabilityManagementPoliciesArgs> options) {
        return $_field("vulnerabilityManagementPolicies", selection, new VulnerabilityManagementPoliciesArgs(), options);
    }

    /**
     * Path of the namespace relative to the instance root.
     */
    public NamespaceCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Path of the namespace relative to the instance root.
     */
    public NamespaceCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the namespace.
     */
    public NamespaceCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * URL of the namespace.
     */
    public NamespaceCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find a work item by IID directly associated with the namespace (project or group) Introduced in GitLab 16.10: Status: Experiment.
     */
    public NamespaceCgBuilder workItem(Consumer<WorkItemCgBuilder> selection) {
        return $_field("workItem", new WorkItemCgBuilder(), selection);
    }

    /**
     * Find a work item by IID directly associated with the namespace (project or group) Introduced in GitLab 16.10: Status: Experiment.
     */
    public NamespaceCgBuilder workItem(WorkItemCgBuilder selection) {
        return $_field("workItem", selection);
    }

    /**
     * Find a work item by IID directly associated with the namespace (project or group) Introduced in GitLab 16.10: Status: Experiment.
     */
    public NamespaceCgBuilder workItem(Consumer<WorkItemCgBuilder> selection, Consumer<WorkItemArgs> options) {
        return $_field("workItem", new WorkItemCgBuilder(), selection, new WorkItemArgs(), options);
    }

    /**
     * Find a work item by IID directly associated with the namespace (project or group) Introduced in GitLab 16.10: Status: Experiment.
     */
    public NamespaceCgBuilder workItem(WorkItemCgBuilder selection, Consumer<WorkItemArgs> options) {
        return $_field("workItem", selection, new WorkItemArgs(), options);
    }

    /**
     * Work item description templates available to the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public NamespaceCgBuilder workItemDescriptionTemplates(Consumer<WorkItemDescriptionTemplateConnectionCgBuilder> selection) {
        return $_field("workItemDescriptionTemplates", new WorkItemDescriptionTemplateConnectionCgBuilder(), selection);
    }

    /**
     * Work item description templates available to the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public NamespaceCgBuilder workItemDescriptionTemplates(WorkItemDescriptionTemplateConnectionCgBuilder selection) {
        return $_field("workItemDescriptionTemplates", selection);
    }

    /**
     * Work item description templates available to the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public NamespaceCgBuilder workItemDescriptionTemplates(Consumer<WorkItemDescriptionTemplateConnectionCgBuilder> selection, Consumer<WorkItemDescriptionTemplatesArgs> options) {
        return $_field("workItemDescriptionTemplates", new WorkItemDescriptionTemplateConnectionCgBuilder(), selection, new WorkItemDescriptionTemplatesArgs(), options);
    }

    /**
     * Work item description templates available to the namespace. Introduced in GitLab 17.6: Status: Experiment.
     */
    public NamespaceCgBuilder workItemDescriptionTemplates(WorkItemDescriptionTemplateConnectionCgBuilder selection, Consumer<WorkItemDescriptionTemplatesArgs> options) {
        return $_field("workItemDescriptionTemplates", selection, new WorkItemDescriptionTemplatesArgs(), options);
    }

    /**
     * Valid target work item types and a suggested default for moving work items of given source types into this namespace. Introduced in GitLab 19.1: Status: Experiment.
     */
    public NamespaceCgBuilder workItemMoveTargets(Consumer<WorkItemMoveTargetCgBuilder> selection) {
        return $_field("workItemMoveTargets", new WorkItemMoveTargetCgBuilder(), selection);
    }

    /**
     * Valid target work item types and a suggested default for moving work items of given source types into this namespace. Introduced in GitLab 19.1: Status: Experiment.
     */
    public NamespaceCgBuilder workItemMoveTargets(WorkItemMoveTargetCgBuilder selection) {
        return $_field("workItemMoveTargets", selection);
    }

    /**
     * Valid target work item types and a suggested default for moving work items of given source types into this namespace. Introduced in GitLab 19.1: Status: Experiment.
     */
    public NamespaceCgBuilder workItemMoveTargets(Consumer<WorkItemMoveTargetCgBuilder> selection, Consumer<WorkItemMoveTargetsArgs> options) {
        return $_field("workItemMoveTargets", new WorkItemMoveTargetCgBuilder(), selection, new WorkItemMoveTargetsArgs(), options);
    }

    /**
     * Valid target work item types and a suggested default for moving work items of given source types into this namespace. Introduced in GitLab 19.1: Status: Experiment.
     */
    public NamespaceCgBuilder workItemMoveTargets(WorkItemMoveTargetCgBuilder selection, Consumer<WorkItemMoveTargetsArgs> options) {
        return $_field("workItemMoveTargets", selection, new WorkItemMoveTargetsArgs(), options);
    }

    /**
     * Work item settings for the namespace. Introduced in GitLab 19.0: Status: Experiment.
     */
    public NamespaceCgBuilder workItemSettings(Consumer<WorkItemSettingsCgBuilder> selection) {
        return $_field("workItemSettings", new WorkItemSettingsCgBuilder(), selection);
    }

    /**
     * Work item settings for the namespace. Introduced in GitLab 19.0: Status: Experiment.
     */
    public NamespaceCgBuilder workItemSettings(WorkItemSettingsCgBuilder selection) {
        return $_field("workItemSettings", selection);
    }

    /**
     * Work item settings for the namespace. Introduced in GitLab 19.0: Status: Experiment.
     */
    public NamespaceCgBuilder workItemSettings(Consumer<WorkItemSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemSettings", new WorkItemSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item settings for the namespace. Introduced in GitLab 19.0: Status: Experiment.
     */
    public NamespaceCgBuilder workItemSettings(WorkItemSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Counts of work items by state for the namespace (project or group). Returns `null` for user namespaces. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceCgBuilder workItemStateCounts(Consumer<WorkItemStateCountsTypeCgBuilder> selection) {
        return $_field("workItemStateCounts", new WorkItemStateCountsTypeCgBuilder(), selection);
    }

    /**
     * Counts of work items by state for the namespace (project or group). Returns `null` for user namespaces. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceCgBuilder workItemStateCounts(WorkItemStateCountsTypeCgBuilder selection) {
        return $_field("workItemStateCounts", selection);
    }

    /**
     * Counts of work items by state for the namespace (project or group). Returns `null` for user namespaces. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceCgBuilder workItemStateCounts(Consumer<WorkItemStateCountsTypeCgBuilder> selection, Consumer<WorkItemStateCountsArgs> options) {
        return $_field("workItemStateCounts", new WorkItemStateCountsTypeCgBuilder(), selection, new WorkItemStateCountsArgs(), options);
    }

    /**
     * Counts of work items by state for the namespace (project or group). Returns `null` for user namespaces. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceCgBuilder workItemStateCounts(WorkItemStateCountsTypeCgBuilder selection, Consumer<WorkItemStateCountsArgs> options) {
        return $_field("workItemStateCounts", selection, new WorkItemStateCountsArgs(), options);
    }

    /**
     * Work item types available to the namespace. Introduced in GitLab 17.2: Status: Experiment.
     */
    public NamespaceCgBuilder workItemTypes(Consumer<WorkItemTypeConnectionCgBuilder> selection) {
        return $_field("workItemTypes", new WorkItemTypeConnectionCgBuilder(), selection);
    }

    /**
     * Work item types available to the namespace. Introduced in GitLab 17.2: Status: Experiment.
     */
    public NamespaceCgBuilder workItemTypes(WorkItemTypeConnectionCgBuilder selection) {
        return $_field("workItemTypes", selection);
    }

    /**
     * Work item types available to the namespace. Introduced in GitLab 17.2: Status: Experiment.
     */
    public NamespaceCgBuilder workItemTypes(Consumer<WorkItemTypeConnectionCgBuilder> selection, Consumer<WorkItemTypesArgs> options) {
        return $_field("workItemTypes", new WorkItemTypeConnectionCgBuilder(), selection, new WorkItemTypesArgs(), options);
    }

    /**
     * Work item types available to the namespace. Introduced in GitLab 17.2: Status: Experiment.
     */
    public NamespaceCgBuilder workItemTypes(WorkItemTypeConnectionCgBuilder selection, Consumer<WorkItemTypesArgs> options) {
        return $_field("workItemTypes", selection, new WorkItemTypesArgs(), options);
    }

    /**
     * Work items that belong to the namespace (project or group). Returns `null` for user namespaces. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder workItems(Consumer<WorkItemConnectionCgBuilder> selection) {
        return $_field("workItems", new WorkItemConnectionCgBuilder(), selection);
    }

    /**
     * Work items that belong to the namespace (project or group). Returns `null` for user namespaces. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder workItems(WorkItemConnectionCgBuilder selection) {
        return $_field("workItems", selection);
    }

    /**
     * Work items that belong to the namespace (project or group). Returns `null` for user namespaces. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder workItems(Consumer<WorkItemConnectionCgBuilder> selection, Consumer<WorkItemsArgs> options) {
        return $_field("workItems", new WorkItemConnectionCgBuilder(), selection, new WorkItemsArgs(), options);
    }

    /**
     * Work items that belong to the namespace (project or group). Returns `null` for user namespaces. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceCgBuilder workItems(WorkItemConnectionCgBuilder selection, Consumer<WorkItemsArgs> options) {
        return $_field("workItems", selection, new WorkItemsArgs(), options);
    }

    /**
     * List of available widgets for the given work items. Introduced in GitLab 18.2: Status: Experiment.
     */
    public NamespaceCgBuilder workItemsWidgets() {
        return $_field("workItemsWidgets");
    }

    /**
     * List of available widgets for the given work items. Introduced in GitLab 18.2: Status: Experiment.
     */
    public NamespaceCgBuilder workItemsWidgets(Consumer<WorkItemsWidgetsArgs> options) {
        return $_field("workItemsWidgets", new WorkItemsWidgetsArgs(), options);
    }

    /**
     * Cluster agents in the namespace with workspaces capabilities Introduced in GitLab 17.8: Status: Experiment.
     */
    public NamespaceCgBuilder workspacesClusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection) {
        return $_field("workspacesClusterAgents", new ClusterAgentConnectionCgBuilder(), selection);
    }

    /**
     * Cluster agents in the namespace with workspaces capabilities Introduced in GitLab 17.8: Status: Experiment.
     */
    public NamespaceCgBuilder workspacesClusterAgents(ClusterAgentConnectionCgBuilder selection) {
        return $_field("workspacesClusterAgents", selection);
    }

    /**
     * Cluster agents in the namespace with workspaces capabilities Introduced in GitLab 17.8: Status: Experiment.
     */
    public NamespaceCgBuilder workspacesClusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection, Consumer<WorkspacesClusterAgentsArgs> options) {
        return $_field("workspacesClusterAgents", new ClusterAgentConnectionCgBuilder(), selection, new WorkspacesClusterAgentsArgs(), options);
    }

    /**
     * Cluster agents in the namespace with workspaces capabilities Introduced in GitLab 17.8: Status: Experiment.
     */
    public NamespaceCgBuilder workspacesClusterAgents(ClusterAgentConnectionCgBuilder selection, Consumer<WorkspacesClusterAgentsArgs> options) {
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

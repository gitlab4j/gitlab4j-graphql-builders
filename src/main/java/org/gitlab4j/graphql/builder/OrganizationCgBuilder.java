package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class OrganizationCgBuilder extends CgTypeBuilder<OrganizationCgBuilder> {

    public OrganizationCgBuilder() {
        super("Organization");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrganizationCgBuilder $_addAllFields() {
        $_field("visibility");
        return this;
    }

    /**
     * Analytics aggregation endpoints scoped to groups and projects of the organization. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder analytics(Consumer<AnalyticsCgBuilder> selection) {
        return $_field("analytics", new AnalyticsCgBuilder(), selection);
    }

    /**
     * Analytics aggregation endpoints scoped to groups and projects of the organization. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder analytics(AnalyticsCgBuilder selection) {
        return $_field("analytics", selection);
    }

    /**
     * Analytics aggregation endpoints scoped to groups and projects of the organization. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder analytics(Consumer<AnalyticsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analytics", new AnalyticsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Analytics aggregation endpoints scoped to groups and projects of the organization. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder analytics(AnalyticsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("analytics", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Artifact Registry the organization is activated for. Returns `null` when the organization has no registry, or when the `artifact_registry_ui` feature flag is disabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrganizationCgBuilder artifactRegistry(Consumer<ArtifactRegistryCgBuilder> selection) {
        return $_field("artifactRegistry", new ArtifactRegistryCgBuilder(), selection);
    }

    /**
     * Artifact Registry the organization is activated for. Returns `null` when the organization has no registry, or when the `artifact_registry_ui` feature flag is disabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrganizationCgBuilder artifactRegistry(ArtifactRegistryCgBuilder selection) {
        return $_field("artifactRegistry", selection);
    }

    /**
     * Artifact Registry the organization is activated for. Returns `null` when the organization has no registry, or when the `artifact_registry_ui` feature flag is disabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrganizationCgBuilder artifactRegistry(Consumer<ArtifactRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactRegistry", new ArtifactRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Artifact Registry the organization is activated for. Returns `null` when the organization has no registry, or when the `artifact_registry_ui` feature flag is disabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrganizationCgBuilder artifactRegistry(ArtifactRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactRegistry", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Artifact Registry repositories in the organization. Returns `null` when the `artifact_registry_ui` feature flag is disabled. Raises a resource-not-available error when the organization is not activated for Artifact Registry, where `artifactRegistry` returns `null` instead. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder artifactRegistryRepositories(Consumer<ArtifactRegistryRepositoryConnectionCgBuilder> selection) {
        return $_field("artifactRegistryRepositories", new ArtifactRegistryRepositoryConnectionCgBuilder(), selection);
    }

    /**
     * Artifact Registry repositories in the organization. Returns `null` when the `artifact_registry_ui` feature flag is disabled. Raises a resource-not-available error when the organization is not activated for Artifact Registry, where `artifactRegistry` returns `null` instead. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder artifactRegistryRepositories(ArtifactRegistryRepositoryConnectionCgBuilder selection) {
        return $_field("artifactRegistryRepositories", selection);
    }

    /**
     * Artifact Registry repositories in the organization. Returns `null` when the `artifact_registry_ui` feature flag is disabled. Raises a resource-not-available error when the organization is not activated for Artifact Registry, where `artifactRegistry` returns `null` instead. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder artifactRegistryRepositories(Consumer<ArtifactRegistryRepositoryConnectionCgBuilder> selection, Consumer<ArtifactRegistryRepositoriesArgs> options) {
        return $_field("artifactRegistryRepositories", new ArtifactRegistryRepositoryConnectionCgBuilder(), selection, new ArtifactRegistryRepositoriesArgs(), options);
    }

    /**
     * Artifact Registry repositories in the organization. Returns `null` when the `artifact_registry_ui` feature flag is disabled. Raises a resource-not-available error when the organization is not activated for Artifact Registry, where `artifactRegistry` returns `null` instead. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder artifactRegistryRepositories(ArtifactRegistryRepositoryConnectionCgBuilder selection, Consumer<ArtifactRegistryRepositoriesArgs> options) {
        return $_field("artifactRegistryRepositories", selection, new ArtifactRegistryRepositoriesArgs(), options);
    }

    /**
     * Single Artifact Registry repository in the organization, by name. Returns `null` when not found or when the `artifact_registry_ui` feature flag is disabled. Raises a resource-not-available error when the organization is not activated for Artifact Registry, where `artifactRegistry` returns `null` instead. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder artifactRegistryRepository(Consumer<ArtifactRegistryRepositoryDetailsCgBuilder> selection) {
        return $_field("artifactRegistryRepository", new ArtifactRegistryRepositoryDetailsCgBuilder(), selection);
    }

    /**
     * Single Artifact Registry repository in the organization, by name. Returns `null` when not found or when the `artifact_registry_ui` feature flag is disabled. Raises a resource-not-available error when the organization is not activated for Artifact Registry, where `artifactRegistry` returns `null` instead. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder artifactRegistryRepository(ArtifactRegistryRepositoryDetailsCgBuilder selection) {
        return $_field("artifactRegistryRepository", selection);
    }

    /**
     * Single Artifact Registry repository in the organization, by name. Returns `null` when not found or when the `artifact_registry_ui` feature flag is disabled. Raises a resource-not-available error when the organization is not activated for Artifact Registry, where `artifactRegistry` returns `null` instead. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder artifactRegistryRepository(Consumer<ArtifactRegistryRepositoryDetailsCgBuilder> selection, Consumer<ArtifactRegistryRepositoryArgs> options) {
        return $_field("artifactRegistryRepository", new ArtifactRegistryRepositoryDetailsCgBuilder(), selection, new ArtifactRegistryRepositoryArgs(), options);
    }

    /**
     * Single Artifact Registry repository in the organization, by name. Returns `null` when not found or when the `artifact_registry_ui` feature flag is disabled. Raises a resource-not-available error when the organization is not activated for Artifact Registry, where `artifactRegistry` returns `null` instead. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder artifactRegistryRepository(ArtifactRegistryRepositoryDetailsCgBuilder selection, Consumer<ArtifactRegistryRepositoryArgs> options) {
        return $_field("artifactRegistryRepository", selection, new ArtifactRegistryRepositoryArgs(), options);
    }

    /**
     * Avatar URL of the organization. Introduced in GitLab 16.7: Status: Experiment.
     */
    public OrganizationCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * Avatar URL of the organization. Introduced in GitLab 16.7: Status: Experiment.
     */
    public OrganizationCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Continuous deployment application in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdApplication(Consumer<CdApplicationCgBuilder> selection) {
        return $_field("cdApplication", new CdApplicationCgBuilder(), selection);
    }

    /**
     * Continuous deployment application in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdApplication(CdApplicationCgBuilder selection) {
        return $_field("cdApplication", selection);
    }

    /**
     * Continuous deployment application in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdApplication(Consumer<CdApplicationCgBuilder> selection, Consumer<CdApplicationArgs> options) {
        return $_field("cdApplication", new CdApplicationCgBuilder(), selection, new CdApplicationArgs(), options);
    }

    /**
     * Continuous deployment application in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdApplication(CdApplicationCgBuilder selection, Consumer<CdApplicationArgs> options) {
        return $_field("cdApplication", selection, new CdApplicationArgs(), options);
    }

    /**
     * Continuous deployment applications in the organization. Introduced in GitLab 19.1: Status: Experiment.
     */
    public OrganizationCgBuilder cdApplications(Consumer<CdApplicationConnectionCgBuilder> selection) {
        return $_field("cdApplications", new CdApplicationConnectionCgBuilder(), selection);
    }

    /**
     * Continuous deployment applications in the organization. Introduced in GitLab 19.1: Status: Experiment.
     */
    public OrganizationCgBuilder cdApplications(CdApplicationConnectionCgBuilder selection) {
        return $_field("cdApplications", selection);
    }

    /**
     * Continuous deployment applications in the organization. Introduced in GitLab 19.1: Status: Experiment.
     */
    public OrganizationCgBuilder cdApplications(Consumer<CdApplicationConnectionCgBuilder> selection, Consumer<CdApplicationsArgs> options) {
        return $_field("cdApplications", new CdApplicationConnectionCgBuilder(), selection, new CdApplicationsArgs(), options);
    }

    /**
     * Continuous deployment applications in the organization. Introduced in GitLab 19.1: Status: Experiment.
     */
    public OrganizationCgBuilder cdApplications(CdApplicationConnectionCgBuilder selection, Consumer<CdApplicationsArgs> options) {
        return $_field("cdApplications", selection, new CdApplicationsArgs(), options);
    }

    /**
     * GitLab agents for Kubernetes available in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdAvailableAgents(Consumer<ClusterAgentConnectionCgBuilder> selection) {
        return $_field("cdAvailableAgents", new ClusterAgentConnectionCgBuilder(), selection);
    }

    /**
     * GitLab agents for Kubernetes available in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdAvailableAgents(ClusterAgentConnectionCgBuilder selection) {
        return $_field("cdAvailableAgents", selection);
    }

    /**
     * GitLab agents for Kubernetes available in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdAvailableAgents(Consumer<ClusterAgentConnectionCgBuilder> selection, Consumer<CdAvailableAgentsArgs> options) {
        return $_field("cdAvailableAgents", new ClusterAgentConnectionCgBuilder(), selection, new CdAvailableAgentsArgs(), options);
    }

    /**
     * GitLab agents for Kubernetes available in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdAvailableAgents(ClusterAgentConnectionCgBuilder selection, Consumer<CdAvailableAgentsArgs> options) {
        return $_field("cdAvailableAgents", selection, new CdAvailableAgentsArgs(), options);
    }

    /**
     * Reference of continuous deployment deploy drivers available in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdAvailableDeployDrivers() {
        return $_field("cdAvailableDeployDrivers");
    }

    /**
     * Reference of continuous deployment deploy drivers available in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdAvailableDeployDrivers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cdAvailableDeployDrivers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Continuous deployment environment in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdEnvironment(Consumer<CdEnvironmentCgBuilder> selection) {
        return $_field("cdEnvironment", new CdEnvironmentCgBuilder(), selection);
    }

    /**
     * Continuous deployment environment in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdEnvironment(CdEnvironmentCgBuilder selection) {
        return $_field("cdEnvironment", selection);
    }

    /**
     * Continuous deployment environment in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdEnvironment(Consumer<CdEnvironmentCgBuilder> selection, Consumer<CdEnvironmentArgs> options) {
        return $_field("cdEnvironment", new CdEnvironmentCgBuilder(), selection, new CdEnvironmentArgs(), options);
    }

    /**
     * Continuous deployment environment in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdEnvironment(CdEnvironmentCgBuilder selection, Consumer<CdEnvironmentArgs> options) {
        return $_field("cdEnvironment", selection, new CdEnvironmentArgs(), options);
    }

    /**
     * Continuous deployment environment tiers available in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdEnvironmentTiers() {
        return $_field("cdEnvironmentTiers");
    }

    /**
     * Continuous deployment environment tiers available in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdEnvironmentTiers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cdEnvironmentTiers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Continuous deployment environments in the organization. Introduced in GitLab 19.1: Status: Experiment.
     */
    public OrganizationCgBuilder cdEnvironments(Consumer<CdEnvironmentConnectionCgBuilder> selection) {
        return $_field("cdEnvironments", new CdEnvironmentConnectionCgBuilder(), selection);
    }

    /**
     * Continuous deployment environments in the organization. Introduced in GitLab 19.1: Status: Experiment.
     */
    public OrganizationCgBuilder cdEnvironments(CdEnvironmentConnectionCgBuilder selection) {
        return $_field("cdEnvironments", selection);
    }

    /**
     * Continuous deployment environments in the organization. Introduced in GitLab 19.1: Status: Experiment.
     */
    public OrganizationCgBuilder cdEnvironments(Consumer<CdEnvironmentConnectionCgBuilder> selection, Consumer<CdEnvironmentsArgs> options) {
        return $_field("cdEnvironments", new CdEnvironmentConnectionCgBuilder(), selection, new CdEnvironmentsArgs(), options);
    }

    /**
     * Continuous deployment environments in the organization. Introduced in GitLab 19.1: Status: Experiment.
     */
    public OrganizationCgBuilder cdEnvironments(CdEnvironmentConnectionCgBuilder selection, Consumer<CdEnvironmentsArgs> options) {
        return $_field("cdEnvironments", selection, new CdEnvironmentsArgs(), options);
    }

    /**
     * Continuous deployment rollout in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdRollout(Consumer<CdRolloutCgBuilder> selection) {
        return $_field("cdRollout", new CdRolloutCgBuilder(), selection);
    }

    /**
     * Continuous deployment rollout in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdRollout(CdRolloutCgBuilder selection) {
        return $_field("cdRollout", selection);
    }

    /**
     * Continuous deployment rollout in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdRollout(Consumer<CdRolloutCgBuilder> selection, Consumer<CdRolloutArgs> options) {
        return $_field("cdRollout", new CdRolloutCgBuilder(), selection, new CdRolloutArgs(), options);
    }

    /**
     * Continuous deployment rollout in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdRollout(CdRolloutCgBuilder selection, Consumer<CdRolloutArgs> options) {
        return $_field("cdRollout", selection, new CdRolloutArgs(), options);
    }

    /**
     * Continuous deployment service in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdService(Consumer<CdServiceCgBuilder> selection) {
        return $_field("cdService", new CdServiceCgBuilder(), selection);
    }

    /**
     * Continuous deployment service in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdService(CdServiceCgBuilder selection) {
        return $_field("cdService", selection);
    }

    /**
     * Continuous deployment service in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdService(Consumer<CdServiceCgBuilder> selection, Consumer<CdServiceArgs> options) {
        return $_field("cdService", new CdServiceCgBuilder(), selection, new CdServiceArgs(), options);
    }

    /**
     * Continuous deployment service in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdService(CdServiceCgBuilder selection, Consumer<CdServiceArgs> options) {
        return $_field("cdService", selection, new CdServiceArgs(), options);
    }

    /**
     * Continuous deployment version set in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdVersionSet(Consumer<CdVersionSetCgBuilder> selection) {
        return $_field("cdVersionSet", new CdVersionSetCgBuilder(), selection);
    }

    /**
     * Continuous deployment version set in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdVersionSet(CdVersionSetCgBuilder selection) {
        return $_field("cdVersionSet", selection);
    }

    /**
     * Continuous deployment version set in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdVersionSet(Consumer<CdVersionSetCgBuilder> selection, Consumer<CdVersionSetArgs> options) {
        return $_field("cdVersionSet", new CdVersionSetCgBuilder(), selection, new CdVersionSetArgs(), options);
    }

    /**
     * Continuous deployment version set in the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder cdVersionSet(CdVersionSetCgBuilder selection, Consumer<CdVersionSetArgs> options) {
        return $_field("cdVersionSet", selection, new CdVersionSetArgs(), options);
    }

    /**
     * Description of the organization. Introduced in GitLab 16.7: Status: Experiment.
     */
    public OrganizationCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the organization. Introduced in GitLab 16.7: Status: Experiment.
     */
    public OrganizationCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description` Introduced in GitLab 16.7: Status: Experiment.
     */
    public OrganizationCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description` Introduced in GitLab 16.7: Status: Experiment.
     */
    public OrganizationCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Groups within this organization that the user has access to. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder groups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("groups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * Groups within this organization that the user has access to. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder groups(GroupConnectionCgBuilder selection) {
        return $_field("groups", selection);
    }

    /**
     * Groups within this organization that the user has access to. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder groups(Consumer<GroupConnectionCgBuilder> selection, Consumer<GroupsArgs> options) {
        return $_field("groups", new GroupConnectionCgBuilder(), selection, new GroupsArgs(), options);
    }

    /**
     * Groups within this organization that the user has access to. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder groups(GroupConnectionCgBuilder selection, Consumer<GroupsArgs> options) {
        return $_field("groups", selection, new GroupsArgs(), options);
    }

    /**
     * ID of the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Users with access to the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder organizationUsers(Consumer<OrganizationUserConnectionCgBuilder> selection) {
        return $_field("organizationUsers", new OrganizationUserConnectionCgBuilder(), selection);
    }

    /**
     * Users with access to the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder organizationUsers(OrganizationUserConnectionCgBuilder selection) {
        return $_field("organizationUsers", selection);
    }

    /**
     * Users with access to the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder organizationUsers(Consumer<OrganizationUserConnectionCgBuilder> selection, Consumer<OrganizationUsersArgs> options) {
        return $_field("organizationUsers", new OrganizationUserConnectionCgBuilder(), selection, new OrganizationUsersArgs(), options);
    }

    /**
     * Users with access to the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder organizationUsers(OrganizationUserConnectionCgBuilder selection, Consumer<OrganizationUsersArgs> options) {
        return $_field("organizationUsers", selection, new OrganizationUsersArgs(), options);
    }

    /**
     * Path of the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public OrganizationCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Policy store catalogs. Returns `null` when the policy store experiment is not active for the organization. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrganizationCgBuilder policyStore(Consumer<PolicyStoreCgBuilder> selection) {
        return $_field("policyStore", new PolicyStoreCgBuilder(), selection);
    }

    /**
     * Policy store catalogs. Returns `null` when the policy store experiment is not active for the organization. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrganizationCgBuilder policyStore(PolicyStoreCgBuilder selection) {
        return $_field("policyStore", selection);
    }

    /**
     * Policy store catalogs. Returns `null` when the policy store experiment is not active for the organization. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrganizationCgBuilder policyStore(Consumer<PolicyStoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyStore", new PolicyStoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Policy store catalogs. Returns `null` when the policy store experiment is not active for the organization. Introduced in GitLab 19.4: Status: Experiment.
     */
    public OrganizationCgBuilder policyStore(PolicyStoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyStore", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Projects within this organization that the user has access to. Introduced in GitLab 16.8: Status: Experiment.
     */
    public OrganizationCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects within this organization that the user has access to. Introduced in GitLab 16.8: Status: Experiment.
     */
    public OrganizationCgBuilder projects(ProjectConnectionCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Projects within this organization that the user has access to. Introduced in GitLab 16.8: Status: Experiment.
     */
    public OrganizationCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection, new ProjectsArgs(), options);
    }

    /**
     * Projects within this organization that the user has access to. Introduced in GitLab 16.8: Status: Experiment.
     */
    public OrganizationCgBuilder projects(ProjectConnectionCgBuilder selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", selection, new ProjectsArgs(), options);
    }

    /**
     * Root path in the context of the organization. Introduced in GitLab 18.5: Status: Experiment.
     */
    public OrganizationCgBuilder rootPath() {
        return $_field("rootPath");
    }

    /**
     * Root path in the context of the organization. Introduced in GitLab 18.5: Status: Experiment.
     */
    public OrganizationCgBuilder rootPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security metrics aggregated across the organization. Available only when the `organization_security_dashboard` feature flag is enabled. This feature is currently under development and not yet available for general use. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder securityMetrics(Consumer<SecurityMetricsCgBuilder> selection) {
        return $_field("securityMetrics", new SecurityMetricsCgBuilder(), selection);
    }

    /**
     * Security metrics aggregated across the organization. Available only when the `organization_security_dashboard` feature flag is enabled. This feature is currently under development and not yet available for general use. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder securityMetrics(SecurityMetricsCgBuilder selection) {
        return $_field("securityMetrics", selection);
    }

    /**
     * Security metrics aggregated across the organization. Available only when the `organization_security_dashboard` feature flag is enabled. This feature is currently under development and not yet available for general use. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder securityMetrics(Consumer<SecurityMetricsCgBuilder> selection, Consumer<SecurityMetricsArgs> options) {
        return $_field("securityMetrics", new SecurityMetricsCgBuilder(), selection, new SecurityMetricsArgs(), options);
    }

    /**
     * Security metrics aggregated across the organization. Available only when the `organization_security_dashboard` feature flag is enabled. This feature is currently under development and not yet available for general use. Introduced in GitLab 19.3: Status: Experiment.
     */
    public OrganizationCgBuilder securityMetrics(SecurityMetricsCgBuilder selection, Consumer<SecurityMetricsArgs> options) {
        return $_field("securityMetrics", selection, new SecurityMetricsArgs(), options);
    }

    /**
     * Timestamp when the organization was soft-deleted.Visible to admins and organization owners only. Introduced in GitLab 19.1: Status: Experiment.
     */
    public OrganizationCgBuilder softDeletedAt() {
        return $_field("softDeletedAt");
    }

    /**
     * Timestamp when the organization was soft-deleted.Visible to admins and organization owners only. Introduced in GitLab 19.1: Status: Experiment.
     */
    public OrganizationCgBuilder softDeletedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("softDeletedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the organization. Introduced in GitLab 19.0: Status: Experiment.
     */
    public OrganizationCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the organization. Introduced in GitLab 19.0: Status: Experiment.
     */
    public OrganizationCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Globally unique identifier (UUID) of the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder uuid() {
        return $_field("uuid");
    }

    /**
     * Globally unique identifier (UUID) of the organization. Introduced in GitLab 19.2: Status: Experiment.
     */
    public OrganizationCgBuilder uuid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uuid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visibility of the organization.
     */
    public OrganizationCgBuilder visibility() {
        return $_field("visibility");
    }

    /**
     * Visibility of the organization.
     */
    public OrganizationCgBuilder visibility(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibility", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the organization. Introduced in GitLab 19.0: Status: Experiment.
     */
    public OrganizationCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the organization. Introduced in GitLab 19.0: Status: Experiment.
     */
    public OrganizationCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the organization. Introduced in GitLab 16.6: Status: Experiment.
     */
    public OrganizationCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the organization. Introduced in GitLab 16.6: Status: Experiment.
     */
    public OrganizationCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item settings for the organization. Introduced in GitLab 19.0: Status: Experiment.
     */
    public OrganizationCgBuilder workItemSettings(Consumer<WorkItemSettingsCgBuilder> selection) {
        return $_field("workItemSettings", new WorkItemSettingsCgBuilder(), selection);
    }

    /**
     * Work item settings for the organization. Introduced in GitLab 19.0: Status: Experiment.
     */
    public OrganizationCgBuilder workItemSettings(WorkItemSettingsCgBuilder selection) {
        return $_field("workItemSettings", selection);
    }

    /**
     * Work item settings for the organization. Introduced in GitLab 19.0: Status: Experiment.
     */
    public OrganizationCgBuilder workItemSettings(Consumer<WorkItemSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemSettings", new WorkItemSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item settings for the organization. Introduced in GitLab 19.0: Status: Experiment.
     */
    public OrganizationCgBuilder workItemSettings(WorkItemSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item types available to the organization. Introduced in GitLab 18.10: Status: Experiment.
     */
    public OrganizationCgBuilder workItemTypes(Consumer<WorkItemTypeConnectionCgBuilder> selection) {
        return $_field("workItemTypes", new WorkItemTypeConnectionCgBuilder(), selection);
    }

    /**
     * Work item types available to the organization. Introduced in GitLab 18.10: Status: Experiment.
     */
    public OrganizationCgBuilder workItemTypes(WorkItemTypeConnectionCgBuilder selection) {
        return $_field("workItemTypes", selection);
    }

    /**
     * Work item types available to the organization. Introduced in GitLab 18.10: Status: Experiment.
     */
    public OrganizationCgBuilder workItemTypes(Consumer<WorkItemTypeConnectionCgBuilder> selection, Consumer<WorkItemTypesArgs> options) {
        return $_field("workItemTypes", new WorkItemTypeConnectionCgBuilder(), selection, new WorkItemTypesArgs(), options);
    }

    /**
     * Work item types available to the organization. Introduced in GitLab 18.10: Status: Experiment.
     */
    public OrganizationCgBuilder workItemTypes(WorkItemTypeConnectionCgBuilder selection, Consumer<WorkItemTypesArgs> options) {
        return $_field("workItemTypes", selection, new WorkItemTypesArgs(), options);
    }

    /**
     * Cluster agents in the organization with workspaces capabilities Introduced in GitLab 17.10: Status: Experiment.
     */
    public OrganizationCgBuilder workspacesClusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection) {
        return $_field("workspacesClusterAgents", new ClusterAgentConnectionCgBuilder(), selection);
    }

    /**
     * Cluster agents in the organization with workspaces capabilities Introduced in GitLab 17.10: Status: Experiment.
     */
    public OrganizationCgBuilder workspacesClusterAgents(ClusterAgentConnectionCgBuilder selection) {
        return $_field("workspacesClusterAgents", selection);
    }

    /**
     * Cluster agents in the organization with workspaces capabilities Introduced in GitLab 17.10: Status: Experiment.
     */
    public OrganizationCgBuilder workspacesClusterAgents(Consumer<ClusterAgentConnectionCgBuilder> selection, Consumer<WorkspacesClusterAgentsArgs> options) {
        return $_field("workspacesClusterAgents", new ClusterAgentConnectionCgBuilder(), selection, new WorkspacesClusterAgentsArgs(), options);
    }

    /**
     * Cluster agents in the organization with workspaces capabilities Introduced in GitLab 17.10: Status: Experiment.
     */
    public OrganizationCgBuilder workspacesClusterAgents(ClusterAgentConnectionCgBuilder selection, Consumer<WorkspacesClusterAgentsArgs> options) {
        return $_field("workspacesClusterAgents", selection, new WorkspacesClusterAgentsArgs(), options);
    }

    /**
     * Arguments of <code>artifactRegistryRepositories</code>. The required ones are always parameters of the method.
     */
    public static class ArtifactRegistryRepositoriesArgs extends CgFieldBuilder<ArtifactRegistryRepositoriesArgs> {

        public ArtifactRegistryRepositoriesArgs $_addAllArgs() {
            $_arg("format");
            $_arg("formats");
            $_arg("kind");
            $_arg("kinds");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Return only repositories holding the given package format. Introduced in GitLab 19.3: Status: Experiment.
         */
        public ArtifactRegistryRepositoriesArgs format() {
            return $_arg("format");
        }

        /**
         * Return only repositories holding the given package format. Introduced in GitLab 19.3: Status: Experiment.
         */
        public ArtifactRegistryRepositoriesArgs format(Consumer<CgArgBuilder> options) {
            return $_arg("format", options);
        }

        /**
         * Return only repositories holding one of the given package formats. Introduced in GitLab 19.5: Status: Experiment.
         */
        public ArtifactRegistryRepositoriesArgs formats() {
            return $_arg("formats");
        }

        /**
         * Return only repositories holding one of the given package formats. Introduced in GitLab 19.5: Status: Experiment.
         */
        public ArtifactRegistryRepositoriesArgs formats(Consumer<CgArgBuilder> options) {
            return $_arg("formats", options);
        }

        /**
         * Return only repositories sourcing their artifacts the given way. Introduced in GitLab 19.3: Status: Experiment.
         */
        public ArtifactRegistryRepositoriesArgs kind() {
            return $_arg("kind");
        }

        /**
         * Return only repositories sourcing their artifacts the given way. Introduced in GitLab 19.3: Status: Experiment.
         */
        public ArtifactRegistryRepositoriesArgs kind(Consumer<CgArgBuilder> options) {
            return $_arg("kind", options);
        }

        /**
         * Return only repositories sourcing their artifacts one of the given ways. Introduced in GitLab 19.5: Status: Experiment.
         */
        public ArtifactRegistryRepositoriesArgs kinds() {
            return $_arg("kinds");
        }

        /**
         * Return only repositories sourcing their artifacts one of the given ways. Introduced in GitLab 19.5: Status: Experiment.
         */
        public ArtifactRegistryRepositoriesArgs kinds(Consumer<CgArgBuilder> options) {
            return $_arg("kinds", options);
        }

        /**
         * Sort repositories by the criteria. Introduced in GitLab 19.3: Status: Experiment.
         */
        public ArtifactRegistryRepositoriesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort repositories by the criteria. Introduced in GitLab 19.3: Status: Experiment.
         */
        public ArtifactRegistryRepositoriesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ArtifactRegistryRepositoriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ArtifactRegistryRepositoriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ArtifactRegistryRepositoriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ArtifactRegistryRepositoriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ArtifactRegistryRepositoriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ArtifactRegistryRepositoriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ArtifactRegistryRepositoriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ArtifactRegistryRepositoriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>artifactRegistryRepository</code>. The required ones are always parameters of the method.
     */
    public static class ArtifactRegistryRepositoryArgs extends CgFieldBuilder<ArtifactRegistryRepositoryArgs> {

        public ArtifactRegistryRepositoryArgs $_addAllArgs() {
            $_arg("name");
            return this;
        }

        /**
         * Name of the repository to read, unique within its namespace.
         */
        public ArtifactRegistryRepositoryArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the repository to read, unique within its namespace.
         */
        public ArtifactRegistryRepositoryArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>cdApplication</code>. The required ones are always parameters of the method.
     */
    public static class CdApplicationArgs extends CgFieldBuilder<CdApplicationArgs> {

        public CdApplicationArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the application.
         */
        public CdApplicationArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the application.
         */
        public CdApplicationArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>cdApplications</code>. The required ones are always parameters of the method.
     */
    public static class CdApplicationsArgs extends CgFieldBuilder<CdApplicationsArgs> {

        public CdApplicationsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("status");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search applications by name or description.
         */
        public CdApplicationsArgs search() {
            return $_arg("search");
        }

        /**
         * Search applications by name or description.
         */
        public CdApplicationsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Filter applications by status. Returns applications whose most-urgent status matches the given value.
         */
        public CdApplicationsArgs status() {
            return $_arg("status");
        }

        /**
         * Filter applications by status. Returns applications whose most-urgent status matches the given value.
         */
        public CdApplicationsArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CdApplicationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CdApplicationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CdApplicationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CdApplicationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CdApplicationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CdApplicationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CdApplicationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CdApplicationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>cdAvailableAgents</code>. The required ones are always parameters of the method.
     */
    public static class CdAvailableAgentsArgs extends CgFieldBuilder<CdAvailableAgentsArgs> {

        public CdAvailableAgentsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CdAvailableAgentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CdAvailableAgentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CdAvailableAgentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CdAvailableAgentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CdAvailableAgentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CdAvailableAgentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CdAvailableAgentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CdAvailableAgentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>cdEnvironment</code>. The required ones are always parameters of the method.
     */
    public static class CdEnvironmentArgs extends CgFieldBuilder<CdEnvironmentArgs> {

        public CdEnvironmentArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the environment.
         */
        public CdEnvironmentArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the environment.
         */
        public CdEnvironmentArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>cdEnvironments</code>. The required ones are always parameters of the method.
     */
    public static class CdEnvironmentsArgs extends CgFieldBuilder<CdEnvironmentsArgs> {

        public CdEnvironmentsArgs $_addAllArgs() {
            $_arg("tier");
            $_arg("search");
            $_arg("applicationId");
            $_arg("status");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter environments by tier.
         */
        public CdEnvironmentsArgs tier() {
            return $_arg("tier");
        }

        /**
         * Filter environments by tier.
         */
        public CdEnvironmentsArgs tier(Consumer<CgArgBuilder> options) {
            return $_arg("tier", options);
        }

        /**
         * Search environments by name or description.
         */
        public CdEnvironmentsArgs search() {
            return $_arg("search");
        }

        /**
         * Search environments by name or description.
         */
        public CdEnvironmentsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Filter environments to those where the application has services deployed.
         */
        public CdEnvironmentsArgs applicationId() {
            return $_arg("applicationId");
        }

        /**
         * Filter environments to those where the application has services deployed.
         */
        public CdEnvironmentsArgs applicationId(Consumer<CgArgBuilder> options) {
            return $_arg("applicationId", options);
        }

        /**
         * Filter environments by status. An environment can match more than one status.
         */
        public CdEnvironmentsArgs status() {
            return $_arg("status");
        }

        /**
         * Filter environments by status. An environment can match more than one status.
         */
        public CdEnvironmentsArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CdEnvironmentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CdEnvironmentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CdEnvironmentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CdEnvironmentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CdEnvironmentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CdEnvironmentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CdEnvironmentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CdEnvironmentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>cdRollout</code>. The required ones are always parameters of the method.
     */
    public static class CdRolloutArgs extends CgFieldBuilder<CdRolloutArgs> {

        public CdRolloutArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the rollout.
         */
        public CdRolloutArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the rollout.
         */
        public CdRolloutArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>cdService</code>. The required ones are always parameters of the method.
     */
    public static class CdServiceArgs extends CgFieldBuilder<CdServiceArgs> {

        public CdServiceArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the service.
         */
        public CdServiceArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the service.
         */
        public CdServiceArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>cdVersionSet</code>. The required ones are always parameters of the method.
     */
    public static class CdVersionSetArgs extends CgFieldBuilder<CdVersionSetArgs> {

        public CdVersionSetArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the version set.
         */
        public CdVersionSetArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the version set.
         */
        public CdVersionSetArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>groups</code>. The required ones are always parameters of the method.
     */
    public static class GroupsArgs extends CgFieldBuilder<GroupsArgs> {

        public GroupsArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("not");
            $_arg("topLevelOnly");
            $_arg("ownedOnly");
            $_arg("search");
            $_arg("sort");
            $_arg("parentPath");
            $_arg("includeSubgroups");
            $_arg("visibilityLevel");
            $_arg("allAvailable");
            $_arg("markedForDeletionOn");
            $_arg("active");
            $_arg("aimedForDeletion");
            $_arg("withKnowledgeGraphEnabled");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter groups by IDs.
         */
        public GroupsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter groups by IDs.
         */
        public GroupsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public GroupsArgs not() {
            return $_arg("not");
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public GroupsArgs not(Consumer<BaseGroupsResolverNegatedParamsCgBuilder> selection) {
            return $_arg("not", new BaseGroupsResolverNegatedParamsCgBuilder(), selection);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public GroupsArgs not(Consumer<BaseGroupsResolverNegatedParamsCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new BaseGroupsResolverNegatedParamsCgBuilder(), selection, options);
        }

        /**
         * Only include top-level groups.
         */
        public GroupsArgs topLevelOnly() {
            return $_arg("topLevelOnly");
        }

        /**
         * Only include top-level groups.
         */
        public GroupsArgs topLevelOnly(Consumer<CgArgBuilder> options) {
            return $_arg("topLevelOnly", options);
        }

        /**
         * Only include groups where the current user has an owner role.
         */
        public GroupsArgs ownedOnly() {
            return $_arg("ownedOnly");
        }

        /**
         * Only include groups where the current user has an owner role.
         */
        public GroupsArgs ownedOnly(Consumer<CgArgBuilder> options) {
            return $_arg("ownedOnly", options);
        }

        /**
         * Search query for group name or group full path.
         */
        public GroupsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for group name or group full path.
         */
        public GroupsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Use `similarity` to rank results by closeness to `search`. `similarity` applies only when `search` is given and results are already scoped to the current user's memberships, such as with `ownedOnly: true` or `allAvailable: false`. Filtering by `visibilityLevel` to public or internal groups only disables `similarity`, because the results are then no longer scoped by membership. Results fall back to `id_desc` when `similarity` does not apply.
         */
        public GroupsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Use `similarity` to rank results by closeness to `search`. `similarity` applies only when `search` is given and results are already scoped to the current user's memberships, such as with `ownedOnly: true` or `allAvailable: false`. Filtering by `visibilityLevel` to public or internal groups only disables `similarity`, because the results are then no longer scoped by membership. Results fall back to `id_desc` when `similarity` does not apply.
         */
        public GroupsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Full path of the parent group.
         */
        public GroupsArgs parentPath() {
            return $_arg("parentPath");
        }

        /**
         * Full path of the parent group.
         */
        public GroupsArgs parentPath(Consumer<CgArgBuilder> options) {
            return $_arg("parentPath", options);
        }

        /**
         * Include descendant groups of the group given in `parentPath`. Ignored unless `parentPath` is also provided.
         */
        public GroupsArgs includeSubgroups() {
            return $_arg("includeSubgroups");
        }

        /**
         * Include descendant groups of the group given in `parentPath`. Ignored unless `parentPath` is also provided.
         */
        public GroupsArgs includeSubgroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeSubgroups", options);
        }

        /**
         * Filter groups by visibility level.
         */
        public GroupsArgs visibilityLevel() {
            return $_arg("visibilityLevel");
        }

        /**
         * Filter groups by visibility level.
         */
        public GroupsArgs visibilityLevel(Consumer<CgArgBuilder> options) {
            return $_arg("visibilityLevel", options);
        }

        /**
         * When `true`, returns all accessible groups. When `false`, returns only groups where the user is a member.<br>
         * Unauthenticated requests always return all public groups. The `owned_only` argument takes precedence.
         */
        public GroupsArgs allAvailable() {
            return $_arg("allAvailable");
        }

        /**
         * When `true`, returns all accessible groups. When `false`, returns only groups where the user is a member.<br>
         * Unauthenticated requests always return all public groups. The `owned_only` argument takes precedence.
         */
        public GroupsArgs allAvailable(Consumer<CgArgBuilder> options) {
            return $_arg("allAvailable", options);
        }

        /**
         * Date when the group was marked for deletion.
         */
        public GroupsArgs markedForDeletionOn() {
            return $_arg("markedForDeletionOn");
        }

        /**
         * Date when the group was marked for deletion.
         */
        public GroupsArgs markedForDeletionOn(Consumer<CgArgBuilder> options) {
            return $_arg("markedForDeletionOn", options);
        }

        /**
         * When `nil` (default value), returns all groups. When `true`, returns only groups that are not pending deletion. When `false`, only returns groups that are pending deletion.
         */
        public GroupsArgs active() {
            return $_arg("active");
        }

        /**
         * When `nil` (default value), returns all groups. When `true`, returns only groups that are not pending deletion. When `false`, only returns groups that are pending deletion.
         */
        public GroupsArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Filter groups that are marked for deletion.
         */
        public GroupsArgs aimedForDeletion() {
            return $_arg("aimedForDeletion");
        }

        /**
         * Filter groups that are marked for deletion.
         */
        public GroupsArgs aimedForDeletion(Consumer<CgArgBuilder> options) {
            return $_arg("aimedForDeletion", options);
        }

        /**
         * Return only groups with Knowledge Graph enabled. Introduced in GitLab 18.10: Status: Experiment.
         */
        public GroupsArgs withKnowledgeGraphEnabled() {
            return $_arg("withKnowledgeGraphEnabled");
        }

        /**
         * Return only groups with Knowledge Graph enabled. Introduced in GitLab 18.10: Status: Experiment.
         */
        public GroupsArgs withKnowledgeGraphEnabled(Consumer<CgArgBuilder> options) {
            return $_arg("withKnowledgeGraphEnabled", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>organizationUsers</code>. The required ones are always parameters of the method.
     */
    public static class OrganizationUsersArgs extends CgFieldBuilder<OrganizationUsersArgs> {

        public OrganizationUsersArgs $_addAllArgs() {
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for the name, username, or public email of the user. Partial matches require at least 3 characters.
         */
        public OrganizationUsersArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for the name, username, or public email of the user. Partial matches require at least 3 characters.
         */
        public OrganizationUsersArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OrganizationUsersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OrganizationUsersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OrganizationUsersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OrganizationUsersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OrganizationUsersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OrganizationUsersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OrganizationUsersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OrganizationUsersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projects</code>. The required ones are always parameters of the method.
     */
    public static class ProjectsArgs extends CgFieldBuilder<ProjectsArgs> {

        public ProjectsArgs $_addAllArgs() {
            $_arg("membership");
            $_arg("search");
            $_arg("searchNamespaces");
            $_arg("topics");
            $_arg("personal");
            $_arg("sort");
            $_arg("namespacePath");
            $_arg("ids");
            $_arg("fullPaths");
            $_arg("withIssuesEnabled");
            $_arg("withMergeRequestsEnabled");
            $_arg("archived");
            $_arg("minAccessLevel");
            $_arg("programmingLanguageName");
            $_arg("trending");
            $_arg("aimedForDeletion");
            $_arg("notAimedForDeletion");
            $_arg("markedForDeletionOn");
            $_arg("active");
            $_arg("visibilityLevel");
            $_arg("lastRepositoryCheckFailed");
            $_arg("includeHidden");
            $_arg("duoLicensedFeature");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Return only projects that the current user is a member of.
         */
        public ProjectsArgs membership() {
            return $_arg("membership");
        }

        /**
         * Return only projects that the current user is a member of.
         */
        public ProjectsArgs membership(Consumer<CgArgBuilder> options) {
            return $_arg("membership", options);
        }

        /**
         * Search query, which can be for the project name, a path, or a description.
         */
        public ProjectsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query, which can be for the project name, a path, or a description.
         */
        public ProjectsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Include namespace in project search.
         */
        public ProjectsArgs searchNamespaces() {
            return $_arg("searchNamespaces");
        }

        /**
         * Include namespace in project search.
         */
        public ProjectsArgs searchNamespaces(Consumer<CgArgBuilder> options) {
            return $_arg("searchNamespaces", options);
        }

        /**
         * Filter projects by topics.
         */
        public ProjectsArgs topics() {
            return $_arg("topics");
        }

        /**
         * Filter projects by topics.
         */
        public ProjectsArgs topics(Consumer<CgArgBuilder> options) {
            return $_arg("topics", options);
        }

        /**
         * Return only personal projects.
         */
        public ProjectsArgs personal() {
            return $_arg("personal");
        }

        /**
         * Return only personal projects.
         */
        public ProjectsArgs personal(Consumer<CgArgBuilder> options) {
            return $_arg("personal", options);
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Defaults to `id_desc`, or `similarity` if search used.
         */
        public ProjectsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Defaults to `id_desc`, or `similarity` if search used.
         */
        public ProjectsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter projects by their namespace's full path (group or user).
         */
        public ProjectsArgs namespacePath() {
            return $_arg("namespacePath");
        }

        /**
         * Filter projects by their namespace's full path (group or user).
         */
        public ProjectsArgs namespacePath(Consumer<CgArgBuilder> options) {
            return $_arg("namespacePath", options);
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
         * Filter projects by full paths. You cannot provide more than 50 full paths.
         */
        public ProjectsArgs fullPaths() {
            return $_arg("fullPaths");
        }

        /**
         * Filter projects by full paths. You cannot provide more than 50 full paths.
         */
        public ProjectsArgs fullPaths(Consumer<CgArgBuilder> options) {
            return $_arg("fullPaths", options);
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
         * Filter projects by archived status.
         */
        public ProjectsArgs archived() {
            return $_arg("archived");
        }

        /**
         * Filter projects by archived status.
         */
        public ProjectsArgs archived(Consumer<CgArgBuilder> options) {
            return $_arg("archived", options);
        }

        /**
         * Return only projects where current user has at least the specified access level.
         */
        public ProjectsArgs minAccessLevel() {
            return $_arg("minAccessLevel");
        }

        /**
         * Return only projects where current user has at least the specified access level.
         */
        public ProjectsArgs minAccessLevel(Consumer<CgArgBuilder> options) {
            return $_arg("minAccessLevel", options);
        }

        /**
         * Filter projects by programming language name (case insensitive). For example: `css` or `ruby`.
         */
        public ProjectsArgs programmingLanguageName() {
            return $_arg("programmingLanguageName");
        }

        /**
         * Filter projects by programming language name (case insensitive). For example: `css` or `ruby`.
         */
        public ProjectsArgs programmingLanguageName(Consumer<CgArgBuilder> options) {
            return $_arg("programmingLanguageName", options);
        }

        /**
         * Return only projects that are trending. Deprecated in GitLab 18.8: No longer functional. Underlying feature was removed in 19.0.
         *
         * @deprecated No longer functional. Underlying feature was removed in 19.0. Deprecated in GitLab 18.8.
         */
        @Deprecated
        public ProjectsArgs trending() {
            return $_arg("trending");
        }

        /**
         * Return only projects that are trending. Deprecated in GitLab 18.8: No longer functional. Underlying feature was removed in 19.0.
         *
         * @deprecated No longer functional. Underlying feature was removed in 19.0. Deprecated in GitLab 18.8.
         */
        @Deprecated
        public ProjectsArgs trending(Consumer<CgArgBuilder> options) {
            return $_arg("trending", options);
        }

        /**
         * Return only projects marked for deletion.
         */
        public ProjectsArgs aimedForDeletion() {
            return $_arg("aimedForDeletion");
        }

        /**
         * Return only projects marked for deletion.
         */
        public ProjectsArgs aimedForDeletion(Consumer<CgArgBuilder> options) {
            return $_arg("aimedForDeletion", options);
        }

        /**
         * Exclude projects that are marked for deletion.
         */
        public ProjectsArgs notAimedForDeletion() {
            return $_arg("notAimedForDeletion");
        }

        /**
         * Exclude projects that are marked for deletion.
         */
        public ProjectsArgs notAimedForDeletion(Consumer<CgArgBuilder> options) {
            return $_arg("notAimedForDeletion", options);
        }

        /**
         * Date when the project was marked for deletion.
         */
        public ProjectsArgs markedForDeletionOn() {
            return $_arg("markedForDeletionOn");
        }

        /**
         * Date when the project was marked for deletion.
         */
        public ProjectsArgs markedForDeletionOn(Consumer<CgArgBuilder> options) {
            return $_arg("markedForDeletionOn", options);
        }

        /**
         * Filters by projects that are not archived and not marked for deletion.
         */
        public ProjectsArgs active() {
            return $_arg("active");
        }

        /**
         * Filters by projects that are not archived and not marked for deletion.
         */
        public ProjectsArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Filter projects by visibility level.
         */
        public ProjectsArgs visibilityLevel() {
            return $_arg("visibilityLevel");
        }

        /**
         * Filter projects by visibility level.
         */
        public ProjectsArgs visibilityLevel(Consumer<CgArgBuilder> options) {
            return $_arg("visibilityLevel", options);
        }

        /**
         * Return only projects where the last repository check failed. Only available for administrators.
         */
        public ProjectsArgs lastRepositoryCheckFailed() {
            return $_arg("lastRepositoryCheckFailed");
        }

        /**
         * Return only projects where the last repository check failed. Only available for administrators.
         */
        public ProjectsArgs lastRepositoryCheckFailed(Consumer<CgArgBuilder> options) {
            return $_arg("lastRepositoryCheckFailed", options);
        }

        /**
         * Include hidden projects.
         */
        public ProjectsArgs includeHidden() {
            return $_arg("includeHidden");
        }

        /**
         * Include hidden projects.
         */
        public ProjectsArgs includeHidden(Consumer<CgArgBuilder> options) {
            return $_arg("includeHidden", options);
        }

        /**
         * Include only projects eligible for the specified GitLab Duo licensed feature. Results are automatically filtered to projects where the user has the Maintainer or Owner role. Introduced in GitLab 18.11: Status: Experiment.
         */
        public ProjectsArgs duoLicensedFeature() {
            return $_arg("duoLicensedFeature");
        }

        /**
         * Include only projects eligible for the specified GitLab Duo licensed feature. Results are automatically filtered to projects where the user has the Maintainer or Owner role. Introduced in GitLab 18.11: Status: Experiment.
         */
        public ProjectsArgs duoLicensedFeature(Consumer<CgArgBuilder> options) {
            return $_arg("duoLicensedFeature", options);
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

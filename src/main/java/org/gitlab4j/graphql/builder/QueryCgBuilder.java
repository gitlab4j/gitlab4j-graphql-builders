package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class QueryCgBuilder extends CgTypeBuilder<QueryCgBuilder> {

    public QueryCgBuilder() {
        super("Query");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public QueryCgBuilder $_addAllFields() {
        $_field("gitpodEnabled");
        $_field("restrictedVisibilityLevels");
        return this;
    }

    /**
     * Find an abuse report. Introduced in GitLab 16.3: Status: Experiment.
     */
    public QueryCgBuilder abuseReport(Consumer<AbuseReportCgBuilder> selection) {
        return $_field("abuseReport", new AbuseReportCgBuilder(), selection);
    }

    /**
     * Find an abuse report. Introduced in GitLab 16.3: Status: Experiment.
     */
    public QueryCgBuilder abuseReport(AbuseReportCgBuilder selection) {
        return $_field("abuseReport", selection);
    }

    /**
     * Find an abuse report. Introduced in GitLab 16.3: Status: Experiment.
     */
    public QueryCgBuilder abuseReport(Consumer<AbuseReportCgBuilder> selection, Consumer<AbuseReportArgs> options) {
        return $_field("abuseReport", new AbuseReportCgBuilder(), selection, new AbuseReportArgs(), options);
    }

    /**
     * Find an abuse report. Introduced in GitLab 16.3: Status: Experiment.
     */
    public QueryCgBuilder abuseReport(AbuseReportCgBuilder selection, Consumer<AbuseReportArgs> options) {
        return $_field("abuseReport", selection, new AbuseReportArgs(), options);
    }

    /**
     * List of permissions for fine-grained access tokens Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder accessTokenPermissions(Consumer<AccessTokenPermissionCgBuilder> selection) {
        return $_field("accessTokenPermissions", new AccessTokenPermissionCgBuilder(), selection);
    }

    /**
     * List of permissions for fine-grained access tokens Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder accessTokenPermissions(AccessTokenPermissionCgBuilder selection) {
        return $_field("accessTokenPermissions", selection);
    }

    /**
     * List of permissions for fine-grained access tokens Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder accessTokenPermissions(Consumer<AccessTokenPermissionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessTokenPermissions", new AccessTokenPermissionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of permissions for fine-grained access tokens Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder accessTokenPermissions(AccessTokenPermissionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessTokenPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Retrieve all active add-on purchases. This query can be used in GitLab.com and self-managed environments.
     */
    public QueryCgBuilder addOnPurchases(Consumer<AddOnPurchaseCgBuilder> selection) {
        return $_field("addOnPurchases", new AddOnPurchaseCgBuilder(), selection);
    }

    /**
     * Retrieve all active add-on purchases. This query can be used in GitLab.com and self-managed environments.
     */
    public QueryCgBuilder addOnPurchases(AddOnPurchaseCgBuilder selection) {
        return $_field("addOnPurchases", selection);
    }

    /**
     * Retrieve all active add-on purchases. This query can be used in GitLab.com and self-managed environments.
     */
    public QueryCgBuilder addOnPurchases(Consumer<AddOnPurchaseCgBuilder> selection, Consumer<AddOnPurchasesArgs> options) {
        return $_field("addOnPurchases", new AddOnPurchaseCgBuilder(), selection, new AddOnPurchasesArgs(), options);
    }

    /**
     * Retrieve all active add-on purchases. This query can be used in GitLab.com and self-managed environments.
     */
    public QueryCgBuilder addOnPurchases(AddOnPurchaseCgBuilder selection, Consumer<AddOnPurchasesArgs> options) {
        return $_field("addOnPurchases", selection, new AddOnPurchasesArgs(), options);
    }

    /**
     * List groups with their resolved GitLab Duo availability for admin overrides. Introduced in GitLab 19.2: Status: Experiment.
     */
    public QueryCgBuilder adminDuoAvailabilityNamespaces(Consumer<AdminDuoAvailabilityNamespaceConnectionCgBuilder> selection) {
        return $_field("adminDuoAvailabilityNamespaces", new AdminDuoAvailabilityNamespaceConnectionCgBuilder(), selection);
    }

    /**
     * List groups with their resolved GitLab Duo availability for admin overrides. Introduced in GitLab 19.2: Status: Experiment.
     */
    public QueryCgBuilder adminDuoAvailabilityNamespaces(AdminDuoAvailabilityNamespaceConnectionCgBuilder selection) {
        return $_field("adminDuoAvailabilityNamespaces", selection);
    }

    /**
     * List groups with their resolved GitLab Duo availability for admin overrides. Introduced in GitLab 19.2: Status: Experiment.
     */
    public QueryCgBuilder adminDuoAvailabilityNamespaces(Consumer<AdminDuoAvailabilityNamespaceConnectionCgBuilder> selection, Consumer<AdminDuoAvailabilityNamespacesArgs> options) {
        return $_field("adminDuoAvailabilityNamespaces", new AdminDuoAvailabilityNamespaceConnectionCgBuilder(), selection, new AdminDuoAvailabilityNamespacesArgs(), options);
    }

    /**
     * List groups with their resolved GitLab Duo availability for admin overrides. Introduced in GitLab 19.2: Status: Experiment.
     */
    public QueryCgBuilder adminDuoAvailabilityNamespaces(AdminDuoAvailabilityNamespaceConnectionCgBuilder selection, Consumer<AdminDuoAvailabilityNamespacesArgs> options) {
        return $_field("adminDuoAvailabilityNamespaces", selection, new AdminDuoAvailabilityNamespacesArgs(), options);
    }

    /**
     * Find groups visible to the current admin. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder adminGroups(Consumer<GroupInterfaceConnectionCgBuilder> selection) {
        return $_field("adminGroups", new GroupInterfaceConnectionCgBuilder(), selection);
    }

    /**
     * Find groups visible to the current admin. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder adminGroups(GroupInterfaceConnectionCgBuilder selection) {
        return $_field("adminGroups", selection);
    }

    /**
     * Find groups visible to the current admin. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder adminGroups(Consumer<GroupInterfaceConnectionCgBuilder> selection, Consumer<AdminGroupsArgs> options) {
        return $_field("adminGroups", new GroupInterfaceConnectionCgBuilder(), selection, new AdminGroupsArgs(), options);
    }

    /**
     * Find groups visible to the current admin. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder adminGroups(GroupInterfaceConnectionCgBuilder selection, Consumer<AdminGroupsArgs> options) {
        return $_field("adminGroups", selection, new AdminGroupsArgs(), options);
    }

    /**
     * Finds a single admin custom role for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder adminMemberRole(Consumer<AdminMemberRoleCgBuilder> selection) {
        return $_field("adminMemberRole", new AdminMemberRoleCgBuilder(), selection);
    }

    /**
     * Finds a single admin custom role for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder adminMemberRole(AdminMemberRoleCgBuilder selection) {
        return $_field("adminMemberRole", selection);
    }

    /**
     * Finds a single admin custom role for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder adminMemberRole(Consumer<AdminMemberRoleCgBuilder> selection, Consumer<AdminMemberRoleArgs> options) {
        return $_field("adminMemberRole", new AdminMemberRoleCgBuilder(), selection, new AdminMemberRoleArgs(), options);
    }

    /**
     * Finds a single admin custom role for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder adminMemberRole(AdminMemberRoleCgBuilder selection, Consumer<AdminMemberRoleArgs> options) {
        return $_field("adminMemberRole", selection, new AdminMemberRoleArgs(), options);
    }

    /**
     * List of all admin customizable permissions. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder adminMemberRolePermissions(Consumer<CustomizableAdminPermissionConnectionCgBuilder> selection) {
        return $_field("adminMemberRolePermissions", new CustomizableAdminPermissionConnectionCgBuilder(), selection);
    }

    /**
     * List of all admin customizable permissions. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder adminMemberRolePermissions(CustomizableAdminPermissionConnectionCgBuilder selection) {
        return $_field("adminMemberRolePermissions", selection);
    }

    /**
     * List of all admin customizable permissions. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder adminMemberRolePermissions(Consumer<CustomizableAdminPermissionConnectionCgBuilder> selection, Consumer<AdminMemberRolePermissionsArgs> options) {
        return $_field("adminMemberRolePermissions", new CustomizableAdminPermissionConnectionCgBuilder(), selection, new AdminMemberRolePermissionsArgs(), options);
    }

    /**
     * List of all admin customizable permissions. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder adminMemberRolePermissions(CustomizableAdminPermissionConnectionCgBuilder selection, Consumer<AdminMemberRolePermissionsArgs> options) {
        return $_field("adminMemberRolePermissions", selection, new AdminMemberRolePermissionsArgs(), options);
    }

    /**
     * Admin custom roles available for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder adminMemberRoles(Consumer<AdminMemberRoleConnectionCgBuilder> selection) {
        return $_field("adminMemberRoles", new AdminMemberRoleConnectionCgBuilder(), selection);
    }

    /**
     * Admin custom roles available for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder adminMemberRoles(AdminMemberRoleConnectionCgBuilder selection) {
        return $_field("adminMemberRoles", selection);
    }

    /**
     * Admin custom roles available for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder adminMemberRoles(Consumer<AdminMemberRoleConnectionCgBuilder> selection, Consumer<AdminMemberRolesArgs> options) {
        return $_field("adminMemberRoles", new AdminMemberRoleConnectionCgBuilder(), selection, new AdminMemberRolesArgs(), options);
    }

    /**
     * Admin custom roles available for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder adminMemberRoles(AdminMemberRoleConnectionCgBuilder selection, Consumer<AdminMemberRolesArgs> options) {
        return $_field("adminMemberRoles", selection, new AdminMemberRolesArgs(), options);
    }

    /**
     * Find projects visible to the current admin. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder adminProjects(Consumer<ProjectInterfaceConnectionCgBuilder> selection) {
        return $_field("adminProjects", new ProjectInterfaceConnectionCgBuilder(), selection);
    }

    /**
     * Find projects visible to the current admin. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder adminProjects(ProjectInterfaceConnectionCgBuilder selection) {
        return $_field("adminProjects", selection);
    }

    /**
     * Find projects visible to the current admin. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder adminProjects(Consumer<ProjectInterfaceConnectionCgBuilder> selection, Consumer<AdminProjectsArgs> options) {
        return $_field("adminProjects", new ProjectInterfaceConnectionCgBuilder(), selection, new AdminProjectsArgs(), options);
    }

    /**
     * Find projects visible to the current admin. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder adminProjects(ProjectInterfaceConnectionCgBuilder selection, Consumer<AdminProjectsArgs> options) {
        return $_field("adminProjects", selection, new AdminProjectsArgs(), options);
    }

    /**
     * Get flow configuration for an AI Catalog agent. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogAgentFlowConfig() {
        return $_field("aiCatalogAgentFlowConfig");
    }

    /**
     * Get flow configuration for an AI Catalog agent. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogAgentFlowConfig(Consumer<AiCatalogAgentFlowConfigArgs> options) {
        return $_field("aiCatalogAgentFlowConfig", new AiCatalogAgentFlowConfigArgs(), options);
    }

    /**
     * List of AI Catalog built-in tools. Introduced in GitLab 18.3: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogBuiltInTools(Consumer<AiCatalogBuiltInToolConnectionCgBuilder> selection) {
        return $_field("aiCatalogBuiltInTools", new AiCatalogBuiltInToolConnectionCgBuilder(), selection);
    }

    /**
     * List of AI Catalog built-in tools. Introduced in GitLab 18.3: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogBuiltInTools(AiCatalogBuiltInToolConnectionCgBuilder selection) {
        return $_field("aiCatalogBuiltInTools", selection);
    }

    /**
     * List of AI Catalog built-in tools. Introduced in GitLab 18.3: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogBuiltInTools(Consumer<AiCatalogBuiltInToolConnectionCgBuilder> selection, Consumer<AiCatalogBuiltInToolsArgs> options) {
        return $_field("aiCatalogBuiltInTools", new AiCatalogBuiltInToolConnectionCgBuilder(), selection, new AiCatalogBuiltInToolsArgs(), options);
    }

    /**
     * List of AI Catalog built-in tools. Introduced in GitLab 18.3: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogBuiltInTools(AiCatalogBuiltInToolConnectionCgBuilder selection, Consumer<AiCatalogBuiltInToolsArgs> options) {
        return $_field("aiCatalogBuiltInTools", selection, new AiCatalogBuiltInToolsArgs(), options);
    }

    /**
     * AI Catalog items configured for use. Introduced in GitLab 18.2: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogConfiguredItems(Consumer<AiCatalogItemConsumerConnectionCgBuilder> selection) {
        return $_field("aiCatalogConfiguredItems", new AiCatalogItemConsumerConnectionCgBuilder(), selection);
    }

    /**
     * AI Catalog items configured for use. Introduced in GitLab 18.2: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogConfiguredItems(AiCatalogItemConsumerConnectionCgBuilder selection) {
        return $_field("aiCatalogConfiguredItems", selection);
    }

    /**
     * AI Catalog items configured for use. Introduced in GitLab 18.2: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogConfiguredItems(Consumer<AiCatalogItemConsumerConnectionCgBuilder> selection, Consumer<AiCatalogConfiguredItemsArgs> options) {
        return $_field("aiCatalogConfiguredItems", new AiCatalogItemConsumerConnectionCgBuilder(), selection, new AiCatalogConfiguredItemsArgs(), options);
    }

    /**
     * AI Catalog items configured for use. Introduced in GitLab 18.2: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogConfiguredItems(AiCatalogItemConsumerConnectionCgBuilder selection, Consumer<AiCatalogConfiguredItemsArgs> options) {
        return $_field("aiCatalogConfiguredItems", selection, new AiCatalogConfiguredItemsArgs(), options);
    }

    /**
     * List of AI Catalog items, including foundational items. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogCustomAndFoundationalItems(Consumer<AiCatalogCustomAndFoundationalItemConnectionCgBuilder> selection) {
        return $_field("aiCatalogCustomAndFoundationalItems", new AiCatalogCustomAndFoundationalItemConnectionCgBuilder(), selection);
    }

    /**
     * List of AI Catalog items, including foundational items. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogCustomAndFoundationalItems(AiCatalogCustomAndFoundationalItemConnectionCgBuilder selection) {
        return $_field("aiCatalogCustomAndFoundationalItems", selection);
    }

    /**
     * List of AI Catalog items, including foundational items. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogCustomAndFoundationalItems(Consumer<AiCatalogCustomAndFoundationalItemConnectionCgBuilder> selection, Consumer<AiCatalogCustomAndFoundationalItemsArgs> options) {
        return $_field("aiCatalogCustomAndFoundationalItems", new AiCatalogCustomAndFoundationalItemConnectionCgBuilder(), selection, new AiCatalogCustomAndFoundationalItemsArgs(), options);
    }

    /**
     * List of AI Catalog items, including foundational items. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogCustomAndFoundationalItems(AiCatalogCustomAndFoundationalItemConnectionCgBuilder selection, Consumer<AiCatalogCustomAndFoundationalItemsArgs> options) {
        return $_field("aiCatalogCustomAndFoundationalItems", selection, new AiCatalogCustomAndFoundationalItemsArgs(), options);
    }

    /**
     * Find an AI Catalog item. Introduced in GitLab 18.2: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItem(Consumer<AiCatalogItemCgBuilder> selection) {
        return $_field("aiCatalogItem", new AiCatalogItemCgBuilder(), selection);
    }

    /**
     * Find an AI Catalog item. Introduced in GitLab 18.2: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItem(AiCatalogItemCgBuilder selection) {
        return $_field("aiCatalogItem", selection);
    }

    /**
     * Find an AI Catalog item. Introduced in GitLab 18.2: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItem(Consumer<AiCatalogItemCgBuilder> selection, Consumer<AiCatalogItemArgs> options) {
        return $_field("aiCatalogItem", new AiCatalogItemCgBuilder(), selection, new AiCatalogItemArgs(), options);
    }

    /**
     * Find an AI Catalog item. Introduced in GitLab 18.2: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItem(AiCatalogItemCgBuilder selection, Consumer<AiCatalogItemArgs> options) {
        return $_field("aiCatalogItem", selection, new AiCatalogItemArgs(), options);
    }

    /**
     * Find a single AI Catalog item consumer by ID. Introduced in GitLab 18.5: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItemConsumer(Consumer<AiCatalogItemConsumerCgBuilder> selection) {
        return $_field("aiCatalogItemConsumer", new AiCatalogItemConsumerCgBuilder(), selection);
    }

    /**
     * Find a single AI Catalog item consumer by ID. Introduced in GitLab 18.5: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItemConsumer(AiCatalogItemConsumerCgBuilder selection) {
        return $_field("aiCatalogItemConsumer", selection);
    }

    /**
     * Find a single AI Catalog item consumer by ID. Introduced in GitLab 18.5: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItemConsumer(Consumer<AiCatalogItemConsumerCgBuilder> selection, Consumer<AiCatalogItemConsumerArgs> options) {
        return $_field("aiCatalogItemConsumer", new AiCatalogItemConsumerCgBuilder(), selection, new AiCatalogItemConsumerArgs(), options);
    }

    /**
     * Find a single AI Catalog item consumer by ID. Introduced in GitLab 18.5: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItemConsumer(AiCatalogItemConsumerCgBuilder selection, Consumer<AiCatalogItemConsumerArgs> options) {
        return $_field("aiCatalogItemConsumer", selection, new AiCatalogItemConsumerArgs(), options);
    }

    /**
     * Public AI Catalog item versions. Introduced in GitLab 18.8: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItemVersions(Consumer<AiCatalogItemVersionConnectionCgBuilder> selection) {
        return $_field("aiCatalogItemVersions", new AiCatalogItemVersionConnectionCgBuilder(), selection);
    }

    /**
     * Public AI Catalog item versions. Introduced in GitLab 18.8: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItemVersions(AiCatalogItemVersionConnectionCgBuilder selection) {
        return $_field("aiCatalogItemVersions", selection);
    }

    /**
     * Public AI Catalog item versions. Introduced in GitLab 18.8: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItemVersions(Consumer<AiCatalogItemVersionConnectionCgBuilder> selection, Consumer<AiCatalogItemVersionsArgs> options) {
        return $_field("aiCatalogItemVersions", new AiCatalogItemVersionConnectionCgBuilder(), selection, new AiCatalogItemVersionsArgs(), options);
    }

    /**
     * Public AI Catalog item versions. Introduced in GitLab 18.8: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItemVersions(AiCatalogItemVersionConnectionCgBuilder selection, Consumer<AiCatalogItemVersionsArgs> options) {
        return $_field("aiCatalogItemVersions", selection, new AiCatalogItemVersionsArgs(), options);
    }

    /**
     * List of AI Catalog items. Introduced in GitLab 18.2: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItems(Consumer<AiCatalogItemConnectionCgBuilder> selection) {
        return $_field("aiCatalogItems", new AiCatalogItemConnectionCgBuilder(), selection);
    }

    /**
     * List of AI Catalog items. Introduced in GitLab 18.2: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItems(AiCatalogItemConnectionCgBuilder selection) {
        return $_field("aiCatalogItems", selection);
    }

    /**
     * List of AI Catalog items. Introduced in GitLab 18.2: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItems(Consumer<AiCatalogItemConnectionCgBuilder> selection, Consumer<AiCatalogItemsArgs> options) {
        return $_field("aiCatalogItems", new AiCatalogItemConnectionCgBuilder(), selection, new AiCatalogItemsArgs(), options);
    }

    /**
     * List of AI Catalog items. Introduced in GitLab 18.2: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogItems(AiCatalogItemConnectionCgBuilder selection, Consumer<AiCatalogItemsArgs> options) {
        return $_field("aiCatalogItems", selection, new AiCatalogItemsArgs(), options);
    }

    /**
     * Find an AI Catalog MCP server by ID. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogMcpServer(Consumer<AiCatalogMcpServerCgBuilder> selection) {
        return $_field("aiCatalogMcpServer", new AiCatalogMcpServerCgBuilder(), selection);
    }

    /**
     * Find an AI Catalog MCP server by ID. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogMcpServer(AiCatalogMcpServerCgBuilder selection) {
        return $_field("aiCatalogMcpServer", selection);
    }

    /**
     * Find an AI Catalog MCP server by ID. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogMcpServer(Consumer<AiCatalogMcpServerCgBuilder> selection, Consumer<AiCatalogMcpServerArgs> options) {
        return $_field("aiCatalogMcpServer", new AiCatalogMcpServerCgBuilder(), selection, new AiCatalogMcpServerArgs(), options);
    }

    /**
     * Find an AI Catalog MCP server by ID. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogMcpServer(AiCatalogMcpServerCgBuilder selection, Consumer<AiCatalogMcpServerArgs> options) {
        return $_field("aiCatalogMcpServer", selection, new AiCatalogMcpServerArgs(), options);
    }

    /**
     * List of AI Catalog MCP servers. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogMcpServers(Consumer<AiCatalogMcpServerConnectionCgBuilder> selection) {
        return $_field("aiCatalogMcpServers", new AiCatalogMcpServerConnectionCgBuilder(), selection);
    }

    /**
     * List of AI Catalog MCP servers. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogMcpServers(AiCatalogMcpServerConnectionCgBuilder selection) {
        return $_field("aiCatalogMcpServers", selection);
    }

    /**
     * List of AI Catalog MCP servers. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogMcpServers(Consumer<AiCatalogMcpServerConnectionCgBuilder> selection, Consumer<AiCatalogMcpServersArgs> options) {
        return $_field("aiCatalogMcpServers", new AiCatalogMcpServerConnectionCgBuilder(), selection, new AiCatalogMcpServersArgs(), options);
    }

    /**
     * List of AI Catalog MCP servers. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogMcpServers(AiCatalogMcpServerConnectionCgBuilder selection, Consumer<AiCatalogMcpServersArgs> options) {
        return $_field("aiCatalogMcpServers", selection, new AiCatalogMcpServersArgs(), options);
    }

    /**
     * List of MCP tools dynamically discovered from the GitLab MCP server. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogMcpTools(Consumer<AiCatalogMcpToolConnectionCgBuilder> selection) {
        return $_field("aiCatalogMcpTools", new AiCatalogMcpToolConnectionCgBuilder(), selection);
    }

    /**
     * List of MCP tools dynamically discovered from the GitLab MCP server. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogMcpTools(AiCatalogMcpToolConnectionCgBuilder selection) {
        return $_field("aiCatalogMcpTools", selection);
    }

    /**
     * List of MCP tools dynamically discovered from the GitLab MCP server. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogMcpTools(Consumer<AiCatalogMcpToolConnectionCgBuilder> selection, Consumer<AiCatalogMcpToolsArgs> options) {
        return $_field("aiCatalogMcpTools", new AiCatalogMcpToolConnectionCgBuilder(), selection, new AiCatalogMcpToolsArgs(), options);
    }

    /**
     * List of MCP tools dynamically discovered from the GitLab MCP server. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder aiCatalogMcpTools(AiCatalogMcpToolConnectionCgBuilder selection, Consumer<AiCatalogMcpToolsArgs> options) {
        return $_field("aiCatalogMcpTools", selection, new AiCatalogMcpToolsArgs(), options);
    }

    /**
     * Get available models for Duo Agentic Chat Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder aiChatAvailableModels(Consumer<AvailableModelsCgBuilder> selection) {
        return $_field("aiChatAvailableModels", new AvailableModelsCgBuilder(), selection);
    }

    /**
     * Get available models for Duo Agentic Chat Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder aiChatAvailableModels(AvailableModelsCgBuilder selection) {
        return $_field("aiChatAvailableModels", selection);
    }

    /**
     * Get available models for Duo Agentic Chat Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder aiChatAvailableModels(Consumer<AvailableModelsCgBuilder> selection, Consumer<AiChatAvailableModelsArgs> options) {
        return $_field("aiChatAvailableModels", new AvailableModelsCgBuilder(), selection, new AiChatAvailableModelsArgs(), options);
    }

    /**
     * Get available models for Duo Agentic Chat Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder aiChatAvailableModels(AvailableModelsCgBuilder selection, Consumer<AiChatAvailableModelsArgs> options) {
        return $_field("aiChatAvailableModels", selection, new AiChatAvailableModelsArgs(), options);
    }

    /**
     * Get available GitLab Duo Chat context presets for the current user for a specific URL
     */
    public QueryCgBuilder aiChatContextPresets(Consumer<ContextPresetCgBuilder> selection) {
        return $_field("aiChatContextPresets", new ContextPresetCgBuilder(), selection);
    }

    /**
     * Get available GitLab Duo Chat context presets for the current user for a specific URL
     */
    public QueryCgBuilder aiChatContextPresets(ContextPresetCgBuilder selection) {
        return $_field("aiChatContextPresets", selection);
    }

    /**
     * Get available GitLab Duo Chat context presets for the current user for a specific URL
     */
    public QueryCgBuilder aiChatContextPresets(Consumer<ContextPresetCgBuilder> selection, Consumer<AiChatContextPresetsArgs> options) {
        return $_field("aiChatContextPresets", new ContextPresetCgBuilder(), selection, new AiChatContextPresetsArgs(), options);
    }

    /**
     * Get available GitLab Duo Chat context presets for the current user for a specific URL
     */
    public QueryCgBuilder aiChatContextPresets(ContextPresetCgBuilder selection, Consumer<AiChatContextPresetsArgs> options) {
        return $_field("aiChatContextPresets", selection, new AiChatContextPresetsArgs(), options);
    }

    /**
     * Get projects that can be included by the current user in a GitLab Duo Chat context Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder aiChatIncludedProjects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("aiChatIncludedProjects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Get projects that can be included by the current user in a GitLab Duo Chat context Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder aiChatIncludedProjects(ProjectConnectionCgBuilder selection) {
        return $_field("aiChatIncludedProjects", selection);
    }

    /**
     * Get projects that can be included by the current user in a GitLab Duo Chat context Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder aiChatIncludedProjects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<AiChatIncludedProjectsArgs> options) {
        return $_field("aiChatIncludedProjects", new ProjectConnectionCgBuilder(), selection, new AiChatIncludedProjectsArgs(), options);
    }

    /**
     * Get projects that can be included by the current user in a GitLab Duo Chat context Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder aiChatIncludedProjects(ProjectConnectionCgBuilder selection, Consumer<AiChatIncludedProjectsArgs> options) {
        return $_field("aiChatIncludedProjects", selection, new AiChatIncludedProjectsArgs(), options);
    }

    /**
     * List conversation threads of AI features. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder aiConversationThreads(Consumer<AiConversationsThreadConnectionCgBuilder> selection) {
        return $_field("aiConversationThreads", new AiConversationsThreadConnectionCgBuilder(), selection);
    }

    /**
     * List conversation threads of AI features. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder aiConversationThreads(AiConversationsThreadConnectionCgBuilder selection) {
        return $_field("aiConversationThreads", selection);
    }

    /**
     * List conversation threads of AI features. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder aiConversationThreads(Consumer<AiConversationsThreadConnectionCgBuilder> selection, Consumer<AiConversationThreadsArgs> options) {
        return $_field("aiConversationThreads", new AiConversationsThreadConnectionCgBuilder(), selection, new AiConversationThreadsArgs(), options);
    }

    /**
     * List conversation threads of AI features. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder aiConversationThreads(AiConversationsThreadConnectionCgBuilder selection, Consumer<AiConversationThreadsArgs> options) {
        return $_field("aiConversationThreads", selection, new AiConversationThreadsArgs(), options);
    }

    /**
     * List of allowed or denied domains for AI features. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder aiDomainSettings(Consumer<StringConnectionCgBuilder> selection) {
        return $_field("aiDomainSettings", new StringConnectionCgBuilder(), selection);
    }

    /**
     * List of allowed or denied domains for AI features. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder aiDomainSettings(StringConnectionCgBuilder selection) {
        return $_field("aiDomainSettings", selection);
    }

    /**
     * List of allowed or denied domains for AI features. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder aiDomainSettings(Consumer<StringConnectionCgBuilder> selection, Consumer<AiDomainSettingsArgs> options) {
        return $_field("aiDomainSettings", new StringConnectionCgBuilder(), selection, new AiDomainSettingsArgs(), options);
    }

    /**
     * List of allowed or denied domains for AI features. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder aiDomainSettings(StringConnectionCgBuilder selection, Consumer<AiDomainSettingsArgs> options) {
        return $_field("aiDomainSettings", selection, new AiDomainSettingsArgs(), options);
    }

    /**
     * List of configurable AI features. Introduced in GitLab 17.4: Status: Experiment.
     */
    public QueryCgBuilder aiFeatureSettings(Consumer<AiFeatureSettingConnectionCgBuilder> selection) {
        return $_field("aiFeatureSettings", new AiFeatureSettingConnectionCgBuilder(), selection);
    }

    /**
     * List of configurable AI features. Introduced in GitLab 17.4: Status: Experiment.
     */
    public QueryCgBuilder aiFeatureSettings(AiFeatureSettingConnectionCgBuilder selection) {
        return $_field("aiFeatureSettings", selection);
    }

    /**
     * List of configurable AI features. Introduced in GitLab 17.4: Status: Experiment.
     */
    public QueryCgBuilder aiFeatureSettings(Consumer<AiFeatureSettingConnectionCgBuilder> selection, Consumer<AiFeatureSettingsArgs> options) {
        return $_field("aiFeatureSettings", new AiFeatureSettingConnectionCgBuilder(), selection, new AiFeatureSettingsArgs(), options);
    }

    /**
     * List of configurable AI features. Introduced in GitLab 17.4: Status: Experiment.
     */
    public QueryCgBuilder aiFeatureSettings(AiFeatureSettingConnectionCgBuilder selection, Consumer<AiFeatureSettingsArgs> options) {
        return $_field("aiFeatureSettings", selection, new AiFeatureSettingsArgs(), options);
    }

    /**
     * Metadata describing Duo Agent Platform flow capabilities available to the caller. Introduced in GitLab 19.2: Status: Experiment.
     */
    public QueryCgBuilder aiFlowsMetadata(Consumer<AiFlowsMetadataCgBuilder> selection) {
        return $_field("aiFlowsMetadata", new AiFlowsMetadataCgBuilder(), selection);
    }

    /**
     * Metadata describing Duo Agent Platform flow capabilities available to the caller. Introduced in GitLab 19.2: Status: Experiment.
     */
    public QueryCgBuilder aiFlowsMetadata(AiFlowsMetadataCgBuilder selection) {
        return $_field("aiFlowsMetadata", selection);
    }

    /**
     * Metadata describing Duo Agent Platform flow capabilities available to the caller. Introduced in GitLab 19.2: Status: Experiment.
     */
    public QueryCgBuilder aiFlowsMetadata(Consumer<AiFlowsMetadataCgBuilder> selection, Consumer<AiFlowsMetadataArgs> options) {
        return $_field("aiFlowsMetadata", new AiFlowsMetadataCgBuilder(), selection, new AiFlowsMetadataArgs(), options);
    }

    /**
     * Metadata describing Duo Agent Platform flow capabilities available to the caller. Introduced in GitLab 19.2: Status: Experiment.
     */
    public QueryCgBuilder aiFlowsMetadata(AiFlowsMetadataCgBuilder selection, Consumer<AiFlowsMetadataArgs> options) {
        return $_field("aiFlowsMetadata", selection, new AiFlowsMetadataArgs(), options);
    }

    /**
     * Core agent in GitLab. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder aiFoundationalChatAgent(Consumer<AiFoundationalChatAgentCgBuilder> selection) {
        return $_field("aiFoundationalChatAgent", new AiFoundationalChatAgentCgBuilder(), selection);
    }

    /**
     * Core agent in GitLab. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder aiFoundationalChatAgent(AiFoundationalChatAgentCgBuilder selection) {
        return $_field("aiFoundationalChatAgent", selection);
    }

    /**
     * Core agent in GitLab. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder aiFoundationalChatAgent(Consumer<AiFoundationalChatAgentCgBuilder> selection, Consumer<AiFoundationalChatAgentArgs> options) {
        return $_field("aiFoundationalChatAgent", new AiFoundationalChatAgentCgBuilder(), selection, new AiFoundationalChatAgentArgs(), options);
    }

    /**
     * Core agent in GitLab. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder aiFoundationalChatAgent(AiFoundationalChatAgentCgBuilder selection, Consumer<AiFoundationalChatAgentArgs> options) {
        return $_field("aiFoundationalChatAgent", selection, new AiFoundationalChatAgentArgs(), options);
    }

    /**
     * Core agents in GitLab. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder aiFoundationalChatAgents(Consumer<AiFoundationalChatAgentConnectionCgBuilder> selection) {
        return $_field("aiFoundationalChatAgents", new AiFoundationalChatAgentConnectionCgBuilder(), selection);
    }

    /**
     * Core agents in GitLab. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder aiFoundationalChatAgents(AiFoundationalChatAgentConnectionCgBuilder selection) {
        return $_field("aiFoundationalChatAgents", selection);
    }

    /**
     * Core agents in GitLab. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder aiFoundationalChatAgents(Consumer<AiFoundationalChatAgentConnectionCgBuilder> selection, Consumer<AiFoundationalChatAgentsArgs> options) {
        return $_field("aiFoundationalChatAgents", new AiFoundationalChatAgentConnectionCgBuilder(), selection, new AiFoundationalChatAgentsArgs(), options);
    }

    /**
     * Core agents in GitLab. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder aiFoundationalChatAgents(AiFoundationalChatAgentConnectionCgBuilder selection, Consumer<AiFoundationalChatAgentsArgs> options) {
        return $_field("aiFoundationalChatAgents", selection, new AiFoundationalChatAgentsArgs(), options);
    }

    /**
     * Find GitLab Duo Chat messages. Introduced in GitLab 16.1: Status: Experiment.
     */
    public QueryCgBuilder aiMessages(Consumer<AiMessageConnectionCgBuilder> selection) {
        return $_field("aiMessages", new AiMessageConnectionCgBuilder(), selection);
    }

    /**
     * Find GitLab Duo Chat messages. Introduced in GitLab 16.1: Status: Experiment.
     */
    public QueryCgBuilder aiMessages(AiMessageConnectionCgBuilder selection) {
        return $_field("aiMessages", selection);
    }

    /**
     * Find GitLab Duo Chat messages. Introduced in GitLab 16.1: Status: Experiment.
     */
    public QueryCgBuilder aiMessages(Consumer<AiMessageConnectionCgBuilder> selection, Consumer<AiMessagesArgs> options) {
        return $_field("aiMessages", new AiMessageConnectionCgBuilder(), selection, new AiMessagesArgs(), options);
    }

    /**
     * Find GitLab Duo Chat messages. Introduced in GitLab 16.1: Status: Experiment.
     */
    public QueryCgBuilder aiMessages(AiMessageConnectionCgBuilder selection, Consumer<AiMessagesArgs> options) {
        return $_field("aiMessages", selection, new AiMessagesArgs(), options);
    }

    /**
     * List of configurable AI features for namespace Model Selection. Introduced in GitLab 18.1: Status: Experiment.
     */
    public QueryCgBuilder aiModelSelectionNamespaceSettings(Consumer<AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder> selection) {
        return $_field("aiModelSelectionNamespaceSettings", new AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder(), selection);
    }

    /**
     * List of configurable AI features for namespace Model Selection. Introduced in GitLab 18.1: Status: Experiment.
     */
    public QueryCgBuilder aiModelSelectionNamespaceSettings(AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder selection) {
        return $_field("aiModelSelectionNamespaceSettings", selection);
    }

    /**
     * List of configurable AI features for namespace Model Selection. Introduced in GitLab 18.1: Status: Experiment.
     */
    public QueryCgBuilder aiModelSelectionNamespaceSettings(Consumer<AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder> selection, Consumer<AiModelSelectionNamespaceSettingsArgs> options) {
        return $_field("aiModelSelectionNamespaceSettings", new AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder(), selection, new AiModelSelectionNamespaceSettingsArgs(), options);
    }

    /**
     * List of configurable AI features for namespace Model Selection. Introduced in GitLab 18.1: Status: Experiment.
     */
    public QueryCgBuilder aiModelSelectionNamespaceSettings(AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder selection, Consumer<AiModelSelectionNamespaceSettingsArgs> options) {
        return $_field("aiModelSelectionNamespaceSettings", selection, new AiModelSelectionNamespaceSettingsArgs(), options);
    }

    /**
     * Returns the self-hosted model if an ID is provided, otherwise returns all models. Introduced in GitLab 17.1: Status: Experiment.
     */
    public QueryCgBuilder aiSelfHostedModels(Consumer<AiSelfHostedModelConnectionCgBuilder> selection) {
        return $_field("aiSelfHostedModels", new AiSelfHostedModelConnectionCgBuilder(), selection);
    }

    /**
     * Returns the self-hosted model if an ID is provided, otherwise returns all models. Introduced in GitLab 17.1: Status: Experiment.
     */
    public QueryCgBuilder aiSelfHostedModels(AiSelfHostedModelConnectionCgBuilder selection) {
        return $_field("aiSelfHostedModels", selection);
    }

    /**
     * Returns the self-hosted model if an ID is provided, otherwise returns all models. Introduced in GitLab 17.1: Status: Experiment.
     */
    public QueryCgBuilder aiSelfHostedModels(Consumer<AiSelfHostedModelConnectionCgBuilder> selection, Consumer<AiSelfHostedModelsArgs> options) {
        return $_field("aiSelfHostedModels", new AiSelfHostedModelConnectionCgBuilder(), selection, new AiSelfHostedModelsArgs(), options);
    }

    /**
     * Returns the self-hosted model if an ID is provided, otherwise returns all models. Introduced in GitLab 17.1: Status: Experiment.
     */
    public QueryCgBuilder aiSelfHostedModels(AiSelfHostedModelConnectionCgBuilder selection, Consumer<AiSelfHostedModelsArgs> options) {
        return $_field("aiSelfHostedModels", selection, new AiSelfHostedModelsArgs(), options);
    }

    /**
     * Get available GitLab Duo Chat slash commands for the current user for a specific URL
     */
    public QueryCgBuilder aiSlashCommands(Consumer<SlashCommandCgBuilder> selection) {
        return $_field("aiSlashCommands", new SlashCommandCgBuilder(), selection);
    }

    /**
     * Get available GitLab Duo Chat slash commands for the current user for a specific URL
     */
    public QueryCgBuilder aiSlashCommands(SlashCommandCgBuilder selection) {
        return $_field("aiSlashCommands", selection);
    }

    /**
     * Get available GitLab Duo Chat slash commands for the current user for a specific URL
     */
    public QueryCgBuilder aiSlashCommands(Consumer<SlashCommandCgBuilder> selection, Consumer<AiSlashCommandsArgs> options) {
        return $_field("aiSlashCommands", new SlashCommandCgBuilder(), selection, new AiSlashCommandsArgs(), options);
    }

    /**
     * Get available GitLab Duo Chat slash commands for the current user for a specific URL
     */
    public QueryCgBuilder aiSlashCommands(SlashCommandCgBuilder selection, Consumer<AiSlashCommandsArgs> options) {
        return $_field("aiSlashCommands", selection, new AiSlashCommandsArgs(), options);
    }

    /**
     * AI tool governance rules for a namespace. Introduced in GitLab 19.1: Status: Experiment.
     */
    public QueryCgBuilder aiToolRules(Consumer<AiToolRuleConnectionCgBuilder> selection) {
        return $_field("aiToolRules", new AiToolRuleConnectionCgBuilder(), selection);
    }

    /**
     * AI tool governance rules for a namespace. Introduced in GitLab 19.1: Status: Experiment.
     */
    public QueryCgBuilder aiToolRules(AiToolRuleConnectionCgBuilder selection) {
        return $_field("aiToolRules", selection);
    }

    /**
     * AI tool governance rules for a namespace. Introduced in GitLab 19.1: Status: Experiment.
     */
    public QueryCgBuilder aiToolRules(Consumer<AiToolRuleConnectionCgBuilder> selection, Consumer<AiToolRulesArgs> options) {
        return $_field("aiToolRules", new AiToolRuleConnectionCgBuilder(), selection, new AiToolRulesArgs(), options);
    }

    /**
     * AI tool governance rules for a namespace. Introduced in GitLab 19.1: Status: Experiment.
     */
    public QueryCgBuilder aiToolRules(AiToolRuleConnectionCgBuilder selection, Consumer<AiToolRulesArgs> options) {
        return $_field("aiToolRules", selection, new AiToolRulesArgs(), options);
    }

    /**
     * Instance level AI-related data. Admins only. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder aiUsageData(Consumer<AiInstanceUsageDataCgBuilder> selection) {
        return $_field("aiUsageData", new AiInstanceUsageDataCgBuilder(), selection);
    }

    /**
     * Instance level AI-related data. Admins only. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder aiUsageData(AiInstanceUsageDataCgBuilder selection) {
        return $_field("aiUsageData", selection);
    }

    /**
     * Instance level AI-related data. Admins only. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder aiUsageData(Consumer<AiInstanceUsageDataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiUsageData", new AiInstanceUsageDataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Instance level AI-related data. Admins only. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder aiUsageData(AiInstanceUsageDataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiUsageData", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Direct Artifact Registry role assignments on the given resources. Returns only roles assigned on a resource itself, not members who inherit access from a membership on an ancestor namespace, so it is not a complete list of everyone who can access the resource. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder artifactRegistryRoleAssignments(Consumer<ArtifactRegistryRoleAssignmentConnectionCgBuilder> selection) {
        return $_field("artifactRegistryRoleAssignments", new ArtifactRegistryRoleAssignmentConnectionCgBuilder(), selection);
    }

    /**
     * Direct Artifact Registry role assignments on the given resources. Returns only roles assigned on a resource itself, not members who inherit access from a membership on an ancestor namespace, so it is not a complete list of everyone who can access the resource. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder artifactRegistryRoleAssignments(ArtifactRegistryRoleAssignmentConnectionCgBuilder selection) {
        return $_field("artifactRegistryRoleAssignments", selection);
    }

    /**
     * Direct Artifact Registry role assignments on the given resources. Returns only roles assigned on a resource itself, not members who inherit access from a membership on an ancestor namespace, so it is not a complete list of everyone who can access the resource. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder artifactRegistryRoleAssignments(Consumer<ArtifactRegistryRoleAssignmentConnectionCgBuilder> selection, Consumer<ArtifactRegistryRoleAssignmentsArgs> options) {
        return $_field("artifactRegistryRoleAssignments", new ArtifactRegistryRoleAssignmentConnectionCgBuilder(), selection, new ArtifactRegistryRoleAssignmentsArgs(), options);
    }

    /**
     * Direct Artifact Registry role assignments on the given resources. Returns only roles assigned on a resource itself, not members who inherit access from a membership on an ancestor namespace, so it is not a complete list of everyone who can access the resource. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder artifactRegistryRoleAssignments(ArtifactRegistryRoleAssignmentConnectionCgBuilder selection, Consumer<ArtifactRegistryRoleAssignmentsArgs> options) {
        return $_field("artifactRegistryRoleAssignments", selection, new ArtifactRegistryRoleAssignmentsArgs(), options);
    }

    /**
     * Definitions for all audit events available on the instance.
     */
    public QueryCgBuilder auditEventDefinitions(Consumer<AuditEventDefinitionConnectionCgBuilder> selection) {
        return $_field("auditEventDefinitions", new AuditEventDefinitionConnectionCgBuilder(), selection);
    }

    /**
     * Definitions for all audit events available on the instance.
     */
    public QueryCgBuilder auditEventDefinitions(AuditEventDefinitionConnectionCgBuilder selection) {
        return $_field("auditEventDefinitions", selection);
    }

    /**
     * Definitions for all audit events available on the instance.
     */
    public QueryCgBuilder auditEventDefinitions(Consumer<AuditEventDefinitionConnectionCgBuilder> selection, Consumer<AuditEventDefinitionsArgs> options) {
        return $_field("auditEventDefinitions", new AuditEventDefinitionConnectionCgBuilder(), selection, new AuditEventDefinitionsArgs(), options);
    }

    /**
     * Definitions for all audit events available on the instance.
     */
    public QueryCgBuilder auditEventDefinitions(AuditEventDefinitionConnectionCgBuilder selection, Consumer<AuditEventDefinitionsArgs> options) {
        return $_field("auditEventDefinitions", selection, new AuditEventDefinitionsArgs(), options);
    }

    /**
     * Instance-level Amazon S3 configurations for audit events. Deprecated in GitLab 18.10: Use `auditEventsInstanceStreamingDestinations` with `amazonS3` category instead.
     *
     * @deprecated Use `auditEventsInstanceStreamingDestinations` with `amazonS3` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public QueryCgBuilder auditEventsInstanceAmazonS3Configurations(Consumer<InstanceAmazonS3ConfigurationTypeConnectionCgBuilder> selection) {
        return $_field("auditEventsInstanceAmazonS3Configurations", new InstanceAmazonS3ConfigurationTypeConnectionCgBuilder(), selection);
    }

    /**
     * Instance-level Amazon S3 configurations for audit events. Deprecated in GitLab 18.10: Use `auditEventsInstanceStreamingDestinations` with `amazonS3` category instead.
     *
     * @deprecated Use `auditEventsInstanceStreamingDestinations` with `amazonS3` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public QueryCgBuilder auditEventsInstanceAmazonS3Configurations(InstanceAmazonS3ConfigurationTypeConnectionCgBuilder selection) {
        return $_field("auditEventsInstanceAmazonS3Configurations", selection);
    }

    /**
     * Instance-level Amazon S3 configurations for audit events. Deprecated in GitLab 18.10: Use `auditEventsInstanceStreamingDestinations` with `amazonS3` category instead.
     *
     * @deprecated Use `auditEventsInstanceStreamingDestinations` with `amazonS3` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public QueryCgBuilder auditEventsInstanceAmazonS3Configurations(Consumer<InstanceAmazonS3ConfigurationTypeConnectionCgBuilder> selection, Consumer<AuditEventsInstanceAmazonS3ConfigurationsArgs> options) {
        return $_field("auditEventsInstanceAmazonS3Configurations", new InstanceAmazonS3ConfigurationTypeConnectionCgBuilder(), selection, new AuditEventsInstanceAmazonS3ConfigurationsArgs(), options);
    }

    /**
     * Instance-level Amazon S3 configurations for audit events. Deprecated in GitLab 18.10: Use `auditEventsInstanceStreamingDestinations` with `amazonS3` category instead.
     *
     * @deprecated Use `auditEventsInstanceStreamingDestinations` with `amazonS3` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public QueryCgBuilder auditEventsInstanceAmazonS3Configurations(InstanceAmazonS3ConfigurationTypeConnectionCgBuilder selection, Consumer<AuditEventsInstanceAmazonS3ConfigurationsArgs> options) {
        return $_field("auditEventsInstanceAmazonS3Configurations", selection, new AuditEventsInstanceAmazonS3ConfigurationsArgs(), options);
    }

    /**
     * Instance-level external audit event streaming destinations. Introduced in GitLab 16.11: Status: Experiment.
     */
    public QueryCgBuilder auditEventsInstanceStreamingDestinations(Consumer<InstanceAuditEventStreamingDestinationConnectionCgBuilder> selection) {
        return $_field("auditEventsInstanceStreamingDestinations", new InstanceAuditEventStreamingDestinationConnectionCgBuilder(), selection);
    }

    /**
     * Instance-level external audit event streaming destinations. Introduced in GitLab 16.11: Status: Experiment.
     */
    public QueryCgBuilder auditEventsInstanceStreamingDestinations(InstanceAuditEventStreamingDestinationConnectionCgBuilder selection) {
        return $_field("auditEventsInstanceStreamingDestinations", selection);
    }

    /**
     * Instance-level external audit event streaming destinations. Introduced in GitLab 16.11: Status: Experiment.
     */
    public QueryCgBuilder auditEventsInstanceStreamingDestinations(Consumer<InstanceAuditEventStreamingDestinationConnectionCgBuilder> selection, Consumer<AuditEventsInstanceStreamingDestinationsArgs> options) {
        return $_field("auditEventsInstanceStreamingDestinations", new InstanceAuditEventStreamingDestinationConnectionCgBuilder(), selection, new AuditEventsInstanceStreamingDestinationsArgs(), options);
    }

    /**
     * Instance-level external audit event streaming destinations. Introduced in GitLab 16.11: Status: Experiment.
     */
    public QueryCgBuilder auditEventsInstanceStreamingDestinations(InstanceAuditEventStreamingDestinationConnectionCgBuilder selection, Consumer<AuditEventsInstanceStreamingDestinationsArgs> options) {
        return $_field("auditEventsInstanceStreamingDestinations", selection, new AuditEventsInstanceStreamingDestinationsArgs(), options);
    }

    /**
     * Find code visible to the current user Introduced in GitLab 17.2: Status: Experiment.
     */
    public QueryCgBuilder blobSearch(Consumer<BlobSearchCgBuilder> selection) {
        return $_field("blobSearch", new BlobSearchCgBuilder(), selection);
    }

    /**
     * Find code visible to the current user Introduced in GitLab 17.2: Status: Experiment.
     */
    public QueryCgBuilder blobSearch(BlobSearchCgBuilder selection) {
        return $_field("blobSearch", selection);
    }

    /**
     * Find code visible to the current user Introduced in GitLab 17.2: Status: Experiment.
     */
    public QueryCgBuilder blobSearch(Consumer<BlobSearchCgBuilder> selection, Consumer<BlobSearchArgs> options) {
        return $_field("blobSearch", new BlobSearchCgBuilder(), selection, new BlobSearchArgs(), options);
    }

    /**
     * Find code visible to the current user Introduced in GitLab 17.2: Status: Experiment.
     */
    public QueryCgBuilder blobSearch(BlobSearchCgBuilder selection, Consumer<BlobSearchArgs> options) {
        return $_field("blobSearch", selection, new BlobSearchArgs(), options);
    }

    /**
     * Find an issue board list.
     */
    public QueryCgBuilder boardList(Consumer<BoardListCgBuilder> selection) {
        return $_field("boardList", new BoardListCgBuilder(), selection);
    }

    /**
     * Find an issue board list.
     */
    public QueryCgBuilder boardList(BoardListCgBuilder selection) {
        return $_field("boardList", selection);
    }

    /**
     * Find an issue board list.
     */
    public QueryCgBuilder boardList(Consumer<BoardListCgBuilder> selection, Consumer<BoardListArgs> options) {
        return $_field("boardList", new BoardListCgBuilder(), selection, new BoardListArgs(), options);
    }

    /**
     * Find an issue board list.
     */
    public QueryCgBuilder boardList(BoardListCgBuilder selection, Consumer<BoardListArgs> options) {
        return $_field("boardList", selection, new BoardListArgs(), options);
    }

    /**
     * CI related settings that apply to the entire instance.
     */
    public QueryCgBuilder ciApplicationSettings(Consumer<CiApplicationSettingsCgBuilder> selection) {
        return $_field("ciApplicationSettings", new CiApplicationSettingsCgBuilder(), selection);
    }

    /**
     * CI related settings that apply to the entire instance.
     */
    public QueryCgBuilder ciApplicationSettings(CiApplicationSettingsCgBuilder selection) {
        return $_field("ciApplicationSettings", selection);
    }

    /**
     * CI related settings that apply to the entire instance.
     */
    public QueryCgBuilder ciApplicationSettings(Consumer<CiApplicationSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciApplicationSettings", new CiApplicationSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CI related settings that apply to the entire instance.
     */
    public QueryCgBuilder ciApplicationSettings(CiApplicationSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciApplicationSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab-maintained bundled CI/CD Catalog resources available on the current cell. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder ciCatalogBundledResources(Consumer<CiCatalogBundledResourceConnectionCgBuilder> selection) {
        return $_field("ciCatalogBundledResources", new CiCatalogBundledResourceConnectionCgBuilder(), selection);
    }

    /**
     * GitLab-maintained bundled CI/CD Catalog resources available on the current cell. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder ciCatalogBundledResources(CiCatalogBundledResourceConnectionCgBuilder selection) {
        return $_field("ciCatalogBundledResources", selection);
    }

    /**
     * GitLab-maintained bundled CI/CD Catalog resources available on the current cell. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder ciCatalogBundledResources(Consumer<CiCatalogBundledResourceConnectionCgBuilder> selection, Consumer<CiCatalogBundledResourcesArgs> options) {
        return $_field("ciCatalogBundledResources", new CiCatalogBundledResourceConnectionCgBuilder(), selection, new CiCatalogBundledResourcesArgs(), options);
    }

    /**
     * GitLab-maintained bundled CI/CD Catalog resources available on the current cell. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder ciCatalogBundledResources(CiCatalogBundledResourceConnectionCgBuilder selection, Consumer<CiCatalogBundledResourcesArgs> options) {
        return $_field("ciCatalogBundledResources", selection, new CiCatalogBundledResourcesArgs(), options);
    }

    /**
     * A single CI/CD Catalog resource visible to an authorized user Introduced in GitLab 16.1: Status: Experiment.
     */
    public QueryCgBuilder ciCatalogResource(Consumer<CiCatalogResourceCgBuilder> selection) {
        return $_field("ciCatalogResource", new CiCatalogResourceCgBuilder(), selection);
    }

    /**
     * A single CI/CD Catalog resource visible to an authorized user Introduced in GitLab 16.1: Status: Experiment.
     */
    public QueryCgBuilder ciCatalogResource(CiCatalogResourceCgBuilder selection) {
        return $_field("ciCatalogResource", selection);
    }

    /**
     * A single CI/CD Catalog resource visible to an authorized user Introduced in GitLab 16.1: Status: Experiment.
     */
    public QueryCgBuilder ciCatalogResource(Consumer<CiCatalogResourceCgBuilder> selection, Consumer<CiCatalogResourceArgs> options) {
        return $_field("ciCatalogResource", new CiCatalogResourceCgBuilder(), selection, new CiCatalogResourceArgs(), options);
    }

    /**
     * A single CI/CD Catalog resource visible to an authorized user Introduced in GitLab 16.1: Status: Experiment.
     */
    public QueryCgBuilder ciCatalogResource(CiCatalogResourceCgBuilder selection, Consumer<CiCatalogResourceArgs> options) {
        return $_field("ciCatalogResource", selection, new CiCatalogResourceArgs(), options);
    }

    /**
     * All CI/CD Catalog resources under a common namespace, visible to an authorized user Introduced in GitLab 15.11: Status: Experiment.
     */
    public QueryCgBuilder ciCatalogResources(Consumer<CiCatalogResourceConnectionCgBuilder> selection) {
        return $_field("ciCatalogResources", new CiCatalogResourceConnectionCgBuilder(), selection);
    }

    /**
     * All CI/CD Catalog resources under a common namespace, visible to an authorized user Introduced in GitLab 15.11: Status: Experiment.
     */
    public QueryCgBuilder ciCatalogResources(CiCatalogResourceConnectionCgBuilder selection) {
        return $_field("ciCatalogResources", selection);
    }

    /**
     * All CI/CD Catalog resources under a common namespace, visible to an authorized user Introduced in GitLab 15.11: Status: Experiment.
     */
    public QueryCgBuilder ciCatalogResources(Consumer<CiCatalogResourceConnectionCgBuilder> selection, Consumer<CiCatalogResourcesArgs> options) {
        return $_field("ciCatalogResources", new CiCatalogResourceConnectionCgBuilder(), selection, new CiCatalogResourcesArgs(), options);
    }

    /**
     * All CI/CD Catalog resources under a common namespace, visible to an authorized user Introduced in GitLab 15.11: Status: Experiment.
     */
    public QueryCgBuilder ciCatalogResources(CiCatalogResourceConnectionCgBuilder selection, Consumer<CiCatalogResourcesArgs> options) {
        return $_field("ciCatalogResources", selection, new CiCatalogResourcesArgs(), options);
    }

    /**
     * Linted and processed contents of a CI config.<br>
     * Should not be requested more than once per request. Deprecated in GitLab 18.1: Use CiLint mutation: &lt;https://docs.gitlab.com/api/graphql/reference/#mutationcilint&gt;.
     *
     * @deprecated Use CiLint mutation: &lt;https://docs.gitlab.com/api/graphql/reference/#mutationcilint&gt;. Deprecated in GitLab 18.1.
     */
    @Deprecated
    public QueryCgBuilder ciConfig(Consumer<CiConfigCgBuilder> selection) {
        return $_field("ciConfig", new CiConfigCgBuilder(), selection);
    }

    /**
     * Linted and processed contents of a CI config.<br>
     * Should not be requested more than once per request. Deprecated in GitLab 18.1: Use CiLint mutation: &lt;https://docs.gitlab.com/api/graphql/reference/#mutationcilint&gt;.
     *
     * @deprecated Use CiLint mutation: &lt;https://docs.gitlab.com/api/graphql/reference/#mutationcilint&gt;. Deprecated in GitLab 18.1.
     */
    @Deprecated
    public QueryCgBuilder ciConfig(CiConfigCgBuilder selection) {
        return $_field("ciConfig", selection);
    }

    /**
     * Linted and processed contents of a CI config.<br>
     * Should not be requested more than once per request. Deprecated in GitLab 18.1: Use CiLint mutation: &lt;https://docs.gitlab.com/api/graphql/reference/#mutationcilint&gt;.
     *
     * @deprecated Use CiLint mutation: &lt;https://docs.gitlab.com/api/graphql/reference/#mutationcilint&gt;. Deprecated in GitLab 18.1.
     */
    @Deprecated
    public QueryCgBuilder ciConfig(Consumer<CiConfigCgBuilder> selection, Consumer<CiConfigArgs> options) {
        return $_field("ciConfig", new CiConfigCgBuilder(), selection, new CiConfigArgs(), options);
    }

    /**
     * Linted and processed contents of a CI config.<br>
     * Should not be requested more than once per request. Deprecated in GitLab 18.1: Use CiLint mutation: &lt;https://docs.gitlab.com/api/graphql/reference/#mutationcilint&gt;.
     *
     * @deprecated Use CiLint mutation: &lt;https://docs.gitlab.com/api/graphql/reference/#mutationcilint&gt;. Deprecated in GitLab 18.1.
     */
    @Deprecated
    public QueryCgBuilder ciConfig(CiConfigCgBuilder selection, Consumer<CiConfigArgs> options) {
        return $_field("ciConfig", selection, new CiConfigArgs(), options);
    }

    /**
     * Returns available filters for GitLab Dedicated runner usage data.
     */
    public QueryCgBuilder ciDedicatedHostedRunnerFilters(Consumer<CiDedicatedHostedRunnerFiltersCgBuilder> selection) {
        return $_field("ciDedicatedHostedRunnerFilters", new CiDedicatedHostedRunnerFiltersCgBuilder(), selection);
    }

    /**
     * Returns available filters for GitLab Dedicated runner usage data.
     */
    public QueryCgBuilder ciDedicatedHostedRunnerFilters(CiDedicatedHostedRunnerFiltersCgBuilder selection) {
        return $_field("ciDedicatedHostedRunnerFilters", selection);
    }

    /**
     * Returns available filters for GitLab Dedicated runner usage data.
     */
    public QueryCgBuilder ciDedicatedHostedRunnerFilters(Consumer<CiDedicatedHostedRunnerFiltersCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciDedicatedHostedRunnerFilters", new CiDedicatedHostedRunnerFiltersCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Returns available filters for GitLab Dedicated runner usage data.
     */
    public QueryCgBuilder ciDedicatedHostedRunnerFilters(CiDedicatedHostedRunnerFiltersCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciDedicatedHostedRunnerFilters", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compute usage data for runners across namespaces on GitLab Dedicated. Defaults to the current year if no year or billing month is specified. Ultimate only.
     */
    public QueryCgBuilder ciDedicatedHostedRunnerUsage(Consumer<CiDedicatedHostedRunnerUsageConnectionCgBuilder> selection) {
        return $_field("ciDedicatedHostedRunnerUsage", new CiDedicatedHostedRunnerUsageConnectionCgBuilder(), selection);
    }

    /**
     * Compute usage data for runners across namespaces on GitLab Dedicated. Defaults to the current year if no year or billing month is specified. Ultimate only.
     */
    public QueryCgBuilder ciDedicatedHostedRunnerUsage(CiDedicatedHostedRunnerUsageConnectionCgBuilder selection) {
        return $_field("ciDedicatedHostedRunnerUsage", selection);
    }

    /**
     * Compute usage data for runners across namespaces on GitLab Dedicated. Defaults to the current year if no year or billing month is specified. Ultimate only.
     */
    public QueryCgBuilder ciDedicatedHostedRunnerUsage(Consumer<CiDedicatedHostedRunnerUsageConnectionCgBuilder> selection, Consumer<CiDedicatedHostedRunnerUsageArgs> options) {
        return $_field("ciDedicatedHostedRunnerUsage", new CiDedicatedHostedRunnerUsageConnectionCgBuilder(), selection, new CiDedicatedHostedRunnerUsageArgs(), options);
    }

    /**
     * Compute usage data for runners across namespaces on GitLab Dedicated. Defaults to the current year if no year or billing month is specified. Ultimate only.
     */
    public QueryCgBuilder ciDedicatedHostedRunnerUsage(CiDedicatedHostedRunnerUsageConnectionCgBuilder selection, Consumer<CiDedicatedHostedRunnerUsageArgs> options) {
        return $_field("ciDedicatedHostedRunnerUsage", selection, new CiDedicatedHostedRunnerUsageArgs(), options);
    }

    /**
     * Compute usage data for projects in a namespace for a given month. Returns project usage independent of whether a namespace-level usage record exists.
     */
    public QueryCgBuilder ciMinutesProjectMonthlyUsage(Consumer<CiMinutesProjectMonthlyUsageConnectionCgBuilder> selection) {
        return $_field("ciMinutesProjectMonthlyUsage", new CiMinutesProjectMonthlyUsageConnectionCgBuilder(), selection);
    }

    /**
     * Compute usage data for projects in a namespace for a given month. Returns project usage independent of whether a namespace-level usage record exists.
     */
    public QueryCgBuilder ciMinutesProjectMonthlyUsage(CiMinutesProjectMonthlyUsageConnectionCgBuilder selection) {
        return $_field("ciMinutesProjectMonthlyUsage", selection);
    }

    /**
     * Compute usage data for projects in a namespace for a given month. Returns project usage independent of whether a namespace-level usage record exists.
     */
    public QueryCgBuilder ciMinutesProjectMonthlyUsage(Consumer<CiMinutesProjectMonthlyUsageConnectionCgBuilder> selection, Consumer<CiMinutesProjectMonthlyUsageArgs> options) {
        return $_field("ciMinutesProjectMonthlyUsage", new CiMinutesProjectMonthlyUsageConnectionCgBuilder(), selection, new CiMinutesProjectMonthlyUsageArgs(), options);
    }

    /**
     * Compute usage data for projects in a namespace for a given month. Returns project usage independent of whether a namespace-level usage record exists.
     */
    public QueryCgBuilder ciMinutesProjectMonthlyUsage(CiMinutesProjectMonthlyUsageConnectionCgBuilder selection, Consumer<CiMinutesProjectMonthlyUsageArgs> options) {
        return $_field("ciMinutesProjectMonthlyUsage", selection, new CiMinutesProjectMonthlyUsageArgs(), options);
    }

    /**
     * Compute usage data for a namespace.
     */
    public QueryCgBuilder ciMinutesUsage(Consumer<CiMinutesNamespaceMonthlyUsageConnectionCgBuilder> selection) {
        return $_field("ciMinutesUsage", new CiMinutesNamespaceMonthlyUsageConnectionCgBuilder(), selection);
    }

    /**
     * Compute usage data for a namespace.
     */
    public QueryCgBuilder ciMinutesUsage(CiMinutesNamespaceMonthlyUsageConnectionCgBuilder selection) {
        return $_field("ciMinutesUsage", selection);
    }

    /**
     * Compute usage data for a namespace.
     */
    public QueryCgBuilder ciMinutesUsage(Consumer<CiMinutesNamespaceMonthlyUsageConnectionCgBuilder> selection, Consumer<CiMinutesUsageArgs> options) {
        return $_field("ciMinutesUsage", new CiMinutesNamespaceMonthlyUsageConnectionCgBuilder(), selection, new CiMinutesUsageArgs(), options);
    }

    /**
     * Compute usage data for a namespace.
     */
    public QueryCgBuilder ciMinutesUsage(CiMinutesNamespaceMonthlyUsageConnectionCgBuilder selection, Consumer<CiMinutesUsageArgs> options) {
        return $_field("ciMinutesUsage", selection, new CiMinutesUsageArgs(), options);
    }

    /**
     * Stage belonging to a CI pipeline.
     */
    public QueryCgBuilder ciPipelineStage(Consumer<CiStageCgBuilder> selection) {
        return $_field("ciPipelineStage", new CiStageCgBuilder(), selection);
    }

    /**
     * Stage belonging to a CI pipeline.
     */
    public QueryCgBuilder ciPipelineStage(CiStageCgBuilder selection) {
        return $_field("ciPipelineStage", selection);
    }

    /**
     * Stage belonging to a CI pipeline.
     */
    public QueryCgBuilder ciPipelineStage(Consumer<CiStageCgBuilder> selection, Consumer<CiPipelineStageArgs> options) {
        return $_field("ciPipelineStage", new CiStageCgBuilder(), selection, new CiPipelineStageArgs(), options);
    }

    /**
     * Stage belonging to a CI pipeline.
     */
    public QueryCgBuilder ciPipelineStage(CiStageCgBuilder selection, Consumer<CiPipelineStageArgs> options) {
        return $_field("ciPipelineStage", selection, new CiPipelineStageArgs(), options);
    }

    /**
     * Time taken for CI jobs to be picked up by runner by percentile. Enable the ClickHouse database backend to use this query.
     */
    public QueryCgBuilder ciQueueingHistory(Consumer<QueueingDelayHistoryCgBuilder> selection) {
        return $_field("ciQueueingHistory", new QueueingDelayHistoryCgBuilder(), selection);
    }

    /**
     * Time taken for CI jobs to be picked up by runner by percentile. Enable the ClickHouse database backend to use this query.
     */
    public QueryCgBuilder ciQueueingHistory(QueueingDelayHistoryCgBuilder selection) {
        return $_field("ciQueueingHistory", selection);
    }

    /**
     * Time taken for CI jobs to be picked up by runner by percentile. Enable the ClickHouse database backend to use this query.
     */
    public QueryCgBuilder ciQueueingHistory(Consumer<QueueingDelayHistoryCgBuilder> selection, Consumer<CiQueueingHistoryArgs> options) {
        return $_field("ciQueueingHistory", new QueueingDelayHistoryCgBuilder(), selection, new CiQueueingHistoryArgs(), options);
    }

    /**
     * Time taken for CI jobs to be picked up by runner by percentile. Enable the ClickHouse database backend to use this query.
     */
    public QueryCgBuilder ciQueueingHistory(QueueingDelayHistoryCgBuilder selection, Consumer<CiQueueingHistoryArgs> options) {
        return $_field("ciQueueingHistory", selection, new CiQueueingHistoryArgs(), options);
    }

    /**
     * List of the instance's CI/CD variables.
     */
    public QueryCgBuilder ciVariables(Consumer<CiInstanceVariableConnectionCgBuilder> selection) {
        return $_field("ciVariables", new CiInstanceVariableConnectionCgBuilder(), selection);
    }

    /**
     * List of the instance's CI/CD variables.
     */
    public QueryCgBuilder ciVariables(CiInstanceVariableConnectionCgBuilder selection) {
        return $_field("ciVariables", selection);
    }

    /**
     * List of the instance's CI/CD variables.
     */
    public QueryCgBuilder ciVariables(Consumer<CiInstanceVariableConnectionCgBuilder> selection, Consumer<CiVariablesArgs> options) {
        return $_field("ciVariables", new CiInstanceVariableConnectionCgBuilder(), selection, new CiVariablesArgs(), options);
    }

    /**
     * List of the instance's CI/CD variables.
     */
    public QueryCgBuilder ciVariables(CiInstanceVariableConnectionCgBuilder selection, Consumer<CiVariablesArgs> options) {
        return $_field("ciVariables", selection, new CiVariablesArgs(), options);
    }

    /**
     * Run a series of status checks for Cloud Connector features. Introduced in GitLab 17.3: Status: Experiment.
     */
    public QueryCgBuilder cloudConnectorStatus(Consumer<CloudConnectorStatusCgBuilder> selection) {
        return $_field("cloudConnectorStatus", new CloudConnectorStatusCgBuilder(), selection);
    }

    /**
     * Run a series of status checks for Cloud Connector features. Introduced in GitLab 17.3: Status: Experiment.
     */
    public QueryCgBuilder cloudConnectorStatus(CloudConnectorStatusCgBuilder selection) {
        return $_field("cloudConnectorStatus", selection);
    }

    /**
     * Run a series of status checks for Cloud Connector features. Introduced in GitLab 17.3: Status: Experiment.
     */
    public QueryCgBuilder cloudConnectorStatus(Consumer<CloudConnectorStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cloudConnectorStatus", new CloudConnectorStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Run a series of status checks for Cloud Connector features. Introduced in GitLab 17.3: Status: Experiment.
     */
    public QueryCgBuilder cloudConnectorStatus(CloudConnectorStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cloudConnectorStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of available compliance framework templates.
     */
    public QueryCgBuilder complianceFrameworkTemplates(Consumer<ComplianceFrameworkTemplateCgBuilder> selection) {
        return $_field("complianceFrameworkTemplates", new ComplianceFrameworkTemplateCgBuilder(), selection);
    }

    /**
     * List of available compliance framework templates.
     */
    public QueryCgBuilder complianceFrameworkTemplates(ComplianceFrameworkTemplateCgBuilder selection) {
        return $_field("complianceFrameworkTemplates", selection);
    }

    /**
     * List of available compliance framework templates.
     */
    public QueryCgBuilder complianceFrameworkTemplates(Consumer<ComplianceFrameworkTemplateCgBuilder> selection, Consumer<ComplianceFrameworkTemplatesArgs> options) {
        return $_field("complianceFrameworkTemplates", new ComplianceFrameworkTemplateCgBuilder(), selection, new ComplianceFrameworkTemplatesArgs(), options);
    }

    /**
     * List of available compliance framework templates.
     */
    public QueryCgBuilder complianceFrameworkTemplates(ComplianceFrameworkTemplateCgBuilder selection, Consumer<ComplianceFrameworkTemplatesArgs> options) {
        return $_field("complianceFrameworkTemplates", selection, new ComplianceFrameworkTemplatesArgs(), options);
    }

    /**
     * Get the list of all the compliance requirement controls.
     */
    public QueryCgBuilder complianceRequirementControls(Consumer<ComplianceRequirementControlCgBuilder> selection) {
        return $_field("complianceRequirementControls", new ComplianceRequirementControlCgBuilder(), selection);
    }

    /**
     * Get the list of all the compliance requirement controls.
     */
    public QueryCgBuilder complianceRequirementControls(ComplianceRequirementControlCgBuilder selection) {
        return $_field("complianceRequirementControls", selection);
    }

    /**
     * Get the list of all the compliance requirement controls.
     */
    public QueryCgBuilder complianceRequirementControls(Consumer<ComplianceRequirementControlCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceRequirementControls", new ComplianceRequirementControlCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Get the list of all the compliance requirement controls.
     */
    public QueryCgBuilder complianceRequirementControls(ComplianceRequirementControlCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceRequirementControls", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find a container repository.
     */
    public QueryCgBuilder containerRepository(Consumer<ContainerRepositoryDetailsCgBuilder> selection) {
        return $_field("containerRepository", new ContainerRepositoryDetailsCgBuilder(), selection);
    }

    /**
     * Find a container repository.
     */
    public QueryCgBuilder containerRepository(ContainerRepositoryDetailsCgBuilder selection) {
        return $_field("containerRepository", selection);
    }

    /**
     * Find a container repository.
     */
    public QueryCgBuilder containerRepository(Consumer<ContainerRepositoryDetailsCgBuilder> selection, Consumer<ContainerRepositoryArgs> options) {
        return $_field("containerRepository", new ContainerRepositoryDetailsCgBuilder(), selection, new ContainerRepositoryArgs(), options);
    }

    /**
     * Find a container repository.
     */
    public QueryCgBuilder containerRepository(ContainerRepositoryDetailsCgBuilder selection, Consumer<ContainerRepositoryArgs> options) {
        return $_field("containerRepository", selection, new ContainerRepositoryArgs(), options);
    }

    /**
     * Fields related to the current license.
     */
    public QueryCgBuilder currentLicense(Consumer<CurrentLicenseCgBuilder> selection) {
        return $_field("currentLicense", new CurrentLicenseCgBuilder(), selection);
    }

    /**
     * Fields related to the current license.
     */
    public QueryCgBuilder currentLicense(CurrentLicenseCgBuilder selection) {
        return $_field("currentLicense", selection);
    }

    /**
     * Fields related to the current license.
     */
    public QueryCgBuilder currentLicense(Consumer<CurrentLicenseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("currentLicense", new CurrentLicenseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fields related to the current license.
     */
    public QueryCgBuilder currentLicense(CurrentLicenseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("currentLicense", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Get information about current user.
     */
    public QueryCgBuilder currentUser(Consumer<CurrentUserCgBuilder> selection) {
        return $_field("currentUser", new CurrentUserCgBuilder(), selection);
    }

    /**
     * Get information about current user.
     */
    public QueryCgBuilder currentUser(CurrentUserCgBuilder selection) {
        return $_field("currentUser", selection);
    }

    /**
     * Get information about current user.
     */
    public QueryCgBuilder currentUser(Consumer<CurrentUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("currentUser", new CurrentUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Get information about current user.
     */
    public QueryCgBuilder currentUser(CurrentUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("currentUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find a custom dashboard by ID.
     */
    public QueryCgBuilder customDashboard(Consumer<CustomDashboardCgBuilder> selection) {
        return $_field("customDashboard", new CustomDashboardCgBuilder(), selection);
    }

    /**
     * Find a custom dashboard by ID.
     */
    public QueryCgBuilder customDashboard(CustomDashboardCgBuilder selection) {
        return $_field("customDashboard", selection);
    }

    /**
     * Find a custom dashboard by ID.
     */
    public QueryCgBuilder customDashboard(Consumer<CustomDashboardCgBuilder> selection, Consumer<CustomDashboardArgs> options) {
        return $_field("customDashboard", new CustomDashboardCgBuilder(), selection, new CustomDashboardArgs(), options);
    }

    /**
     * Find a custom dashboard by ID.
     */
    public QueryCgBuilder customDashboard(CustomDashboardCgBuilder selection, Consumer<CustomDashboardArgs> options) {
        return $_field("customDashboard", selection, new CustomDashboardArgs(), options);
    }

    /**
     * Find custom dashboards for an organization.
     */
    public QueryCgBuilder customDashboards(Consumer<CustomDashboardInterfaceConnectionCgBuilder> selection) {
        return $_field("customDashboards", new CustomDashboardInterfaceConnectionCgBuilder(), selection);
    }

    /**
     * Find custom dashboards for an organization.
     */
    public QueryCgBuilder customDashboards(CustomDashboardInterfaceConnectionCgBuilder selection) {
        return $_field("customDashboards", selection);
    }

    /**
     * Find custom dashboards for an organization.
     */
    public QueryCgBuilder customDashboards(Consumer<CustomDashboardInterfaceConnectionCgBuilder> selection, Consumer<CustomDashboardsArgs> options) {
        return $_field("customDashboards", new CustomDashboardInterfaceConnectionCgBuilder(), selection, new CustomDashboardsArgs(), options);
    }

    /**
     * Find custom dashboards for an organization.
     */
    public QueryCgBuilder customDashboards(CustomDashboardInterfaceConnectionCgBuilder selection, Consumer<CustomDashboardsArgs> options) {
        return $_field("customDashboards", selection, new CustomDashboardsArgs(), options);
    }

    /**
     * Find a custom field by its ID. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder customField(Consumer<CustomFieldCgBuilder> selection) {
        return $_field("customField", new CustomFieldCgBuilder(), selection);
    }

    /**
     * Find a custom field by its ID. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder customField(CustomFieldCgBuilder selection) {
        return $_field("customField", selection);
    }

    /**
     * Find a custom field by its ID. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder customField(Consumer<CustomFieldCgBuilder> selection, Consumer<CustomFieldArgs> options) {
        return $_field("customField", new CustomFieldCgBuilder(), selection, new CustomFieldArgs(), options);
    }

    /**
     * Find a custom field by its ID. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder customField(CustomFieldCgBuilder selection, Consumer<CustomFieldArgs> options) {
        return $_field("customField", selection, new CustomFieldArgs(), options);
    }

    /**
     * Find a GitLab-provided system dashboard by slug.
     */
    public QueryCgBuilder customSystemDashboard(Consumer<CustomSystemDashboardCgBuilder> selection) {
        return $_field("customSystemDashboard", new CustomSystemDashboardCgBuilder(), selection);
    }

    /**
     * Find a GitLab-provided system dashboard by slug.
     */
    public QueryCgBuilder customSystemDashboard(CustomSystemDashboardCgBuilder selection) {
        return $_field("customSystemDashboard", selection);
    }

    /**
     * Find a GitLab-provided system dashboard by slug.
     */
    public QueryCgBuilder customSystemDashboard(Consumer<CustomSystemDashboardCgBuilder> selection, Consumer<CustomSystemDashboardArgs> options) {
        return $_field("customSystemDashboard", new CustomSystemDashboardCgBuilder(), selection, new CustomSystemDashboardArgs(), options);
    }

    /**
     * Find a GitLab-provided system dashboard by slug.
     */
    public QueryCgBuilder customSystemDashboard(CustomSystemDashboardCgBuilder selection, Consumer<CustomSystemDashboardArgs> options) {
        return $_field("customSystemDashboard", selection, new CustomSystemDashboardArgs(), options);
    }

    /**
     * Find a dependency.
     */
    public QueryCgBuilder dependency(Consumer<DependencyCgBuilder> selection) {
        return $_field("dependency", new DependencyCgBuilder(), selection);
    }

    /**
     * Find a dependency.
     */
    public QueryCgBuilder dependency(DependencyCgBuilder selection) {
        return $_field("dependency", selection);
    }

    /**
     * Find a dependency.
     */
    public QueryCgBuilder dependency(Consumer<DependencyCgBuilder> selection, Consumer<DependencyArgs> options) {
        return $_field("dependency", new DependencyCgBuilder(), selection, new DependencyArgs(), options);
    }

    /**
     * Find a dependency.
     */
    public QueryCgBuilder dependency(DependencyCgBuilder selection, Consumer<DependencyArgs> options) {
        return $_field("dependency", selection, new DependencyArgs(), options);
    }

    /**
     * Fields related to design management.
     */
    public QueryCgBuilder designManagement(Consumer<DesignManagementCgBuilder> selection) {
        return $_field("designManagement", new DesignManagementCgBuilder(), selection);
    }

    /**
     * Fields related to design management.
     */
    public QueryCgBuilder designManagement(DesignManagementCgBuilder selection) {
        return $_field("designManagement", selection);
    }

    /**
     * Fields related to design management.
     */
    public QueryCgBuilder designManagement(Consumer<DesignManagementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designManagement", new DesignManagementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fields related to design management.
     */
    public QueryCgBuilder designManagement(DesignManagementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designManagement", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Get configured DevOps adoption namespaces. **Status**: Beta. This endpoint is subject to change without notice.
     */
    public QueryCgBuilder devopsAdoptionEnabledNamespaces(Consumer<DevopsAdoptionEnabledNamespaceConnectionCgBuilder> selection) {
        return $_field("devopsAdoptionEnabledNamespaces", new DevopsAdoptionEnabledNamespaceConnectionCgBuilder(), selection);
    }

    /**
     * Get configured DevOps adoption namespaces. **Status**: Beta. This endpoint is subject to change without notice.
     */
    public QueryCgBuilder devopsAdoptionEnabledNamespaces(DevopsAdoptionEnabledNamespaceConnectionCgBuilder selection) {
        return $_field("devopsAdoptionEnabledNamespaces", selection);
    }

    /**
     * Get configured DevOps adoption namespaces. **Status**: Beta. This endpoint is subject to change without notice.
     */
    public QueryCgBuilder devopsAdoptionEnabledNamespaces(Consumer<DevopsAdoptionEnabledNamespaceConnectionCgBuilder> selection, Consumer<DevopsAdoptionEnabledNamespacesArgs> options) {
        return $_field("devopsAdoptionEnabledNamespaces", new DevopsAdoptionEnabledNamespaceConnectionCgBuilder(), selection, new DevopsAdoptionEnabledNamespacesArgs(), options);
    }

    /**
     * Get configured DevOps adoption namespaces. **Status**: Beta. This endpoint is subject to change without notice.
     */
    public QueryCgBuilder devopsAdoptionEnabledNamespaces(DevopsAdoptionEnabledNamespaceConnectionCgBuilder selection, Consumer<DevopsAdoptionEnabledNamespacesArgs> options) {
        return $_field("devopsAdoptionEnabledNamespaces", selection, new DevopsAdoptionEnabledNamespacesArgs(), options);
    }

    /**
     * List namespaces suitable to be set as default namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder duoDefaultNamespaceCandidates(Consumer<NamespaceConnectionCgBuilder> selection) {
        return $_field("duoDefaultNamespaceCandidates", new NamespaceConnectionCgBuilder(), selection);
    }

    /**
     * List namespaces suitable to be set as default namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder duoDefaultNamespaceCandidates(NamespaceConnectionCgBuilder selection) {
        return $_field("duoDefaultNamespaceCandidates", selection);
    }

    /**
     * List namespaces suitable to be set as default namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder duoDefaultNamespaceCandidates(Consumer<NamespaceConnectionCgBuilder> selection, Consumer<DuoDefaultNamespaceCandidatesArgs> options) {
        return $_field("duoDefaultNamespaceCandidates", new NamespaceConnectionCgBuilder(), selection, new DuoDefaultNamespaceCandidatesArgs(), options);
    }

    /**
     * List namespaces suitable to be set as default namespace. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder duoDefaultNamespaceCandidates(NamespaceConnectionCgBuilder selection, Consumer<DuoDefaultNamespaceCandidatesArgs> options) {
        return $_field("duoDefaultNamespaceCandidates", selection, new DuoDefaultNamespaceCandidatesArgs(), options);
    }

    /**
     * Get GitLab Duo settings Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder duoSettings(Consumer<DuoSettingsCgBuilder> selection) {
        return $_field("duoSettings", new DuoSettingsCgBuilder(), selection);
    }

    /**
     * Get GitLab Duo settings Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder duoSettings(DuoSettingsCgBuilder selection) {
        return $_field("duoSettings", selection);
    }

    /**
     * Get GitLab Duo settings Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder duoSettings(Consumer<DuoSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoSettings", new DuoSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Get GitLab Duo settings Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder duoSettings(DuoSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The alternative branches to the provided user message. Multiple branches can be created when a user retries a message. Returns an error unless the message is on the current branch of the session. Returns an empty list if the `dw_read_blobs_graphql` feature flag is disabled, or if the session does not store incremental checkpoints. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder duoWorkflowBranches(Consumer<DuoWorkflowBranchCgBuilder> selection) {
        return $_field("duoWorkflowBranches", new DuoWorkflowBranchCgBuilder(), selection);
    }

    /**
     * The alternative branches to the provided user message. Multiple branches can be created when a user retries a message. Returns an error unless the message is on the current branch of the session. Returns an empty list if the `dw_read_blobs_graphql` feature flag is disabled, or if the session does not store incremental checkpoints. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder duoWorkflowBranches(DuoWorkflowBranchCgBuilder selection) {
        return $_field("duoWorkflowBranches", selection);
    }

    /**
     * The alternative branches to the provided user message. Multiple branches can be created when a user retries a message. Returns an error unless the message is on the current branch of the session. Returns an empty list if the `dw_read_blobs_graphql` feature flag is disabled, or if the session does not store incremental checkpoints. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder duoWorkflowBranches(Consumer<DuoWorkflowBranchCgBuilder> selection, Consumer<DuoWorkflowBranchesArgs> options) {
        return $_field("duoWorkflowBranches", new DuoWorkflowBranchCgBuilder(), selection, new DuoWorkflowBranchesArgs(), options);
    }

    /**
     * The alternative branches to the provided user message. Multiple branches can be created when a user retries a message. Returns an error unless the message is on the current branch of the session. Returns an empty list if the `dw_read_blobs_graphql` feature flag is disabled, or if the session does not store incremental checkpoints. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder duoWorkflowBranches(DuoWorkflowBranchCgBuilder selection, Consumer<DuoWorkflowBranchesArgs> options) {
        return $_field("duoWorkflowBranches", selection, new DuoWorkflowBranchesArgs(), options);
    }

    /**
     * List the events for a Duo Agent Platform. Returns only the latest checkpoint by default. Use `first` and `after` to page through history. Introduced in GitLab 17.2: Status: Experiment.
     */
    public QueryCgBuilder duoWorkflowEvents(Consumer<DuoWorkflowEventConnectionCgBuilder> selection) {
        return $_field("duoWorkflowEvents", new DuoWorkflowEventConnectionCgBuilder(), selection);
    }

    /**
     * List the events for a Duo Agent Platform. Returns only the latest checkpoint by default. Use `first` and `after` to page through history. Introduced in GitLab 17.2: Status: Experiment.
     */
    public QueryCgBuilder duoWorkflowEvents(DuoWorkflowEventConnectionCgBuilder selection) {
        return $_field("duoWorkflowEvents", selection);
    }

    /**
     * List the events for a Duo Agent Platform. Returns only the latest checkpoint by default. Use `first` and `after` to page through history. Introduced in GitLab 17.2: Status: Experiment.
     */
    public QueryCgBuilder duoWorkflowEvents(Consumer<DuoWorkflowEventConnectionCgBuilder> selection, Consumer<DuoWorkflowEventsArgs> options) {
        return $_field("duoWorkflowEvents", new DuoWorkflowEventConnectionCgBuilder(), selection, new DuoWorkflowEventsArgs(), options);
    }

    /**
     * List the events for a Duo Agent Platform. Returns only the latest checkpoint by default. Use `first` and `after` to page through history. Introduced in GitLab 17.2: Status: Experiment.
     */
    public QueryCgBuilder duoWorkflowEvents(DuoWorkflowEventConnectionCgBuilder selection, Consumer<DuoWorkflowEventsArgs> options) {
        return $_field("duoWorkflowEvents", selection, new DuoWorkflowEventsArgs(), options);
    }

    /**
     * Projects the current user has Duo Agent Platform sessions in, ordered by most recent session activity. Not a complete list: limited to the 50 most recent projects. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder duoWorkflowRecentSessionProjects(Consumer<ProjectCgBuilder> selection) {
        return $_field("duoWorkflowRecentSessionProjects", new ProjectCgBuilder(), selection);
    }

    /**
     * Projects the current user has Duo Agent Platform sessions in, ordered by most recent session activity. Not a complete list: limited to the 50 most recent projects. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder duoWorkflowRecentSessionProjects(ProjectCgBuilder selection) {
        return $_field("duoWorkflowRecentSessionProjects", selection);
    }

    /**
     * Projects the current user has Duo Agent Platform sessions in, ordered by most recent session activity. Not a complete list: limited to the 50 most recent projects. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder duoWorkflowRecentSessionProjects(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoWorkflowRecentSessionProjects", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Projects the current user has Duo Agent Platform sessions in, ordered by most recent session activity. Not a complete list: limited to the 50 most recent projects. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder duoWorkflowRecentSessionProjects(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoWorkflowRecentSessionProjects", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List the workflows owned by the current user.
     */
    public QueryCgBuilder duoWorkflowWorkflows(Consumer<DuoWorkflowConnectionCgBuilder> selection) {
        return $_field("duoWorkflowWorkflows", new DuoWorkflowConnectionCgBuilder(), selection);
    }

    /**
     * List the workflows owned by the current user.
     */
    public QueryCgBuilder duoWorkflowWorkflows(DuoWorkflowConnectionCgBuilder selection) {
        return $_field("duoWorkflowWorkflows", selection);
    }

    /**
     * List the workflows owned by the current user.
     */
    public QueryCgBuilder duoWorkflowWorkflows(Consumer<DuoWorkflowConnectionCgBuilder> selection, Consumer<DuoWorkflowWorkflowsArgs> options) {
        return $_field("duoWorkflowWorkflows", new DuoWorkflowConnectionCgBuilder(), selection, new DuoWorkflowWorkflowsArgs(), options);
    }

    /**
     * List the workflows owned by the current user.
     */
    public QueryCgBuilder duoWorkflowWorkflows(DuoWorkflowConnectionCgBuilder selection, Consumer<DuoWorkflowWorkflowsArgs> options) {
        return $_field("duoWorkflowWorkflows", selection, new DuoWorkflowWorkflowsArgs(), options);
    }

    /**
     * Testing endpoint to validate the API with
     */
    public QueryCgBuilder echo() {
        return $_field("echo");
    }

    /**
     * Testing endpoint to validate the API with
     */
    public QueryCgBuilder echo(Consumer<EchoArgs> options) {
        return $_field("echo", new EchoArgs(), options);
    }

    public QueryCgBuilder epicBoardList(Consumer<EpicListCgBuilder> selection) {
        return $_field("epicBoardList", new EpicListCgBuilder(), selection);
    }

    public QueryCgBuilder epicBoardList(EpicListCgBuilder selection) {
        return $_field("epicBoardList", selection);
    }

    public QueryCgBuilder epicBoardList(Consumer<EpicListCgBuilder> selection, Consumer<EpicBoardListArgs> options) {
        return $_field("epicBoardList", new EpicListCgBuilder(), selection, new EpicBoardListArgs(), options);
    }

    public QueryCgBuilder epicBoardList(EpicListCgBuilder selection, Consumer<EpicBoardListArgs> options) {
        return $_field("epicBoardList", selection, new EpicBoardListArgs(), options);
    }

    /**
     * Check if a feature flag is enabled. External API consumers should read the [feature flag guidance for external API consumers](https://docs.gitlab.com/development/feature_flags/#do-not-use-feature-flags-in-external-api-consumers) before using this field. Deprecated in GitLab 17.4: Replaced with metadata.featureFlags.
     *
     * @deprecated Replaced with metadata.featureFlags. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public QueryCgBuilder featureFlagEnabled() {
        return $_field("featureFlagEnabled");
    }

    /**
     * Check if a feature flag is enabled. External API consumers should read the [feature flag guidance for external API consumers](https://docs.gitlab.com/development/feature_flags/#do-not-use-feature-flags-in-external-api-consumers) before using this field. Deprecated in GitLab 17.4: Replaced with metadata.featureFlags.
     *
     * @deprecated Replaced with metadata.featureFlags. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public QueryCgBuilder featureFlagEnabled(Consumer<FeatureFlagEnabledArgs> options) {
        return $_field("featureFlagEnabled", new FeatureFlagEnabledArgs(), options);
    }

    /**
     * A user's frecently visited groups
     */
    public QueryCgBuilder frecentGroups(Consumer<GroupCgBuilder> selection) {
        return $_field("frecentGroups", new GroupCgBuilder(), selection);
    }

    /**
     * A user's frecently visited groups
     */
    public QueryCgBuilder frecentGroups(GroupCgBuilder selection) {
        return $_field("frecentGroups", selection);
    }

    /**
     * A user's frecently visited groups
     */
    public QueryCgBuilder frecentGroups(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("frecentGroups", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A user's frecently visited groups
     */
    public QueryCgBuilder frecentGroups(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("frecentGroups", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A user's frecently visited projects
     */
    public QueryCgBuilder frecentProjects(Consumer<ProjectCgBuilder> selection) {
        return $_field("frecentProjects", new ProjectCgBuilder(), selection);
    }

    /**
     * A user's frecently visited projects
     */
    public QueryCgBuilder frecentProjects(ProjectCgBuilder selection) {
        return $_field("frecentProjects", selection);
    }

    /**
     * A user's frecently visited projects
     */
    public QueryCgBuilder frecentProjects(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("frecentProjects", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A user's frecently visited projects
     */
    public QueryCgBuilder frecentProjects(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("frecentProjects", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of a GitLab Duo Agent Platform functional verification check. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder functionalVerificationStatus(Consumer<FunctionalVerificationStatusCgBuilder> selection) {
        return $_field("functionalVerificationStatus", new FunctionalVerificationStatusCgBuilder(), selection);
    }

    /**
     * Status of a GitLab Duo Agent Platform functional verification check. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder functionalVerificationStatus(FunctionalVerificationStatusCgBuilder selection) {
        return $_field("functionalVerificationStatus", selection);
    }

    /**
     * Status of a GitLab Duo Agent Platform functional verification check. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder functionalVerificationStatus(Consumer<FunctionalVerificationStatusCgBuilder> selection, Consumer<FunctionalVerificationStatusArgs> options) {
        return $_field("functionalVerificationStatus", new FunctionalVerificationStatusCgBuilder(), selection, new FunctionalVerificationStatusArgs(), options);
    }

    /**
     * Status of a GitLab Duo Agent Platform functional verification check. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder functionalVerificationStatus(FunctionalVerificationStatusCgBuilder selection, Consumer<FunctionalVerificationStatusArgs> options) {
        return $_field("functionalVerificationStatus", selection, new FunctionalVerificationStatusArgs(), options);
    }

    /**
     * Find a Geo node.
     */
    public QueryCgBuilder geoNode(Consumer<GeoNodeCgBuilder> selection) {
        return $_field("geoNode", new GeoNodeCgBuilder(), selection);
    }

    /**
     * Find a Geo node.
     */
    public QueryCgBuilder geoNode(GeoNodeCgBuilder selection) {
        return $_field("geoNode", selection);
    }

    /**
     * Find a Geo node.
     */
    public QueryCgBuilder geoNode(Consumer<GeoNodeCgBuilder> selection, Consumer<GeoNodeArgs> options) {
        return $_field("geoNode", new GeoNodeCgBuilder(), selection, new GeoNodeArgs(), options);
    }

    /**
     * Find a Geo node.
     */
    public QueryCgBuilder geoNode(GeoNodeCgBuilder selection, Consumer<GeoNodeArgs> options) {
        return $_field("geoNode", selection, new GeoNodeArgs(), options);
    }

    /**
     * Whether GitLab credits are available for the current user. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder gitlabCreditsAvailable() {
        return $_field("gitlabCreditsAvailable");
    }

    /**
     * Whether GitLab credits are available for the current user. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder gitlabCreditsAvailable(Consumer<GitlabCreditsAvailableArgs> options) {
        return $_field("gitlabCreditsAvailable", new GitlabCreditsAvailableArgs(), options);
    }

    /**
     * Reason GitLab credits are unavailable. Returns "usage_billing_forbidden" when usage billing is not available for the account. Returns null when credits are available or the unavailability reason is not recognized. Introduced in GitLab 19.2: Status: Experiment.
     */
    public QueryCgBuilder gitlabCreditsUnavailableReason() {
        return $_field("gitlabCreditsUnavailableReason");
    }

    /**
     * Reason GitLab credits are unavailable. Returns "usage_billing_forbidden" when usage billing is not available for the account. Returns null when credits are available or the unavailability reason is not recognized. Introduced in GitLab 19.2: Status: Experiment.
     */
    public QueryCgBuilder gitlabCreditsUnavailableReason(Consumer<GitlabCreditsUnavailableReasonArgs> options) {
        return $_field("gitlabCreditsUnavailableReason", new GitlabCreditsUnavailableReasonArgs(), options);
    }

    /**
     * Whether Ona is enabled in application settings.
     */
    public QueryCgBuilder gitpodEnabled() {
        return $_field("gitpodEnabled");
    }

    /**
     * Whether Ona is enabled in application settings.
     */
    public QueryCgBuilder gitpodEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitpodEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details about an artifact in the Google Artifact Registry. Introduced in GitLab 16.10: Status: Experiment.
     */
    public QueryCgBuilder googleCloudArtifactRegistryRepositoryArtifact(Consumer<GoogleCloudArtifactRegistryArtifactDetailsCgBuilder> selection) {
        return $_field("googleCloudArtifactRegistryRepositoryArtifact", new GoogleCloudArtifactRegistryArtifactDetailsCgBuilder(), selection);
    }

    /**
     * Details about an artifact in the Google Artifact Registry. Introduced in GitLab 16.10: Status: Experiment.
     */
    public QueryCgBuilder googleCloudArtifactRegistryRepositoryArtifact(GoogleCloudArtifactRegistryArtifactDetailsCgBuilder selection) {
        return $_field("googleCloudArtifactRegistryRepositoryArtifact", selection);
    }

    /**
     * Details about an artifact in the Google Artifact Registry. Introduced in GitLab 16.10: Status: Experiment.
     */
    public QueryCgBuilder googleCloudArtifactRegistryRepositoryArtifact(Consumer<GoogleCloudArtifactRegistryArtifactDetailsCgBuilder> selection, Consumer<GoogleCloudArtifactRegistryRepositoryArtifactArgs> options) {
        return $_field("googleCloudArtifactRegistryRepositoryArtifact", new GoogleCloudArtifactRegistryArtifactDetailsCgBuilder(), selection, new GoogleCloudArtifactRegistryRepositoryArtifactArgs(), options);
    }

    /**
     * Details about an artifact in the Google Artifact Registry. Introduced in GitLab 16.10: Status: Experiment.
     */
    public QueryCgBuilder googleCloudArtifactRegistryRepositoryArtifact(GoogleCloudArtifactRegistryArtifactDetailsCgBuilder selection, Consumer<GoogleCloudArtifactRegistryRepositoryArtifactArgs> options) {
        return $_field("googleCloudArtifactRegistryRepositoryArtifact", selection, new GoogleCloudArtifactRegistryRepositoryArtifactArgs(), options);
    }

    /**
     * Find a group.
     */
    public QueryCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Find a group.
     */
    public QueryCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Find a group.
     */
    public QueryCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<GroupArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new GroupArgs(), options);
    }

    /**
     * Find a group.
     */
    public QueryCgBuilder group(GroupCgBuilder selection, Consumer<GroupArgs> options) {
        return $_field("group", selection, new GroupArgs(), options);
    }

    /**
     * View a specific group secret. Introduced in GitLab 18.9: Status: Experiment.
     */
    public QueryCgBuilder groupSecret(Consumer<GroupSecretCgBuilder> selection) {
        return $_field("groupSecret", new GroupSecretCgBuilder(), selection);
    }

    /**
     * View a specific group secret. Introduced in GitLab 18.9: Status: Experiment.
     */
    public QueryCgBuilder groupSecret(GroupSecretCgBuilder selection) {
        return $_field("groupSecret", selection);
    }

    /**
     * View a specific group secret. Introduced in GitLab 18.9: Status: Experiment.
     */
    public QueryCgBuilder groupSecret(Consumer<GroupSecretCgBuilder> selection, Consumer<GroupSecretArgs> options) {
        return $_field("groupSecret", new GroupSecretCgBuilder(), selection, new GroupSecretArgs(), options);
    }

    /**
     * View a specific group secret. Introduced in GitLab 18.9: Status: Experiment.
     */
    public QueryCgBuilder groupSecret(GroupSecretCgBuilder selection, Consumer<GroupSecretArgs> options) {
        return $_field("groupSecret", selection, new GroupSecretArgs(), options);
    }

    /**
     * List group secrets. Introduced in GitLab 18.9: Status: Experiment.
     */
    public QueryCgBuilder groupSecrets(Consumer<GroupSecretConnectionCgBuilder> selection) {
        return $_field("groupSecrets", new GroupSecretConnectionCgBuilder(), selection);
    }

    /**
     * List group secrets. Introduced in GitLab 18.9: Status: Experiment.
     */
    public QueryCgBuilder groupSecrets(GroupSecretConnectionCgBuilder selection) {
        return $_field("groupSecrets", selection);
    }

    /**
     * List group secrets. Introduced in GitLab 18.9: Status: Experiment.
     */
    public QueryCgBuilder groupSecrets(Consumer<GroupSecretConnectionCgBuilder> selection, Consumer<GroupSecretsArgs> options) {
        return $_field("groupSecrets", new GroupSecretConnectionCgBuilder(), selection, new GroupSecretsArgs(), options);
    }

    /**
     * List group secrets. Introduced in GitLab 18.9: Status: Experiment.
     */
    public QueryCgBuilder groupSecrets(GroupSecretConnectionCgBuilder selection, Consumer<GroupSecretsArgs> options) {
        return $_field("groupSecrets", selection, new GroupSecretsArgs(), options);
    }

    /**
     * Total number of secrets in a group. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsCount() {
        return $_field("groupSecretsCount");
    }

    /**
     * Total number of secrets in a group. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsCount(Consumer<GroupSecretsCountArgs> options) {
        return $_field("groupSecretsCount", new GroupSecretsCountArgs(), options);
    }

    /**
     * Find a group secrets manager. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsManager(Consumer<GroupSecretsManagerCgBuilder> selection) {
        return $_field("groupSecretsManager", new GroupSecretsManagerCgBuilder(), selection);
    }

    /**
     * Find a group secrets manager. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsManager(GroupSecretsManagerCgBuilder selection) {
        return $_field("groupSecretsManager", selection);
    }

    /**
     * Find a group secrets manager. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsManager(Consumer<GroupSecretsManagerCgBuilder> selection, Consumer<GroupSecretsManagerArgs> options) {
        return $_field("groupSecretsManager", new GroupSecretsManagerCgBuilder(), selection, new GroupSecretsManagerArgs(), options);
    }

    /**
     * Find a group secrets manager. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsManager(GroupSecretsManagerCgBuilder selection, Consumer<GroupSecretsManagerArgs> options) {
        return $_field("groupSecretsManager", selection, new GroupSecretsManagerArgs(), options);
    }

    /**
     * List group secrets that need to be rotated. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsNeedingRotation(Consumer<GroupSecretConnectionCgBuilder> selection) {
        return $_field("groupSecretsNeedingRotation", new GroupSecretConnectionCgBuilder(), selection);
    }

    /**
     * List group secrets that need to be rotated. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsNeedingRotation(GroupSecretConnectionCgBuilder selection) {
        return $_field("groupSecretsNeedingRotation", selection);
    }

    /**
     * List group secrets that need to be rotated. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsNeedingRotation(Consumer<GroupSecretConnectionCgBuilder> selection, Consumer<GroupSecretsNeedingRotationArgs> options) {
        return $_field("groupSecretsNeedingRotation", new GroupSecretConnectionCgBuilder(), selection, new GroupSecretsNeedingRotationArgs(), options);
    }

    /**
     * List group secrets that need to be rotated. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsNeedingRotation(GroupSecretConnectionCgBuilder selection, Consumer<GroupSecretsNeedingRotationArgs> options) {
        return $_field("groupSecretsNeedingRotation", selection, new GroupSecretsNeedingRotationArgs(), options);
    }

    /**
     * List group secrets permissions. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsPermissions(Consumer<GroupSecretsPermissionConnectionCgBuilder> selection) {
        return $_field("groupSecretsPermissions", new GroupSecretsPermissionConnectionCgBuilder(), selection);
    }

    /**
     * List group secrets permissions. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsPermissions(GroupSecretsPermissionConnectionCgBuilder selection) {
        return $_field("groupSecretsPermissions", selection);
    }

    /**
     * List group secrets permissions. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsPermissions(Consumer<GroupSecretsPermissionConnectionCgBuilder> selection, Consumer<GroupSecretsPermissionsArgs> options) {
        return $_field("groupSecretsPermissions", new GroupSecretsPermissionConnectionCgBuilder(), selection, new GroupSecretsPermissionsArgs(), options);
    }

    /**
     * List group secrets permissions. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder groupSecretsPermissions(GroupSecretsPermissionConnectionCgBuilder selection, Consumer<GroupSecretsPermissionsArgs> options) {
        return $_field("groupSecretsPermissions", selection, new GroupSecretsPermissionsArgs(), options);
    }

    /**
     * Find groups.
     */
    public QueryCgBuilder groups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("groups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * Find groups.
     */
    public QueryCgBuilder groups(GroupConnectionCgBuilder selection) {
        return $_field("groups", selection);
    }

    /**
     * Find groups.
     */
    public QueryCgBuilder groups(Consumer<GroupConnectionCgBuilder> selection, Consumer<GroupsArgs> options) {
        return $_field("groups", new GroupConnectionCgBuilder(), selection, new GroupsArgs(), options);
    }

    /**
     * Find groups.
     */
    public QueryCgBuilder groups(GroupConnectionCgBuilder selection, Consumer<GroupsArgs> options) {
        return $_field("groups", selection, new GroupsArgs(), options);
    }

    /**
     * Instance level external audit event destinations. Deprecated in GitLab 18.10: Use `auditEventsInstanceStreamingDestinations` instead.
     *
     * @deprecated Use `auditEventsInstanceStreamingDestinations` instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public QueryCgBuilder instanceExternalAuditEventDestinations(Consumer<InstanceExternalAuditEventDestinationConnectionCgBuilder> selection) {
        return $_field("instanceExternalAuditEventDestinations", new InstanceExternalAuditEventDestinationConnectionCgBuilder(), selection);
    }

    /**
     * Instance level external audit event destinations. Deprecated in GitLab 18.10: Use `auditEventsInstanceStreamingDestinations` instead.
     *
     * @deprecated Use `auditEventsInstanceStreamingDestinations` instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public QueryCgBuilder instanceExternalAuditEventDestinations(InstanceExternalAuditEventDestinationConnectionCgBuilder selection) {
        return $_field("instanceExternalAuditEventDestinations", selection);
    }

    /**
     * Instance level external audit event destinations. Deprecated in GitLab 18.10: Use `auditEventsInstanceStreamingDestinations` instead.
     *
     * @deprecated Use `auditEventsInstanceStreamingDestinations` instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public QueryCgBuilder instanceExternalAuditEventDestinations(Consumer<InstanceExternalAuditEventDestinationConnectionCgBuilder> selection, Consumer<InstanceExternalAuditEventDestinationsArgs> options) {
        return $_field("instanceExternalAuditEventDestinations", new InstanceExternalAuditEventDestinationConnectionCgBuilder(), selection, new InstanceExternalAuditEventDestinationsArgs(), options);
    }

    /**
     * Instance level external audit event destinations. Deprecated in GitLab 18.10: Use `auditEventsInstanceStreamingDestinations` instead.
     *
     * @deprecated Use `auditEventsInstanceStreamingDestinations` instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public QueryCgBuilder instanceExternalAuditEventDestinations(InstanceExternalAuditEventDestinationConnectionCgBuilder selection, Consumer<InstanceExternalAuditEventDestinationsArgs> options) {
        return $_field("instanceExternalAuditEventDestinations", selection, new InstanceExternalAuditEventDestinationsArgs(), options);
    }

    /**
     * Instance level google cloud logging configurations. Deprecated in GitLab 18.10: Use `auditEventsInstanceStreamingDestinations` with `gcpLogging` category instead.
     *
     * @deprecated Use `auditEventsInstanceStreamingDestinations` with `gcpLogging` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public QueryCgBuilder instanceGoogleCloudLoggingConfigurations(Consumer<InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder> selection) {
        return $_field("instanceGoogleCloudLoggingConfigurations", new InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder(), selection);
    }

    /**
     * Instance level google cloud logging configurations. Deprecated in GitLab 18.10: Use `auditEventsInstanceStreamingDestinations` with `gcpLogging` category instead.
     *
     * @deprecated Use `auditEventsInstanceStreamingDestinations` with `gcpLogging` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public QueryCgBuilder instanceGoogleCloudLoggingConfigurations(InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder selection) {
        return $_field("instanceGoogleCloudLoggingConfigurations", selection);
    }

    /**
     * Instance level google cloud logging configurations. Deprecated in GitLab 18.10: Use `auditEventsInstanceStreamingDestinations` with `gcpLogging` category instead.
     *
     * @deprecated Use `auditEventsInstanceStreamingDestinations` with `gcpLogging` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public QueryCgBuilder instanceGoogleCloudLoggingConfigurations(Consumer<InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder> selection, Consumer<InstanceGoogleCloudLoggingConfigurationsArgs> options) {
        return $_field("instanceGoogleCloudLoggingConfigurations", new InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder(), selection, new InstanceGoogleCloudLoggingConfigurationsArgs(), options);
    }

    /**
     * Instance level google cloud logging configurations. Deprecated in GitLab 18.10: Use `auditEventsInstanceStreamingDestinations` with `gcpLogging` category instead.
     *
     * @deprecated Use `auditEventsInstanceStreamingDestinations` with `gcpLogging` category instead. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public QueryCgBuilder instanceGoogleCloudLoggingConfigurations(InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder selection, Consumer<InstanceGoogleCloudLoggingConfigurationsArgs> options) {
        return $_field("instanceGoogleCloudLoggingConfigurations", selection, new InstanceGoogleCloudLoggingConfigurationsArgs(), options);
    }

    /**
     * Check if Secrets Manager is enrolled at the instance level. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder instanceSecretsManagerEnrollment(Consumer<SecretsManagerInstanceEnrollmentCgBuilder> selection) {
        return $_field("instanceSecretsManagerEnrollment", new SecretsManagerInstanceEnrollmentCgBuilder(), selection);
    }

    /**
     * Check if Secrets Manager is enrolled at the instance level. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder instanceSecretsManagerEnrollment(SecretsManagerInstanceEnrollmentCgBuilder selection) {
        return $_field("instanceSecretsManagerEnrollment", selection);
    }

    /**
     * Check if Secrets Manager is enrolled at the instance level. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder instanceSecretsManagerEnrollment(Consumer<SecretsManagerInstanceEnrollmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("instanceSecretsManagerEnrollment", new SecretsManagerInstanceEnrollmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Check if Secrets Manager is enrolled at the instance level. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder instanceSecretsManagerEnrollment(SecretsManagerInstanceEnrollmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("instanceSecretsManagerEnrollment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fields related to Instance Security Dashboard.
     */
    public QueryCgBuilder instanceSecurityDashboard(Consumer<InstanceSecurityDashboardCgBuilder> selection) {
        return $_field("instanceSecurityDashboard", new InstanceSecurityDashboardCgBuilder(), selection);
    }

    /**
     * Fields related to Instance Security Dashboard.
     */
    public QueryCgBuilder instanceSecurityDashboard(InstanceSecurityDashboardCgBuilder selection) {
        return $_field("instanceSecurityDashboard", selection);
    }

    /**
     * Fields related to Instance Security Dashboard.
     */
    public QueryCgBuilder instanceSecurityDashboard(Consumer<InstanceSecurityDashboardCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("instanceSecurityDashboard", new InstanceSecurityDashboardCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fields related to Instance Security Dashboard.
     */
    public QueryCgBuilder instanceSecurityDashboard(InstanceSecurityDashboardCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("instanceSecurityDashboard", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    public QueryCgBuilder integrationExclusions(Consumer<IntegrationExclusionConnectionCgBuilder> selection) {
        return $_field("integrationExclusions", new IntegrationExclusionConnectionCgBuilder(), selection);
    }

    public QueryCgBuilder integrationExclusions(IntegrationExclusionConnectionCgBuilder selection) {
        return $_field("integrationExclusions", selection);
    }

    public QueryCgBuilder integrationExclusions(Consumer<IntegrationExclusionConnectionCgBuilder> selection, Consumer<IntegrationExclusionsArgs> options) {
        return $_field("integrationExclusions", new IntegrationExclusionConnectionCgBuilder(), selection, new IntegrationExclusionsArgs(), options);
    }

    public QueryCgBuilder integrationExclusions(IntegrationExclusionConnectionCgBuilder selection, Consumer<IntegrationExclusionsArgs> options) {
        return $_field("integrationExclusions", selection, new IntegrationExclusionsArgs(), options);
    }

    /**
     * Find an issue.
     */
    public QueryCgBuilder issue(Consumer<IssueCgBuilder> selection) {
        return $_field("issue", new IssueCgBuilder(), selection);
    }

    /**
     * Find an issue.
     */
    public QueryCgBuilder issue(IssueCgBuilder selection) {
        return $_field("issue", selection);
    }

    /**
     * Find an issue.
     */
    public QueryCgBuilder issue(Consumer<IssueCgBuilder> selection, Consumer<IssueArgs> options) {
        return $_field("issue", new IssueCgBuilder(), selection, new IssueArgs(), options);
    }

    /**
     * Find an issue.
     */
    public QueryCgBuilder issue(IssueCgBuilder selection, Consumer<IssueArgs> options) {
        return $_field("issue", selection, new IssueArgs(), options);
    }

    /**
     * Find issues visible to the current user. At least one filter must be provided. Introduced in GitLab 15.6: Status: Experiment.
     */
    public QueryCgBuilder issues(Consumer<IssueConnectionCgBuilder> selection) {
        return $_field("issues", new IssueConnectionCgBuilder(), selection);
    }

    /**
     * Find issues visible to the current user. At least one filter must be provided. Introduced in GitLab 15.6: Status: Experiment.
     */
    public QueryCgBuilder issues(IssueConnectionCgBuilder selection) {
        return $_field("issues", selection);
    }

    /**
     * Find issues visible to the current user. At least one filter must be provided. Introduced in GitLab 15.6: Status: Experiment.
     */
    public QueryCgBuilder issues(Consumer<IssueConnectionCgBuilder> selection, Consumer<IssuesArgs> options) {
        return $_field("issues", new IssueConnectionCgBuilder(), selection, new IssuesArgs(), options);
    }

    /**
     * Find issues visible to the current user. At least one filter must be provided. Introduced in GitLab 15.6: Status: Experiment.
     */
    public QueryCgBuilder issues(IssueConnectionCgBuilder selection, Consumer<IssuesArgs> options) {
        return $_field("issues", selection, new IssuesArgs(), options);
    }

    /**
     * Find an iteration.
     */
    public QueryCgBuilder iteration(Consumer<IterationCgBuilder> selection) {
        return $_field("iteration", new IterationCgBuilder(), selection);
    }

    /**
     * Find an iteration.
     */
    public QueryCgBuilder iteration(IterationCgBuilder selection) {
        return $_field("iteration", selection);
    }

    /**
     * Find an iteration.
     */
    public QueryCgBuilder iteration(Consumer<IterationCgBuilder> selection, Consumer<IterationArgs> options) {
        return $_field("iteration", new IterationCgBuilder(), selection, new IterationArgs(), options);
    }

    /**
     * Find an iteration.
     */
    public QueryCgBuilder iteration(IterationCgBuilder selection, Consumer<IterationArgs> options) {
        return $_field("iteration", selection, new IterationArgs(), options);
    }

    /**
     * All jobs on this GitLab instance. Returns an empty result for users without administrator access.
     */
    public QueryCgBuilder jobs(Consumer<CiJobInterfaceConnectionCgBuilder> selection) {
        return $_field("jobs", new CiJobInterfaceConnectionCgBuilder(), selection);
    }

    /**
     * All jobs on this GitLab instance. Returns an empty result for users without administrator access.
     */
    public QueryCgBuilder jobs(CiJobInterfaceConnectionCgBuilder selection) {
        return $_field("jobs", selection);
    }

    /**
     * All jobs on this GitLab instance. Returns an empty result for users without administrator access.
     */
    public QueryCgBuilder jobs(Consumer<CiJobInterfaceConnectionCgBuilder> selection, Consumer<JobsArgs> options) {
        return $_field("jobs", new CiJobInterfaceConnectionCgBuilder(), selection, new JobsArgs(), options);
    }

    /**
     * All jobs on this GitLab instance. Returns an empty result for users without administrator access.
     */
    public QueryCgBuilder jobs(CiJobInterfaceConnectionCgBuilder selection, Consumer<JobsArgs> options) {
        return $_field("jobs", selection, new JobsArgs(), options);
    }

    /**
     * Top-level groups excluded from automatic Knowledge Graph indexing. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder knowledgeGraphExcludedNamespaces(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("knowledgeGraphExcludedNamespaces", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * Top-level groups excluded from automatic Knowledge Graph indexing. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder knowledgeGraphExcludedNamespaces(GroupConnectionCgBuilder selection) {
        return $_field("knowledgeGraphExcludedNamespaces", selection);
    }

    /**
     * Top-level groups excluded from automatic Knowledge Graph indexing. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder knowledgeGraphExcludedNamespaces(Consumer<GroupConnectionCgBuilder> selection, Consumer<KnowledgeGraphExcludedNamespacesArgs> options) {
        return $_field("knowledgeGraphExcludedNamespaces", new GroupConnectionCgBuilder(), selection, new KnowledgeGraphExcludedNamespacesArgs(), options);
    }

    /**
     * Top-level groups excluded from automatic Knowledge Graph indexing. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder knowledgeGraphExcludedNamespaces(GroupConnectionCgBuilder selection, Consumer<KnowledgeGraphExcludedNamespacesArgs> options) {
        return $_field("knowledgeGraphExcludedNamespaces", selection, new KnowledgeGraphExcludedNamespacesArgs(), options);
    }

    /**
     * LDAP admin links. Available only for GitLab Self-Managed. Introduced in GitLab 17.11: Status: Experiment.
     */
    public QueryCgBuilder ldapAdminRoleLinks(Consumer<LdapAdminRoleLinkConnectionCgBuilder> selection) {
        return $_field("ldapAdminRoleLinks", new LdapAdminRoleLinkConnectionCgBuilder(), selection);
    }

    /**
     * LDAP admin links. Available only for GitLab Self-Managed. Introduced in GitLab 17.11: Status: Experiment.
     */
    public QueryCgBuilder ldapAdminRoleLinks(LdapAdminRoleLinkConnectionCgBuilder selection) {
        return $_field("ldapAdminRoleLinks", selection);
    }

    /**
     * LDAP admin links. Available only for GitLab Self-Managed. Introduced in GitLab 17.11: Status: Experiment.
     */
    public QueryCgBuilder ldapAdminRoleLinks(Consumer<LdapAdminRoleLinkConnectionCgBuilder> selection, Consumer<LdapAdminRoleLinksArgs> options) {
        return $_field("ldapAdminRoleLinks", new LdapAdminRoleLinkConnectionCgBuilder(), selection, new LdapAdminRoleLinksArgs(), options);
    }

    /**
     * LDAP admin links. Available only for GitLab Self-Managed. Introduced in GitLab 17.11: Status: Experiment.
     */
    public QueryCgBuilder ldapAdminRoleLinks(LdapAdminRoleLinkConnectionCgBuilder selection, Consumer<LdapAdminRoleLinksArgs> options) {
        return $_field("ldapAdminRoleLinks", selection, new LdapAdminRoleLinksArgs(), options);
    }

    /**
     * Fields related to entries in the license history.
     */
    public QueryCgBuilder licenseHistoryEntries(Consumer<LicenseHistoryEntryConnectionCgBuilder> selection) {
        return $_field("licenseHistoryEntries", new LicenseHistoryEntryConnectionCgBuilder(), selection);
    }

    /**
     * Fields related to entries in the license history.
     */
    public QueryCgBuilder licenseHistoryEntries(LicenseHistoryEntryConnectionCgBuilder selection) {
        return $_field("licenseHistoryEntries", selection);
    }

    /**
     * Fields related to entries in the license history.
     */
    public QueryCgBuilder licenseHistoryEntries(Consumer<LicenseHistoryEntryConnectionCgBuilder> selection, Consumer<LicenseHistoryEntriesArgs> options) {
        return $_field("licenseHistoryEntries", new LicenseHistoryEntryConnectionCgBuilder(), selection, new LicenseHistoryEntriesArgs(), options);
    }

    /**
     * Fields related to entries in the license history.
     */
    public QueryCgBuilder licenseHistoryEntries(LicenseHistoryEntryConnectionCgBuilder selection, Consumer<LicenseHistoryEntriesArgs> options) {
        return $_field("licenseHistoryEntries", selection, new LicenseHistoryEntriesArgs(), options);
    }

    /**
     * Finds a single custom role for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 16.6: Status: Experiment.
     */
    public QueryCgBuilder memberRole(Consumer<MemberRoleCgBuilder> selection) {
        return $_field("memberRole", new MemberRoleCgBuilder(), selection);
    }

    /**
     * Finds a single custom role for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 16.6: Status: Experiment.
     */
    public QueryCgBuilder memberRole(MemberRoleCgBuilder selection) {
        return $_field("memberRole", selection);
    }

    /**
     * Finds a single custom role for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 16.6: Status: Experiment.
     */
    public QueryCgBuilder memberRole(Consumer<MemberRoleCgBuilder> selection, Consumer<MemberRoleArgs> options) {
        return $_field("memberRole", new MemberRoleCgBuilder(), selection, new MemberRoleArgs(), options);
    }

    /**
     * Finds a single custom role for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 16.6: Status: Experiment.
     */
    public QueryCgBuilder memberRole(MemberRoleCgBuilder selection, Consumer<MemberRoleArgs> options) {
        return $_field("memberRole", selection, new MemberRoleArgs(), options);
    }

    /**
     * List of all standard customizable permissions. Introduced in GitLab 16.4: Status: Experiment.
     */
    public QueryCgBuilder memberRolePermissions(Consumer<CustomizableStandardPermissionConnectionCgBuilder> selection) {
        return $_field("memberRolePermissions", new CustomizableStandardPermissionConnectionCgBuilder(), selection);
    }

    /**
     * List of all standard customizable permissions. Introduced in GitLab 16.4: Status: Experiment.
     */
    public QueryCgBuilder memberRolePermissions(CustomizableStandardPermissionConnectionCgBuilder selection) {
        return $_field("memberRolePermissions", selection);
    }

    /**
     * List of all standard customizable permissions. Introduced in GitLab 16.4: Status: Experiment.
     */
    public QueryCgBuilder memberRolePermissions(Consumer<CustomizableStandardPermissionConnectionCgBuilder> selection, Consumer<MemberRolePermissionsArgs> options) {
        return $_field("memberRolePermissions", new CustomizableStandardPermissionConnectionCgBuilder(), selection, new MemberRolePermissionsArgs(), options);
    }

    /**
     * List of all standard customizable permissions. Introduced in GitLab 16.4: Status: Experiment.
     */
    public QueryCgBuilder memberRolePermissions(CustomizableStandardPermissionConnectionCgBuilder selection, Consumer<MemberRolePermissionsArgs> options) {
        return $_field("memberRolePermissions", selection, new MemberRolePermissionsArgs(), options);
    }

    /**
     * Custom roles available for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder memberRoles(Consumer<MemberRoleConnectionCgBuilder> selection) {
        return $_field("memberRoles", new MemberRoleConnectionCgBuilder(), selection);
    }

    /**
     * Custom roles available for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder memberRoles(MemberRoleConnectionCgBuilder selection) {
        return $_field("memberRoles", selection);
    }

    /**
     * Custom roles available for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder memberRoles(Consumer<MemberRoleConnectionCgBuilder> selection, Consumer<MemberRolesArgs> options) {
        return $_field("memberRoles", new MemberRoleConnectionCgBuilder(), selection, new MemberRolesArgs(), options);
    }

    /**
     * Custom roles available for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder memberRoles(MemberRoleConnectionCgBuilder selection, Consumer<MemberRolesArgs> options) {
        return $_field("memberRoles", selection, new MemberRolesArgs(), options);
    }

    /**
     * Find a merge request.
     */
    public QueryCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Find a merge request.
     */
    public QueryCgBuilder mergeRequest(MergeRequestCgBuilder selection) {
        return $_field("mergeRequest", selection);
    }

    /**
     * Find a merge request.
     */
    public QueryCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection, Consumer<MergeRequestArgs> options) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection, new MergeRequestArgs(), options);
    }

    /**
     * Find a merge request.
     */
    public QueryCgBuilder mergeRequest(MergeRequestCgBuilder selection, Consumer<MergeRequestArgs> options) {
        return $_field("mergeRequest", selection, new MergeRequestArgs(), options);
    }

    /**
     * Find merge requests visible to the current user. At least one filter must be provided. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder mergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("mergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Find merge requests visible to the current user. At least one filter must be provided. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder mergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("mergeRequests", selection);
    }

    /**
     * Find merge requests visible to the current user. At least one filter must be provided. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder mergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<MergeRequestsArgs> options) {
        return $_field("mergeRequests", new MergeRequestConnectionCgBuilder(), selection, new MergeRequestsArgs(), options);
    }

    /**
     * Find merge requests visible to the current user. At least one filter must be provided. Introduced in GitLab 19.3: Status: Experiment.
     */
    public QueryCgBuilder mergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<MergeRequestsArgs> options) {
        return $_field("mergeRequests", selection, new MergeRequestsArgs(), options);
    }

    /**
     * Metadata about GitLab.
     */
    public QueryCgBuilder metadata(Consumer<MetadataCgBuilder> selection) {
        return $_field("metadata", new MetadataCgBuilder(), selection);
    }

    /**
     * Metadata about GitLab.
     */
    public QueryCgBuilder metadata(MetadataCgBuilder selection) {
        return $_field("metadata", selection);
    }

    /**
     * Metadata about GitLab.
     */
    public QueryCgBuilder metadata(Consumer<MetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new MetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metadata about GitLab.
     */
    public QueryCgBuilder metadata(MetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find a milestone.
     */
    public QueryCgBuilder milestone(Consumer<MilestoneCgBuilder> selection) {
        return $_field("milestone", new MilestoneCgBuilder(), selection);
    }

    /**
     * Find a milestone.
     */
    public QueryCgBuilder milestone(MilestoneCgBuilder selection) {
        return $_field("milestone", selection);
    }

    /**
     * Find a milestone.
     */
    public QueryCgBuilder milestone(Consumer<MilestoneCgBuilder> selection, Consumer<MilestoneArgs> options) {
        return $_field("milestone", new MilestoneCgBuilder(), selection, new MilestoneArgs(), options);
    }

    /**
     * Find a milestone.
     */
    public QueryCgBuilder milestone(MilestoneCgBuilder selection, Consumer<MilestoneArgs> options) {
        return $_field("milestone", selection, new MilestoneArgs(), options);
    }

    /**
     * Find a machine learning experiment.
     */
    public QueryCgBuilder mlExperiment(Consumer<MlExperimentCgBuilder> selection) {
        return $_field("mlExperiment", new MlExperimentCgBuilder(), selection);
    }

    /**
     * Find a machine learning experiment.
     */
    public QueryCgBuilder mlExperiment(MlExperimentCgBuilder selection) {
        return $_field("mlExperiment", selection);
    }

    /**
     * Find a machine learning experiment.
     */
    public QueryCgBuilder mlExperiment(Consumer<MlExperimentCgBuilder> selection, Consumer<MlExperimentArgs> options) {
        return $_field("mlExperiment", new MlExperimentCgBuilder(), selection, new MlExperimentArgs(), options);
    }

    /**
     * Find a machine learning experiment.
     */
    public QueryCgBuilder mlExperiment(MlExperimentCgBuilder selection, Consumer<MlExperimentArgs> options) {
        return $_field("mlExperiment", selection, new MlExperimentArgs(), options);
    }

    /**
     * Find machine learning models. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder mlModel(Consumer<MlModelCgBuilder> selection) {
        return $_field("mlModel", new MlModelCgBuilder(), selection);
    }

    /**
     * Find machine learning models. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder mlModel(MlModelCgBuilder selection) {
        return $_field("mlModel", selection);
    }

    /**
     * Find machine learning models. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder mlModel(Consumer<MlModelCgBuilder> selection, Consumer<MlModelArgs> options) {
        return $_field("mlModel", new MlModelCgBuilder(), selection, new MlModelArgs(), options);
    }

    /**
     * Find machine learning models. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder mlModel(MlModelCgBuilder selection, Consumer<MlModelArgs> options) {
        return $_field("mlModel", selection, new MlModelArgs(), options);
    }

    /**
     * Find a namespace.
     */
    public QueryCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Find a namespace.
     */
    public QueryCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Find a namespace.
     */
    public QueryCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<NamespaceArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new NamespaceArgs(), options);
    }

    /**
     * Find a namespace.
     */
    public QueryCgBuilder namespace(NamespaceCgBuilder selection, Consumer<NamespaceArgs> options) {
        return $_field("namespace", selection, new NamespaceArgs(), options);
    }

    /**
     * Check Secrets Manager enrollment for a namespace. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder namespaceSecretsManagerEnrollment(Consumer<SecretsManagerEnrollmentCgBuilder> selection) {
        return $_field("namespaceSecretsManagerEnrollment", new SecretsManagerEnrollmentCgBuilder(), selection);
    }

    /**
     * Check Secrets Manager enrollment for a namespace. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder namespaceSecretsManagerEnrollment(SecretsManagerEnrollmentCgBuilder selection) {
        return $_field("namespaceSecretsManagerEnrollment", selection);
    }

    /**
     * Check Secrets Manager enrollment for a namespace. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder namespaceSecretsManagerEnrollment(Consumer<SecretsManagerEnrollmentCgBuilder> selection, Consumer<NamespaceSecretsManagerEnrollmentArgs> options) {
        return $_field("namespaceSecretsManagerEnrollment", new SecretsManagerEnrollmentCgBuilder(), selection, new NamespaceSecretsManagerEnrollmentArgs(), options);
    }

    /**
     * Check Secrets Manager enrollment for a namespace. Introduced in GitLab 19.0: Status: Experiment.
     */
    public QueryCgBuilder namespaceSecretsManagerEnrollment(SecretsManagerEnrollmentCgBuilder selection, Consumer<NamespaceSecretsManagerEnrollmentArgs> options) {
        return $_field("namespaceSecretsManagerEnrollment", selection, new NamespaceSecretsManagerEnrollmentArgs(), options);
    }

    /**
     * Security-filtered projects for a namespace
     */
    public QueryCgBuilder namespaceSecurityProjects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("namespaceSecurityProjects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Security-filtered projects for a namespace
     */
    public QueryCgBuilder namespaceSecurityProjects(ProjectConnectionCgBuilder selection) {
        return $_field("namespaceSecurityProjects", selection);
    }

    /**
     * Security-filtered projects for a namespace
     */
    public QueryCgBuilder namespaceSecurityProjects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<NamespaceSecurityProjectsArgs> options) {
        return $_field("namespaceSecurityProjects", new ProjectConnectionCgBuilder(), selection, new NamespaceSecurityProjectsArgs(), options);
    }

    /**
     * Security-filtered projects for a namespace
     */
    public QueryCgBuilder namespaceSecurityProjects(ProjectConnectionCgBuilder selection, Consumer<NamespaceSecurityProjectsArgs> options) {
        return $_field("namespaceSecurityProjects", selection, new NamespaceSecurityProjectsArgs(), options);
    }

    /**
     * Find a note. Introduced in GitLab 15.9: Status: Experiment.
     */
    public QueryCgBuilder note(Consumer<NoteCgBuilder> selection) {
        return $_field("note", new NoteCgBuilder(), selection);
    }

    /**
     * Find a note. Introduced in GitLab 15.9: Status: Experiment.
     */
    public QueryCgBuilder note(NoteCgBuilder selection) {
        return $_field("note", selection);
    }

    /**
     * Find a note. Introduced in GitLab 15.9: Status: Experiment.
     */
    public QueryCgBuilder note(Consumer<NoteCgBuilder> selection, Consumer<NoteArgs> options) {
        return $_field("note", new NoteCgBuilder(), selection, new NoteArgs(), options);
    }

    /**
     * Find a note. Introduced in GitLab 15.9: Status: Experiment.
     */
    public QueryCgBuilder note(NoteCgBuilder selection, Consumer<NoteArgs> options) {
        return $_field("note", selection, new NoteArgs(), options);
    }

    /**
     * Check if OpenBao instance is healthy and reachable. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder openbaoHealth() {
        return $_field("openbaoHealth");
    }

    /**
     * Check if OpenBao instance is healthy and reachable. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder openbaoHealth(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openbaoHealth", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit data of the instance and of the groups of the current user. Returns null when the user is not signed in. Introduced in GitLab 19.4: Status: Experiment.
     */
    public QueryCgBuilder orbit(Consumer<OrbitCgBuilder> selection) {
        return $_field("orbit", new OrbitCgBuilder(), selection);
    }

    /**
     * Orbit data of the instance and of the groups of the current user. Returns null when the user is not signed in. Introduced in GitLab 19.4: Status: Experiment.
     */
    public QueryCgBuilder orbit(OrbitCgBuilder selection) {
        return $_field("orbit", selection);
    }

    /**
     * Orbit data of the instance and of the groups of the current user. Returns null when the user is not signed in. Introduced in GitLab 19.4: Status: Experiment.
     */
    public QueryCgBuilder orbit(Consumer<OrbitCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("orbit", new OrbitCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit data of the instance and of the groups of the current user. Returns null when the user is not signed in. Introduced in GitLab 19.4: Status: Experiment.
     */
    public QueryCgBuilder orbit(OrbitCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("orbit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find an organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public QueryCgBuilder organization(Consumer<OrganizationCgBuilder> selection) {
        return $_field("organization", new OrganizationCgBuilder(), selection);
    }

    /**
     * Find an organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public QueryCgBuilder organization(OrganizationCgBuilder selection) {
        return $_field("organization", selection);
    }

    /**
     * Find an organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public QueryCgBuilder organization(Consumer<OrganizationCgBuilder> selection, Consumer<OrganizationArgs> options) {
        return $_field("organization", new OrganizationCgBuilder(), selection, new OrganizationArgs(), options);
    }

    /**
     * Find an organization. Introduced in GitLab 16.4: Status: Experiment.
     */
    public QueryCgBuilder organization(OrganizationCgBuilder selection, Consumer<OrganizationArgs> options) {
        return $_field("organization", selection, new OrganizationArgs(), options);
    }

    /**
     * List organizations. Introduced in GitLab 16.8: Status: Experiment.
     */
    public QueryCgBuilder organizations(Consumer<OrganizationConnectionCgBuilder> selection) {
        return $_field("organizations", new OrganizationConnectionCgBuilder(), selection);
    }

    /**
     * List organizations. Introduced in GitLab 16.8: Status: Experiment.
     */
    public QueryCgBuilder organizations(OrganizationConnectionCgBuilder selection) {
        return $_field("organizations", selection);
    }

    /**
     * List organizations. Introduced in GitLab 16.8: Status: Experiment.
     */
    public QueryCgBuilder organizations(Consumer<OrganizationConnectionCgBuilder> selection, Consumer<OrganizationsArgs> options) {
        return $_field("organizations", new OrganizationConnectionCgBuilder(), selection, new OrganizationsArgs(), options);
    }

    /**
     * List organizations. Introduced in GitLab 16.8: Status: Experiment.
     */
    public QueryCgBuilder organizations(OrganizationConnectionCgBuilder selection, Consumer<OrganizationsArgs> options) {
        return $_field("organizations", selection, new OrganizationsArgs(), options);
    }

    /**
     * Find a package. This field can only be resolved for one query in any single request. Returns `null` if a package has no `default` status.
     */
    public QueryCgBuilder package_(Consumer<PackageDetailsTypeCgBuilder> selection) {
        return $_field("package", new PackageDetailsTypeCgBuilder(), selection);
    }

    /**
     * Find a package. This field can only be resolved for one query in any single request. Returns `null` if a package has no `default` status.
     */
    public QueryCgBuilder package_(PackageDetailsTypeCgBuilder selection) {
        return $_field("package", selection);
    }

    /**
     * Find a package. This field can only be resolved for one query in any single request. Returns `null` if a package has no `default` status.
     */
    public QueryCgBuilder package_(Consumer<PackageDetailsTypeCgBuilder> selection, Consumer<PackageArgs> options) {
        return $_field("package", new PackageDetailsTypeCgBuilder(), selection, new PackageArgs(), options);
    }

    /**
     * Find a package. This field can only be resolved for one query in any single request. Returns `null` if a package has no `default` status.
     */
    public QueryCgBuilder package_(PackageDetailsTypeCgBuilder selection, Consumer<PackageArgs> options) {
        return $_field("package", selection, new PackageArgs(), options);
    }

    /**
     * Get multiple package metadata advisories. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder packageMetadataAdvisories(Consumer<PackageMetadataAdvisoryConnectionCgBuilder> selection) {
        return $_field("packageMetadataAdvisories", new PackageMetadataAdvisoryConnectionCgBuilder(), selection);
    }

    /**
     * Get multiple package metadata advisories. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder packageMetadataAdvisories(PackageMetadataAdvisoryConnectionCgBuilder selection) {
        return $_field("packageMetadataAdvisories", selection);
    }

    /**
     * Get multiple package metadata advisories. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder packageMetadataAdvisories(Consumer<PackageMetadataAdvisoryConnectionCgBuilder> selection, Consumer<PackageMetadataAdvisoriesArgs> options) {
        return $_field("packageMetadataAdvisories", new PackageMetadataAdvisoryConnectionCgBuilder(), selection, new PackageMetadataAdvisoriesArgs(), options);
    }

    /**
     * Get multiple package metadata advisories. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder packageMetadataAdvisories(PackageMetadataAdvisoryConnectionCgBuilder selection, Consumer<PackageMetadataAdvisoriesArgs> options) {
        return $_field("packageMetadataAdvisories", selection, new PackageMetadataAdvisoriesArgs(), options);
    }

    /**
     * Get a package metadata advisory. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder packageMetadataAdvisory(Consumer<PackageMetadataAdvisoryCgBuilder> selection) {
        return $_field("packageMetadataAdvisory", new PackageMetadataAdvisoryCgBuilder(), selection);
    }

    /**
     * Get a package metadata advisory. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder packageMetadataAdvisory(PackageMetadataAdvisoryCgBuilder selection) {
        return $_field("packageMetadataAdvisory", selection);
    }

    /**
     * Get a package metadata advisory. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder packageMetadataAdvisory(Consumer<PackageMetadataAdvisoryCgBuilder> selection, Consumer<PackageMetadataAdvisoryArgs> options) {
        return $_field("packageMetadataAdvisory", new PackageMetadataAdvisoryCgBuilder(), selection, new PackageMetadataAdvisoryArgs(), options);
    }

    /**
     * Get a package metadata advisory. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder packageMetadataAdvisory(PackageMetadataAdvisoryCgBuilder selection, Consumer<PackageMetadataAdvisoryArgs> options) {
        return $_field("packageMetadataAdvisory", selection, new PackageMetadataAdvisoryArgs(), options);
    }

    /**
     * Find a pipeline execution schedule policy test run by ID. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder pipelineExecutionSchedulePolicyTestRun(Consumer<PolicyScheduleTestRunCgBuilder> selection) {
        return $_field("pipelineExecutionSchedulePolicyTestRun", new PolicyScheduleTestRunCgBuilder(), selection);
    }

    /**
     * Find a pipeline execution schedule policy test run by ID. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder pipelineExecutionSchedulePolicyTestRun(PolicyScheduleTestRunCgBuilder selection) {
        return $_field("pipelineExecutionSchedulePolicyTestRun", selection);
    }

    /**
     * Find a pipeline execution schedule policy test run by ID. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder pipelineExecutionSchedulePolicyTestRun(Consumer<PolicyScheduleTestRunCgBuilder> selection, Consumer<PipelineExecutionSchedulePolicyTestRunArgs> options) {
        return $_field("pipelineExecutionSchedulePolicyTestRun", new PolicyScheduleTestRunCgBuilder(), selection, new PipelineExecutionSchedulePolicyTestRunArgs(), options);
    }

    /**
     * Find a pipeline execution schedule policy test run by ID. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder pipelineExecutionSchedulePolicyTestRun(PolicyScheduleTestRunCgBuilder selection, Consumer<PipelineExecutionSchedulePolicyTestRunArgs> options) {
        return $_field("pipelineExecutionSchedulePolicyTestRun", selection, new PipelineExecutionSchedulePolicyTestRunArgs(), options);
    }

    /**
     * Find a project.
     */
    public QueryCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Find a project.
     */
    public QueryCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Find a project.
     */
    public QueryCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<ProjectArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new ProjectArgs(), options);
    }

    /**
     * Find a project.
     */
    public QueryCgBuilder project(ProjectCgBuilder selection, Consumer<ProjectArgs> options) {
        return $_field("project", selection, new ProjectArgs(), options);
    }

    /**
     * Find a project compliance violation.
     */
    public QueryCgBuilder projectComplianceViolation(Consumer<ProjectComplianceViolationCgBuilder> selection) {
        return $_field("projectComplianceViolation", new ProjectComplianceViolationCgBuilder(), selection);
    }

    /**
     * Find a project compliance violation.
     */
    public QueryCgBuilder projectComplianceViolation(ProjectComplianceViolationCgBuilder selection) {
        return $_field("projectComplianceViolation", selection);
    }

    /**
     * Find a project compliance violation.
     */
    public QueryCgBuilder projectComplianceViolation(Consumer<ProjectComplianceViolationCgBuilder> selection, Consumer<ProjectComplianceViolationArgs> options) {
        return $_field("projectComplianceViolation", new ProjectComplianceViolationCgBuilder(), selection, new ProjectComplianceViolationArgs(), options);
    }

    /**
     * Find a project compliance violation.
     */
    public QueryCgBuilder projectComplianceViolation(ProjectComplianceViolationCgBuilder selection, Consumer<ProjectComplianceViolationArgs> options) {
        return $_field("projectComplianceViolation", selection, new ProjectComplianceViolationArgs(), options);
    }

    /**
     * View a specific project secret. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder projectSecret(Consumer<ProjectSecretCgBuilder> selection) {
        return $_field("projectSecret", new ProjectSecretCgBuilder(), selection);
    }

    /**
     * View a specific project secret. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder projectSecret(ProjectSecretCgBuilder selection) {
        return $_field("projectSecret", selection);
    }

    /**
     * View a specific project secret. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder projectSecret(Consumer<ProjectSecretCgBuilder> selection, Consumer<ProjectSecretArgs> options) {
        return $_field("projectSecret", new ProjectSecretCgBuilder(), selection, new ProjectSecretArgs(), options);
    }

    /**
     * View a specific project secret. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder projectSecret(ProjectSecretCgBuilder selection, Consumer<ProjectSecretArgs> options) {
        return $_field("projectSecret", selection, new ProjectSecretArgs(), options);
    }

    /**
     * List project secrets. Introduced in GitLab 17.8: Status: Experiment.
     */
    public QueryCgBuilder projectSecrets(Consumer<ProjectSecretConnectionCgBuilder> selection) {
        return $_field("projectSecrets", new ProjectSecretConnectionCgBuilder(), selection);
    }

    /**
     * List project secrets. Introduced in GitLab 17.8: Status: Experiment.
     */
    public QueryCgBuilder projectSecrets(ProjectSecretConnectionCgBuilder selection) {
        return $_field("projectSecrets", selection);
    }

    /**
     * List project secrets. Introduced in GitLab 17.8: Status: Experiment.
     */
    public QueryCgBuilder projectSecrets(Consumer<ProjectSecretConnectionCgBuilder> selection, Consumer<ProjectSecretsArgs> options) {
        return $_field("projectSecrets", new ProjectSecretConnectionCgBuilder(), selection, new ProjectSecretsArgs(), options);
    }

    /**
     * List project secrets. Introduced in GitLab 17.8: Status: Experiment.
     */
    public QueryCgBuilder projectSecrets(ProjectSecretConnectionCgBuilder selection, Consumer<ProjectSecretsArgs> options) {
        return $_field("projectSecrets", selection, new ProjectSecretsArgs(), options);
    }

    /**
     * Total number of secrets in a project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsCount() {
        return $_field("projectSecretsCount");
    }

    /**
     * Total number of secrets in a project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsCount(Consumer<ProjectSecretsCountArgs> options) {
        return $_field("projectSecretsCount", new ProjectSecretsCountArgs(), options);
    }

    /**
     * Find a project secrets manager. Introduced in GitLab 17.4: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsManager(Consumer<ProjectSecretsManagerCgBuilder> selection) {
        return $_field("projectSecretsManager", new ProjectSecretsManagerCgBuilder(), selection);
    }

    /**
     * Find a project secrets manager. Introduced in GitLab 17.4: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsManager(ProjectSecretsManagerCgBuilder selection) {
        return $_field("projectSecretsManager", selection);
    }

    /**
     * Find a project secrets manager. Introduced in GitLab 17.4: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsManager(Consumer<ProjectSecretsManagerCgBuilder> selection, Consumer<ProjectSecretsManagerArgs> options) {
        return $_field("projectSecretsManager", new ProjectSecretsManagerCgBuilder(), selection, new ProjectSecretsManagerArgs(), options);
    }

    /**
     * Find a project secrets manager. Introduced in GitLab 17.4: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsManager(ProjectSecretsManagerCgBuilder selection, Consumer<ProjectSecretsManagerArgs> options) {
        return $_field("projectSecretsManager", selection, new ProjectSecretsManagerArgs(), options);
    }

    /**
     * List project secrets that need to be rotated. Introduced in GitLab 18.5: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsNeedingRotation(Consumer<ProjectSecretConnectionCgBuilder> selection) {
        return $_field("projectSecretsNeedingRotation", new ProjectSecretConnectionCgBuilder(), selection);
    }

    /**
     * List project secrets that need to be rotated. Introduced in GitLab 18.5: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsNeedingRotation(ProjectSecretConnectionCgBuilder selection) {
        return $_field("projectSecretsNeedingRotation", selection);
    }

    /**
     * List project secrets that need to be rotated. Introduced in GitLab 18.5: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsNeedingRotation(Consumer<ProjectSecretConnectionCgBuilder> selection, Consumer<ProjectSecretsNeedingRotationArgs> options) {
        return $_field("projectSecretsNeedingRotation", new ProjectSecretConnectionCgBuilder(), selection, new ProjectSecretsNeedingRotationArgs(), options);
    }

    /**
     * List project secrets that need to be rotated. Introduced in GitLab 18.5: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsNeedingRotation(ProjectSecretConnectionCgBuilder selection, Consumer<ProjectSecretsNeedingRotationArgs> options) {
        return $_field("projectSecretsNeedingRotation", selection, new ProjectSecretsNeedingRotationArgs(), options);
    }

    /**
     * List project secrets permissions. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsPermissions(Consumer<ProjectSecretsPermissionConnectionCgBuilder> selection) {
        return $_field("projectSecretsPermissions", new ProjectSecretsPermissionConnectionCgBuilder(), selection);
    }

    /**
     * List project secrets permissions. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsPermissions(ProjectSecretsPermissionConnectionCgBuilder selection) {
        return $_field("projectSecretsPermissions", selection);
    }

    /**
     * List project secrets permissions. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsPermissions(Consumer<ProjectSecretsPermissionConnectionCgBuilder> selection, Consumer<ProjectSecretsPermissionsArgs> options) {
        return $_field("projectSecretsPermissions", new ProjectSecretsPermissionConnectionCgBuilder(), selection, new ProjectSecretsPermissionsArgs(), options);
    }

    /**
     * List project secrets permissions. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder projectSecretsPermissions(ProjectSecretsPermissionConnectionCgBuilder selection, Consumer<ProjectSecretsPermissionsArgs> options) {
        return $_field("projectSecretsPermissions", selection, new ProjectSecretsPermissionsArgs(), options);
    }

    /**
     * Find projects visible to the current user.
     */
    public QueryCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Find projects visible to the current user.
     */
    public QueryCgBuilder projects(ProjectConnectionCgBuilder selection) {
        return $_field("projects", selection);
    }

    /**
     * Find projects visible to the current user.
     */
    public QueryCgBuilder projects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", new ProjectConnectionCgBuilder(), selection, new ProjectsArgs(), options);
    }

    /**
     * Find projects visible to the current user.
     */
    public QueryCgBuilder projects(ProjectConnectionCgBuilder selection, Consumer<ProjectsArgs> options) {
        return $_field("projects", selection, new ProjectsArgs(), options);
    }

    /**
     * Information about the complexity of the GraphQL query.
     */
    public QueryCgBuilder queryComplexity(Consumer<QueryComplexityCgBuilder> selection) {
        return $_field("queryComplexity", new QueryComplexityCgBuilder(), selection);
    }

    /**
     * Information about the complexity of the GraphQL query.
     */
    public QueryCgBuilder queryComplexity(QueryComplexityCgBuilder selection) {
        return $_field("queryComplexity", selection);
    }

    /**
     * Information about the complexity of the GraphQL query.
     */
    public QueryCgBuilder queryComplexity(Consumer<QueryComplexityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("queryComplexity", new QueryComplexityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about the complexity of the GraphQL query.
     */
    public QueryCgBuilder queryComplexity(QueryComplexityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("queryComplexity", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visibility levels that are restricted on the instance. Non-administrators cannot use restricted visibility levels for groups, projects, or snippets.
     */
    public QueryCgBuilder restrictedVisibilityLevels() {
        return $_field("restrictedVisibilityLevels");
    }

    /**
     * Visibility levels that are restricted on the instance. Non-administrators cannot use restricted visibility levels for groups, projects, or snippets.
     */
    public QueryCgBuilder restrictedVisibilityLevels(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("restrictedVisibilityLevels", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find a runner.
     */
    public QueryCgBuilder runner(Consumer<CiRunnerCgBuilder> selection) {
        return $_field("runner", new CiRunnerCgBuilder(), selection);
    }

    /**
     * Find a runner.
     */
    public QueryCgBuilder runner(CiRunnerCgBuilder selection) {
        return $_field("runner", selection);
    }

    /**
     * Find a runner.
     */
    public QueryCgBuilder runner(Consumer<CiRunnerCgBuilder> selection, Consumer<RunnerArgs> options) {
        return $_field("runner", new CiRunnerCgBuilder(), selection, new RunnerArgs(), options);
    }

    /**
     * Find a runner.
     */
    public QueryCgBuilder runner(CiRunnerCgBuilder selection, Consumer<RunnerArgs> options) {
        return $_field("runner", selection, new RunnerArgs(), options);
    }

    /**
     * Supported runner platforms. Deprecated in GitLab 15.9: No longer used, use gitlab-runner documentation to learn about supported platforms.
     *
     * @deprecated No longer used, use gitlab-runner documentation to learn about supported platforms. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public QueryCgBuilder runnerPlatforms(Consumer<RunnerPlatformConnectionCgBuilder> selection) {
        return $_field("runnerPlatforms", new RunnerPlatformConnectionCgBuilder(), selection);
    }

    /**
     * Supported runner platforms. Deprecated in GitLab 15.9: No longer used, use gitlab-runner documentation to learn about supported platforms.
     *
     * @deprecated No longer used, use gitlab-runner documentation to learn about supported platforms. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public QueryCgBuilder runnerPlatforms(RunnerPlatformConnectionCgBuilder selection) {
        return $_field("runnerPlatforms", selection);
    }

    /**
     * Supported runner platforms. Deprecated in GitLab 15.9: No longer used, use gitlab-runner documentation to learn about supported platforms.
     *
     * @deprecated No longer used, use gitlab-runner documentation to learn about supported platforms. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public QueryCgBuilder runnerPlatforms(Consumer<RunnerPlatformConnectionCgBuilder> selection, Consumer<RunnerPlatformsArgs> options) {
        return $_field("runnerPlatforms", new RunnerPlatformConnectionCgBuilder(), selection, new RunnerPlatformsArgs(), options);
    }

    /**
     * Supported runner platforms. Deprecated in GitLab 15.9: No longer used, use gitlab-runner documentation to learn about supported platforms.
     *
     * @deprecated No longer used, use gitlab-runner documentation to learn about supported platforms. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public QueryCgBuilder runnerPlatforms(RunnerPlatformConnectionCgBuilder selection, Consumer<RunnerPlatformsArgs> options) {
        return $_field("runnerPlatforms", selection, new RunnerPlatformsArgs(), options);
    }

    /**
     * Runner setup instructions. Deprecated in GitLab 15.9: No longer used, use gitlab-runner documentation to learn about runner registration commands.
     *
     * @deprecated No longer used, use gitlab-runner documentation to learn about runner registration commands. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public QueryCgBuilder runnerSetup(Consumer<RunnerSetupCgBuilder> selection) {
        return $_field("runnerSetup", new RunnerSetupCgBuilder(), selection);
    }

    /**
     * Runner setup instructions. Deprecated in GitLab 15.9: No longer used, use gitlab-runner documentation to learn about runner registration commands.
     *
     * @deprecated No longer used, use gitlab-runner documentation to learn about runner registration commands. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public QueryCgBuilder runnerSetup(RunnerSetupCgBuilder selection) {
        return $_field("runnerSetup", selection);
    }

    /**
     * Runner setup instructions. Deprecated in GitLab 15.9: No longer used, use gitlab-runner documentation to learn about runner registration commands.
     *
     * @deprecated No longer used, use gitlab-runner documentation to learn about runner registration commands. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public QueryCgBuilder runnerSetup(Consumer<RunnerSetupCgBuilder> selection, Consumer<RunnerSetupArgs> options) {
        return $_field("runnerSetup", new RunnerSetupCgBuilder(), selection, new RunnerSetupArgs(), options);
    }

    /**
     * Runner setup instructions. Deprecated in GitLab 15.9: No longer used, use gitlab-runner documentation to learn about runner registration commands.
     *
     * @deprecated No longer used, use gitlab-runner documentation to learn about runner registration commands. Deprecated in GitLab 15.9.
     */
    @Deprecated
    public QueryCgBuilder runnerSetup(RunnerSetupCgBuilder selection, Consumer<RunnerSetupArgs> options) {
        return $_field("runnerSetup", selection, new RunnerSetupArgs(), options);
    }

    /**
     * Runner usage by runner. Enable the ClickHouse database backend to use this query.
     */
    public QueryCgBuilder runnerUsage(Consumer<CiRunnerUsageCgBuilder> selection) {
        return $_field("runnerUsage", new CiRunnerUsageCgBuilder(), selection);
    }

    /**
     * Runner usage by runner. Enable the ClickHouse database backend to use this query.
     */
    public QueryCgBuilder runnerUsage(CiRunnerUsageCgBuilder selection) {
        return $_field("runnerUsage", selection);
    }

    /**
     * Runner usage by runner. Enable the ClickHouse database backend to use this query.
     */
    public QueryCgBuilder runnerUsage(Consumer<CiRunnerUsageCgBuilder> selection, Consumer<RunnerUsageArgs> options) {
        return $_field("runnerUsage", new CiRunnerUsageCgBuilder(), selection, new RunnerUsageArgs(), options);
    }

    /**
     * Runner usage by runner. Enable the ClickHouse database backend to use this query.
     */
    public QueryCgBuilder runnerUsage(CiRunnerUsageCgBuilder selection, Consumer<RunnerUsageArgs> options) {
        return $_field("runnerUsage", selection, new RunnerUsageArgs(), options);
    }

    /**
     * Runner usage by project. Enable the ClickHouse database backend to use this query.
     */
    public QueryCgBuilder runnerUsageByProject(Consumer<CiRunnerUsageByProjectCgBuilder> selection) {
        return $_field("runnerUsageByProject", new CiRunnerUsageByProjectCgBuilder(), selection);
    }

    /**
     * Runner usage by project. Enable the ClickHouse database backend to use this query.
     */
    public QueryCgBuilder runnerUsageByProject(CiRunnerUsageByProjectCgBuilder selection) {
        return $_field("runnerUsageByProject", selection);
    }

    /**
     * Runner usage by project. Enable the ClickHouse database backend to use this query.
     */
    public QueryCgBuilder runnerUsageByProject(Consumer<CiRunnerUsageByProjectCgBuilder> selection, Consumer<RunnerUsageByProjectArgs> options) {
        return $_field("runnerUsageByProject", new CiRunnerUsageByProjectCgBuilder(), selection, new RunnerUsageByProjectArgs(), options);
    }

    /**
     * Runner usage by project. Enable the ClickHouse database backend to use this query.
     */
    public QueryCgBuilder runnerUsageByProject(CiRunnerUsageByProjectCgBuilder selection, Consumer<RunnerUsageByProjectArgs> options) {
        return $_field("runnerUsageByProject", selection, new RunnerUsageByProjectArgs(), options);
    }

    /**
     * Get all runners in the GitLab instance (project and shared). Access is restricted to users with administrator access.
     */
    public QueryCgBuilder runners(Consumer<CiRunnerConnectionCgBuilder> selection) {
        return $_field("runners", new CiRunnerConnectionCgBuilder(), selection);
    }

    /**
     * Get all runners in the GitLab instance (project and shared). Access is restricted to users with administrator access.
     */
    public QueryCgBuilder runners(CiRunnerConnectionCgBuilder selection) {
        return $_field("runners", selection);
    }

    /**
     * Get all runners in the GitLab instance (project and shared). Access is restricted to users with administrator access.
     */
    public QueryCgBuilder runners(Consumer<CiRunnerConnectionCgBuilder> selection, Consumer<RunnersArgs> options) {
        return $_field("runners", new CiRunnerConnectionCgBuilder(), selection, new RunnersArgs(), options);
    }

    /**
     * Get all runners in the GitLab instance (project and shared). Access is restricted to users with administrator access.
     */
    public QueryCgBuilder runners(CiRunnerConnectionCgBuilder selection, Consumer<RunnersArgs> options) {
        return $_field("runners", selection, new RunnersArgs(), options);
    }

    /**
     * List secret permissions. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder secretPermissions(Consumer<SecretPermissionConnectionCgBuilder> selection) {
        return $_field("secretPermissions", new SecretPermissionConnectionCgBuilder(), selection);
    }

    /**
     * List secret permissions. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder secretPermissions(SecretPermissionConnectionCgBuilder selection) {
        return $_field("secretPermissions", selection);
    }

    /**
     * List secret permissions. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder secretPermissions(Consumer<SecretPermissionConnectionCgBuilder> selection, Consumer<SecretPermissionsArgs> options) {
        return $_field("secretPermissions", new SecretPermissionConnectionCgBuilder(), selection, new SecretPermissionsArgs(), options);
    }

    /**
     * List secret permissions. Introduced in GitLab 17.10: Status: Experiment.
     */
    public QueryCgBuilder secretPermissions(SecretPermissionConnectionCgBuilder selection, Consumer<SecretPermissionsArgs> options) {
        return $_field("secretPermissions", selection, new SecretPermissionsArgs(), options);
    }

    /**
     * Instance-wide Secrets Manager entitlement on GitLab Self-Managed. Not available on GitLab.com, where entitlement is per top-level group. Introduced in GitLab 19.4: Status: Experiment.
     */
    public QueryCgBuilder secretsManagerInstanceEntitlement(Consumer<SecretsManagerEntitlementCgBuilder> selection) {
        return $_field("secretsManagerInstanceEntitlement", new SecretsManagerEntitlementCgBuilder(), selection);
    }

    /**
     * Instance-wide Secrets Manager entitlement on GitLab Self-Managed. Not available on GitLab.com, where entitlement is per top-level group. Introduced in GitLab 19.4: Status: Experiment.
     */
    public QueryCgBuilder secretsManagerInstanceEntitlement(SecretsManagerEntitlementCgBuilder selection) {
        return $_field("secretsManagerInstanceEntitlement", selection);
    }

    /**
     * Instance-wide Secrets Manager entitlement on GitLab Self-Managed. Not available on GitLab.com, where entitlement is per top-level group. Introduced in GitLab 19.4: Status: Experiment.
     */
    public QueryCgBuilder secretsManagerInstanceEntitlement(Consumer<SecretsManagerEntitlementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretsManagerInstanceEntitlement", new SecretsManagerEntitlementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Instance-wide Secrets Manager entitlement on GitLab Self-Managed. Not available on GitLab.com, where entitlement is per top-level group. Introduced in GitLab 19.4: Status: Experiment.
     */
    public QueryCgBuilder secretsManagerInstanceEntitlement(SecretsManagerEntitlementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretsManagerInstanceEntitlement", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security configuration for the project
     */
    public QueryCgBuilder securityConfiguration(Consumer<SecurityConfigurationCgBuilder> selection) {
        return $_field("securityConfiguration", new SecurityConfigurationCgBuilder(), selection);
    }

    /**
     * Security configuration for the project
     */
    public QueryCgBuilder securityConfiguration(SecurityConfigurationCgBuilder selection) {
        return $_field("securityConfiguration", selection);
    }

    /**
     * Security configuration for the project
     */
    public QueryCgBuilder securityConfiguration(Consumer<SecurityConfigurationCgBuilder> selection, Consumer<SecurityConfigurationArgs> options) {
        return $_field("securityConfiguration", new SecurityConfigurationCgBuilder(), selection, new SecurityConfigurationArgs(), options);
    }

    /**
     * Security configuration for the project
     */
    public QueryCgBuilder securityConfiguration(SecurityConfigurationCgBuilder selection, Consumer<SecurityConfigurationArgs> options) {
        return $_field("securityConfiguration", selection, new SecurityConfigurationArgs(), options);
    }

    /**
     * Get security scan profile by ID. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder securityScanProfile(Consumer<ScanProfileTypeCgBuilder> selection) {
        return $_field("securityScanProfile", new ScanProfileTypeCgBuilder(), selection);
    }

    /**
     * Get security scan profile by ID. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder securityScanProfile(ScanProfileTypeCgBuilder selection) {
        return $_field("securityScanProfile", selection);
    }

    /**
     * Get security scan profile by ID. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder securityScanProfile(Consumer<ScanProfileTypeCgBuilder> selection, Consumer<SecurityScanProfileArgs> options) {
        return $_field("securityScanProfile", new ScanProfileTypeCgBuilder(), selection, new SecurityScanProfileArgs(), options);
    }

    /**
     * Get security scan profile by ID. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder securityScanProfile(ScanProfileTypeCgBuilder selection, Consumer<SecurityScanProfileArgs> options) {
        return $_field("securityScanProfile", selection, new SecurityScanProfileArgs(), options);
    }

    /**
     * Configuration variables a security scan profile of the given type can set. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder securityScanProfileVariables(Consumer<SecurityScanProfileVariableCgBuilder> selection) {
        return $_field("securityScanProfileVariables", new SecurityScanProfileVariableCgBuilder(), selection);
    }

    /**
     * Configuration variables a security scan profile of the given type can set. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder securityScanProfileVariables(SecurityScanProfileVariableCgBuilder selection) {
        return $_field("securityScanProfileVariables", selection);
    }

    /**
     * Configuration variables a security scan profile of the given type can set. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder securityScanProfileVariables(Consumer<SecurityScanProfileVariableCgBuilder> selection, Consumer<SecurityScanProfileVariablesArgs> options) {
        return $_field("securityScanProfileVariables", new SecurityScanProfileVariableCgBuilder(), selection, new SecurityScanProfileVariablesArgs(), options);
    }

    /**
     * Configuration variables a security scan profile of the given type can set. Introduced in GitLab 19.5: Status: Experiment.
     */
    public QueryCgBuilder securityScanProfileVariables(SecurityScanProfileVariableCgBuilder selection, Consumer<SecurityScanProfileVariablesArgs> options) {
        return $_field("securityScanProfileVariables", selection, new SecurityScanProfileVariablesArgs(), options);
    }

    /**
     * Users within the self-managed instance who are eligible for add-ons. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder selfManagedAddOnEligibleUsers(Consumer<AddOnUserConnectionCgBuilder> selection) {
        return $_field("selfManagedAddOnEligibleUsers", new AddOnUserConnectionCgBuilder(), selection);
    }

    /**
     * Users within the self-managed instance who are eligible for add-ons. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder selfManagedAddOnEligibleUsers(AddOnUserConnectionCgBuilder selection) {
        return $_field("selfManagedAddOnEligibleUsers", selection);
    }

    /**
     * Users within the self-managed instance who are eligible for add-ons. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder selfManagedAddOnEligibleUsers(Consumer<AddOnUserConnectionCgBuilder> selection, Consumer<SelfManagedAddOnEligibleUsersArgs> options) {
        return $_field("selfManagedAddOnEligibleUsers", new AddOnUserConnectionCgBuilder(), selection, new SelfManagedAddOnEligibleUsersArgs(), options);
    }

    /**
     * Users within the self-managed instance who are eligible for add-ons. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder selfManagedAddOnEligibleUsers(AddOnUserConnectionCgBuilder selection, Consumer<SelfManagedAddOnEligibleUsersArgs> options) {
        return $_field("selfManagedAddOnEligibleUsers", selection, new SelfManagedAddOnEligibleUsersArgs(), options);
    }

    /**
     * Fields related to users within a self-managed instance that are pending role promotion approval.
     */
    public QueryCgBuilder selfManagedUsersQueuedForRolePromotion(Consumer<UsersQueuedForRolePromotionConnectionCgBuilder> selection) {
        return $_field("selfManagedUsersQueuedForRolePromotion", new UsersQueuedForRolePromotionConnectionCgBuilder(), selection);
    }

    /**
     * Fields related to users within a self-managed instance that are pending role promotion approval.
     */
    public QueryCgBuilder selfManagedUsersQueuedForRolePromotion(UsersQueuedForRolePromotionConnectionCgBuilder selection) {
        return $_field("selfManagedUsersQueuedForRolePromotion", selection);
    }

    /**
     * Fields related to users within a self-managed instance that are pending role promotion approval.
     */
    public QueryCgBuilder selfManagedUsersQueuedForRolePromotion(Consumer<UsersQueuedForRolePromotionConnectionCgBuilder> selection, Consumer<SelfManagedUsersQueuedForRolePromotionArgs> options) {
        return $_field("selfManagedUsersQueuedForRolePromotion", new UsersQueuedForRolePromotionConnectionCgBuilder(), selection, new SelfManagedUsersQueuedForRolePromotionArgs(), options);
    }

    /**
     * Fields related to users within a self-managed instance that are pending role promotion approval.
     */
    public QueryCgBuilder selfManagedUsersQueuedForRolePromotion(UsersQueuedForRolePromotionConnectionCgBuilder selection, Consumer<SelfManagedUsersQueuedForRolePromotionArgs> options) {
        return $_field("selfManagedUsersQueuedForRolePromotion", selection, new SelfManagedUsersQueuedForRolePromotionArgs(), options);
    }

    /**
     * Find Snippets visible to the current user.
     */
    public QueryCgBuilder snippets(Consumer<SnippetConnectionCgBuilder> selection) {
        return $_field("snippets", new SnippetConnectionCgBuilder(), selection);
    }

    /**
     * Find Snippets visible to the current user.
     */
    public QueryCgBuilder snippets(SnippetConnectionCgBuilder selection) {
        return $_field("snippets", selection);
    }

    /**
     * Find Snippets visible to the current user.
     */
    public QueryCgBuilder snippets(Consumer<SnippetConnectionCgBuilder> selection, Consumer<SnippetsArgs> options) {
        return $_field("snippets", new SnippetConnectionCgBuilder(), selection, new SnippetsArgs(), options);
    }

    /**
     * Find Snippets visible to the current user.
     */
    public QueryCgBuilder snippets(SnippetConnectionCgBuilder selection, Consumer<SnippetsArgs> options) {
        return $_field("snippets", selection, new SnippetsArgs(), options);
    }

    /**
     * List of SPDX licenses from the SPDX licence catalogue. Introduced in GitLab 19.1: Status: Experiment.
     */
    public QueryCgBuilder spdxLicenses(Consumer<SpdxLicenseCgBuilder> selection) {
        return $_field("spdxLicenses", new SpdxLicenseCgBuilder(), selection);
    }

    /**
     * List of SPDX licenses from the SPDX licence catalogue. Introduced in GitLab 19.1: Status: Experiment.
     */
    public QueryCgBuilder spdxLicenses(SpdxLicenseCgBuilder selection) {
        return $_field("spdxLicenses", selection);
    }

    /**
     * List of SPDX licenses from the SPDX licence catalogue. Introduced in GitLab 19.1: Status: Experiment.
     */
    public QueryCgBuilder spdxLicenses(Consumer<SpdxLicenseCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("spdxLicenses", new SpdxLicenseCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of SPDX licenses from the SPDX licence catalogue. Introduced in GitLab 19.1: Status: Experiment.
     */
    public QueryCgBuilder spdxLicenses(SpdxLicenseCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("spdxLicenses", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Finds a single default role for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.6: Status: Experiment.
     */
    public QueryCgBuilder standardRole(Consumer<StandardRoleCgBuilder> selection) {
        return $_field("standardRole", new StandardRoleCgBuilder(), selection);
    }

    /**
     * Finds a single default role for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.6: Status: Experiment.
     */
    public QueryCgBuilder standardRole(StandardRoleCgBuilder selection) {
        return $_field("standardRole", selection);
    }

    /**
     * Finds a single default role for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.6: Status: Experiment.
     */
    public QueryCgBuilder standardRole(Consumer<StandardRoleCgBuilder> selection, Consumer<StandardRoleArgs> options) {
        return $_field("standardRole", new StandardRoleCgBuilder(), selection, new StandardRoleArgs(), options);
    }

    /**
     * Finds a single default role for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.6: Status: Experiment.
     */
    public QueryCgBuilder standardRole(StandardRoleCgBuilder selection, Consumer<StandardRoleArgs> options) {
        return $_field("standardRole", selection, new StandardRoleArgs(), options);
    }

    /**
     * Default roles available for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.3: Status: Experiment.
     */
    public QueryCgBuilder standardRoles(Consumer<StandardRoleConnectionCgBuilder> selection) {
        return $_field("standardRoles", new StandardRoleConnectionCgBuilder(), selection);
    }

    /**
     * Default roles available for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.3: Status: Experiment.
     */
    public QueryCgBuilder standardRoles(StandardRoleConnectionCgBuilder selection) {
        return $_field("standardRoles", selection);
    }

    /**
     * Default roles available for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.3: Status: Experiment.
     */
    public QueryCgBuilder standardRoles(Consumer<StandardRoleConnectionCgBuilder> selection, Consumer<StandardRolesArgs> options) {
        return $_field("standardRoles", new StandardRoleConnectionCgBuilder(), selection, new StandardRolesArgs(), options);
    }

    /**
     * Default roles available for the instance. Available only for GitLab Self-Managed. Introduced in GitLab 17.3: Status: Experiment.
     */
    public QueryCgBuilder standardRoles(StandardRoleConnectionCgBuilder selection, Consumer<StandardRolesArgs> options) {
        return $_field("standardRoles", selection, new StandardRolesArgs(), options);
    }

    /**
     * Fields related to entries in future subscriptions.
     */
    public QueryCgBuilder subscriptionFutureEntries(Consumer<SubscriptionFutureEntryConnectionCgBuilder> selection) {
        return $_field("subscriptionFutureEntries", new SubscriptionFutureEntryConnectionCgBuilder(), selection);
    }

    /**
     * Fields related to entries in future subscriptions.
     */
    public QueryCgBuilder subscriptionFutureEntries(SubscriptionFutureEntryConnectionCgBuilder selection) {
        return $_field("subscriptionFutureEntries", selection);
    }

    /**
     * Fields related to entries in future subscriptions.
     */
    public QueryCgBuilder subscriptionFutureEntries(Consumer<SubscriptionFutureEntryConnectionCgBuilder> selection, Consumer<SubscriptionFutureEntriesArgs> options) {
        return $_field("subscriptionFutureEntries", new SubscriptionFutureEntryConnectionCgBuilder(), selection, new SubscriptionFutureEntriesArgs(), options);
    }

    /**
     * Fields related to entries in future subscriptions.
     */
    public QueryCgBuilder subscriptionFutureEntries(SubscriptionFutureEntryConnectionCgBuilder selection, Consumer<SubscriptionFutureEntriesArgs> options) {
        return $_field("subscriptionFutureEntries", selection, new SubscriptionFutureEntriesArgs(), options);
    }

    /**
     * Usage data of consumables under the subscription. Introduced in GitLab 18.5: Status: Experiment.
     */
    public QueryCgBuilder subscriptionUsage(Consumer<GitlabSubscriptionUsageCgBuilder> selection) {
        return $_field("subscriptionUsage", new GitlabSubscriptionUsageCgBuilder(), selection);
    }

    /**
     * Usage data of consumables under the subscription. Introduced in GitLab 18.5: Status: Experiment.
     */
    public QueryCgBuilder subscriptionUsage(GitlabSubscriptionUsageCgBuilder selection) {
        return $_field("subscriptionUsage", selection);
    }

    /**
     * Usage data of consumables under the subscription. Introduced in GitLab 18.5: Status: Experiment.
     */
    public QueryCgBuilder subscriptionUsage(Consumer<GitlabSubscriptionUsageCgBuilder> selection, Consumer<SubscriptionUsageArgs> options) {
        return $_field("subscriptionUsage", new GitlabSubscriptionUsageCgBuilder(), selection, new SubscriptionUsageArgs(), options);
    }

    /**
     * Usage data of consumables under the subscription. Introduced in GitLab 18.5: Status: Experiment.
     */
    public QueryCgBuilder subscriptionUsage(GitlabSubscriptionUsageCgBuilder selection, Consumer<SubscriptionUsageArgs> options) {
        return $_field("subscriptionUsage", selection, new SubscriptionUsageArgs(), options);
    }

    /**
     * Find a synthetic note Introduced in GitLab 15.9: Status: Experiment.
     */
    public QueryCgBuilder syntheticNote(Consumer<NoteCgBuilder> selection) {
        return $_field("syntheticNote", new NoteCgBuilder(), selection);
    }

    /**
     * Find a synthetic note Introduced in GitLab 15.9: Status: Experiment.
     */
    public QueryCgBuilder syntheticNote(NoteCgBuilder selection) {
        return $_field("syntheticNote", selection);
    }

    /**
     * Find a synthetic note Introduced in GitLab 15.9: Status: Experiment.
     */
    public QueryCgBuilder syntheticNote(Consumer<NoteCgBuilder> selection, Consumer<SyntheticNoteArgs> options) {
        return $_field("syntheticNote", new NoteCgBuilder(), selection, new SyntheticNoteArgs(), options);
    }

    /**
     * Find a synthetic note Introduced in GitLab 15.9: Status: Experiment.
     */
    public QueryCgBuilder syntheticNote(NoteCgBuilder selection, Consumer<SyntheticNoteArgs> options) {
        return $_field("syntheticNote", selection, new SyntheticNoteArgs(), options);
    }

    /**
     * Find timelogs visible to the current user.
     */
    public QueryCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection);
    }

    /**
     * Find timelogs visible to the current user.
     */
    public QueryCgBuilder timelogs(TimelogConnectionCgBuilder selection) {
        return $_field("timelogs", selection);
    }

    /**
     * Find timelogs visible to the current user.
     */
    public QueryCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection, new TimelogsArgs(), options);
    }

    /**
     * Find timelogs visible to the current user.
     */
    public QueryCgBuilder timelogs(TimelogConnectionCgBuilder selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", selection, new TimelogsArgs(), options);
    }

    /**
     * Retrieve a single to-do item
     */
    public QueryCgBuilder todo(Consumer<TodoCgBuilder> selection) {
        return $_field("todo", new TodoCgBuilder(), selection);
    }

    /**
     * Retrieve a single to-do item
     */
    public QueryCgBuilder todo(TodoCgBuilder selection) {
        return $_field("todo", selection);
    }

    /**
     * Retrieve a single to-do item
     */
    public QueryCgBuilder todo(Consumer<TodoCgBuilder> selection, Consumer<TodoArgs> options) {
        return $_field("todo", new TodoCgBuilder(), selection, new TodoArgs(), options);
    }

    /**
     * Retrieve a single to-do item
     */
    public QueryCgBuilder todo(TodoCgBuilder selection, Consumer<TodoArgs> options) {
        return $_field("todo", selection, new TodoArgs(), options);
    }

    /**
     * Find project topics.
     */
    public QueryCgBuilder topics(Consumer<TopicConnectionCgBuilder> selection) {
        return $_field("topics", new TopicConnectionCgBuilder(), selection);
    }

    /**
     * Find project topics.
     */
    public QueryCgBuilder topics(TopicConnectionCgBuilder selection) {
        return $_field("topics", selection);
    }

    /**
     * Find project topics.
     */
    public QueryCgBuilder topics(Consumer<TopicConnectionCgBuilder> selection, Consumer<TopicsArgs> options) {
        return $_field("topics", new TopicConnectionCgBuilder(), selection, new TopicsArgs(), options);
    }

    /**
     * Find project topics.
     */
    public QueryCgBuilder topics(TopicConnectionCgBuilder selection, Consumer<TopicsArgs> options) {
        return $_field("topics", selection, new TopicsArgs(), options);
    }

    /**
     * Usage data for trial subscriptions. Introduced in GitLab 18.9: Status: Experiment.
     */
    public QueryCgBuilder trialUsage(Consumer<GitlabTrialUsageCgBuilder> selection) {
        return $_field("trialUsage", new GitlabTrialUsageCgBuilder(), selection);
    }

    /**
     * Usage data for trial subscriptions. Introduced in GitLab 18.9: Status: Experiment.
     */
    public QueryCgBuilder trialUsage(GitlabTrialUsageCgBuilder selection) {
        return $_field("trialUsage", selection);
    }

    /**
     * Usage data for trial subscriptions. Introduced in GitLab 18.9: Status: Experiment.
     */
    public QueryCgBuilder trialUsage(Consumer<GitlabTrialUsageCgBuilder> selection, Consumer<TrialUsageArgs> options) {
        return $_field("trialUsage", new GitlabTrialUsageCgBuilder(), selection, new TrialUsageArgs(), options);
    }

    /**
     * Usage data for trial subscriptions. Introduced in GitLab 18.9: Status: Experiment.
     */
    public QueryCgBuilder trialUsage(GitlabTrialUsageCgBuilder selection, Consumer<TrialUsageArgs> options) {
        return $_field("trialUsage", selection, new TrialUsageArgs(), options);
    }

    /**
     * Get statistics on the instance.
     */
    public QueryCgBuilder usageTrendsMeasurements(Consumer<UsageTrendsMeasurementConnectionCgBuilder> selection) {
        return $_field("usageTrendsMeasurements", new UsageTrendsMeasurementConnectionCgBuilder(), selection);
    }

    /**
     * Get statistics on the instance.
     */
    public QueryCgBuilder usageTrendsMeasurements(UsageTrendsMeasurementConnectionCgBuilder selection) {
        return $_field("usageTrendsMeasurements", selection);
    }

    /**
     * Get statistics on the instance.
     */
    public QueryCgBuilder usageTrendsMeasurements(Consumer<UsageTrendsMeasurementConnectionCgBuilder> selection, Consumer<UsageTrendsMeasurementsArgs> options) {
        return $_field("usageTrendsMeasurements", new UsageTrendsMeasurementConnectionCgBuilder(), selection, new UsageTrendsMeasurementsArgs(), options);
    }

    /**
     * Get statistics on the instance.
     */
    public QueryCgBuilder usageTrendsMeasurements(UsageTrendsMeasurementConnectionCgBuilder selection, Consumer<UsageTrendsMeasurementsArgs> options) {
        return $_field("usageTrendsMeasurements", selection, new UsageTrendsMeasurementsArgs(), options);
    }

    /**
     * Find a user.
     */
    public QueryCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * Find a user.
     */
    public QueryCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * Find a user.
     */
    public QueryCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<UserArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new UserArgs(), options);
    }

    /**
     * Find a user.
     */
    public QueryCgBuilder user(UserCoreCgBuilder selection, Consumer<UserArgs> options) {
        return $_field("user", selection, new UserArgs(), options);
    }

    /**
     * Find users.
     */
    public QueryCgBuilder users(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("users", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * Find users.
     */
    public QueryCgBuilder users(UserCoreConnectionCgBuilder selection) {
        return $_field("users", selection);
    }

    /**
     * Find users.
     */
    public QueryCgBuilder users(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<UsersArgs> options) {
        return $_field("users", new UserCoreConnectionCgBuilder(), selection, new UsersArgs(), options);
    }

    /**
     * Find users.
     */
    public QueryCgBuilder users(UserCoreConnectionCgBuilder selection, Consumer<UsersArgs> options) {
        return $_field("users", selection, new UsersArgs(), options);
    }

    /**
     * Find a container virtual registry. Returns null if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesContainerRegistry(Consumer<ContainerRegistryDetailsCgBuilder> selection) {
        return $_field("virtualRegistriesContainerRegistry", new ContainerRegistryDetailsCgBuilder(), selection);
    }

    /**
     * Find a container virtual registry. Returns null if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesContainerRegistry(ContainerRegistryDetailsCgBuilder selection) {
        return $_field("virtualRegistriesContainerRegistry", selection);
    }

    /**
     * Find a container virtual registry. Returns null if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesContainerRegistry(Consumer<ContainerRegistryDetailsCgBuilder> selection, Consumer<VirtualRegistriesContainerRegistryArgs> options) {
        return $_field("virtualRegistriesContainerRegistry", new ContainerRegistryDetailsCgBuilder(), selection, new VirtualRegistriesContainerRegistryArgs(), options);
    }

    /**
     * Find a container virtual registry. Returns null if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesContainerRegistry(ContainerRegistryDetailsCgBuilder selection, Consumer<VirtualRegistriesContainerRegistryArgs> options) {
        return $_field("virtualRegistriesContainerRegistry", selection, new VirtualRegistriesContainerRegistryArgs(), options);
    }

    /**
     * Finds a container upstream registry with details. Returns `null` if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesContainerUpstream(Consumer<ContainerUpstreamDetailsCgBuilder> selection) {
        return $_field("virtualRegistriesContainerUpstream", new ContainerUpstreamDetailsCgBuilder(), selection);
    }

    /**
     * Finds a container upstream registry with details. Returns `null` if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesContainerUpstream(ContainerUpstreamDetailsCgBuilder selection) {
        return $_field("virtualRegistriesContainerUpstream", selection);
    }

    /**
     * Finds a container upstream registry with details. Returns `null` if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesContainerUpstream(Consumer<ContainerUpstreamDetailsCgBuilder> selection, Consumer<VirtualRegistriesContainerUpstreamArgs> options) {
        return $_field("virtualRegistriesContainerUpstream", new ContainerUpstreamDetailsCgBuilder(), selection, new VirtualRegistriesContainerUpstreamArgs(), options);
    }

    /**
     * Finds a container upstream registry with details. Returns `null` if the `container_virtual_registries` feature flag is disabled. Introduced in GitLab 18.7: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesContainerUpstream(ContainerUpstreamDetailsCgBuilder selection, Consumer<VirtualRegistriesContainerUpstreamArgs> options) {
        return $_field("virtualRegistriesContainerUpstream", selection, new VirtualRegistriesContainerUpstreamArgs(), options);
    }

    /**
     * Find a Maven virtual registry. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesPackagesMavenRegistry(Consumer<MavenRegistryDetailsCgBuilder> selection) {
        return $_field("virtualRegistriesPackagesMavenRegistry", new MavenRegistryDetailsCgBuilder(), selection);
    }

    /**
     * Find a Maven virtual registry. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesPackagesMavenRegistry(MavenRegistryDetailsCgBuilder selection) {
        return $_field("virtualRegistriesPackagesMavenRegistry", selection);
    }

    /**
     * Find a Maven virtual registry. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesPackagesMavenRegistry(Consumer<MavenRegistryDetailsCgBuilder> selection, Consumer<VirtualRegistriesPackagesMavenRegistryArgs> options) {
        return $_field("virtualRegistriesPackagesMavenRegistry", new MavenRegistryDetailsCgBuilder(), selection, new VirtualRegistriesPackagesMavenRegistryArgs(), options);
    }

    /**
     * Find a Maven virtual registry. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesPackagesMavenRegistry(MavenRegistryDetailsCgBuilder selection, Consumer<VirtualRegistriesPackagesMavenRegistryArgs> options) {
        return $_field("virtualRegistriesPackagesMavenRegistry", selection, new VirtualRegistriesPackagesMavenRegistryArgs(), options);
    }

    /**
     * Find a Maven upstream registry. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesPackagesMavenUpstream(Consumer<MavenUpstreamDetailsCgBuilder> selection) {
        return $_field("virtualRegistriesPackagesMavenUpstream", new MavenUpstreamDetailsCgBuilder(), selection);
    }

    /**
     * Find a Maven upstream registry. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesPackagesMavenUpstream(MavenUpstreamDetailsCgBuilder selection) {
        return $_field("virtualRegistriesPackagesMavenUpstream", selection);
    }

    /**
     * Find a Maven upstream registry. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesPackagesMavenUpstream(Consumer<MavenUpstreamDetailsCgBuilder> selection, Consumer<VirtualRegistriesPackagesMavenUpstreamArgs> options) {
        return $_field("virtualRegistriesPackagesMavenUpstream", new MavenUpstreamDetailsCgBuilder(), selection, new VirtualRegistriesPackagesMavenUpstreamArgs(), options);
    }

    /**
     * Find a Maven upstream registry. Returns null if the `maven_virtual_registry` feature flag is disabled. Introduced in GitLab 18.6: Status: Experiment.
     */
    public QueryCgBuilder virtualRegistriesPackagesMavenUpstream(MavenUpstreamDetailsCgBuilder selection, Consumer<VirtualRegistriesPackagesMavenUpstreamArgs> options) {
        return $_field("virtualRegistriesPackagesMavenUpstream", selection, new VirtualRegistriesPackagesMavenUpstreamArgs(), options);
    }

    /**
     * Vulnerabilities reported on projects on the current user's instance security dashboard.
     */
    public QueryCgBuilder vulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection) {
        return $_field("vulnerabilities", new VulnerabilityConnectionCgBuilder(), selection);
    }

    /**
     * Vulnerabilities reported on projects on the current user's instance security dashboard.
     */
    public QueryCgBuilder vulnerabilities(VulnerabilityConnectionCgBuilder selection) {
        return $_field("vulnerabilities", selection);
    }

    /**
     * Vulnerabilities reported on projects on the current user's instance security dashboard.
     */
    public QueryCgBuilder vulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection, Consumer<VulnerabilitiesArgs> options) {
        return $_field("vulnerabilities", new VulnerabilityConnectionCgBuilder(), selection, new VulnerabilitiesArgs(), options);
    }

    /**
     * Vulnerabilities reported on projects on the current user's instance security dashboard.
     */
    public QueryCgBuilder vulnerabilities(VulnerabilityConnectionCgBuilder selection, Consumer<VulnerabilitiesArgs> options) {
        return $_field("vulnerabilities", selection, new VulnerabilitiesArgs(), options);
    }

    /**
     * The historical number of vulnerabilities per day for the projects on the current user's instance security dashboard.
     */
    public QueryCgBuilder vulnerabilitiesCountByDay(Consumer<VulnerabilitiesCountByDayConnectionCgBuilder> selection) {
        return $_field("vulnerabilitiesCountByDay", new VulnerabilitiesCountByDayConnectionCgBuilder(), selection);
    }

    /**
     * The historical number of vulnerabilities per day for the projects on the current user's instance security dashboard.
     */
    public QueryCgBuilder vulnerabilitiesCountByDay(VulnerabilitiesCountByDayConnectionCgBuilder selection) {
        return $_field("vulnerabilitiesCountByDay", selection);
    }

    /**
     * The historical number of vulnerabilities per day for the projects on the current user's instance security dashboard.
     */
    public QueryCgBuilder vulnerabilitiesCountByDay(Consumer<VulnerabilitiesCountByDayConnectionCgBuilder> selection, Consumer<VulnerabilitiesCountByDayArgs> options) {
        return $_field("vulnerabilitiesCountByDay", new VulnerabilitiesCountByDayConnectionCgBuilder(), selection, new VulnerabilitiesCountByDayArgs(), options);
    }

    /**
     * The historical number of vulnerabilities per day for the projects on the current user's instance security dashboard.
     */
    public QueryCgBuilder vulnerabilitiesCountByDay(VulnerabilitiesCountByDayConnectionCgBuilder selection, Consumer<VulnerabilitiesCountByDayArgs> options) {
        return $_field("vulnerabilitiesCountByDay", selection, new VulnerabilitiesCountByDayArgs(), options);
    }

    /**
     * Find a vulnerability.
     */
    public QueryCgBuilder vulnerability(Consumer<VulnerabilityCgBuilder> selection) {
        return $_field("vulnerability", new VulnerabilityCgBuilder(), selection);
    }

    /**
     * Find a vulnerability.
     */
    public QueryCgBuilder vulnerability(VulnerabilityCgBuilder selection) {
        return $_field("vulnerability", selection);
    }

    /**
     * Find a vulnerability.
     */
    public QueryCgBuilder vulnerability(Consumer<VulnerabilityCgBuilder> selection, Consumer<VulnerabilityArgs> options) {
        return $_field("vulnerability", new VulnerabilityCgBuilder(), selection, new VulnerabilityArgs(), options);
    }

    /**
     * Find a vulnerability.
     */
    public QueryCgBuilder vulnerability(VulnerabilityCgBuilder selection, Consumer<VulnerabilityArgs> options) {
        return $_field("vulnerability", selection, new VulnerabilityArgs(), options);
    }

    /**
     * Find a wiki page. Introduced in GitLab 17.6: Status: Experiment.
     */
    public QueryCgBuilder wikiPage(Consumer<WikiPageCgBuilder> selection) {
        return $_field("wikiPage", new WikiPageCgBuilder(), selection);
    }

    /**
     * Find a wiki page. Introduced in GitLab 17.6: Status: Experiment.
     */
    public QueryCgBuilder wikiPage(WikiPageCgBuilder selection) {
        return $_field("wikiPage", selection);
    }

    /**
     * Find a wiki page. Introduced in GitLab 17.6: Status: Experiment.
     */
    public QueryCgBuilder wikiPage(Consumer<WikiPageCgBuilder> selection, Consumer<WikiPageArgs> options) {
        return $_field("wikiPage", new WikiPageCgBuilder(), selection, new WikiPageArgs(), options);
    }

    /**
     * Find a wiki page. Introduced in GitLab 17.6: Status: Experiment.
     */
    public QueryCgBuilder wikiPage(WikiPageCgBuilder selection, Consumer<WikiPageArgs> options) {
        return $_field("wikiPage", selection, new WikiPageArgs(), options);
    }

    /**
     * Find a work item. Introduced in GitLab 15.1: Status: Experiment.
     */
    public QueryCgBuilder workItem(Consumer<WorkItemCgBuilder> selection) {
        return $_field("workItem", new WorkItemCgBuilder(), selection);
    }

    /**
     * Find a work item. Introduced in GitLab 15.1: Status: Experiment.
     */
    public QueryCgBuilder workItem(WorkItemCgBuilder selection) {
        return $_field("workItem", selection);
    }

    /**
     * Find a work item. Introduced in GitLab 15.1: Status: Experiment.
     */
    public QueryCgBuilder workItem(Consumer<WorkItemCgBuilder> selection, Consumer<WorkItemArgs> options) {
        return $_field("workItem", new WorkItemCgBuilder(), selection, new WorkItemArgs(), options);
    }

    /**
     * Find a work item. Introduced in GitLab 15.1: Status: Experiment.
     */
    public QueryCgBuilder workItem(WorkItemCgBuilder selection, Consumer<WorkItemArgs> options) {
        return $_field("workItem", selection, new WorkItemArgs(), options);
    }

    /**
     * Allowed work item statuses from the root groups the current user belongs to. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder workItemAllowedStatuses(Consumer<WorkItemStatusConnectionCgBuilder> selection) {
        return $_field("workItemAllowedStatuses", new WorkItemStatusConnectionCgBuilder(), selection);
    }

    /**
     * Allowed work item statuses from the root groups the current user belongs to. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder workItemAllowedStatuses(WorkItemStatusConnectionCgBuilder selection) {
        return $_field("workItemAllowedStatuses", selection);
    }

    /**
     * Allowed work item statuses from the root groups the current user belongs to. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder workItemAllowedStatuses(Consumer<WorkItemStatusConnectionCgBuilder> selection, Consumer<WorkItemAllowedStatusesArgs> options) {
        return $_field("workItemAllowedStatuses", new WorkItemStatusConnectionCgBuilder(), selection, new WorkItemAllowedStatusesArgs(), options);
    }

    /**
     * Allowed work item statuses from the root groups the current user belongs to. Introduced in GitLab 18.4: Status: Experiment.
     */
    public QueryCgBuilder workItemAllowedStatuses(WorkItemStatusConnectionCgBuilder selection, Consumer<WorkItemAllowedStatusesArgs> options) {
        return $_field("workItemAllowedStatuses", selection, new WorkItemAllowedStatusesArgs(), options);
    }

    /**
     * Find a work item description template. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder workItemDescriptionTemplateContent(Consumer<WorkItemDescriptionTemplateCgBuilder> selection) {
        return $_field("workItemDescriptionTemplateContent", new WorkItemDescriptionTemplateCgBuilder(), selection);
    }

    /**
     * Find a work item description template. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder workItemDescriptionTemplateContent(WorkItemDescriptionTemplateCgBuilder selection) {
        return $_field("workItemDescriptionTemplateContent", selection);
    }

    /**
     * Find a work item description template. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder workItemDescriptionTemplateContent(Consumer<WorkItemDescriptionTemplateCgBuilder> selection, Consumer<WorkItemDescriptionTemplateContentArgs> options) {
        return $_field("workItemDescriptionTemplateContent", new WorkItemDescriptionTemplateCgBuilder(), selection, new WorkItemDescriptionTemplateContentArgs(), options);
    }

    /**
     * Find a work item description template. Introduced in GitLab 17.9: Status: Experiment.
     */
    public QueryCgBuilder workItemDescriptionTemplateContent(WorkItemDescriptionTemplateCgBuilder selection, Consumer<WorkItemDescriptionTemplateContentArgs> options) {
        return $_field("workItemDescriptionTemplateContent", selection, new WorkItemDescriptionTemplateContentArgs(), options);
    }

    /**
     * Available icon definitions for work item types. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder workItemTypeIconDefinitions(Consumer<WorkItemTypeIconDefinitionCgBuilder> selection) {
        return $_field("workItemTypeIconDefinitions", new WorkItemTypeIconDefinitionCgBuilder(), selection);
    }

    /**
     * Available icon definitions for work item types. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder workItemTypeIconDefinitions(WorkItemTypeIconDefinitionCgBuilder selection) {
        return $_field("workItemTypeIconDefinitions", selection);
    }

    /**
     * Available icon definitions for work item types. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder workItemTypeIconDefinitions(Consumer<WorkItemTypeIconDefinitionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemTypeIconDefinitions", new WorkItemTypeIconDefinitionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Available icon definitions for work item types. Introduced in GitLab 18.10: Status: Experiment.
     */
    public QueryCgBuilder workItemTypeIconDefinitions(WorkItemTypeIconDefinitionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemTypeIconDefinitions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Find work items by their reference. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder workItemsByReference(Consumer<WorkItemConnectionCgBuilder> selection) {
        return $_field("workItemsByReference", new WorkItemConnectionCgBuilder(), selection);
    }

    /**
     * Find work items by their reference. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder workItemsByReference(WorkItemConnectionCgBuilder selection) {
        return $_field("workItemsByReference", selection);
    }

    /**
     * Find work items by their reference. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder workItemsByReference(Consumer<WorkItemConnectionCgBuilder> selection, Consumer<WorkItemsByReferenceArgs> options) {
        return $_field("workItemsByReference", new WorkItemConnectionCgBuilder(), selection, new WorkItemsByReferenceArgs(), options);
    }

    /**
     * Find work items by their reference. Introduced in GitLab 16.7: Status: Experiment.
     */
    public QueryCgBuilder workItemsByReference(WorkItemConnectionCgBuilder selection, Consumer<WorkItemsByReferenceArgs> options) {
        return $_field("workItemsByReference", selection, new WorkItemsByReferenceArgs(), options);
    }

    /**
     * Find a workspace.
     */
    public QueryCgBuilder workspace(Consumer<WorkspaceCgBuilder> selection) {
        return $_field("workspace", new WorkspaceCgBuilder(), selection);
    }

    /**
     * Find a workspace.
     */
    public QueryCgBuilder workspace(WorkspaceCgBuilder selection) {
        return $_field("workspace", selection);
    }

    /**
     * Find a workspace.
     */
    public QueryCgBuilder workspace(Consumer<WorkspaceCgBuilder> selection, Consumer<WorkspaceArgs> options) {
        return $_field("workspace", new WorkspaceCgBuilder(), selection, new WorkspaceArgs(), options);
    }

    /**
     * Find a workspace.
     */
    public QueryCgBuilder workspace(WorkspaceCgBuilder selection, Consumer<WorkspaceArgs> options) {
        return $_field("workspace", selection, new WorkspaceArgs(), options);
    }

    /**
     * Find workspaces across the entire instance. This field is only available to instance admins, it will return an empty result for all non-admins.
     */
    public QueryCgBuilder workspaces(Consumer<WorkspaceConnectionCgBuilder> selection) {
        return $_field("workspaces", new WorkspaceConnectionCgBuilder(), selection);
    }

    /**
     * Find workspaces across the entire instance. This field is only available to instance admins, it will return an empty result for all non-admins.
     */
    public QueryCgBuilder workspaces(WorkspaceConnectionCgBuilder selection) {
        return $_field("workspaces", selection);
    }

    /**
     * Find workspaces across the entire instance. This field is only available to instance admins, it will return an empty result for all non-admins.
     */
    public QueryCgBuilder workspaces(Consumer<WorkspaceConnectionCgBuilder> selection, Consumer<WorkspacesArgs> options) {
        return $_field("workspaces", new WorkspaceConnectionCgBuilder(), selection, new WorkspacesArgs(), options);
    }

    /**
     * Find workspaces across the entire instance. This field is only available to instance admins, it will return an empty result for all non-admins.
     */
    public QueryCgBuilder workspaces(WorkspaceConnectionCgBuilder selection, Consumer<WorkspacesArgs> options) {
        return $_field("workspaces", selection, new WorkspacesArgs(), options);
    }

    /**
     * Arguments of <code>abuseReport</code>. The required ones are always parameters of the method.
     */
    public static class AbuseReportArgs extends CgFieldBuilder<AbuseReportArgs> {

        public AbuseReportArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the abuse report.
         */
        public AbuseReportArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the abuse report.
         */
        public AbuseReportArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>addOnPurchases</code>. The required ones are always parameters of the method.
     */
    public static class AddOnPurchasesArgs extends CgFieldBuilder<AddOnPurchasesArgs> {

        public AddOnPurchasesArgs $_addAllArgs() {
            $_arg("namespaceId");
            return this;
        }

        /**
         * ID of namespace that the add-ons were purchased for.
         */
        public AddOnPurchasesArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * ID of namespace that the add-ons were purchased for.
         */
        public AddOnPurchasesArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }
    }

    /**
     * Arguments of <code>adminDuoAvailabilityNamespaces</code>. The required ones are always parameters of the method.
     */
    public static class AdminDuoAvailabilityNamespacesArgs extends CgFieldBuilder<AdminDuoAvailabilityNamespacesArgs> {

        public AdminDuoAvailabilityNamespacesArgs $_addAllArgs() {
            $_arg("parentId");
            $_arg("includeDescendants");
            $_arg("adminLocked");
            $_arg("duoAvailability");
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Restrict the list to descendants of the given group.
         */
        public AdminDuoAvailabilityNamespacesArgs parentId() {
            return $_arg("parentId");
        }

        /**
         * Restrict the list to descendants of the given group.
         */
        public AdminDuoAvailabilityNamespacesArgs parentId(Consumer<CgArgBuilder> options) {
            return $_arg("parentId", options);
        }

        /**
         * Include all descendants, not just direct children, of the parent group.
         */
        public AdminDuoAvailabilityNamespacesArgs includeDescendants() {
            return $_arg("includeDescendants");
        }

        /**
         * Include all descendants, not just direct children, of the parent group.
         */
        public AdminDuoAvailabilityNamespacesArgs includeDescendants(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendants", options);
        }

        /**
         * Filter to groups that are (or are not) the introducer of an admin lock.
         */
        public AdminDuoAvailabilityNamespacesArgs adminLocked() {
            return $_arg("adminLocked");
        }

        /**
         * Filter to groups that are (or are not) the introducer of an admin lock.
         */
        public AdminDuoAvailabilityNamespacesArgs adminLocked(Consumer<CgArgBuilder> options) {
            return $_arg("adminLocked", options);
        }

        /**
         * Filter to groups whose effective availability is one of these values.
         */
        public AdminDuoAvailabilityNamespacesArgs duoAvailability() {
            return $_arg("duoAvailability");
        }

        /**
         * Filter to groups whose effective availability is one of these values.
         */
        public AdminDuoAvailabilityNamespacesArgs duoAvailability(Consumer<CgArgBuilder> options) {
            return $_arg("duoAvailability", options);
        }

        /**
         * Filter groups by name or full path.
         */
        public AdminDuoAvailabilityNamespacesArgs search() {
            return $_arg("search");
        }

        /**
         * Filter groups by name or full path.
         */
        public AdminDuoAvailabilityNamespacesArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AdminDuoAvailabilityNamespacesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AdminDuoAvailabilityNamespacesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AdminDuoAvailabilityNamespacesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AdminDuoAvailabilityNamespacesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AdminDuoAvailabilityNamespacesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AdminDuoAvailabilityNamespacesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AdminDuoAvailabilityNamespacesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AdminDuoAvailabilityNamespacesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>adminGroups</code>. The required ones are always parameters of the method.
     */
    public static class AdminGroupsArgs extends CgFieldBuilder<AdminGroupsArgs> {

        public AdminGroupsArgs $_addAllArgs() {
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
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter groups by IDs.
         */
        public AdminGroupsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter groups by IDs.
         */
        public AdminGroupsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public AdminGroupsArgs not() {
            return $_arg("not");
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public AdminGroupsArgs not(Consumer<BaseGroupsResolverNegatedParamsCgBuilder> selection) {
            return $_arg("not", new BaseGroupsResolverNegatedParamsCgBuilder(), selection);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public AdminGroupsArgs not(Consumer<BaseGroupsResolverNegatedParamsCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new BaseGroupsResolverNegatedParamsCgBuilder(), selection, options);
        }

        /**
         * Only include top-level groups.
         */
        public AdminGroupsArgs topLevelOnly() {
            return $_arg("topLevelOnly");
        }

        /**
         * Only include top-level groups.
         */
        public AdminGroupsArgs topLevelOnly(Consumer<CgArgBuilder> options) {
            return $_arg("topLevelOnly", options);
        }

        /**
         * Only include groups where the current user has an owner role.
         */
        public AdminGroupsArgs ownedOnly() {
            return $_arg("ownedOnly");
        }

        /**
         * Only include groups where the current user has an owner role.
         */
        public AdminGroupsArgs ownedOnly(Consumer<CgArgBuilder> options) {
            return $_arg("ownedOnly", options);
        }

        /**
         * Search query for group name or group full path.
         */
        public AdminGroupsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for group name or group full path.
         */
        public AdminGroupsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Use `similarity` to rank results by closeness to `search`. `similarity` applies only when `search` is given and results are already scoped to the current user's memberships, such as with `ownedOnly: true` or `allAvailable: false`. Filtering by `visibilityLevel` to public or internal groups only disables `similarity`, because the results are then no longer scoped by membership. Results fall back to `id_desc` when `similarity` does not apply.
         */
        public AdminGroupsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Use `similarity` to rank results by closeness to `search`. `similarity` applies only when `search` is given and results are already scoped to the current user's memberships, such as with `ownedOnly: true` or `allAvailable: false`. Filtering by `visibilityLevel` to public or internal groups only disables `similarity`, because the results are then no longer scoped by membership. Results fall back to `id_desc` when `similarity` does not apply.
         */
        public AdminGroupsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Full path of the parent group.
         */
        public AdminGroupsArgs parentPath() {
            return $_arg("parentPath");
        }

        /**
         * Full path of the parent group.
         */
        public AdminGroupsArgs parentPath(Consumer<CgArgBuilder> options) {
            return $_arg("parentPath", options);
        }

        /**
         * Include descendant groups of the group given in `parentPath`. Ignored unless `parentPath` is also provided.
         */
        public AdminGroupsArgs includeSubgroups() {
            return $_arg("includeSubgroups");
        }

        /**
         * Include descendant groups of the group given in `parentPath`. Ignored unless `parentPath` is also provided.
         */
        public AdminGroupsArgs includeSubgroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeSubgroups", options);
        }

        /**
         * Filter groups by visibility level.
         */
        public AdminGroupsArgs visibilityLevel() {
            return $_arg("visibilityLevel");
        }

        /**
         * Filter groups by visibility level.
         */
        public AdminGroupsArgs visibilityLevel(Consumer<CgArgBuilder> options) {
            return $_arg("visibilityLevel", options);
        }

        /**
         * When `true`, returns all accessible groups. When `false`, returns only groups where the user is a member.<br>
         * Unauthenticated requests always return all public groups. The `owned_only` argument takes precedence.
         */
        public AdminGroupsArgs allAvailable() {
            return $_arg("allAvailable");
        }

        /**
         * When `true`, returns all accessible groups. When `false`, returns only groups where the user is a member.<br>
         * Unauthenticated requests always return all public groups. The `owned_only` argument takes precedence.
         */
        public AdminGroupsArgs allAvailable(Consumer<CgArgBuilder> options) {
            return $_arg("allAvailable", options);
        }

        /**
         * Date when the group was marked for deletion.
         */
        public AdminGroupsArgs markedForDeletionOn() {
            return $_arg("markedForDeletionOn");
        }

        /**
         * Date when the group was marked for deletion.
         */
        public AdminGroupsArgs markedForDeletionOn(Consumer<CgArgBuilder> options) {
            return $_arg("markedForDeletionOn", options);
        }

        /**
         * When `nil` (default value), returns all groups. When `true`, returns only groups that are not pending deletion. When `false`, only returns groups that are pending deletion.
         */
        public AdminGroupsArgs active() {
            return $_arg("active");
        }

        /**
         * When `nil` (default value), returns all groups. When `true`, returns only groups that are not pending deletion. When `false`, only returns groups that are pending deletion.
         */
        public AdminGroupsArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Filter groups that are marked for deletion.
         */
        public AdminGroupsArgs aimedForDeletion() {
            return $_arg("aimedForDeletion");
        }

        /**
         * Filter groups that are marked for deletion.
         */
        public AdminGroupsArgs aimedForDeletion(Consumer<CgArgBuilder> options) {
            return $_arg("aimedForDeletion", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AdminGroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AdminGroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AdminGroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AdminGroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AdminGroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AdminGroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AdminGroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AdminGroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>adminMemberRole</code>. The required ones are always parameters of the method.
     */
    public static class AdminMemberRoleArgs extends CgFieldBuilder<AdminMemberRoleArgs> {

        public AdminMemberRoleArgs $_addAllArgs() {
            $_arg("assignable");
            $_arg("id");
            $_arg("ids");
            $_arg("orderBy");
            $_arg("sort");
            return this;
        }

        /**
         * Filter for member roles the current user can assign.
         */
        public AdminMemberRoleArgs assignable() {
            return $_arg("assignable");
        }

        /**
         * Filter for member roles the current user can assign.
         */
        public AdminMemberRoleArgs assignable(Consumer<CgArgBuilder> options) {
            return $_arg("assignable", options);
        }

        /**
         * Global ID of the member role to look up.
         */
        public AdminMemberRoleArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the member role to look up.
         */
        public AdminMemberRoleArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Global IDs of the member role to look up.
         */
        public AdminMemberRoleArgs ids() {
            return $_arg("ids");
        }

        /**
         * Global IDs of the member role to look up.
         */
        public AdminMemberRoleArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Ordering column. Default is NAME.
         */
        public AdminMemberRoleArgs orderBy() {
            return $_arg("orderBy");
        }

        /**
         * Ordering column. Default is NAME.
         */
        public AdminMemberRoleArgs orderBy(Consumer<CgArgBuilder> options) {
            return $_arg("orderBy", options);
        }

        /**
         * Ordering column. Default is ASC.
         */
        public AdminMemberRoleArgs sort() {
            return $_arg("sort");
        }

        /**
         * Ordering column. Default is ASC.
         */
        public AdminMemberRoleArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }
    }

    /**
     * Arguments of <code>adminMemberRolePermissions</code>. The required ones are always parameters of the method.
     */
    public static class AdminMemberRolePermissionsArgs extends CgFieldBuilder<AdminMemberRolePermissionsArgs> {

        public AdminMemberRolePermissionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AdminMemberRolePermissionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AdminMemberRolePermissionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AdminMemberRolePermissionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AdminMemberRolePermissionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AdminMemberRolePermissionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AdminMemberRolePermissionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AdminMemberRolePermissionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AdminMemberRolePermissionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>adminMemberRoles</code>. The required ones are always parameters of the method.
     */
    public static class AdminMemberRolesArgs extends CgFieldBuilder<AdminMemberRolesArgs> {

        public AdminMemberRolesArgs $_addAllArgs() {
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
        public AdminMemberRolesArgs assignable() {
            return $_arg("assignable");
        }

        /**
         * Filter for member roles the current user can assign.
         */
        public AdminMemberRolesArgs assignable(Consumer<CgArgBuilder> options) {
            return $_arg("assignable", options);
        }

        /**
         * Global ID of the member role to look up.
         */
        public AdminMemberRolesArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the member role to look up.
         */
        public AdminMemberRolesArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Global IDs of the member role to look up.
         */
        public AdminMemberRolesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Global IDs of the member role to look up.
         */
        public AdminMemberRolesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Ordering column. Default is NAME.
         */
        public AdminMemberRolesArgs orderBy() {
            return $_arg("orderBy");
        }

        /**
         * Ordering column. Default is NAME.
         */
        public AdminMemberRolesArgs orderBy(Consumer<CgArgBuilder> options) {
            return $_arg("orderBy", options);
        }

        /**
         * Ordering column. Default is ASC.
         */
        public AdminMemberRolesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Ordering column. Default is ASC.
         */
        public AdminMemberRolesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AdminMemberRolesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AdminMemberRolesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AdminMemberRolesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AdminMemberRolesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AdminMemberRolesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AdminMemberRolesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AdminMemberRolesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AdminMemberRolesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>adminProjects</code>. The required ones are always parameters of the method.
     */
    public static class AdminProjectsArgs extends CgFieldBuilder<AdminProjectsArgs> {

        public AdminProjectsArgs $_addAllArgs() {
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
        public AdminProjectsArgs membership() {
            return $_arg("membership");
        }

        /**
         * Return only projects that the current user is a member of.
         */
        public AdminProjectsArgs membership(Consumer<CgArgBuilder> options) {
            return $_arg("membership", options);
        }

        /**
         * Search query, which can be for the project name, a path, or a description.
         */
        public AdminProjectsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query, which can be for the project name, a path, or a description.
         */
        public AdminProjectsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Include namespace in project search.
         */
        public AdminProjectsArgs searchNamespaces() {
            return $_arg("searchNamespaces");
        }

        /**
         * Include namespace in project search.
         */
        public AdminProjectsArgs searchNamespaces(Consumer<CgArgBuilder> options) {
            return $_arg("searchNamespaces", options);
        }

        /**
         * Filter projects by topics.
         */
        public AdminProjectsArgs topics() {
            return $_arg("topics");
        }

        /**
         * Filter projects by topics.
         */
        public AdminProjectsArgs topics(Consumer<CgArgBuilder> options) {
            return $_arg("topics", options);
        }

        /**
         * Return only personal projects.
         */
        public AdminProjectsArgs personal() {
            return $_arg("personal");
        }

        /**
         * Return only personal projects.
         */
        public AdminProjectsArgs personal(Consumer<CgArgBuilder> options) {
            return $_arg("personal", options);
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Defaults to `id_desc`, or `similarity` if search used.
         */
        public AdminProjectsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order of results. Format: `&lt;field_name&gt;_&lt;sort_direction&gt;`, for example: `id_desc` or `name_asc`. Defaults to `id_desc`, or `similarity` if search used.
         */
        public AdminProjectsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter projects by their namespace's full path (group or user).
         */
        public AdminProjectsArgs namespacePath() {
            return $_arg("namespacePath");
        }

        /**
         * Filter projects by their namespace's full path (group or user).
         */
        public AdminProjectsArgs namespacePath(Consumer<CgArgBuilder> options) {
            return $_arg("namespacePath", options);
        }

        /**
         * Filter projects by IDs.
         */
        public AdminProjectsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter projects by IDs.
         */
        public AdminProjectsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filter projects by full paths. You cannot provide more than 50 full paths.
         */
        public AdminProjectsArgs fullPaths() {
            return $_arg("fullPaths");
        }

        /**
         * Filter projects by full paths. You cannot provide more than 50 full paths.
         */
        public AdminProjectsArgs fullPaths(Consumer<CgArgBuilder> options) {
            return $_arg("fullPaths", options);
        }

        /**
         * Return only projects with issues enabled.
         */
        public AdminProjectsArgs withIssuesEnabled() {
            return $_arg("withIssuesEnabled");
        }

        /**
         * Return only projects with issues enabled.
         */
        public AdminProjectsArgs withIssuesEnabled(Consumer<CgArgBuilder> options) {
            return $_arg("withIssuesEnabled", options);
        }

        /**
         * Return only projects with merge requests enabled.
         */
        public AdminProjectsArgs withMergeRequestsEnabled() {
            return $_arg("withMergeRequestsEnabled");
        }

        /**
         * Return only projects with merge requests enabled.
         */
        public AdminProjectsArgs withMergeRequestsEnabled(Consumer<CgArgBuilder> options) {
            return $_arg("withMergeRequestsEnabled", options);
        }

        /**
         * Filter projects by archived status.
         */
        public AdminProjectsArgs archived() {
            return $_arg("archived");
        }

        /**
         * Filter projects by archived status.
         */
        public AdminProjectsArgs archived(Consumer<CgArgBuilder> options) {
            return $_arg("archived", options);
        }

        /**
         * Return only projects where current user has at least the specified access level.
         */
        public AdminProjectsArgs minAccessLevel() {
            return $_arg("minAccessLevel");
        }

        /**
         * Return only projects where current user has at least the specified access level.
         */
        public AdminProjectsArgs minAccessLevel(Consumer<CgArgBuilder> options) {
            return $_arg("minAccessLevel", options);
        }

        /**
         * Filter projects by programming language name (case insensitive). For example: `css` or `ruby`.
         */
        public AdminProjectsArgs programmingLanguageName() {
            return $_arg("programmingLanguageName");
        }

        /**
         * Filter projects by programming language name (case insensitive). For example: `css` or `ruby`.
         */
        public AdminProjectsArgs programmingLanguageName(Consumer<CgArgBuilder> options) {
            return $_arg("programmingLanguageName", options);
        }

        /**
         * Return only projects that are trending. Deprecated in GitLab 18.8: No longer functional. Underlying feature was removed in 19.0.
         *
         * @deprecated No longer functional. Underlying feature was removed in 19.0. Deprecated in GitLab 18.8.
         */
        @Deprecated
        public AdminProjectsArgs trending() {
            return $_arg("trending");
        }

        /**
         * Return only projects that are trending. Deprecated in GitLab 18.8: No longer functional. Underlying feature was removed in 19.0.
         *
         * @deprecated No longer functional. Underlying feature was removed in 19.0. Deprecated in GitLab 18.8.
         */
        @Deprecated
        public AdminProjectsArgs trending(Consumer<CgArgBuilder> options) {
            return $_arg("trending", options);
        }

        /**
         * Return only projects marked for deletion.
         */
        public AdminProjectsArgs aimedForDeletion() {
            return $_arg("aimedForDeletion");
        }

        /**
         * Return only projects marked for deletion.
         */
        public AdminProjectsArgs aimedForDeletion(Consumer<CgArgBuilder> options) {
            return $_arg("aimedForDeletion", options);
        }

        /**
         * Exclude projects that are marked for deletion.
         */
        public AdminProjectsArgs notAimedForDeletion() {
            return $_arg("notAimedForDeletion");
        }

        /**
         * Exclude projects that are marked for deletion.
         */
        public AdminProjectsArgs notAimedForDeletion(Consumer<CgArgBuilder> options) {
            return $_arg("notAimedForDeletion", options);
        }

        /**
         * Date when the project was marked for deletion.
         */
        public AdminProjectsArgs markedForDeletionOn() {
            return $_arg("markedForDeletionOn");
        }

        /**
         * Date when the project was marked for deletion.
         */
        public AdminProjectsArgs markedForDeletionOn(Consumer<CgArgBuilder> options) {
            return $_arg("markedForDeletionOn", options);
        }

        /**
         * Filters by projects that are not archived and not marked for deletion.
         */
        public AdminProjectsArgs active() {
            return $_arg("active");
        }

        /**
         * Filters by projects that are not archived and not marked for deletion.
         */
        public AdminProjectsArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Filter projects by visibility level.
         */
        public AdminProjectsArgs visibilityLevel() {
            return $_arg("visibilityLevel");
        }

        /**
         * Filter projects by visibility level.
         */
        public AdminProjectsArgs visibilityLevel(Consumer<CgArgBuilder> options) {
            return $_arg("visibilityLevel", options);
        }

        /**
         * Return only projects where the last repository check failed. Only available for administrators.
         */
        public AdminProjectsArgs lastRepositoryCheckFailed() {
            return $_arg("lastRepositoryCheckFailed");
        }

        /**
         * Return only projects where the last repository check failed. Only available for administrators.
         */
        public AdminProjectsArgs lastRepositoryCheckFailed(Consumer<CgArgBuilder> options) {
            return $_arg("lastRepositoryCheckFailed", options);
        }

        /**
         * Include hidden projects.
         */
        public AdminProjectsArgs includeHidden() {
            return $_arg("includeHidden");
        }

        /**
         * Include hidden projects.
         */
        public AdminProjectsArgs includeHidden(Consumer<CgArgBuilder> options) {
            return $_arg("includeHidden", options);
        }

        /**
         * Include only projects eligible for the specified GitLab Duo licensed feature. Results are automatically filtered to projects where the user has the Maintainer or Owner role. Introduced in GitLab 18.11: Status: Experiment.
         */
        public AdminProjectsArgs duoLicensedFeature() {
            return $_arg("duoLicensedFeature");
        }

        /**
         * Include only projects eligible for the specified GitLab Duo licensed feature. Results are automatically filtered to projects where the user has the Maintainer or Owner role. Introduced in GitLab 18.11: Status: Experiment.
         */
        public AdminProjectsArgs duoLicensedFeature(Consumer<CgArgBuilder> options) {
            return $_arg("duoLicensedFeature", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AdminProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AdminProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AdminProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AdminProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AdminProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AdminProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AdminProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AdminProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiCatalogAgentFlowConfig</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogAgentFlowConfigArgs extends CgFieldBuilder<AiCatalogAgentFlowConfigArgs> {

        public AiCatalogAgentFlowConfigArgs $_addAllArgs() {
            $_arg("agentVersionId");
            $_arg("flowConfigType");
            return this;
        }

        /**
         * Global ID of the agent version to use.
         */
        public AiCatalogAgentFlowConfigArgs agentVersionId() {
            return $_arg("agentVersionId");
        }

        /**
         * Global ID of the agent version to use.
         */
        public AiCatalogAgentFlowConfigArgs agentVersionId(Consumer<CgArgBuilder> options) {
            return $_arg("agentVersionId", options);
        }

        /**
         * Type of flow configuration to generate.
         */
        public AiCatalogAgentFlowConfigArgs flowConfigType() {
            return $_arg("flowConfigType");
        }

        /**
         * Type of flow configuration to generate.
         */
        public AiCatalogAgentFlowConfigArgs flowConfigType(Consumer<CgArgBuilder> options) {
            return $_arg("flowConfigType", options);
        }
    }

    /**
     * Arguments of <code>aiCatalogBuiltInTools</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogBuiltInToolsArgs extends CgFieldBuilder<AiCatalogBuiltInToolsArgs> {

        public AiCatalogBuiltInToolsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogBuiltInToolsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogBuiltInToolsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogBuiltInToolsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogBuiltInToolsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogBuiltInToolsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogBuiltInToolsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogBuiltInToolsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogBuiltInToolsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiCatalogConfiguredItems</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogConfiguredItemsArgs extends CgFieldBuilder<AiCatalogConfiguredItemsArgs> {

        public AiCatalogConfiguredItemsArgs $_addAllArgs() {
            $_arg("groupId");
            $_arg("includeInherited");
            $_arg("includeFoundationalConsumers");
            $_arg("itemId");
            $_arg("projectId");
            $_arg("configurableForProjectId");
            $_arg("foundationalFlowReference");
            $_arg("itemType");
            $_arg("itemTypes");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Group ID to retrieve configured AI Catalog items for.
         */
        public AiCatalogConfiguredItemsArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * Group ID to retrieve configured AI Catalog items for.
         */
        public AiCatalogConfiguredItemsArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * Include configured AI Catalog items inherited from the project's top-level group. Can only be used with `projectId`.
         */
        public AiCatalogConfiguredItemsArgs includeInherited() {
            return $_arg("includeInherited");
        }

        /**
         * Include configured AI Catalog items inherited from the project's top-level group. Can only be used with `projectId`.
         */
        public AiCatalogConfiguredItemsArgs includeInherited(Consumer<CgArgBuilder> options) {
            return $_arg("includeInherited", options);
        }

        /**
         * Include configured foundational AI Catalog items. Introduced in GitLab 18.10: Status: Experiment.
         */
        public AiCatalogConfiguredItemsArgs includeFoundationalConsumers() {
            return $_arg("includeFoundationalConsumers");
        }

        /**
         * Include configured foundational AI Catalog items. Introduced in GitLab 18.10: Status: Experiment.
         */
        public AiCatalogConfiguredItemsArgs includeFoundationalConsumers(Consumer<CgArgBuilder> options) {
            return $_arg("includeFoundationalConsumers", options);
        }

        /**
         * Item ID to retrieve configured AI Catalog items for.
         */
        public AiCatalogConfiguredItemsArgs itemId() {
            return $_arg("itemId");
        }

        /**
         * Item ID to retrieve configured AI Catalog items for.
         */
        public AiCatalogConfiguredItemsArgs itemId(Consumer<CgArgBuilder> options) {
            return $_arg("itemId", options);
        }

        /**
         * Project ID to retrieve configured AI Catalog items for.
         */
        public AiCatalogConfiguredItemsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Project ID to retrieve configured AI Catalog items for.
         */
        public AiCatalogConfiguredItemsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Project ID to filter AI Catalog item consumers. When provided with group_id, returns only consumers whose associated items are configurable within the project (i.e., group-enabled items that are public or owned by the project). Excludes consumers for items that are private to other projects.
         */
        public AiCatalogConfiguredItemsArgs configurableForProjectId() {
            return $_arg("configurableForProjectId");
        }

        /**
         * Project ID to filter AI Catalog item consumers. When provided with group_id, returns only consumers whose associated items are configurable within the project (i.e., group-enabled items that are public or owned by the project). Excludes consumers for items that are private to other projects.
         */
        public AiCatalogConfiguredItemsArgs configurableForProjectId(Consumer<CgArgBuilder> options) {
            return $_arg("configurableForProjectId", options);
        }

        /**
         * Filter by foundational flow reference.
         */
        public AiCatalogConfiguredItemsArgs foundationalFlowReference() {
            return $_arg("foundationalFlowReference");
        }

        /**
         * Filter by foundational flow reference.
         */
        public AiCatalogConfiguredItemsArgs foundationalFlowReference(Consumer<CgArgBuilder> options) {
            return $_arg("foundationalFlowReference", options);
        }

        /**
         * Type of items to retrieve.
         */
        public AiCatalogConfiguredItemsArgs itemType() {
            return $_arg("itemType");
        }

        /**
         * Type of items to retrieve.
         */
        public AiCatalogConfiguredItemsArgs itemType(Consumer<CgArgBuilder> options) {
            return $_arg("itemType", options);
        }

        /**
         * Types of items to retrieve.
         */
        public AiCatalogConfiguredItemsArgs itemTypes() {
            return $_arg("itemTypes");
        }

        /**
         * Types of items to retrieve.
         */
        public AiCatalogConfiguredItemsArgs itemTypes(Consumer<CgArgBuilder> options) {
            return $_arg("itemTypes", options);
        }

        /**
         * Sort configured items, for example by usage.
         */
        public AiCatalogConfiguredItemsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort configured items, for example by usage.
         */
        public AiCatalogConfiguredItemsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogConfiguredItemsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogConfiguredItemsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogConfiguredItemsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogConfiguredItemsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogConfiguredItemsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogConfiguredItemsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogConfiguredItemsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogConfiguredItemsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiCatalogCustomAndFoundationalItems</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogCustomAndFoundationalItemsArgs extends CgFieldBuilder<AiCatalogCustomAndFoundationalItemsArgs> {

        public AiCatalogCustomAndFoundationalItemsArgs $_addAllArgs() {
            $_arg("itemTypes");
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
        public AiCatalogCustomAndFoundationalItemsArgs itemTypes() {
            return $_arg("itemTypes");
        }

        /**
         * Types of items to retrieve.
         */
        public AiCatalogCustomAndFoundationalItemsArgs itemTypes(Consumer<CgArgBuilder> options) {
            return $_arg("itemTypes", options);
        }

        /**
         * Search items by name and description.
         */
        public AiCatalogCustomAndFoundationalItemsArgs search() {
            return $_arg("search");
        }

        /**
         * Search items by name and description.
         */
        public AiCatalogCustomAndFoundationalItemsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort order of items.
         */
        public AiCatalogCustomAndFoundationalItemsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order of items.
         */
        public AiCatalogCustomAndFoundationalItemsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogCustomAndFoundationalItemsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogCustomAndFoundationalItemsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogCustomAndFoundationalItemsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogCustomAndFoundationalItemsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogCustomAndFoundationalItemsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogCustomAndFoundationalItemsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogCustomAndFoundationalItemsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogCustomAndFoundationalItemsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>aiCatalogItemConsumer</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogItemConsumerArgs extends CgFieldBuilder<AiCatalogItemConsumerArgs> {

        public AiCatalogItemConsumerArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the AI Catalog item consumer.
         */
        public AiCatalogItemConsumerArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the AI Catalog item consumer.
         */
        public AiCatalogItemConsumerArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>aiCatalogItemVersions</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogItemVersionsArgs extends CgFieldBuilder<AiCatalogItemVersionsArgs> {

        public AiCatalogItemVersionsArgs $_addAllArgs() {
            $_arg("createdAfter");
            $_arg("excludeDeprecated");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Item versions created after the timestamp.
         */
        public AiCatalogItemVersionsArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Item versions created after the timestamp.
         */
        public AiCatalogItemVersionsArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Whether to exclude deprecated versions from the results. Defaults to true.
         */
        public AiCatalogItemVersionsArgs excludeDeprecated() {
            return $_arg("excludeDeprecated");
        }

        /**
         * Whether to exclude deprecated versions from the results. Defaults to true.
         */
        public AiCatalogItemVersionsArgs excludeDeprecated(Consumer<CgArgBuilder> options) {
            return $_arg("excludeDeprecated", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogItemVersionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogItemVersionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogItemVersionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogItemVersionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogItemVersionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogItemVersionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogItemVersionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogItemVersionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiCatalogItems</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogItemsArgs extends CgFieldBuilder<AiCatalogItemsArgs> {

        public AiCatalogItemsArgs $_addAllArgs() {
            $_arg("itemType");
            $_arg("itemTypes");
            $_arg("search");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Type of items to retrieve.
         */
        public AiCatalogItemsArgs itemType() {
            return $_arg("itemType");
        }

        /**
         * Type of items to retrieve.
         */
        public AiCatalogItemsArgs itemType(Consumer<CgArgBuilder> options) {
            return $_arg("itemType", options);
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
     * Arguments of <code>aiCatalogMcpServer</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogMcpServerArgs extends CgFieldBuilder<AiCatalogMcpServerArgs> {

        public AiCatalogMcpServerArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the MCP server.
         */
        public AiCatalogMcpServerArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the MCP server.
         */
        public AiCatalogMcpServerArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>aiCatalogMcpServers</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogMcpServersArgs extends CgFieldBuilder<AiCatalogMcpServersArgs> {

        public AiCatalogMcpServersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogMcpServersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogMcpServersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogMcpServersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogMcpServersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogMcpServersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogMcpServersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogMcpServersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogMcpServersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiCatalogMcpTools</code>. The required ones are always parameters of the method.
     */
    public static class AiCatalogMcpToolsArgs extends CgFieldBuilder<AiCatalogMcpToolsArgs> {

        public AiCatalogMcpToolsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogMcpToolsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiCatalogMcpToolsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogMcpToolsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiCatalogMcpToolsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogMcpToolsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiCatalogMcpToolsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogMcpToolsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiCatalogMcpToolsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiChatAvailableModels</code>. The required ones are always parameters of the method.
     */
    public static class AiChatAvailableModelsArgs extends CgFieldBuilder<AiChatAvailableModelsArgs> {

        public AiChatAvailableModelsArgs $_addAllArgs() {
            $_arg("rootNamespaceId");
            $_arg("namespaceId");
            $_arg("projectId");
            return this;
        }

        /**
         * Global ID of the top-level namespace the user is acting on.
         */
        public AiChatAvailableModelsArgs rootNamespaceId() {
            return $_arg("rootNamespaceId");
        }

        /**
         * Global ID of the top-level namespace the user is acting on.
         */
        public AiChatAvailableModelsArgs rootNamespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("rootNamespaceId", options);
        }

        /**
         * Global ID of the namespace the user is acting on.
         */
        public AiChatAvailableModelsArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * Global ID of the namespace the user is acting on.
         */
        public AiChatAvailableModelsArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }

        /**
         * Global ID of the project the user is acting on.
         */
        public AiChatAvailableModelsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Global ID of the project the user is acting on.
         */
        public AiChatAvailableModelsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }
    }

    /**
     * Arguments of <code>aiChatContextPresets</code>. The required ones are always parameters of the method.
     */
    public static class AiChatContextPresetsArgs extends CgFieldBuilder<AiChatContextPresetsArgs> {

        public AiChatContextPresetsArgs $_addAllArgs() {
            $_arg("questionCount");
            $_arg("url");
            $_arg("resourceId");
            $_arg("projectId");
            $_arg("namespaceId");
            $_arg("foundationalAgentReference");
            return this;
        }

        /**
         * Number of questions for the default screen.
         */
        public AiChatContextPresetsArgs questionCount() {
            return $_arg("questionCount");
        }

        /**
         * Number of questions for the default screen.
         */
        public AiChatContextPresetsArgs questionCount(Consumer<CgArgBuilder> options) {
            return $_arg("questionCount", options);
        }

        /**
         * URL of the page the user is currently on.
         */
        public AiChatContextPresetsArgs url() {
            return $_arg("url");
        }

        /**
         * URL of the page the user is currently on.
         */
        public AiChatContextPresetsArgs url(Consumer<CgArgBuilder> options) {
            return $_arg("url", options);
        }

        /**
         * Global ID of the resource from the current page.
         */
        public AiChatContextPresetsArgs resourceId() {
            return $_arg("resourceId");
        }

        /**
         * Global ID of the resource from the current page.
         */
        public AiChatContextPresetsArgs resourceId(Consumer<CgArgBuilder> options) {
            return $_arg("resourceId", options);
        }

        /**
         * Global ID of the project the user is acting on.
         */
        public AiChatContextPresetsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Global ID of the project the user is acting on.
         */
        public AiChatContextPresetsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Global ID of the namespace the user is acting on.
         */
        public AiChatContextPresetsArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * Global ID of the namespace the user is acting on.
         */
        public AiChatContextPresetsArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }

        /**
         * Reference of the selected foundational chat agent.
         */
        public AiChatContextPresetsArgs foundationalAgentReference() {
            return $_arg("foundationalAgentReference");
        }

        /**
         * Reference of the selected foundational chat agent.
         */
        public AiChatContextPresetsArgs foundationalAgentReference(Consumer<CgArgBuilder> options) {
            return $_arg("foundationalAgentReference", options);
        }
    }

    /**
     * Arguments of <code>aiChatIncludedProjects</code>. The required ones are always parameters of the method.
     */
    public static class AiChatIncludedProjectsArgs extends CgFieldBuilder<AiChatIncludedProjectsArgs> {

        public AiChatIncludedProjectsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query, which can be for the project name or path. Minimum 3 characters.
         */
        public AiChatIncludedProjectsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query, which can be for the project name or path. Minimum 3 characters.
         */
        public AiChatIncludedProjectsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiChatIncludedProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiChatIncludedProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiChatIncludedProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiChatIncludedProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiChatIncludedProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiChatIncludedProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiChatIncludedProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiChatIncludedProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiConversationThreads</code>. The required ones are always parameters of the method.
     */
    public static class AiConversationThreadsArgs extends CgFieldBuilder<AiConversationThreadsArgs> {

        public AiConversationThreadsArgs $_addAllArgs() {
            $_arg("conversationType");
            $_arg("id");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Conversation type of the thread.
         */
        public AiConversationThreadsArgs conversationType() {
            return $_arg("conversationType");
        }

        /**
         * Conversation type of the thread.
         */
        public AiConversationThreadsArgs conversationType(Consumer<CgArgBuilder> options) {
            return $_arg("conversationType", options);
        }

        /**
         * Id of the thread.
         */
        public AiConversationThreadsArgs id() {
            return $_arg("id");
        }

        /**
         * Id of the thread.
         */
        public AiConversationThreadsArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiConversationThreadsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiConversationThreadsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiConversationThreadsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiConversationThreadsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiConversationThreadsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiConversationThreadsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiConversationThreadsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiConversationThreadsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>aiFeatureSettings</code>. The required ones are always parameters of the method.
     */
    public static class AiFeatureSettingsArgs extends CgFieldBuilder<AiFeatureSettingsArgs> {

        public AiFeatureSettingsArgs $_addAllArgs() {
            $_arg("selfHostedModelId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Global ID of the self-hosted model.
         */
        public AiFeatureSettingsArgs selfHostedModelId() {
            return $_arg("selfHostedModelId");
        }

        /**
         * Global ID of the self-hosted model.
         */
        public AiFeatureSettingsArgs selfHostedModelId(Consumer<CgArgBuilder> options) {
            return $_arg("selfHostedModelId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiFeatureSettingsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiFeatureSettingsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiFeatureSettingsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiFeatureSettingsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiFeatureSettingsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiFeatureSettingsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiFeatureSettingsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiFeatureSettingsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiFlowsMetadata</code>. The required ones are always parameters of the method.
     */
    public static class AiFlowsMetadataArgs extends CgFieldBuilder<AiFlowsMetadataArgs> {

        public AiFlowsMetadataArgs $_addAllArgs() {
            $_arg("namespaceId");
            $_arg("projectId");
            $_arg("clientType");
            return this;
        }

        /**
         * Global ID of the group or personal namespace to compute flow capabilities for. When omitted, only namespace-independent capabilities are returned.
         */
        public AiFlowsMetadataArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * Global ID of the group or personal namespace to compute flow capabilities for. When omitted, only namespace-independent capabilities are returned.
         */
        public AiFlowsMetadataArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }

        /**
         * Global ID of the project to compute flow capabilities for. Takes precedence over `namespaceId` when both are given.
         */
        public AiFlowsMetadataArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Global ID of the project to compute flow capabilities for. Takes precedence over `namespaceId` when both are given.
         */
        public AiFlowsMetadataArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Client surface making the request. Used to gate per-surface capabilities. When omitted, defaults to CLI behavior for backwards compatibility.
         */
        public AiFlowsMetadataArgs clientType() {
            return $_arg("clientType");
        }

        /**
         * Client surface making the request. Used to gate per-surface capabilities. When omitted, defaults to CLI behavior for backwards compatibility.
         */
        public AiFlowsMetadataArgs clientType(Consumer<CgArgBuilder> options) {
            return $_arg("clientType", options);
        }
    }

    /**
     * Arguments of <code>aiFoundationalChatAgent</code>. The required ones are always parameters of the method.
     */
    public static class AiFoundationalChatAgentArgs extends CgFieldBuilder<AiFoundationalChatAgentArgs> {

        public AiFoundationalChatAgentArgs $_addAllArgs() {
            $_arg("reference");
            return this;
        }

        /**
         * Reference to the foundational chat agent.
         */
        public AiFoundationalChatAgentArgs reference() {
            return $_arg("reference");
        }

        /**
         * Reference to the foundational chat agent.
         */
        public AiFoundationalChatAgentArgs reference(Consumer<CgArgBuilder> options) {
            return $_arg("reference", options);
        }
    }

    /**
     * Arguments of <code>aiFoundationalChatAgents</code>. The required ones are always parameters of the method.
     */
    public static class AiFoundationalChatAgentsArgs extends CgFieldBuilder<AiFoundationalChatAgentsArgs> {

        public AiFoundationalChatAgentsArgs $_addAllArgs() {
            $_arg("projectId");
            $_arg("namespaceId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Global ID of the project where the chat is present.
         */
        public AiFoundationalChatAgentsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Global ID of the project where the chat is present.
         */
        public AiFoundationalChatAgentsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Global ID of the namespace where the chat is present.
         */
        public AiFoundationalChatAgentsArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * Global ID of the namespace where the chat is present.
         */
        public AiFoundationalChatAgentsArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiFoundationalChatAgentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiFoundationalChatAgentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiFoundationalChatAgentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiFoundationalChatAgentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiFoundationalChatAgentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiFoundationalChatAgentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiFoundationalChatAgentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiFoundationalChatAgentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiMessages</code>. The required ones are always parameters of the method.
     */
    public static class AiMessagesArgs extends CgFieldBuilder<AiMessagesArgs> {

        public AiMessagesArgs $_addAllArgs() {
            $_arg("requestIds");
            $_arg("roles");
            $_arg("conversationType");
            $_arg("threadId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Array of request IDs to fetch.
         */
        public AiMessagesArgs requestIds() {
            return $_arg("requestIds");
        }

        /**
         * Array of request IDs to fetch.
         */
        public AiMessagesArgs requestIds(Consumer<CgArgBuilder> options) {
            return $_arg("requestIds", options);
        }

        /**
         * Array of roles to fetch.
         */
        public AiMessagesArgs roles() {
            return $_arg("roles");
        }

        /**
         * Array of roles to fetch.
         */
        public AiMessagesArgs roles(Consumer<CgArgBuilder> options) {
            return $_arg("roles", options);
        }

        /**
         * Conversation type of the thread.
         */
        public AiMessagesArgs conversationType() {
            return $_arg("conversationType");
        }

        /**
         * Conversation type of the thread.
         */
        public AiMessagesArgs conversationType(Consumer<CgArgBuilder> options) {
            return $_arg("conversationType", options);
        }

        /**
         * Global Id of the existing thread.If it is not specified, the last thread for the specified conversation_type will be retrieved.
         */
        public AiMessagesArgs threadId() {
            return $_arg("threadId");
        }

        /**
         * Global Id of the existing thread.If it is not specified, the last thread for the specified conversation_type will be retrieved.
         */
        public AiMessagesArgs threadId(Consumer<CgArgBuilder> options) {
            return $_arg("threadId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiMessagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiMessagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiMessagesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiMessagesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiMessagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiMessagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiMessagesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiMessagesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiModelSelectionNamespaceSettings</code>. The required ones are always parameters of the method.
     */
    public static class AiModelSelectionNamespaceSettingsArgs extends CgFieldBuilder<AiModelSelectionNamespaceSettingsArgs> {

        public AiModelSelectionNamespaceSettingsArgs $_addAllArgs() {
            $_arg("groupId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Group for the model selection.
         */
        public AiModelSelectionNamespaceSettingsArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * Group for the model selection.
         */
        public AiModelSelectionNamespaceSettingsArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiModelSelectionNamespaceSettingsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiModelSelectionNamespaceSettingsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiModelSelectionNamespaceSettingsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiModelSelectionNamespaceSettingsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiModelSelectionNamespaceSettingsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiModelSelectionNamespaceSettingsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiModelSelectionNamespaceSettingsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiModelSelectionNamespaceSettingsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>aiSelfHostedModels</code>. The required ones are always parameters of the method.
     */
    public static class AiSelfHostedModelsArgs extends CgFieldBuilder<AiSelfHostedModelsArgs> {

        public AiSelfHostedModelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("id");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiSelfHostedModelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiSelfHostedModelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiSelfHostedModelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiSelfHostedModelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiSelfHostedModelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiSelfHostedModelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiSelfHostedModelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiSelfHostedModelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * Global ID of a self-hosted model.
         */
        public AiSelfHostedModelsArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of a self-hosted model.
         */
        public AiSelfHostedModelsArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>aiSlashCommands</code>. The required ones are always parameters of the method.
     */
    public static class AiSlashCommandsArgs extends CgFieldBuilder<AiSlashCommandsArgs> {

        public AiSlashCommandsArgs $_addAllArgs() {
            $_arg("url");
            return this;
        }

        /**
         * URL of the page the user is currently on.
         */
        public AiSlashCommandsArgs url() {
            return $_arg("url");
        }

        /**
         * URL of the page the user is currently on.
         */
        public AiSlashCommandsArgs url(Consumer<CgArgBuilder> options) {
            return $_arg("url", options);
        }
    }

    /**
     * Arguments of <code>aiToolRules</code>. The required ones are always parameters of the method.
     */
    public static class AiToolRulesArgs extends CgFieldBuilder<AiToolRulesArgs> {

        public AiToolRulesArgs $_addAllArgs() {
            $_arg("fullPath");
            $_arg("projectPath");
            $_arg("search");
            $_arg("actionType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Full path of the root namespace to fetch tool rules for.
         */
        public AiToolRulesArgs fullPath() {
            return $_arg("fullPath");
        }

        /**
         * Full path of the root namespace to fetch tool rules for.
         */
        public AiToolRulesArgs fullPath(Consumer<CgArgBuilder> options) {
            return $_arg("fullPath", options);
        }

        /**
         * Full path of the project to fetch effective tool rules for. When provided, returns the merged effective rules for the project, applying most-restrictive-wins across namespace and project rules.
         */
        public AiToolRulesArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Full path of the project to fetch effective tool rules for. When provided, returns the merged effective rules for the project, applying most-restrictive-wins across namespace and project rules.
         */
        public AiToolRulesArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }

        /**
         * Case-insensitive text search on tool name or display name.
         */
        public AiToolRulesArgs search() {
            return $_arg("search");
        }

        /**
         * Case-insensitive text search on tool name or display name.
         */
        public AiToolRulesArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Filter tools by action type.
         */
        public AiToolRulesArgs actionType() {
            return $_arg("actionType");
        }

        /**
         * Filter tools by action type.
         */
        public AiToolRulesArgs actionType(Consumer<CgArgBuilder> options) {
            return $_arg("actionType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiToolRulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiToolRulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiToolRulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiToolRulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiToolRulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiToolRulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiToolRulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiToolRulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>artifactRegistryRoleAssignments</code>. The required ones are always parameters of the method.
     */
    public static class ArtifactRegistryRoleAssignmentsArgs extends CgFieldBuilder<ArtifactRegistryRoleAssignmentsArgs> {

        public ArtifactRegistryRoleAssignmentsArgs $_addAllArgs() {
            $_arg("resourceIds");
            $_arg("roles");
            $_arg("after");
            $_arg("first");
            return this;
        }

        /**
         * UUIDs of the Artifact Registry resources to read role assignments for. Empty reads the whole organization, which only the organization owner may do.
         */
        public ArtifactRegistryRoleAssignmentsArgs resourceIds() {
            return $_arg("resourceIds");
        }

        /**
         * UUIDs of the Artifact Registry resources to read role assignments for. Empty reads the whole organization, which only the organization owner may do.
         */
        public ArtifactRegistryRoleAssignmentsArgs resourceIds(Consumer<CgArgBuilder> options) {
            return $_arg("resourceIds", options);
        }

        /**
         * Only return assignments for these roles.
         */
        public ArtifactRegistryRoleAssignmentsArgs roles() {
            return $_arg("roles");
        }

        /**
         * Only return assignments for these roles.
         */
        public ArtifactRegistryRoleAssignmentsArgs roles(Consumer<CgArgBuilder> options) {
            return $_arg("roles", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ArtifactRegistryRoleAssignmentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ArtifactRegistryRoleAssignmentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ArtifactRegistryRoleAssignmentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ArtifactRegistryRoleAssignmentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }
    }

    /**
     * Arguments of <code>auditEventDefinitions</code>. The required ones are always parameters of the method.
     */
    public static class AuditEventDefinitionsArgs extends CgFieldBuilder<AuditEventDefinitionsArgs> {

        public AuditEventDefinitionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AuditEventDefinitionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AuditEventDefinitionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AuditEventDefinitionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AuditEventDefinitionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AuditEventDefinitionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AuditEventDefinitionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AuditEventDefinitionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AuditEventDefinitionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>auditEventsInstanceAmazonS3Configurations</code>. The required ones are always parameters of the method.
     */
    public static class AuditEventsInstanceAmazonS3ConfigurationsArgs extends CgFieldBuilder<AuditEventsInstanceAmazonS3ConfigurationsArgs> {

        public AuditEventsInstanceAmazonS3ConfigurationsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AuditEventsInstanceAmazonS3ConfigurationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AuditEventsInstanceAmazonS3ConfigurationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AuditEventsInstanceAmazonS3ConfigurationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AuditEventsInstanceAmazonS3ConfigurationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AuditEventsInstanceAmazonS3ConfigurationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AuditEventsInstanceAmazonS3ConfigurationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AuditEventsInstanceAmazonS3ConfigurationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AuditEventsInstanceAmazonS3ConfigurationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>auditEventsInstanceStreamingDestinations</code>. The required ones are always parameters of the method.
     */
    public static class AuditEventsInstanceStreamingDestinationsArgs extends CgFieldBuilder<AuditEventsInstanceStreamingDestinationsArgs> {

        public AuditEventsInstanceStreamingDestinationsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AuditEventsInstanceStreamingDestinationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AuditEventsInstanceStreamingDestinationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AuditEventsInstanceStreamingDestinationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AuditEventsInstanceStreamingDestinationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AuditEventsInstanceStreamingDestinationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AuditEventsInstanceStreamingDestinationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AuditEventsInstanceStreamingDestinationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AuditEventsInstanceStreamingDestinationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>blobSearch</code>. The required ones are always parameters of the method.
     */
    public static class BlobSearchArgs extends CgFieldBuilder<BlobSearchArgs> {

        public BlobSearchArgs $_addAllArgs() {
            $_arg("chunkCount");
            $_arg("excludeForks");
            $_arg("groupId");
            $_arg("includeArchived");
            $_arg("language");
            $_arg("page");
            $_arg("perPage");
            $_arg("projectId");
            $_arg("regex");
            $_arg("repositoryRef");
            $_arg("search");
            return this;
        }

        /**
         * Maximum chunks per file. Introduced in GitLab 17.2: Status: Experiment.
         */
        public BlobSearchArgs chunkCount() {
            return $_arg("chunkCount");
        }

        /**
         * Maximum chunks per file. Introduced in GitLab 17.2: Status: Experiment.
         */
        public BlobSearchArgs chunkCount(Consumer<CgArgBuilder> options) {
            return $_arg("chunkCount", options);
        }

        /**
         * Excludes forked projects in the search. Always false for project search. Default is true. Introduced in GitLab 17.11: Status: Experiment.
         */
        public BlobSearchArgs excludeForks() {
            return $_arg("excludeForks");
        }

        /**
         * Excludes forked projects in the search. Always false for project search. Default is true. Introduced in GitLab 17.11: Status: Experiment.
         */
        public BlobSearchArgs excludeForks(Consumer<CgArgBuilder> options) {
            return $_arg("excludeForks", options);
        }

        /**
         * Group to search in. Introduced in GitLab 17.2: Status: Experiment.
         */
        public BlobSearchArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * Group to search in. Introduced in GitLab 17.2: Status: Experiment.
         */
        public BlobSearchArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * Includes archived projects in the search. Always true for project search. Default is false. Introduced in GitLab 17.7: Status: Experiment.
         */
        public BlobSearchArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Includes archived projects in the search. Always true for project search. Default is false. Introduced in GitLab 17.7: Status: Experiment.
         */
        public BlobSearchArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
        }

        /**
         * Filter results to the given detected languages (for example, `["Ruby", "Go"]`). Introduced in GitLab 19.3: Status: Experiment.
         */
        public BlobSearchArgs language() {
            return $_arg("language");
        }

        /**
         * Filter results to the given detected languages (for example, `["Ruby", "Go"]`). Introduced in GitLab 19.3: Status: Experiment.
         */
        public BlobSearchArgs language(Consumer<CgArgBuilder> options) {
            return $_arg("language", options);
        }

        /**
         * Page number to fetch the results. Introduced in GitLab 17.2: Status: Experiment.
         */
        public BlobSearchArgs page() {
            return $_arg("page");
        }

        /**
         * Page number to fetch the results. Introduced in GitLab 17.2: Status: Experiment.
         */
        public BlobSearchArgs page(Consumer<CgArgBuilder> options) {
            return $_arg("page", options);
        }

        /**
         * Number of results per page. Introduced in GitLab 17.2: Status: Experiment.
         */
        public BlobSearchArgs perPage() {
            return $_arg("perPage");
        }

        /**
         * Number of results per page. Introduced in GitLab 17.2: Status: Experiment.
         */
        public BlobSearchArgs perPage(Consumer<CgArgBuilder> options) {
            return $_arg("perPage", options);
        }

        /**
         * Project to search in. Introduced in GitLab 17.2: Status: Experiment.
         */
        public BlobSearchArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Project to search in. Introduced in GitLab 17.2: Status: Experiment.
         */
        public BlobSearchArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Uses the regular expression search mode. Default is false. Introduced in GitLab 17.3: Status: Experiment.
         */
        public BlobSearchArgs regex() {
            return $_arg("regex");
        }

        /**
         * Uses the regular expression search mode. Default is false. Introduced in GitLab 17.3: Status: Experiment.
         */
        public BlobSearchArgs regex(Consumer<CgArgBuilder> options) {
            return $_arg("regex", options);
        }

        /**
         * Repository reference to search in. Introduced in GitLab 17.2: Status: Experiment.
         */
        public BlobSearchArgs repositoryRef() {
            return $_arg("repositoryRef");
        }

        /**
         * Repository reference to search in. Introduced in GitLab 17.2: Status: Experiment.
         */
        public BlobSearchArgs repositoryRef(Consumer<CgArgBuilder> options) {
            return $_arg("repositoryRef", options);
        }

        /**
         * Searched term.
         */
        public BlobSearchArgs search() {
            return $_arg("search");
        }

        /**
         * Searched term.
         */
        public BlobSearchArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }
    }

    /**
     * Arguments of <code>boardList</code>. The required ones are always parameters of the method.
     */
    public static class BoardListArgs extends CgFieldBuilder<BoardListArgs> {

        public BoardListArgs $_addAllArgs() {
            $_arg("id");
            $_arg("issueFilters");
            return this;
        }

        /**
         * Global ID of the list.
         */
        public BoardListArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the list.
         */
        public BoardListArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Filters applied when getting issue metadata in the board list.
         */
        public BoardListArgs issueFilters() {
            return $_arg("issueFilters");
        }

        /**
         * Filters applied when getting issue metadata in the board list.
         */
        public BoardListArgs issueFilters(Consumer<BoardIssueInputCgBuilder> selection) {
            return $_arg("issueFilters", new BoardIssueInputCgBuilder(), selection);
        }

        /**
         * Filters applied when getting issue metadata in the board list.
         */
        public BoardListArgs issueFilters(Consumer<BoardIssueInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("issueFilters", new BoardIssueInputCgBuilder(), selection, options);
        }
    }

    /**
     * Arguments of <code>ciCatalogBundledResources</code>. The required ones are always parameters of the method.
     */
    public static class CiCatalogBundledResourcesArgs extends CgFieldBuilder<CiCatalogBundledResourcesArgs> {

        public CiCatalogBundledResourcesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiCatalogBundledResourcesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiCatalogBundledResourcesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiCatalogBundledResourcesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiCatalogBundledResourcesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiCatalogBundledResourcesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiCatalogBundledResourcesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiCatalogBundledResourcesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiCatalogBundledResourcesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ciCatalogResource</code>. The required ones are always parameters of the method.
     */
    public static class CiCatalogResourceArgs extends CgFieldBuilder<CiCatalogResourceArgs> {

        public CiCatalogResourceArgs $_addAllArgs() {
            $_arg("id");
            $_arg("fullPath");
            return this;
        }

        /**
         * CI/CD Catalog resource global ID.
         */
        public CiCatalogResourceArgs id() {
            return $_arg("id");
        }

        /**
         * CI/CD Catalog resource global ID.
         */
        public CiCatalogResourceArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * CI/CD Catalog resource full path.
         */
        public CiCatalogResourceArgs fullPath() {
            return $_arg("fullPath");
        }

        /**
         * CI/CD Catalog resource full path.
         */
        public CiCatalogResourceArgs fullPath(Consumer<CgArgBuilder> options) {
            return $_arg("fullPath", options);
        }
    }

    /**
     * Arguments of <code>ciCatalogResources</code>. The required ones are always parameters of the method.
     */
    public static class CiCatalogResourcesArgs extends CgFieldBuilder<CiCatalogResourcesArgs> {

        public CiCatalogResourcesArgs $_addAllArgs() {
            $_arg("scope");
            $_arg("search");
            $_arg("sort");
            $_arg("verificationLevel");
            $_arg("topics");
            $_arg("minAccessLevel");
            $_arg("groupIds");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Scope of the returned catalog resources.
         */
        public CiCatalogResourcesArgs scope() {
            return $_arg("scope");
        }

        /**
         * Scope of the returned catalog resources.
         */
        public CiCatalogResourcesArgs scope(Consumer<CgArgBuilder> options) {
            return $_arg("scope", options);
        }

        /**
         * Search term to filter the catalog resources by name or description.
         */
        public CiCatalogResourcesArgs search() {
            return $_arg("search");
        }

        /**
         * Search term to filter the catalog resources by name or description.
         */
        public CiCatalogResourcesArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort catalog resources by given criteria.
         */
        public CiCatalogResourcesArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort catalog resources by given criteria.
         */
        public CiCatalogResourcesArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter catalog resources by verification level.
         */
        public CiCatalogResourcesArgs verificationLevel() {
            return $_arg("verificationLevel");
        }

        /**
         * Filter catalog resources by verification level.
         */
        public CiCatalogResourcesArgs verificationLevel(Consumer<CgArgBuilder> options) {
            return $_arg("verificationLevel", options);
        }

        /**
         * Filter catalog resources by project topic names.
         */
        public CiCatalogResourcesArgs topics() {
            return $_arg("topics");
        }

        /**
         * Filter catalog resources by project topic names.
         */
        public CiCatalogResourcesArgs topics(Consumer<CgArgBuilder> options) {
            return $_arg("topics", options);
        }

        /**
         * Minimum access level required for the user on the catalog resource project.
         */
        public CiCatalogResourcesArgs minAccessLevel() {
            return $_arg("minAccessLevel");
        }

        /**
         * Minimum access level required for the user on the catalog resource project.
         */
        public CiCatalogResourcesArgs minAccessLevel(Consumer<CgArgBuilder> options) {
            return $_arg("minAccessLevel", options);
        }

        /**
         * Filter catalog resources to those whose project namespace matches one of the given groups.
         */
        public CiCatalogResourcesArgs groupIds() {
            return $_arg("groupIds");
        }

        /**
         * Filter catalog resources to those whose project namespace matches one of the given groups.
         */
        public CiCatalogResourcesArgs groupIds(Consumer<CgArgBuilder> options) {
            return $_arg("groupIds", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiCatalogResourcesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiCatalogResourcesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiCatalogResourcesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiCatalogResourcesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiCatalogResourcesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiCatalogResourcesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiCatalogResourcesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiCatalogResourcesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ciConfig</code>. The required ones are always parameters of the method.
     */
    public static class CiConfigArgs extends CgFieldBuilder<CiConfigArgs> {

        public CiConfigArgs $_addAllArgs() {
            $_arg("projectPath");
            $_arg("sha");
            $_arg("content");
            $_arg("dryRun");
            $_arg("skipVerifyProjectSha");
            return this;
        }

        /**
         * Project of the CI config.
         */
        public CiConfigArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Project of the CI config.
         */
        public CiConfigArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }

        /**
         * Sha for the pipeline.
         */
        public CiConfigArgs sha() {
            return $_arg("sha");
        }

        /**
         * Sha for the pipeline.
         */
        public CiConfigArgs sha(Consumer<CgArgBuilder> options) {
            return $_arg("sha", options);
        }

        /**
         * Contents of `.gitlab-ci.yml`.
         */
        public CiConfigArgs content() {
            return $_arg("content");
        }

        /**
         * Contents of `.gitlab-ci.yml`.
         */
        public CiConfigArgs content(Consumer<CgArgBuilder> options) {
            return $_arg("content", options);
        }

        /**
         * Run pipeline creation simulation, or only do static check.
         */
        public CiConfigArgs dryRun() {
            return $_arg("dryRun");
        }

        /**
         * Run pipeline creation simulation, or only do static check.
         */
        public CiConfigArgs dryRun(Consumer<CgArgBuilder> options) {
            return $_arg("dryRun", options);
        }

        /**
         * If the provided `sha` is found in the project's repository but is not associated with a Git reference (a detached commit), the verification fails and a validation error is returned. Otherwise, verification passes, even if the `sha` is invalid. Set to `true` to skip this verification process. Introduced in GitLab 16.5: Status: Experiment.
         */
        public CiConfigArgs skipVerifyProjectSha() {
            return $_arg("skipVerifyProjectSha");
        }

        /**
         * If the provided `sha` is found in the project's repository but is not associated with a Git reference (a detached commit), the verification fails and a validation error is returned. Otherwise, verification passes, even if the `sha` is invalid. Set to `true` to skip this verification process. Introduced in GitLab 16.5: Status: Experiment.
         */
        public CiConfigArgs skipVerifyProjectSha(Consumer<CgArgBuilder> options) {
            return $_arg("skipVerifyProjectSha", options);
        }
    }

    /**
     * Arguments of <code>ciDedicatedHostedRunnerUsage</code>. The required ones are always parameters of the method.
     */
    public static class CiDedicatedHostedRunnerUsageArgs extends CgFieldBuilder<CiDedicatedHostedRunnerUsageArgs> {

        public CiDedicatedHostedRunnerUsageArgs $_addAllArgs() {
            $_arg("billingMonth");
            $_arg("year");
            $_arg("grouping");
            $_arg("runnerId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * First day of the month to retrieve data for.
         */
        public CiDedicatedHostedRunnerUsageArgs billingMonth() {
            return $_arg("billingMonth");
        }

        /**
         * First day of the month to retrieve data for.
         */
        public CiDedicatedHostedRunnerUsageArgs billingMonth(Consumer<CgArgBuilder> options) {
            return $_arg("billingMonth", options);
        }

        /**
         * Year to retrieve data for.
         */
        public CiDedicatedHostedRunnerUsageArgs year() {
            return $_arg("year");
        }

        /**
         * Year to retrieve data for.
         */
        public CiDedicatedHostedRunnerUsageArgs year(Consumer<CgArgBuilder> options) {
            return $_arg("year", options);
        }

        /**
         * Groups usage data by instance aggregate or root namespace.
         */
        public CiDedicatedHostedRunnerUsageArgs grouping() {
            return $_arg("grouping");
        }

        /**
         * Groups usage data by instance aggregate or root namespace.
         */
        public CiDedicatedHostedRunnerUsageArgs grouping(Consumer<CgArgBuilder> options) {
            return $_arg("grouping", options);
        }

        /**
         * Runner ID to retrieve data for.
         */
        public CiDedicatedHostedRunnerUsageArgs runnerId() {
            return $_arg("runnerId");
        }

        /**
         * Runner ID to retrieve data for.
         */
        public CiDedicatedHostedRunnerUsageArgs runnerId(Consumer<CgArgBuilder> options) {
            return $_arg("runnerId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiDedicatedHostedRunnerUsageArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiDedicatedHostedRunnerUsageArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiDedicatedHostedRunnerUsageArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiDedicatedHostedRunnerUsageArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiDedicatedHostedRunnerUsageArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiDedicatedHostedRunnerUsageArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiDedicatedHostedRunnerUsageArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiDedicatedHostedRunnerUsageArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ciMinutesProjectMonthlyUsage</code>. The required ones are always parameters of the method.
     */
    public static class CiMinutesProjectMonthlyUsageArgs extends CgFieldBuilder<CiMinutesProjectMonthlyUsageArgs> {

        public CiMinutesProjectMonthlyUsageArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("namespaceId");
            $_arg("date");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiMinutesProjectMonthlyUsageArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiMinutesProjectMonthlyUsageArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiMinutesProjectMonthlyUsageArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiMinutesProjectMonthlyUsageArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiMinutesProjectMonthlyUsageArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiMinutesProjectMonthlyUsageArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiMinutesProjectMonthlyUsageArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiMinutesProjectMonthlyUsageArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * Global ID of the Namespace for the project compute usage.
         */
        public CiMinutesProjectMonthlyUsageArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * Global ID of the Namespace for the project compute usage.
         */
        public CiMinutesProjectMonthlyUsageArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }

        /**
         * Date for which to retrieve the usage data, should be the first day of a month. Defaults to the current month.
         */
        public CiMinutesProjectMonthlyUsageArgs date() {
            return $_arg("date");
        }

        /**
         * Date for which to retrieve the usage data, should be the first day of a month. Defaults to the current month.
         */
        public CiMinutesProjectMonthlyUsageArgs date(Consumer<CgArgBuilder> options) {
            return $_arg("date", options);
        }
    }

    /**
     * Arguments of <code>ciMinutesUsage</code>. The required ones are always parameters of the method.
     */
    public static class CiMinutesUsageArgs extends CgFieldBuilder<CiMinutesUsageArgs> {

        public CiMinutesUsageArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("namespaceId");
            $_arg("date");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiMinutesUsageArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CiMinutesUsageArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiMinutesUsageArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CiMinutesUsageArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiMinutesUsageArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CiMinutesUsageArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiMinutesUsageArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CiMinutesUsageArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * Global ID of the Namespace for the monthly compute usage.
         */
        public CiMinutesUsageArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * Global ID of the Namespace for the monthly compute usage.
         */
        public CiMinutesUsageArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }

        /**
         * Date for which to retrieve the usage data, should be the first day of a month.
         */
        public CiMinutesUsageArgs date() {
            return $_arg("date");
        }

        /**
         * Date for which to retrieve the usage data, should be the first day of a month.
         */
        public CiMinutesUsageArgs date(Consumer<CgArgBuilder> options) {
            return $_arg("date", options);
        }
    }

    /**
     * Arguments of <code>ciPipelineStage</code>. The required ones are always parameters of the method.
     */
    public static class CiPipelineStageArgs extends CgFieldBuilder<CiPipelineStageArgs> {

        public CiPipelineStageArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the CI stage.
         */
        public CiPipelineStageArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the CI stage.
         */
        public CiPipelineStageArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>ciQueueingHistory</code>. The required ones are always parameters of the method.
     */
    public static class CiQueueingHistoryArgs extends CgFieldBuilder<CiQueueingHistoryArgs> {

        public CiQueueingHistoryArgs $_addAllArgs() {
            $_arg("fromTime");
            $_arg("toTime");
            $_arg("runnerType");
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

        /**
         * Filter jobs by the type of runner that executed them.
         */
        public CiQueueingHistoryArgs runnerType() {
            return $_arg("runnerType");
        }

        /**
         * Filter jobs by the type of runner that executed them.
         */
        public CiQueueingHistoryArgs runnerType(Consumer<CgArgBuilder> options) {
            return $_arg("runnerType", options);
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
     * Arguments of <code>complianceFrameworkTemplates</code>. The required ones are always parameters of the method.
     */
    public static class ComplianceFrameworkTemplatesArgs extends CgFieldBuilder<ComplianceFrameworkTemplatesArgs> {

        public ComplianceFrameworkTemplatesArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Filter by template ID.
         */
        public ComplianceFrameworkTemplatesArgs id() {
            return $_arg("id");
        }

        /**
         * Filter by template ID.
         */
        public ComplianceFrameworkTemplatesArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>containerRepository</code>. The required ones are always parameters of the method.
     */
    public static class ContainerRepositoryArgs extends CgFieldBuilder<ContainerRepositoryArgs> {

        public ContainerRepositoryArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the container repository.
         */
        public ContainerRepositoryArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the container repository.
         */
        public ContainerRepositoryArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>customDashboard</code>. The required ones are always parameters of the method.
     */
    public static class CustomDashboardArgs extends CgFieldBuilder<CustomDashboardArgs> {

        public CustomDashboardArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Dashboard ID.
         */
        public CustomDashboardArgs id() {
            return $_arg("id");
        }

        /**
         * Dashboard ID.
         */
        public CustomDashboardArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>customDashboards</code>. The required ones are always parameters of the method.
     */
    public static class CustomDashboardsArgs extends CgFieldBuilder<CustomDashboardsArgs> {

        public CustomDashboardsArgs $_addAllArgs() {
            $_arg("organizationId");
            $_arg("namespaceId");
            $_arg("createdById");
            $_arg("search");
            $_arg("scope");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Organization ID to filter dashboards. Defaults to the current organization if not provided.
         */
        public CustomDashboardsArgs organizationId() {
            return $_arg("organizationId");
        }

        /**
         * Organization ID to filter dashboards. Defaults to the current organization if not provided.
         */
        public CustomDashboardsArgs organizationId(Consumer<CgArgBuilder> options) {
            return $_arg("organizationId", options);
        }

        /**
         * Filter by namespace.
         */
        public CustomDashboardsArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * Filter by namespace.
         */
        public CustomDashboardsArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }

        /**
         * Filter by dashboard creator.
         */
        public CustomDashboardsArgs createdById() {
            return $_arg("createdById");
        }

        /**
         * Filter by dashboard creator.
         */
        public CustomDashboardsArgs createdById(Consumer<CgArgBuilder> options) {
            return $_arg("createdById", options);
        }

        /**
         * Filter dashboards by name.
         */
        public CustomDashboardsArgs search() {
            return $_arg("search");
        }

        /**
         * Filter dashboards by name.
         */
        public CustomDashboardsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Filter dashboards by scope.
         */
        public CustomDashboardsArgs scope() {
            return $_arg("scope");
        }

        /**
         * Filter dashboards by scope.
         */
        public CustomDashboardsArgs scope(Consumer<CgArgBuilder> options) {
            return $_arg("scope", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CustomDashboardsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CustomDashboardsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CustomDashboardsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CustomDashboardsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CustomDashboardsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CustomDashboardsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CustomDashboardsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CustomDashboardsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>customSystemDashboard</code>. The required ones are always parameters of the method.
     */
    public static class CustomSystemDashboardArgs extends CgFieldBuilder<CustomSystemDashboardArgs> {

        public CustomSystemDashboardArgs $_addAllArgs() {
            $_arg("slug");
            return this;
        }

        /**
         * Slug of the system dashboard (e.g. "duo_and_sdlc_trends").
         */
        public CustomSystemDashboardArgs slug() {
            return $_arg("slug");
        }

        /**
         * Slug of the system dashboard (e.g. "duo_and_sdlc_trends").
         */
        public CustomSystemDashboardArgs slug(Consumer<CgArgBuilder> options) {
            return $_arg("slug", options);
        }
    }

    /**
     * Arguments of <code>dependency</code>. The required ones are always parameters of the method.
     */
    public static class DependencyArgs extends CgFieldBuilder<DependencyArgs> {

        public DependencyArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the Dependency.
         */
        public DependencyArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the Dependency.
         */
        public DependencyArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>devopsAdoptionEnabledNamespaces</code>. The required ones are always parameters of the method.
     */
    public static class DevopsAdoptionEnabledNamespacesArgs extends CgFieldBuilder<DevopsAdoptionEnabledNamespacesArgs> {

        public DevopsAdoptionEnabledNamespacesArgs $_addAllArgs() {
            $_arg("displayNamespaceId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter by display namespace.
         */
        public DevopsAdoptionEnabledNamespacesArgs displayNamespaceId() {
            return $_arg("displayNamespaceId");
        }

        /**
         * Filter by display namespace.
         */
        public DevopsAdoptionEnabledNamespacesArgs displayNamespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("displayNamespaceId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DevopsAdoptionEnabledNamespacesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DevopsAdoptionEnabledNamespacesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DevopsAdoptionEnabledNamespacesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DevopsAdoptionEnabledNamespacesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DevopsAdoptionEnabledNamespacesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DevopsAdoptionEnabledNamespacesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DevopsAdoptionEnabledNamespacesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DevopsAdoptionEnabledNamespacesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>duoDefaultNamespaceCandidates</code>. The required ones are always parameters of the method.
     */
    public static class DuoDefaultNamespaceCandidatesArgs extends CgFieldBuilder<DuoDefaultNamespaceCandidatesArgs> {

        public DuoDefaultNamespaceCandidatesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoDefaultNamespaceCandidatesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoDefaultNamespaceCandidatesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoDefaultNamespaceCandidatesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoDefaultNamespaceCandidatesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoDefaultNamespaceCandidatesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoDefaultNamespaceCandidatesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoDefaultNamespaceCandidatesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoDefaultNamespaceCandidatesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>duoWorkflowBranches</code>. The required ones are always parameters of the method.
     */
    public static class DuoWorkflowBranchesArgs extends CgFieldBuilder<DuoWorkflowBranchesArgs> {

        public DuoWorkflowBranchesArgs $_addAllArgs() {
            $_arg("workflowId");
            $_arg("threadTs");
            return this;
        }

        /**
         * Global ID of the session.
         */
        public DuoWorkflowBranchesArgs workflowId() {
            return $_arg("workflowId");
        }

        /**
         * Global ID of the session.
         */
        public DuoWorkflowBranchesArgs workflowId(Consumer<CgArgBuilder> options) {
            return $_arg("workflowId", options);
        }

        /**
         * Identifier of the checkpoint that introduced a user message, from `DuoMessage.threadTs`. Must be a message on the current branch of the session. Returns the other attempts at the same turn, so the branch that message belongs to is excluded.
         */
        public DuoWorkflowBranchesArgs threadTs() {
            return $_arg("threadTs");
        }

        /**
         * Identifier of the checkpoint that introduced a user message, from `DuoMessage.threadTs`. Must be a message on the current branch of the session. Returns the other attempts at the same turn, so the branch that message belongs to is excluded.
         */
        public DuoWorkflowBranchesArgs threadTs(Consumer<CgArgBuilder> options) {
            return $_arg("threadTs", options);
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
     * Arguments of <code>echo</code>. The required ones are always parameters of the method.
     */
    public static class EchoArgs extends CgFieldBuilder<EchoArgs> {

        public EchoArgs $_addAllArgs() {
            $_arg("text");
            return this;
        }

        /**
         * Text to echo back.
         */
        public EchoArgs text() {
            return $_arg("text");
        }

        /**
         * Text to echo back.
         */
        public EchoArgs text(Consumer<CgArgBuilder> options) {
            return $_arg("text", options);
        }
    }

    /**
     * Arguments of <code>epicBoardList</code>. The required ones are always parameters of the method.
     */
    public static class EpicBoardListArgs extends CgFieldBuilder<EpicBoardListArgs> {

        public EpicBoardListArgs $_addAllArgs() {
            $_arg("id");
            $_arg("epicFilters");
            return this;
        }

        /**
         * Global ID of the list.
         */
        public EpicBoardListArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the list.
         */
        public EpicBoardListArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Filters applied when getting epic metadata in the epic board list.
         */
        public EpicBoardListArgs epicFilters() {
            return $_arg("epicFilters");
        }

        /**
         * Filters applied when getting epic metadata in the epic board list.
         */
        public EpicBoardListArgs epicFilters(Consumer<EpicFiltersCgBuilder> selection) {
            return $_arg("epicFilters", new EpicFiltersCgBuilder(), selection);
        }

        /**
         * Filters applied when getting epic metadata in the epic board list.
         */
        public EpicBoardListArgs epicFilters(Consumer<EpicFiltersCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("epicFilters", new EpicFiltersCgBuilder(), selection, options);
        }
    }

    /**
     * Arguments of <code>featureFlagEnabled</code>. The required ones are always parameters of the method.
     */
    public static class FeatureFlagEnabledArgs extends CgFieldBuilder<FeatureFlagEnabledArgs> {

        public FeatureFlagEnabledArgs $_addAllArgs() {
            $_arg("name");
            return this;
        }

        /**
         * Name of the feature flag.
         */
        public FeatureFlagEnabledArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the feature flag.
         */
        public FeatureFlagEnabledArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>functionalVerificationStatus</code>. The required ones are always parameters of the method.
     */
    public static class FunctionalVerificationStatusArgs extends CgFieldBuilder<FunctionalVerificationStatusArgs> {

        public FunctionalVerificationStatusArgs $_addAllArgs() {
            $_arg("checkType");
            return this;
        }

        /**
         * Type of functional verification check to read the status of.
         */
        public FunctionalVerificationStatusArgs checkType() {
            return $_arg("checkType");
        }

        /**
         * Type of functional verification check to read the status of.
         */
        public FunctionalVerificationStatusArgs checkType(Consumer<CgArgBuilder> options) {
            return $_arg("checkType", options);
        }
    }

    /**
     * Arguments of <code>geoNode</code>. The required ones are always parameters of the method.
     */
    public static class GeoNodeArgs extends CgFieldBuilder<GeoNodeArgs> {

        public GeoNodeArgs $_addAllArgs() {
            $_arg("name");
            return this;
        }

        /**
         * Name of the Geo node. Defaults to the current Geo node name.
         */
        public GeoNodeArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the Geo node. Defaults to the current Geo node name.
         */
        public GeoNodeArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>gitlabCreditsAvailable</code>. The required ones are always parameters of the method.
     */
    public static class GitlabCreditsAvailableArgs extends CgFieldBuilder<GitlabCreditsAvailableArgs> {

        public GitlabCreditsAvailableArgs $_addAllArgs() {
            $_arg("namespaceId");
            return this;
        }

        /**
         * Global ID of the namespace to check credits for.
         */
        public GitlabCreditsAvailableArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * Global ID of the namespace to check credits for.
         */
        public GitlabCreditsAvailableArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }
    }

    /**
     * Arguments of <code>gitlabCreditsUnavailableReason</code>. The required ones are always parameters of the method.
     */
    public static class GitlabCreditsUnavailableReasonArgs extends CgFieldBuilder<GitlabCreditsUnavailableReasonArgs> {

        public GitlabCreditsUnavailableReasonArgs $_addAllArgs() {
            $_arg("namespaceId");
            return this;
        }

        /**
         * Global ID of the namespace to check credits for.
         */
        public GitlabCreditsUnavailableReasonArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * Global ID of the namespace to check credits for.
         */
        public GitlabCreditsUnavailableReasonArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }
    }

    /**
     * Arguments of <code>googleCloudArtifactRegistryRepositoryArtifact</code>. The required ones are always parameters of the method.
     */
    public static class GoogleCloudArtifactRegistryRepositoryArtifactArgs extends CgFieldBuilder<GoogleCloudArtifactRegistryRepositoryArtifactArgs> {

        public GoogleCloudArtifactRegistryRepositoryArtifactArgs $_addAllArgs() {
            $_arg("googleCloudProjectId");
            $_arg("location");
            $_arg("repository");
            $_arg("image");
            $_arg("projectPath");
            return this;
        }

        /**
         * ID of the Google Cloud project.
         */
        public GoogleCloudArtifactRegistryRepositoryArtifactArgs googleCloudProjectId() {
            return $_arg("googleCloudProjectId");
        }

        /**
         * ID of the Google Cloud project.
         */
        public GoogleCloudArtifactRegistryRepositoryArtifactArgs googleCloudProjectId(Consumer<CgArgBuilder> options) {
            return $_arg("googleCloudProjectId", options);
        }

        /**
         * Location of the Artifact Registry repository.
         */
        public GoogleCloudArtifactRegistryRepositoryArtifactArgs location() {
            return $_arg("location");
        }

        /**
         * Location of the Artifact Registry repository.
         */
        public GoogleCloudArtifactRegistryRepositoryArtifactArgs location(Consumer<CgArgBuilder> options) {
            return $_arg("location", options);
        }

        /**
         * Repository on the Google Artifact Registry.
         */
        public GoogleCloudArtifactRegistryRepositoryArtifactArgs repository() {
            return $_arg("repository");
        }

        /**
         * Repository on the Google Artifact Registry.
         */
        public GoogleCloudArtifactRegistryRepositoryArtifactArgs repository(Consumer<CgArgBuilder> options) {
            return $_arg("repository", options);
        }

        /**
         * Name of the image in the Google Artifact Registry.
         */
        public GoogleCloudArtifactRegistryRepositoryArtifactArgs image() {
            return $_arg("image");
        }

        /**
         * Name of the image in the Google Artifact Registry.
         */
        public GoogleCloudArtifactRegistryRepositoryArtifactArgs image(Consumer<CgArgBuilder> options) {
            return $_arg("image", options);
        }

        /**
         * Full project path.
         */
        public GoogleCloudArtifactRegistryRepositoryArtifactArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Full project path.
         */
        public GoogleCloudArtifactRegistryRepositoryArtifactArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }
    }

    /**
     * Arguments of <code>group</code>. The required ones are always parameters of the method.
     */
    public static class GroupArgs extends CgFieldBuilder<GroupArgs> {

        public GroupArgs $_addAllArgs() {
            $_arg("fullPath");
            return this;
        }

        /**
         * Full path of the group. For example, `gitlab-org/gitlab-foss`.
         */
        public GroupArgs fullPath() {
            return $_arg("fullPath");
        }

        /**
         * Full path of the group. For example, `gitlab-org/gitlab-foss`.
         */
        public GroupArgs fullPath(Consumer<CgArgBuilder> options) {
            return $_arg("fullPath", options);
        }
    }

    /**
     * Arguments of <code>groupSecret</code>. The required ones are always parameters of the method.
     */
    public static class GroupSecretArgs extends CgFieldBuilder<GroupSecretArgs> {

        public GroupSecretArgs $_addAllArgs() {
            $_arg("groupPath");
            $_arg("name");
            return this;
        }

        /**
         * Group the secret belongs to.
         */
        public GroupSecretArgs groupPath() {
            return $_arg("groupPath");
        }

        /**
         * Group the secret belongs to.
         */
        public GroupSecretArgs groupPath(Consumer<CgArgBuilder> options) {
            return $_arg("groupPath", options);
        }

        /**
         * Name of the group secret to view.
         */
        public GroupSecretArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the group secret to view.
         */
        public GroupSecretArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>groupSecrets</code>. The required ones are always parameters of the method.
     */
    public static class GroupSecretsArgs extends CgFieldBuilder<GroupSecretsArgs> {

        public GroupSecretsArgs $_addAllArgs() {
            $_arg("groupPath");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Group the secrets belong to.
         */
        public GroupSecretsArgs groupPath() {
            return $_arg("groupPath");
        }

        /**
         * Group the secrets belong to.
         */
        public GroupSecretsArgs groupPath(Consumer<CgArgBuilder> options) {
            return $_arg("groupPath", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupSecretsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupSecretsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupSecretsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupSecretsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupSecretsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupSecretsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupSecretsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupSecretsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>groupSecretsCount</code>. The required ones are always parameters of the method.
     */
    public static class GroupSecretsCountArgs extends CgFieldBuilder<GroupSecretsCountArgs> {

        public GroupSecretsCountArgs $_addAllArgs() {
            $_arg("groupPath");
            return this;
        }

        /**
         * Full path of the group.
         */
        public GroupSecretsCountArgs groupPath() {
            return $_arg("groupPath");
        }

        /**
         * Full path of the group.
         */
        public GroupSecretsCountArgs groupPath(Consumer<CgArgBuilder> options) {
            return $_arg("groupPath", options);
        }
    }

    /**
     * Arguments of <code>groupSecretsManager</code>. The required ones are always parameters of the method.
     */
    public static class GroupSecretsManagerArgs extends CgFieldBuilder<GroupSecretsManagerArgs> {

        public GroupSecretsManagerArgs $_addAllArgs() {
            $_arg("groupPath");
            return this;
        }

        /**
         * Group of the secrets manager.
         */
        public GroupSecretsManagerArgs groupPath() {
            return $_arg("groupPath");
        }

        /**
         * Group of the secrets manager.
         */
        public GroupSecretsManagerArgs groupPath(Consumer<CgArgBuilder> options) {
            return $_arg("groupPath", options);
        }
    }

    /**
     * Arguments of <code>groupSecretsNeedingRotation</code>. The required ones are always parameters of the method.
     */
    public static class GroupSecretsNeedingRotationArgs extends CgFieldBuilder<GroupSecretsNeedingRotationArgs> {

        public GroupSecretsNeedingRotationArgs $_addAllArgs() {
            $_arg("groupPath");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Group the secrets belong to.
         */
        public GroupSecretsNeedingRotationArgs groupPath() {
            return $_arg("groupPath");
        }

        /**
         * Group the secrets belong to.
         */
        public GroupSecretsNeedingRotationArgs groupPath(Consumer<CgArgBuilder> options) {
            return $_arg("groupPath", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupSecretsNeedingRotationArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupSecretsNeedingRotationArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupSecretsNeedingRotationArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupSecretsNeedingRotationArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupSecretsNeedingRotationArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupSecretsNeedingRotationArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupSecretsNeedingRotationArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupSecretsNeedingRotationArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>groupSecretsPermissions</code>. The required ones are always parameters of the method.
     */
    public static class GroupSecretsPermissionsArgs extends CgFieldBuilder<GroupSecretsPermissionsArgs> {

        public GroupSecretsPermissionsArgs $_addAllArgs() {
            $_arg("groupPath");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Group the secrets permission belong to.
         */
        public GroupSecretsPermissionsArgs groupPath() {
            return $_arg("groupPath");
        }

        /**
         * Group the secrets permission belong to.
         */
        public GroupSecretsPermissionsArgs groupPath(Consumer<CgArgBuilder> options) {
            return $_arg("groupPath", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupSecretsPermissionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupSecretsPermissionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupSecretsPermissionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupSecretsPermissionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupSecretsPermissionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupSecretsPermissionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupSecretsPermissionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupSecretsPermissionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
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
     * Arguments of <code>instanceExternalAuditEventDestinations</code>. The required ones are always parameters of the method.
     */
    public static class InstanceExternalAuditEventDestinationsArgs extends CgFieldBuilder<InstanceExternalAuditEventDestinationsArgs> {

        public InstanceExternalAuditEventDestinationsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public InstanceExternalAuditEventDestinationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public InstanceExternalAuditEventDestinationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public InstanceExternalAuditEventDestinationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public InstanceExternalAuditEventDestinationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public InstanceExternalAuditEventDestinationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public InstanceExternalAuditEventDestinationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public InstanceExternalAuditEventDestinationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public InstanceExternalAuditEventDestinationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>instanceGoogleCloudLoggingConfigurations</code>. The required ones are always parameters of the method.
     */
    public static class InstanceGoogleCloudLoggingConfigurationsArgs extends CgFieldBuilder<InstanceGoogleCloudLoggingConfigurationsArgs> {

        public InstanceGoogleCloudLoggingConfigurationsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public InstanceGoogleCloudLoggingConfigurationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public InstanceGoogleCloudLoggingConfigurationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public InstanceGoogleCloudLoggingConfigurationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public InstanceGoogleCloudLoggingConfigurationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public InstanceGoogleCloudLoggingConfigurationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public InstanceGoogleCloudLoggingConfigurationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public InstanceGoogleCloudLoggingConfigurationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public InstanceGoogleCloudLoggingConfigurationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>integrationExclusions</code>. The required ones are always parameters of the method.
     */
    public static class IntegrationExclusionsArgs extends CgFieldBuilder<IntegrationExclusionsArgs> {

        public IntegrationExclusionsArgs $_addAllArgs() {
            $_arg("integrationName");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Type of integration.
         */
        public IntegrationExclusionsArgs integrationName() {
            return $_arg("integrationName");
        }

        /**
         * Type of integration.
         */
        public IntegrationExclusionsArgs integrationName(Consumer<CgArgBuilder> options) {
            return $_arg("integrationName", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IntegrationExclusionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IntegrationExclusionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IntegrationExclusionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IntegrationExclusionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IntegrationExclusionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IntegrationExclusionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IntegrationExclusionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IntegrationExclusionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>issue</code>. The required ones are always parameters of the method.
     */
    public static class IssueArgs extends CgFieldBuilder<IssueArgs> {

        public IssueArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the issue.
         */
        public IssueArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the issue.
         */
        public IssueArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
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
            $_arg("includeArchived");
            $_arg("state");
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
         * Whether to include issues from archived projects. Defaults to `false`.
         */
        public IssuesArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Whether to include issues from archived projects. Defaults to `false`.
         */
        public IssuesArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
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
     * Arguments of <code>iteration</code>. The required ones are always parameters of the method.
     */
    public static class IterationArgs extends CgFieldBuilder<IterationArgs> {

        public IterationArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Find an iteration by its ID.
         */
        public IterationArgs id() {
            return $_arg("id");
        }

        /**
         * Find an iteration by its ID.
         */
        public IterationArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>jobs</code>. The required ones are always parameters of the method.
     */
    public static class JobsArgs extends CgFieldBuilder<JobsArgs> {

        public JobsArgs $_addAllArgs() {
            $_arg("statuses");
            $_arg("runnerTypes");
            $_arg("compatibleRunnerId");
            $_arg("failureReason");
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
         * Filter jobs by runner type if feature flag `:admin_jobs_filter_runner_type` is enabled. Introduced in GitLab 16.4: Status: Experiment.
         */
        public JobsArgs runnerTypes() {
            return $_arg("runnerTypes");
        }

        /**
         * Filter jobs by runner type if feature flag `:admin_jobs_filter_runner_type` is enabled. Introduced in GitLab 16.4: Status: Experiment.
         */
        public JobsArgs runnerTypes(Consumer<CgArgBuilder> options) {
            return $_arg("runnerTypes", options);
        }

        /**
         * ID of a runner that matches the requirements of the jobs returned (normally used when filtering pending jobs). Introduced in GitLab 18.1: Status: Experiment.
         */
        public JobsArgs compatibleRunnerId() {
            return $_arg("compatibleRunnerId");
        }

        /**
         * ID of a runner that matches the requirements of the jobs returned (normally used when filtering pending jobs). Introduced in GitLab 18.1: Status: Experiment.
         */
        public JobsArgs compatibleRunnerId(Consumer<CgArgBuilder> options) {
            return $_arg("compatibleRunnerId", options);
        }

        /**
         * Filter jobs by failure reason. Currently only `RUNNER_SYSTEM_FAILURE` together with `runnerTypes: INSTANCE_TYPE` is supported. Introduced in GitLab 16.4: Status: Experiment.
         */
        public JobsArgs failureReason() {
            return $_arg("failureReason");
        }

        /**
         * Filter jobs by failure reason. Currently only `RUNNER_SYSTEM_FAILURE` together with `runnerTypes: INSTANCE_TYPE` is supported. Introduced in GitLab 16.4: Status: Experiment.
         */
        public JobsArgs failureReason(Consumer<CgArgBuilder> options) {
            return $_arg("failureReason", options);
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
     * Arguments of <code>knowledgeGraphExcludedNamespaces</code>. The required ones are always parameters of the method.
     */
    public static class KnowledgeGraphExcludedNamespacesArgs extends CgFieldBuilder<KnowledgeGraphExcludedNamespacesArgs> {

        public KnowledgeGraphExcludedNamespacesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public KnowledgeGraphExcludedNamespacesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public KnowledgeGraphExcludedNamespacesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public KnowledgeGraphExcludedNamespacesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public KnowledgeGraphExcludedNamespacesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public KnowledgeGraphExcludedNamespacesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public KnowledgeGraphExcludedNamespacesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public KnowledgeGraphExcludedNamespacesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public KnowledgeGraphExcludedNamespacesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>ldapAdminRoleLinks</code>. The required ones are always parameters of the method.
     */
    public static class LdapAdminRoleLinksArgs extends CgFieldBuilder<LdapAdminRoleLinksArgs> {

        public LdapAdminRoleLinksArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LdapAdminRoleLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LdapAdminRoleLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LdapAdminRoleLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LdapAdminRoleLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LdapAdminRoleLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LdapAdminRoleLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LdapAdminRoleLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LdapAdminRoleLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>licenseHistoryEntries</code>. The required ones are always parameters of the method.
     */
    public static class LicenseHistoryEntriesArgs extends CgFieldBuilder<LicenseHistoryEntriesArgs> {

        public LicenseHistoryEntriesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LicenseHistoryEntriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LicenseHistoryEntriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LicenseHistoryEntriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LicenseHistoryEntriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LicenseHistoryEntriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LicenseHistoryEntriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LicenseHistoryEntriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LicenseHistoryEntriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>memberRole</code>. The required ones are always parameters of the method.
     */
    public static class MemberRoleArgs extends CgFieldBuilder<MemberRoleArgs> {

        public MemberRoleArgs $_addAllArgs() {
            $_arg("assignable");
            $_arg("id");
            $_arg("ids");
            $_arg("orderBy");
            $_arg("sort");
            return this;
        }

        /**
         * Filter for member roles the current user can assign.
         */
        public MemberRoleArgs assignable() {
            return $_arg("assignable");
        }

        /**
         * Filter for member roles the current user can assign.
         */
        public MemberRoleArgs assignable(Consumer<CgArgBuilder> options) {
            return $_arg("assignable", options);
        }

        /**
         * Global ID of the member role to look up.
         */
        public MemberRoleArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the member role to look up.
         */
        public MemberRoleArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Global IDs of the member role to look up.
         */
        public MemberRoleArgs ids() {
            return $_arg("ids");
        }

        /**
         * Global IDs of the member role to look up.
         */
        public MemberRoleArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Ordering column. Default is NAME.
         */
        public MemberRoleArgs orderBy() {
            return $_arg("orderBy");
        }

        /**
         * Ordering column. Default is NAME.
         */
        public MemberRoleArgs orderBy(Consumer<CgArgBuilder> options) {
            return $_arg("orderBy", options);
        }

        /**
         * Ordering column. Default is ASC.
         */
        public MemberRoleArgs sort() {
            return $_arg("sort");
        }

        /**
         * Ordering column. Default is ASC.
         */
        public MemberRoleArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }
    }

    /**
     * Arguments of <code>memberRolePermissions</code>. The required ones are always parameters of the method.
     */
    public static class MemberRolePermissionsArgs extends CgFieldBuilder<MemberRolePermissionsArgs> {

        public MemberRolePermissionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MemberRolePermissionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MemberRolePermissionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MemberRolePermissionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MemberRolePermissionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MemberRolePermissionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MemberRolePermissionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MemberRolePermissionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MemberRolePermissionsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>mergeRequest</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestArgs extends CgFieldBuilder<MergeRequestArgs> {

        public MergeRequestArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the merge request.
         */
        public MergeRequestArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the merge request.
         */
        public MergeRequestArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>mergeRequests</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestsArgs extends CgFieldBuilder<MergeRequestsArgs> {

        public MergeRequestsArgs $_addAllArgs() {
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
            $_arg("includeArchived");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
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
         * Whether to include merge requests from archived projects. Defaults to `false`.
         */
        public MergeRequestsArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Whether to include merge requests from archived projects. Defaults to `false`.
         */
        public MergeRequestsArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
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
     * Arguments of <code>milestone</code>. The required ones are always parameters of the method.
     */
    public static class MilestoneArgs extends CgFieldBuilder<MilestoneArgs> {

        public MilestoneArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Find a milestone by its ID.
         */
        public MilestoneArgs id() {
            return $_arg("id");
        }

        /**
         * Find a milestone by its ID.
         */
        public MilestoneArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>mlExperiment</code>. The required ones are always parameters of the method.
     */
    public static class MlExperimentArgs extends CgFieldBuilder<MlExperimentArgs> {

        public MlExperimentArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the experiment.
         */
        public MlExperimentArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the experiment.
         */
        public MlExperimentArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>mlModel</code>. The required ones are always parameters of the method.
     */
    public static class MlModelArgs extends CgFieldBuilder<MlModelArgs> {

        public MlModelArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the model.
         */
        public MlModelArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the model.
         */
        public MlModelArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>namespace</code>. The required ones are always parameters of the method.
     */
    public static class NamespaceArgs extends CgFieldBuilder<NamespaceArgs> {

        public NamespaceArgs $_addAllArgs() {
            $_arg("fullPath");
            return this;
        }

        /**
         * Full path of the namespace. For example, `gitlab-org/gitlab-foss`.
         */
        public NamespaceArgs fullPath() {
            return $_arg("fullPath");
        }

        /**
         * Full path of the namespace. For example, `gitlab-org/gitlab-foss`.
         */
        public NamespaceArgs fullPath(Consumer<CgArgBuilder> options) {
            return $_arg("fullPath", options);
        }
    }

    /**
     * Arguments of <code>namespaceSecretsManagerEnrollment</code>. The required ones are always parameters of the method.
     */
    public static class NamespaceSecretsManagerEnrollmentArgs extends CgFieldBuilder<NamespaceSecretsManagerEnrollmentArgs> {

        public NamespaceSecretsManagerEnrollmentArgs $_addAllArgs() {
            $_arg("namespacePath");
            return this;
        }

        /**
         * Full path of the namespace.
         */
        public NamespaceSecretsManagerEnrollmentArgs namespacePath() {
            return $_arg("namespacePath");
        }

        /**
         * Full path of the namespace.
         */
        public NamespaceSecretsManagerEnrollmentArgs namespacePath(Consumer<CgArgBuilder> options) {
            return $_arg("namespacePath", options);
        }
    }

    /**
     * Arguments of <code>namespaceSecurityProjects</code>. The required ones are always parameters of the method.
     */
    public static class NamespaceSecurityProjectsArgs extends CgFieldBuilder<NamespaceSecurityProjectsArgs> {

        public NamespaceSecurityProjectsArgs $_addAllArgs() {
            $_arg("namespaceId");
            $_arg("search");
            $_arg("vulnerabilityCountFilters");
            $_arg("securityAnalyzerFilters");
            $_arg("attributeFilters");
            $_arg("hasScanners");
            $_arg("hasFailedOrWarning");
            $_arg("hasStale");
            $_arg("includeSubgroups");
            $_arg("sortBy");
            $_arg("triggerType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Global ID of the namespace.
         */
        public NamespaceSecurityProjectsArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * Global ID of the namespace.
         */
        public NamespaceSecurityProjectsArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }

        /**
         * Search projects by name.
         */
        public NamespaceSecurityProjectsArgs search() {
            return $_arg("search");
        }

        /**
         * Search projects by name.
         */
        public NamespaceSecurityProjectsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Filter projects by vulnerability counts using comparison operators.
         */
        public NamespaceSecurityProjectsArgs vulnerabilityCountFilters() {
            return $_arg("vulnerabilityCountFilters");
        }

        /**
         * Filter projects by vulnerability counts using comparison operators.
         */
        public NamespaceSecurityProjectsArgs vulnerabilityCountFilters(Consumer<VulnerabilityCountFilterInputCgBuilder> selection) {
            return $_arg("vulnerabilityCountFilters", new VulnerabilityCountFilterInputCgBuilder(), selection);
        }

        /**
         * Filter projects by vulnerability counts using comparison operators.
         */
        public NamespaceSecurityProjectsArgs vulnerabilityCountFilters(Consumer<VulnerabilityCountFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("vulnerabilityCountFilters", new VulnerabilityCountFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter projects by analyzer type and status.
         */
        public NamespaceSecurityProjectsArgs securityAnalyzerFilters() {
            return $_arg("securityAnalyzerFilters");
        }

        /**
         * Filter projects by analyzer type and status.
         */
        public NamespaceSecurityProjectsArgs securityAnalyzerFilters(Consumer<AnalyzerFilterInputCgBuilder> selection) {
            return $_arg("securityAnalyzerFilters", new AnalyzerFilterInputCgBuilder(), selection);
        }

        /**
         * Filter projects by analyzer type and status.
         */
        public NamespaceSecurityProjectsArgs securityAnalyzerFilters(Consumer<AnalyzerFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("securityAnalyzerFilters", new AnalyzerFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter projects by security attributes. Up to 20 items.
         */
        public NamespaceSecurityProjectsArgs attributeFilters() {
            return $_arg("attributeFilters");
        }

        /**
         * Filter projects by security attributes. Up to 20 items.
         */
        public NamespaceSecurityProjectsArgs attributeFilters(Consumer<AttributeFilterInputCgBuilder> selection) {
            return $_arg("attributeFilters", new AttributeFilterInputCgBuilder(), selection);
        }

        /**
         * Filter projects by security attributes. Up to 20 items.
         */
        public NamespaceSecurityProjectsArgs attributeFilters(Consumer<AttributeFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("attributeFilters", new AttributeFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter projects by whether they have any configured security scans. Introduced in GitLab 19.0: Status: Experiment.
         */
        public NamespaceSecurityProjectsArgs hasScanners() {
            return $_arg("hasScanners");
        }

        /**
         * Filter projects by whether they have any configured security scans. Introduced in GitLab 19.0: Status: Experiment.
         */
        public NamespaceSecurityProjectsArgs hasScanners(Consumer<CgArgBuilder> options) {
            return $_arg("hasScanners", options);
        }

        /**
         * Filter projects by whether they have any failed security scans. Warnings have no effect on this filter. Introduced in GitLab 19.0: Status: Experiment.
         */
        public NamespaceSecurityProjectsArgs hasFailedOrWarning() {
            return $_arg("hasFailedOrWarning");
        }

        /**
         * Filter projects by whether they have any failed security scans. Warnings have no effect on this filter. Introduced in GitLab 19.0: Status: Experiment.
         */
        public NamespaceSecurityProjectsArgs hasFailedOrWarning(Consumer<CgArgBuilder> options) {
            return $_arg("hasFailedOrWarning", options);
        }

        /**
         * Filter projects by whether they have any failed security scans. Introduced in GitLab 19.0: Status: Experiment.
         */
        public NamespaceSecurityProjectsArgs hasStale() {
            return $_arg("hasStale");
        }

        /**
         * Filter projects by whether they have any failed security scans. Introduced in GitLab 19.0: Status: Experiment.
         */
        public NamespaceSecurityProjectsArgs hasStale(Consumer<CgArgBuilder> options) {
            return $_arg("hasStale", options);
        }

        /**
         * Include also subgroup projects.
         */
        public NamespaceSecurityProjectsArgs includeSubgroups() {
            return $_arg("includeSubgroups");
        }

        /**
         * Include also subgroup projects.
         */
        public NamespaceSecurityProjectsArgs includeSubgroups(Consumer<CgArgBuilder> options) {
            return $_arg("includeSubgroups", options);
        }

        /**
         * Sort projects by analyzer status. Introduced in GitLab 19.2: Status: Experiment.
         */
        public NamespaceSecurityProjectsArgs sortBy() {
            return $_arg("sortBy");
        }

        /**
         * Sort projects by analyzer status. Introduced in GitLab 19.2: Status: Experiment.
         */
        public NamespaceSecurityProjectsArgs sortBy(Consumer<CgArgBuilder> options) {
            return $_arg("sortBy", options);
        }

        /**
         * Filter projects by attached triage and remediation trigger type. Introduced in GitLab 19.5: Status: Experiment.
         */
        public NamespaceSecurityProjectsArgs triggerType() {
            return $_arg("triggerType");
        }

        /**
         * Filter projects by attached triage and remediation trigger type. Introduced in GitLab 19.5: Status: Experiment.
         */
        public NamespaceSecurityProjectsArgs triggerType(Consumer<CgArgBuilder> options) {
            return $_arg("triggerType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NamespaceSecurityProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NamespaceSecurityProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NamespaceSecurityProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NamespaceSecurityProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NamespaceSecurityProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NamespaceSecurityProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NamespaceSecurityProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NamespaceSecurityProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>note</code>. The required ones are always parameters of the method.
     */
    public static class NoteArgs extends CgFieldBuilder<NoteArgs> {

        public NoteArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the note.
         */
        public NoteArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the note.
         */
        public NoteArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>organization</code>. The required ones are always parameters of the method.
     */
    public static class OrganizationArgs extends CgFieldBuilder<OrganizationArgs> {

        public OrganizationArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the organization.
         */
        public OrganizationArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the organization.
         */
        public OrganizationArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>organizations</code>. The required ones are always parameters of the method.
     */
    public static class OrganizationsArgs extends CgFieldBuilder<OrganizationsArgs> {

        public OrganizationsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("excludeDefault");
            $_arg("state");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query, which can be for the organization name or a path.
         */
        public OrganizationsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query, which can be for the organization name or a path.
         */
        public OrganizationsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Excludes the Default organization from results. Introduced in GitLab 19.1: Status: Experiment.
         */
        public OrganizationsArgs excludeDefault() {
            return $_arg("excludeDefault");
        }

        /**
         * Excludes the Default organization from results. Introduced in GitLab 19.1: Status: Experiment.
         */
        public OrganizationsArgs excludeDefault(Consumer<CgArgBuilder> options) {
            return $_arg("excludeDefault", options);
        }

        /**
         * Filter organizations by state. Introduced in GitLab 19.1: Status: Experiment.
         */
        public OrganizationsArgs state() {
            return $_arg("state");
        }

        /**
         * Filter organizations by state. Introduced in GitLab 19.1: Status: Experiment.
         */
        public OrganizationsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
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
     * Arguments of <code>package</code>. The required ones are always parameters of the method.
     */
    public static class PackageArgs extends CgFieldBuilder<PackageArgs> {

        public PackageArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the package.
         */
        public PackageArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the package.
         */
        public PackageArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>packageMetadataAdvisories</code>. The required ones are always parameters of the method.
     */
    public static class PackageMetadataAdvisoriesArgs extends CgFieldBuilder<PackageMetadataAdvisoriesArgs> {

        public PackageMetadataAdvisoriesArgs $_addAllArgs() {
            $_arg("identifiers");
            $_arg("createdAfter");
            $_arg("updatedAfter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Array of advisory identifiers.
         */
        public PackageMetadataAdvisoriesArgs identifiers() {
            return $_arg("identifiers");
        }

        /**
         * Array of advisory identifiers.
         */
        public PackageMetadataAdvisoriesArgs identifiers(Consumer<CgArgBuilder> options) {
            return $_arg("identifiers", options);
        }

        /**
         * Filter advisories created after the datetime.
         */
        public PackageMetadataAdvisoriesArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Filter advisories created after the datetime.
         */
        public PackageMetadataAdvisoriesArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Filter advisories updated after the datetime.
         */
        public PackageMetadataAdvisoriesArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Filter advisories updated after the datetime.
         */
        public PackageMetadataAdvisoriesArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackageMetadataAdvisoriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PackageMetadataAdvisoriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackageMetadataAdvisoriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PackageMetadataAdvisoriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackageMetadataAdvisoriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PackageMetadataAdvisoriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackageMetadataAdvisoriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PackageMetadataAdvisoriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>packageMetadataAdvisory</code>. The required ones are always parameters of the method.
     */
    public static class PackageMetadataAdvisoryArgs extends CgFieldBuilder<PackageMetadataAdvisoryArgs> {

        public PackageMetadataAdvisoryArgs $_addAllArgs() {
            $_arg("id");
            $_arg("identifier");
            return this;
        }

        /**
         * Global ID of the advisory.
         */
        public PackageMetadataAdvisoryArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the advisory.
         */
        public PackageMetadataAdvisoryArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Identifier of the advisory.
         */
        public PackageMetadataAdvisoryArgs identifier() {
            return $_arg("identifier");
        }

        /**
         * Identifier of the advisory.
         */
        public PackageMetadataAdvisoryArgs identifier(Consumer<CgArgBuilder> options) {
            return $_arg("identifier", options);
        }
    }

    /**
     * Arguments of <code>pipelineExecutionSchedulePolicyTestRun</code>. The required ones are always parameters of the method.
     */
    public static class PipelineExecutionSchedulePolicyTestRunArgs extends CgFieldBuilder<PipelineExecutionSchedulePolicyTestRunArgs> {

        public PipelineExecutionSchedulePolicyTestRunArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the policy schedule test run.
         */
        public PipelineExecutionSchedulePolicyTestRunArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the policy schedule test run.
         */
        public PipelineExecutionSchedulePolicyTestRunArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>project</code>. The required ones are always parameters of the method.
     */
    public static class ProjectArgs extends CgFieldBuilder<ProjectArgs> {

        public ProjectArgs $_addAllArgs() {
            $_arg("fullPath");
            return this;
        }

        /**
         * Full path of the project. For example, `gitlab-org/gitlab-foss`.
         */
        public ProjectArgs fullPath() {
            return $_arg("fullPath");
        }

        /**
         * Full path of the project. For example, `gitlab-org/gitlab-foss`.
         */
        public ProjectArgs fullPath(Consumer<CgArgBuilder> options) {
            return $_arg("fullPath", options);
        }
    }

    /**
     * Arguments of <code>projectComplianceViolation</code>. The required ones are always parameters of the method.
     */
    public static class ProjectComplianceViolationArgs extends CgFieldBuilder<ProjectComplianceViolationArgs> {

        public ProjectComplianceViolationArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the project compliance violation.
         */
        public ProjectComplianceViolationArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the project compliance violation.
         */
        public ProjectComplianceViolationArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>projectSecret</code>. The required ones are always parameters of the method.
     */
    public static class ProjectSecretArgs extends CgFieldBuilder<ProjectSecretArgs> {

        public ProjectSecretArgs $_addAllArgs() {
            $_arg("projectPath");
            $_arg("name");
            return this;
        }

        /**
         * Project the secrets belong to.
         */
        public ProjectSecretArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Project the secrets belong to.
         */
        public ProjectSecretArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }

        /**
         * Name of the project secret to view.
         */
        public ProjectSecretArgs name() {
            return $_arg("name");
        }

        /**
         * Name of the project secret to view.
         */
        public ProjectSecretArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }
    }

    /**
     * Arguments of <code>projectSecrets</code>. The required ones are always parameters of the method.
     */
    public static class ProjectSecretsArgs extends CgFieldBuilder<ProjectSecretsArgs> {

        public ProjectSecretsArgs $_addAllArgs() {
            $_arg("projectPath");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Project the secrets belong to.
         */
        public ProjectSecretsArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Project the secrets belong to.
         */
        public ProjectSecretsArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectSecretsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectSecretsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectSecretsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectSecretsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectSecretsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectSecretsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectSecretsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectSecretsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projectSecretsCount</code>. The required ones are always parameters of the method.
     */
    public static class ProjectSecretsCountArgs extends CgFieldBuilder<ProjectSecretsCountArgs> {

        public ProjectSecretsCountArgs $_addAllArgs() {
            $_arg("projectPath");
            return this;
        }

        /**
         * Full path of the project.
         */
        public ProjectSecretsCountArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Full path of the project.
         */
        public ProjectSecretsCountArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }
    }

    /**
     * Arguments of <code>projectSecretsManager</code>. The required ones are always parameters of the method.
     */
    public static class ProjectSecretsManagerArgs extends CgFieldBuilder<ProjectSecretsManagerArgs> {

        public ProjectSecretsManagerArgs $_addAllArgs() {
            $_arg("projectPath");
            return this;
        }

        /**
         * Project of the secrets manager.
         */
        public ProjectSecretsManagerArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Project of the secrets manager.
         */
        public ProjectSecretsManagerArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }
    }

    /**
     * Arguments of <code>projectSecretsNeedingRotation</code>. The required ones are always parameters of the method.
     */
    public static class ProjectSecretsNeedingRotationArgs extends CgFieldBuilder<ProjectSecretsNeedingRotationArgs> {

        public ProjectSecretsNeedingRotationArgs $_addAllArgs() {
            $_arg("projectPath");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Project the secrets belong to.
         */
        public ProjectSecretsNeedingRotationArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Project the secrets belong to.
         */
        public ProjectSecretsNeedingRotationArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectSecretsNeedingRotationArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectSecretsNeedingRotationArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectSecretsNeedingRotationArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectSecretsNeedingRotationArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectSecretsNeedingRotationArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectSecretsNeedingRotationArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectSecretsNeedingRotationArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectSecretsNeedingRotationArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projectSecretsPermissions</code>. The required ones are always parameters of the method.
     */
    public static class ProjectSecretsPermissionsArgs extends CgFieldBuilder<ProjectSecretsPermissionsArgs> {

        public ProjectSecretsPermissionsArgs $_addAllArgs() {
            $_arg("projectPath");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Project the secrets permissions belong to.
         */
        public ProjectSecretsPermissionsArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Project the secrets permissions belong to.
         */
        public ProjectSecretsPermissionsArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectSecretsPermissionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectSecretsPermissionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectSecretsPermissionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectSecretsPermissionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectSecretsPermissionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectSecretsPermissionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectSecretsPermissionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectSecretsPermissionsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>runner</code>. The required ones are always parameters of the method.
     */
    public static class RunnerArgs extends CgFieldBuilder<RunnerArgs> {

        public RunnerArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Runner ID.
         */
        public RunnerArgs id() {
            return $_arg("id");
        }

        /**
         * Runner ID.
         */
        public RunnerArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>runnerPlatforms</code>. The required ones are always parameters of the method.
     */
    public static class RunnerPlatformsArgs extends CgFieldBuilder<RunnerPlatformsArgs> {

        public RunnerPlatformsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RunnerPlatformsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RunnerPlatformsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RunnerPlatformsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RunnerPlatformsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RunnerPlatformsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RunnerPlatformsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RunnerPlatformsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RunnerPlatformsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>runnerSetup</code>. The required ones are always parameters of the method.
     */
    public static class RunnerSetupArgs extends CgFieldBuilder<RunnerSetupArgs> {

        public RunnerSetupArgs $_addAllArgs() {
            $_arg("platform");
            $_arg("architecture");
            $_arg("projectId");
            $_arg("groupId");
            return this;
        }

        /**
         * Platform to generate the instructions for.
         */
        public RunnerSetupArgs platform() {
            return $_arg("platform");
        }

        /**
         * Platform to generate the instructions for.
         */
        public RunnerSetupArgs platform(Consumer<CgArgBuilder> options) {
            return $_arg("platform", options);
        }

        /**
         * Architecture to generate the instructions for.
         */
        public RunnerSetupArgs architecture() {
            return $_arg("architecture");
        }

        /**
         * Architecture to generate the instructions for.
         */
        public RunnerSetupArgs architecture(Consumer<CgArgBuilder> options) {
            return $_arg("architecture", options);
        }

        /**
         * Project to register the runner for. Deprecated in GitLab 13.11: No longer used.
         *
         * @deprecated No longer used. Deprecated in GitLab 13.11.
         */
        @Deprecated
        public RunnerSetupArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Project to register the runner for. Deprecated in GitLab 13.11: No longer used.
         *
         * @deprecated No longer used. Deprecated in GitLab 13.11.
         */
        @Deprecated
        public RunnerSetupArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Group to register the runner for. Deprecated in GitLab 13.11: No longer used.
         *
         * @deprecated No longer used. Deprecated in GitLab 13.11.
         */
        @Deprecated
        public RunnerSetupArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * Group to register the runner for. Deprecated in GitLab 13.11: No longer used.
         *
         * @deprecated No longer used. Deprecated in GitLab 13.11.
         */
        @Deprecated
        public RunnerSetupArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }
    }

    /**
     * Arguments of <code>runnerUsage</code>. The required ones are always parameters of the method.
     */
    public static class RunnerUsageArgs extends CgFieldBuilder<RunnerUsageArgs> {

        public RunnerUsageArgs $_addAllArgs() {
            $_arg("runnerType");
            $_arg("fullPath");
            $_arg("fromDate");
            $_arg("toDate");
            $_arg("runnersLimit");
            return this;
        }

        /**
         * Filter runners by the type.
         */
        public RunnerUsageArgs runnerType() {
            return $_arg("runnerType");
        }

        /**
         * Filter runners by the type.
         */
        public RunnerUsageArgs runnerType(Consumer<CgArgBuilder> options) {
            return $_arg("runnerType", options);
        }

        /**
         * Filter jobs by the full path of the group or project they belong to. For example, `gitlab-org` or `gitlab-org/gitlab`. Available only to administrators and users with the Maintainer role for the group (when a group is specified), or project (when a project is specified). Limited to runners from 5000 child projects.
         */
        public RunnerUsageArgs fullPath() {
            return $_arg("fullPath");
        }

        /**
         * Filter jobs by the full path of the group or project they belong to. For example, `gitlab-org` or `gitlab-org/gitlab`. Available only to administrators and users with the Maintainer role for the group (when a group is specified), or project (when a project is specified). Limited to runners from 5000 child projects.
         */
        public RunnerUsageArgs fullPath(Consumer<CgArgBuilder> options) {
            return $_arg("fullPath", options);
        }

        /**
         * Start of the requested date frame. Defaults to the start of the previous calendar month.
         */
        public RunnerUsageArgs fromDate() {
            return $_arg("fromDate");
        }

        /**
         * Start of the requested date frame. Defaults to the start of the previous calendar month.
         */
        public RunnerUsageArgs fromDate(Consumer<CgArgBuilder> options) {
            return $_arg("fromDate", options);
        }

        /**
         * End of the requested date frame. Defaults to the end of the previous calendar month.
         */
        public RunnerUsageArgs toDate() {
            return $_arg("toDate");
        }

        /**
         * End of the requested date frame. Defaults to the end of the previous calendar month.
         */
        public RunnerUsageArgs toDate(Consumer<CgArgBuilder> options) {
            return $_arg("toDate", options);
        }

        /**
         * Maximum number of runners to return. Other runners will be aggregated to a `runner: null` entry. Defaults to 5 if unspecified. Maximum of 500.
         */
        public RunnerUsageArgs runnersLimit() {
            return $_arg("runnersLimit");
        }

        /**
         * Maximum number of runners to return. Other runners will be aggregated to a `runner: null` entry. Defaults to 5 if unspecified. Maximum of 500.
         */
        public RunnerUsageArgs runnersLimit(Consumer<CgArgBuilder> options) {
            return $_arg("runnersLimit", options);
        }
    }

    /**
     * Arguments of <code>runnerUsageByProject</code>. The required ones are always parameters of the method.
     */
    public static class RunnerUsageByProjectArgs extends CgFieldBuilder<RunnerUsageByProjectArgs> {

        public RunnerUsageByProjectArgs $_addAllArgs() {
            $_arg("runnerType");
            $_arg("fullPath");
            $_arg("fromDate");
            $_arg("toDate");
            $_arg("projectsLimit");
            return this;
        }

        /**
         * Filter jobs by the type of runner that executed them.
         */
        public RunnerUsageByProjectArgs runnerType() {
            return $_arg("runnerType");
        }

        /**
         * Filter jobs by the type of runner that executed them.
         */
        public RunnerUsageByProjectArgs runnerType(Consumer<CgArgBuilder> options) {
            return $_arg("runnerType", options);
        }

        /**
         * Filter jobs based on the full path of the group or project they belong to. For example, `gitlab-org` or `gitlab-org/gitlab`. Available only to administrators and users with the Maintainer role for the group (when a group is specified), or project (when a project is specified). Limited to runners from 5000 child projects.
         */
        public RunnerUsageByProjectArgs fullPath() {
            return $_arg("fullPath");
        }

        /**
         * Filter jobs based on the full path of the group or project they belong to. For example, `gitlab-org` or `gitlab-org/gitlab`. Available only to administrators and users with the Maintainer role for the group (when a group is specified), or project (when a project is specified). Limited to runners from 5000 child projects.
         */
        public RunnerUsageByProjectArgs fullPath(Consumer<CgArgBuilder> options) {
            return $_arg("fullPath", options);
        }

        /**
         * Start of the requested date frame. Defaults to the start of the previous calendar month.
         */
        public RunnerUsageByProjectArgs fromDate() {
            return $_arg("fromDate");
        }

        /**
         * Start of the requested date frame. Defaults to the start of the previous calendar month.
         */
        public RunnerUsageByProjectArgs fromDate(Consumer<CgArgBuilder> options) {
            return $_arg("fromDate", options);
        }

        /**
         * End of the requested date frame. Defaults to the end of the previous calendar month.
         */
        public RunnerUsageByProjectArgs toDate() {
            return $_arg("toDate");
        }

        /**
         * End of the requested date frame. Defaults to the end of the previous calendar month.
         */
        public RunnerUsageByProjectArgs toDate(Consumer<CgArgBuilder> options) {
            return $_arg("toDate", options);
        }

        /**
         * Maximum number of projects to return. Other projects will be aggregated to a `project: null` entry. Defaults to 5 if unspecified. Maximum of 500.
         */
        public RunnerUsageByProjectArgs projectsLimit() {
            return $_arg("projectsLimit");
        }

        /**
         * Maximum number of projects to return. Other projects will be aggregated to a `project: null` entry. Defaults to 5 if unspecified. Maximum of 500.
         */
        public RunnerUsageByProjectArgs projectsLimit(Consumer<CgArgBuilder> options) {
            return $_arg("projectsLimit", options);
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
     * Arguments of <code>secretPermissions</code>. The required ones are always parameters of the method.
     */
    public static class SecretPermissionsArgs extends CgFieldBuilder<SecretPermissionsArgs> {

        public SecretPermissionsArgs $_addAllArgs() {
            $_arg("projectPath");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Project the secret permission belong to.
         */
        public SecretPermissionsArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * Project the secret permission belong to.
         */
        public SecretPermissionsArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecretPermissionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SecretPermissionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecretPermissionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SecretPermissionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecretPermissionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SecretPermissionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecretPermissionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SecretPermissionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>securityConfiguration</code>. The required ones are always parameters of the method.
     */
    public static class SecurityConfigurationArgs extends CgFieldBuilder<SecurityConfigurationArgs> {

        public SecurityConfigurationArgs $_addAllArgs() {
            $_arg("projectId");
            return this;
        }

        /**
         * Project to get the security configuration for.
         */
        public SecurityConfigurationArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Project to get the security configuration for.
         */
        public SecurityConfigurationArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }
    }

    /**
     * Arguments of <code>securityScanProfile</code>. The required ones are always parameters of the method.
     */
    public static class SecurityScanProfileArgs extends CgFieldBuilder<SecurityScanProfileArgs> {

        public SecurityScanProfileArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the security scan profile.
         */
        public SecurityScanProfileArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the security scan profile.
         */
        public SecurityScanProfileArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>securityScanProfileVariables</code>. The required ones are always parameters of the method.
     */
    public static class SecurityScanProfileVariablesArgs extends CgFieldBuilder<SecurityScanProfileVariablesArgs> {

        public SecurityScanProfileVariablesArgs $_addAllArgs() {
            $_arg("scanType");
            return this;
        }

        /**
         * Scan profile type to return the configuration variables for.
         */
        public SecurityScanProfileVariablesArgs scanType() {
            return $_arg("scanType");
        }

        /**
         * Scan profile type to return the configuration variables for.
         */
        public SecurityScanProfileVariablesArgs scanType(Consumer<CgArgBuilder> options) {
            return $_arg("scanType", options);
        }
    }

    /**
     * Arguments of <code>selfManagedAddOnEligibleUsers</code>. The required ones are always parameters of the method.
     */
    public static class SelfManagedAddOnEligibleUsersArgs extends CgFieldBuilder<SelfManagedAddOnEligibleUsersArgs> {

        public SelfManagedAddOnEligibleUsersArgs $_addAllArgs() {
            $_arg("search");
            $_arg("sort");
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
         * Search the user list.
         */
        public SelfManagedAddOnEligibleUsersArgs search() {
            return $_arg("search");
        }

        /**
         * Search the user list.
         */
        public SelfManagedAddOnEligibleUsersArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort the user list.
         */
        public SelfManagedAddOnEligibleUsersArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort the user list.
         */
        public SelfManagedAddOnEligibleUsersArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Type of add on to filter the eligible users by.
         */
        public SelfManagedAddOnEligibleUsersArgs addOnType() {
            return $_arg("addOnType");
        }

        /**
         * Type of add on to filter the eligible users by.
         */
        public SelfManagedAddOnEligibleUsersArgs addOnType(Consumer<CgArgBuilder> options) {
            return $_arg("addOnType", options);
        }

        /**
         * Global IDs of the add on purchases to find assignments for.
         */
        public SelfManagedAddOnEligibleUsersArgs addOnPurchaseIds() {
            return $_arg("addOnPurchaseIds");
        }

        /**
         * Global IDs of the add on purchases to find assignments for.
         */
        public SelfManagedAddOnEligibleUsersArgs addOnPurchaseIds(Consumer<CgArgBuilder> options) {
            return $_arg("addOnPurchaseIds", options);
        }

        /**
         * Filter users list by assigned seat.
         */
        public SelfManagedAddOnEligibleUsersArgs filterByAssignedSeat() {
            return $_arg("filterByAssignedSeat");
        }

        /**
         * Filter users list by assigned seat.
         */
        public SelfManagedAddOnEligibleUsersArgs filterByAssignedSeat(Consumer<CgArgBuilder> options) {
            return $_arg("filterByAssignedSeat", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SelfManagedAddOnEligibleUsersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SelfManagedAddOnEligibleUsersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SelfManagedAddOnEligibleUsersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SelfManagedAddOnEligibleUsersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SelfManagedAddOnEligibleUsersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SelfManagedAddOnEligibleUsersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SelfManagedAddOnEligibleUsersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SelfManagedAddOnEligibleUsersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>selfManagedUsersQueuedForRolePromotion</code>. The required ones are always parameters of the method.
     */
    public static class SelfManagedUsersQueuedForRolePromotionArgs extends CgFieldBuilder<SelfManagedUsersQueuedForRolePromotionArgs> {

        public SelfManagedUsersQueuedForRolePromotionArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SelfManagedUsersQueuedForRolePromotionArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SelfManagedUsersQueuedForRolePromotionArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SelfManagedUsersQueuedForRolePromotionArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SelfManagedUsersQueuedForRolePromotionArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SelfManagedUsersQueuedForRolePromotionArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SelfManagedUsersQueuedForRolePromotionArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SelfManagedUsersQueuedForRolePromotionArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SelfManagedUsersQueuedForRolePromotionArgs last(Consumer<CgArgBuilder> options) {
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
            $_arg("authorId");
            $_arg("projectId");
            $_arg("type");
            $_arg("explore");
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
         * ID of an author.
         */
        public SnippetsArgs authorId() {
            return $_arg("authorId");
        }

        /**
         * ID of an author.
         */
        public SnippetsArgs authorId(Consumer<CgArgBuilder> options) {
            return $_arg("authorId", options);
        }

        /**
         * ID of a project.
         */
        public SnippetsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * ID of a project.
         */
        public SnippetsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Type of snippet.
         */
        public SnippetsArgs type() {
            return $_arg("type");
        }

        /**
         * Type of snippet.
         */
        public SnippetsArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Explore personal snippets.
         */
        public SnippetsArgs explore() {
            return $_arg("explore");
        }

        /**
         * Explore personal snippets.
         */
        public SnippetsArgs explore(Consumer<CgArgBuilder> options) {
            return $_arg("explore", options);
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
     * Arguments of <code>subscriptionFutureEntries</code>. The required ones are always parameters of the method.
     */
    public static class SubscriptionFutureEntriesArgs extends CgFieldBuilder<SubscriptionFutureEntriesArgs> {

        public SubscriptionFutureEntriesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SubscriptionFutureEntriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SubscriptionFutureEntriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SubscriptionFutureEntriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SubscriptionFutureEntriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SubscriptionFutureEntriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SubscriptionFutureEntriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SubscriptionFutureEntriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SubscriptionFutureEntriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>subscriptionUsage</code>. The required ones are always parameters of the method.
     */
    public static class SubscriptionUsageArgs extends CgFieldBuilder<SubscriptionUsageArgs> {

        public SubscriptionUsageArgs $_addAllArgs() {
            $_arg("namespacePath");
            $_arg("startDate");
            $_arg("endDate");
            $_arg("flowTypes");
            return this;
        }

        /**
         * Path of the top-level namespace. Leave it blank if querying the instance subscription.
         */
        public SubscriptionUsageArgs namespacePath() {
            return $_arg("namespacePath");
        }

        /**
         * Path of the top-level namespace. Leave it blank if querying the instance subscription.
         */
        public SubscriptionUsageArgs namespacePath(Consumer<CgArgBuilder> options) {
            return $_arg("namespacePath", options);
        }

        /**
         * Start date of the usage period to query. Defaults to the beginning of the current month.
         */
        public SubscriptionUsageArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Start date of the usage period to query. Defaults to the beginning of the current month.
         */
        public SubscriptionUsageArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * End date of the usage period to query. Defaults to the end of the current month.
         */
        public SubscriptionUsageArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * End date of the usage period to query. Defaults to the end of the current month.
         */
        public SubscriptionUsageArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * Filter usage data by flow type identifiers (e.g. ["chat", "code_review"]). Only applies to event-backed fields (creditsUsed, dailyUsage, dailyAverage, totalActiveUsers, totalCreditsUsed). Wallet-backed fields (monthlyWaiver, monthlyCommitment, overage) are not affected by this filter.
         */
        public SubscriptionUsageArgs flowTypes() {
            return $_arg("flowTypes");
        }

        /**
         * Filter usage data by flow type identifiers (e.g. ["chat", "code_review"]). Only applies to event-backed fields (creditsUsed, dailyUsage, dailyAverage, totalActiveUsers, totalCreditsUsed). Wallet-backed fields (monthlyWaiver, monthlyCommitment, overage) are not affected by this filter.
         */
        public SubscriptionUsageArgs flowTypes(Consumer<CgArgBuilder> options) {
            return $_arg("flowTypes", options);
        }
    }

    /**
     * Arguments of <code>syntheticNote</code>. The required ones are always parameters of the method.
     */
    public static class SyntheticNoteArgs extends CgFieldBuilder<SyntheticNoteArgs> {

        public SyntheticNoteArgs $_addAllArgs() {
            $_arg("sha");
            $_arg("noteableId");
            return this;
        }

        /**
         * Global ID of the note.
         */
        public SyntheticNoteArgs sha() {
            return $_arg("sha");
        }

        /**
         * Global ID of the note.
         */
        public SyntheticNoteArgs sha(Consumer<CgArgBuilder> options) {
            return $_arg("sha", options);
        }

        /**
         * Global ID of the resource to search synthetic note on.
         */
        public SyntheticNoteArgs noteableId() {
            return $_arg("noteableId");
        }

        /**
         * Global ID of the resource to search synthetic note on.
         */
        public SyntheticNoteArgs noteableId(Consumer<CgArgBuilder> options) {
            return $_arg("noteableId", options);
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
     * Arguments of <code>todo</code>. The required ones are always parameters of the method.
     */
    public static class TodoArgs extends CgFieldBuilder<TodoArgs> {

        public TodoArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of the to-do item.
         */
        public TodoArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the to-do item.
         */
        public TodoArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>topics</code>. The required ones are always parameters of the method.
     */
    public static class TopicsArgs extends CgFieldBuilder<TopicsArgs> {

        public TopicsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("organizationId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for topic name.
         */
        public TopicsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for topic name.
         */
        public TopicsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Global ID of the organization. Introduced in GitLab 17.7: Status: Experiment.
         */
        public TopicsArgs organizationId() {
            return $_arg("organizationId");
        }

        /**
         * Global ID of the organization. Introduced in GitLab 17.7: Status: Experiment.
         */
        public TopicsArgs organizationId(Consumer<CgArgBuilder> options) {
            return $_arg("organizationId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TopicsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TopicsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TopicsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TopicsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TopicsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TopicsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TopicsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TopicsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>trialUsage</code>. The required ones are always parameters of the method.
     */
    public static class TrialUsageArgs extends CgFieldBuilder<TrialUsageArgs> {

        public TrialUsageArgs $_addAllArgs() {
            $_arg("namespacePath");
            return this;
        }

        /**
         * Path of the top-level namespace. Leave it blank if querying the instance subscription.
         */
        public TrialUsageArgs namespacePath() {
            return $_arg("namespacePath");
        }

        /**
         * Path of the top-level namespace. Leave it blank if querying the instance subscription.
         */
        public TrialUsageArgs namespacePath(Consumer<CgArgBuilder> options) {
            return $_arg("namespacePath", options);
        }
    }

    /**
     * Arguments of <code>usageTrendsMeasurements</code>. The required ones are always parameters of the method.
     */
    public static class UsageTrendsMeasurementsArgs extends CgFieldBuilder<UsageTrendsMeasurementsArgs> {

        public UsageTrendsMeasurementsArgs $_addAllArgs() {
            $_arg("identifier");
            $_arg("recordedAfter");
            $_arg("recordedBefore");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Type of measurement or statistics to retrieve.
         */
        public UsageTrendsMeasurementsArgs identifier() {
            return $_arg("identifier");
        }

        /**
         * Type of measurement or statistics to retrieve.
         */
        public UsageTrendsMeasurementsArgs identifier(Consumer<CgArgBuilder> options) {
            return $_arg("identifier", options);
        }

        /**
         * Measurement recorded after the date.
         */
        public UsageTrendsMeasurementsArgs recordedAfter() {
            return $_arg("recordedAfter");
        }

        /**
         * Measurement recorded after the date.
         */
        public UsageTrendsMeasurementsArgs recordedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("recordedAfter", options);
        }

        /**
         * Measurement recorded before the date.
         */
        public UsageTrendsMeasurementsArgs recordedBefore() {
            return $_arg("recordedBefore");
        }

        /**
         * Measurement recorded before the date.
         */
        public UsageTrendsMeasurementsArgs recordedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("recordedBefore", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UsageTrendsMeasurementsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UsageTrendsMeasurementsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UsageTrendsMeasurementsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UsageTrendsMeasurementsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UsageTrendsMeasurementsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UsageTrendsMeasurementsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UsageTrendsMeasurementsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UsageTrendsMeasurementsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>user</code>. The required ones are always parameters of the method.
     */
    public static class UserArgs extends CgFieldBuilder<UserArgs> {

        public UserArgs $_addAllArgs() {
            $_arg("id");
            $_arg("username");
            return this;
        }

        /**
         * ID of the User.
         */
        public UserArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the User.
         */
        public UserArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Username of the User.
         */
        public UserArgs username() {
            return $_arg("username");
        }

        /**
         * Username of the User.
         */
        public UserArgs username(Consumer<CgArgBuilder> options) {
            return $_arg("username", options);
        }
    }

    /**
     * Arguments of <code>users</code>. The required ones are always parameters of the method.
     */
    public static class UsersArgs extends CgFieldBuilder<UsersArgs> {

        public UsersArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("usernames");
            $_arg("sort");
            $_arg("search");
            $_arg("admins");
            $_arg("active");
            $_arg("humans");
            $_arg("groupId");
            $_arg("userTypes");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * List of user Global IDs.
         */
        public UsersArgs ids() {
            return $_arg("ids");
        }

        /**
         * List of user Global IDs.
         */
        public UsersArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * List of usernames.
         */
        public UsersArgs usernames() {
            return $_arg("usernames");
        }

        /**
         * List of usernames.
         */
        public UsersArgs usernames(Consumer<CgArgBuilder> options) {
            return $_arg("usernames", options);
        }

        /**
         * Sort users by the criteria.
         */
        public UsersArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort users by the criteria.
         */
        public UsersArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Query to search users by name, username, or primary email.
         */
        public UsersArgs search() {
            return $_arg("search");
        }

        /**
         * Query to search users by name, username, or primary email.
         */
        public UsersArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Return only admin users.
         */
        public UsersArgs admins() {
            return $_arg("admins");
        }

        /**
         * Return only admin users.
         */
        public UsersArgs admins(Consumer<CgArgBuilder> options) {
            return $_arg("admins", options);
        }

        /**
         * Filter by active users. When true, returns active users. When false, returns non-active users.
         */
        public UsersArgs active() {
            return $_arg("active");
        }

        /**
         * Filter by active users. When true, returns active users. When false, returns non-active users.
         */
        public UsersArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Filter by regular users. When true, returns only users that are not bot or internal users. When false, returns only users that are bot or internal users.
         */
        public UsersArgs humans() {
            return $_arg("humans");
        }

        /**
         * Filter by regular users. When true, returns only users that are not bot or internal users. When false, returns only users that are bot or internal users.
         */
        public UsersArgs humans(Consumer<CgArgBuilder> options) {
            return $_arg("humans", options);
        }

        /**
         * Return users member of a given group.
         */
        public UsersArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * Return users member of a given group.
         */
        public UsersArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * Filter by user type. Introduced in GitLab 18.3: Status: Experiment.
         */
        public UsersArgs userTypes() {
            return $_arg("userTypes");
        }

        /**
         * Filter by user type. Introduced in GitLab 18.3: Status: Experiment.
         */
        public UsersArgs userTypes(Consumer<CgArgBuilder> options) {
            return $_arg("userTypes", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UsersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UsersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UsersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UsersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UsersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UsersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UsersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UsersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>virtualRegistriesContainerRegistry</code>. The required ones are always parameters of the method.
     */
    public static class VirtualRegistriesContainerRegistryArgs extends CgFieldBuilder<VirtualRegistriesContainerRegistryArgs> {

        public VirtualRegistriesContainerRegistryArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the container virtual registry.
         */
        public VirtualRegistriesContainerRegistryArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the container virtual registry.
         */
        public VirtualRegistriesContainerRegistryArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>virtualRegistriesContainerUpstream</code>. The required ones are always parameters of the method.
     */
    public static class VirtualRegistriesContainerUpstreamArgs extends CgFieldBuilder<VirtualRegistriesContainerUpstreamArgs> {

        public VirtualRegistriesContainerUpstreamArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the container upstream.
         */
        public VirtualRegistriesContainerUpstreamArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the container upstream.
         */
        public VirtualRegistriesContainerUpstreamArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>virtualRegistriesPackagesMavenRegistry</code>. The required ones are always parameters of the method.
     */
    public static class VirtualRegistriesPackagesMavenRegistryArgs extends CgFieldBuilder<VirtualRegistriesPackagesMavenRegistryArgs> {

        public VirtualRegistriesPackagesMavenRegistryArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the Maven virtual registry.
         */
        public VirtualRegistriesPackagesMavenRegistryArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the Maven virtual registry.
         */
        public VirtualRegistriesPackagesMavenRegistryArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>virtualRegistriesPackagesMavenUpstream</code>. The required ones are always parameters of the method.
     */
    public static class VirtualRegistriesPackagesMavenUpstreamArgs extends CgFieldBuilder<VirtualRegistriesPackagesMavenUpstreamArgs> {

        public VirtualRegistriesPackagesMavenUpstreamArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the Maven upstream registry.
         */
        public VirtualRegistriesPackagesMavenUpstreamArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the Maven upstream registry.
         */
        public VirtualRegistriesPackagesMavenUpstreamArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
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
     * Arguments of <code>vulnerability</code>. The required ones are always parameters of the method.
     */
    public static class VulnerabilityArgs extends CgFieldBuilder<VulnerabilityArgs> {

        public VulnerabilityArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the Vulnerability.
         */
        public VulnerabilityArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the Vulnerability.
         */
        public VulnerabilityArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>wikiPage</code>. The required ones are always parameters of the method.
     */
    public static class WikiPageArgs extends CgFieldBuilder<WikiPageArgs> {

        public WikiPageArgs $_addAllArgs() {
            $_arg("slug");
            $_arg("projectId");
            $_arg("namespaceId");
            return this;
        }

        /**
         * Wiki page slug.
         */
        public WikiPageArgs slug() {
            return $_arg("slug");
        }

        /**
         * Wiki page slug.
         */
        public WikiPageArgs slug(Consumer<CgArgBuilder> options) {
            return $_arg("slug", options);
        }

        /**
         * Wiki page project ID.
         */
        public WikiPageArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Wiki page project ID.
         */
        public WikiPageArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Wiki page namespace ID.
         */
        public WikiPageArgs namespaceId() {
            return $_arg("namespaceId");
        }

        /**
         * Wiki page namespace ID.
         */
        public WikiPageArgs namespaceId(Consumer<CgArgBuilder> options) {
            return $_arg("namespaceId", options);
        }
    }

    /**
     * Arguments of <code>workItem</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemArgs extends CgFieldBuilder<WorkItemArgs> {

        public WorkItemArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Global ID of the work item.
         */
        public WorkItemArgs id() {
            return $_arg("id");
        }

        /**
         * Global ID of the work item.
         */
        public WorkItemArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>workItemAllowedStatuses</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemAllowedStatusesArgs extends CgFieldBuilder<WorkItemAllowedStatusesArgs> {

        public WorkItemAllowedStatusesArgs $_addAllArgs() {
            $_arg("name");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter statuses by name.
         */
        public WorkItemAllowedStatusesArgs name() {
            return $_arg("name");
        }

        /**
         * Filter statuses by name.
         */
        public WorkItemAllowedStatusesArgs name(Consumer<CgArgBuilder> options) {
            return $_arg("name", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemAllowedStatusesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemAllowedStatusesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemAllowedStatusesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemAllowedStatusesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemAllowedStatusesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemAllowedStatusesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemAllowedStatusesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemAllowedStatusesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>workItemDescriptionTemplateContent</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemDescriptionTemplateContentArgs extends CgFieldBuilder<WorkItemDescriptionTemplateContentArgs> {

        public WorkItemDescriptionTemplateContentArgs $_addAllArgs() {
            $_arg("templateContentInput");
            return this;
        }

        /**
         * Input for fetching a specific description template.
         */
        public WorkItemDescriptionTemplateContentArgs templateContentInput() {
            return $_arg("templateContentInput");
        }

        /**
         * Input for fetching a specific description template.
         */
        public WorkItemDescriptionTemplateContentArgs templateContentInput(Consumer<WorkItemDescriptionTemplateContentInputCgBuilder> selection) {
            return $_arg("templateContentInput", new WorkItemDescriptionTemplateContentInputCgBuilder(), selection);
        }

        /**
         * Input for fetching a specific description template.
         */
        public WorkItemDescriptionTemplateContentArgs templateContentInput(Consumer<WorkItemDescriptionTemplateContentInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("templateContentInput", new WorkItemDescriptionTemplateContentInputCgBuilder(), selection, options);
        }
    }

    /**
     * Arguments of <code>workItemsByReference</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemsByReferenceArgs extends CgFieldBuilder<WorkItemsByReferenceArgs> {

        public WorkItemsByReferenceArgs $_addAllArgs() {
            $_arg("contextNamespacePath");
            $_arg("refs");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Full path of the context namespace (project or group).
         */
        public WorkItemsByReferenceArgs contextNamespacePath() {
            return $_arg("contextNamespacePath");
        }

        /**
         * Full path of the context namespace (project or group).
         */
        public WorkItemsByReferenceArgs contextNamespacePath(Consumer<CgArgBuilder> options) {
            return $_arg("contextNamespacePath", options);
        }

        /**
         * Work item references. Can be either a short reference or URL.
         */
        public WorkItemsByReferenceArgs refs() {
            return $_arg("refs");
        }

        /**
         * Work item references. Can be either a short reference or URL.
         */
        public WorkItemsByReferenceArgs refs(Consumer<CgArgBuilder> options) {
            return $_arg("refs", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemsByReferenceArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemsByReferenceArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemsByReferenceArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemsByReferenceArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemsByReferenceArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemsByReferenceArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemsByReferenceArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemsByReferenceArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>workspace</code>. The required ones are always parameters of the method.
     */
    public static class WorkspaceArgs extends CgFieldBuilder<WorkspaceArgs> {

        public WorkspaceArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * Find a workspace by its ID.
         */
        public WorkspaceArgs id() {
            return $_arg("id");
        }

        /**
         * Find a workspace by its ID.
         */
        public WorkspaceArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>workspaces</code>. The required ones are always parameters of the method.
     */
    public static class WorkspacesArgs extends CgFieldBuilder<WorkspacesArgs> {

        public WorkspacesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("projectIds");
            $_arg("actualStates");
            $_arg("userIds");
            $_arg("agentIds");
            $_arg("includeActualStates");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter workspaces by workspace GlobalIDs. For example, `["gid://gitlab/RemoteDevelopment::Workspace/1"]`.
         */
        public WorkspacesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter workspaces by workspace GlobalIDs. For example, `["gid://gitlab/RemoteDevelopment::Workspace/1"]`.
         */
        public WorkspacesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filter workspaces by project GlobalIDs.
         */
        public WorkspacesArgs projectIds() {
            return $_arg("projectIds");
        }

        /**
         * Filter workspaces by project GlobalIDs.
         */
        public WorkspacesArgs projectIds(Consumer<CgArgBuilder> options) {
            return $_arg("projectIds", options);
        }

        /**
         * Filter workspaces by actual states.
         */
        public WorkspacesArgs actualStates() {
            return $_arg("actualStates");
        }

        /**
         * Filter workspaces by actual states.
         */
        public WorkspacesArgs actualStates(Consumer<CgArgBuilder> options) {
            return $_arg("actualStates", options);
        }

        /**
         * Filter workspaces by user GlobalIDs.
         */
        public WorkspacesArgs userIds() {
            return $_arg("userIds");
        }

        /**
         * Filter workspaces by user GlobalIDs.
         */
        public WorkspacesArgs userIds(Consumer<CgArgBuilder> options) {
            return $_arg("userIds", options);
        }

        /**
         * Filter workspaces by agent GlobalIDs.
         */
        public WorkspacesArgs agentIds() {
            return $_arg("agentIds");
        }

        /**
         * Filter workspaces by agent GlobalIDs.
         */
        public WorkspacesArgs agentIds(Consumer<CgArgBuilder> options) {
            return $_arg("agentIds", options);
        }

        /**
         * Filter workspaces by actual states. Deprecated in GitLab 16.7: Use actual_states instead.
         *
         * @deprecated Use actual_states instead. Deprecated in GitLab 16.7.
         */
        @Deprecated
        public WorkspacesArgs includeActualStates() {
            return $_arg("includeActualStates");
        }

        /**
         * Filter workspaces by actual states. Deprecated in GitLab 16.7: Use actual_states instead.
         *
         * @deprecated Use actual_states instead. Deprecated in GitLab 16.7.
         */
        @Deprecated
        public WorkspacesArgs includeActualStates(Consumer<CgArgBuilder> options) {
            return $_arg("includeActualStates", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkspacesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkspacesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkspacesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkspacesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkspacesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkspacesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkspacesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkspacesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class GroupPermissionsCgBuilder extends CgTypeBuilder<GroupPermissionsCgBuilder> {

    public GroupPermissionsCgBuilder() {
        super("GroupPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupPermissionsCgBuilder $_addAllFields() {
        $_field("adminAiCatalogItemConsumer");
        $_field("adminAllResources");
        $_field("adminIssue");
        $_field("adminWorkItemLifecycle");
        $_field("archiveGroup");
        $_field("canLeave");
        $_field("changeGroup");
        $_field("createCustomEmoji");
        $_field("createProjects");
        $_field("generateDescription");
        $_field("readCrmContact");
        $_field("readCrmOrganization");
        $_field("readGroup");
        $_field("removeGroup");
        $_field("viewEditPage");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_ai_catalog_item_consumer` on this resource
     */
    public GroupPermissionsCgBuilder adminAiCatalogItemConsumer() {
        return $_field("adminAiCatalogItemConsumer");
    }

    /**
     * If `true`, the user can perform `admin_ai_catalog_item_consumer` on this resource
     */
    public GroupPermissionsCgBuilder adminAiCatalogItemConsumer(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminAiCatalogItemConsumer", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user is an instance administrator.
     */
    public GroupPermissionsCgBuilder adminAllResources() {
        return $_field("adminAllResources");
    }

    /**
     * If `true`, the user is an instance administrator.
     */
    public GroupPermissionsCgBuilder adminAllResources(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminAllResources", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_issue` on this resource
     */
    public GroupPermissionsCgBuilder adminIssue() {
        return $_field("adminIssue");
    }

    /**
     * If `true`, the user can perform `admin_issue` on this resource
     */
    public GroupPermissionsCgBuilder adminIssue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminIssue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_work_item_lifecycle` on this resource
     */
    public GroupPermissionsCgBuilder adminWorkItemLifecycle() {
        return $_field("adminWorkItemLifecycle");
    }

    /**
     * If `true`, the user can perform `admin_work_item_lifecycle` on this resource
     */
    public GroupPermissionsCgBuilder adminWorkItemLifecycle(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminWorkItemLifecycle", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `apply_security_scan_profiles` on this resource. Attaching a profile is authorized per project, so this ability is evaluated on this resource rather than on the root ancestor. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder applySecurityScanProfiles() {
        return $_field("applySecurityScanProfiles");
    }

    /**
     * If `true`, the user can perform `apply_security_scan_profiles` on this resource. Attaching a profile is authorized per project, so this ability is evaluated on this resource rather than on the root ancestor. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder applySecurityScanProfiles(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("applySecurityScanProfiles", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `archive_group` on this resource
     */
    public GroupPermissionsCgBuilder archiveGroup() {
        return $_field("archiveGroup");
    }

    /**
     * If `true`, the user can perform `archive_group` on this resource
     */
    public GroupPermissionsCgBuilder archiveGroup(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("archiveGroup", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can leave this group.
     */
    public GroupPermissionsCgBuilder canLeave() {
        return $_field("canLeave");
    }

    /**
     * If `true`, the user can leave this group.
     */
    public GroupPermissionsCgBuilder canLeave(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canLeave", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `change_group` on this resource
     */
    public GroupPermissionsCgBuilder changeGroup() {
        return $_field("changeGroup");
    }

    /**
     * If `true`, the user can perform `change_group` on this resource
     */
    public GroupPermissionsCgBuilder changeGroup(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("changeGroup", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_custom_emoji` on this resource
     */
    public GroupPermissionsCgBuilder createCustomEmoji() {
        return $_field("createCustomEmoji");
    }

    /**
     * If `true`, the user can perform `create_custom_emoji` on this resource
     */
    public GroupPermissionsCgBuilder createCustomEmoji(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createCustomEmoji", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_projects` on this resource
     */
    public GroupPermissionsCgBuilder createProjects() {
        return $_field("createProjects");
    }

    /**
     * If `true`, the user can perform `create_projects` on this resource
     */
    public GroupPermissionsCgBuilder createProjects(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createProjects", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_security_scan_profiles` on the top-level namespace of this resource. Security scan profiles belong to the top-level namespace, so this ability is evaluated on the root ancestor rather than on this resource. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder createSecurityScanProfiles() {
        return $_field("createSecurityScanProfiles");
    }

    /**
     * If `true`, the user can perform `create_security_scan_profiles` on the top-level namespace of this resource. Security scan profiles belong to the top-level namespace, so this ability is evaluated on the root ancestor rather than on this resource. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder createSecurityScanProfiles(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createSecurityScanProfiles", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `delete_security_scan_profiles` on the top-level namespace of this resource. Security scan profiles belong to the top-level namespace, so this ability is evaluated on the root ancestor rather than on this resource. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder deleteSecurityScanProfiles() {
        return $_field("deleteSecurityScanProfiles");
    }

    /**
     * If `true`, the user can perform `delete_security_scan_profiles` on the top-level namespace of this resource. Security scan profiles belong to the top-level namespace, so this ability is evaluated on the root ancestor rather than on this resource. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder deleteSecurityScanProfiles(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteSecurityScanProfiles", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `generate_description` on this resource
     */
    public GroupPermissionsCgBuilder generateDescription() {
        return $_field("generateDescription");
    }

    /**
     * If `true`, the user can perform `generate_description` on this resource
     */
    public GroupPermissionsCgBuilder generateDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("generateDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_crm_contact` on this resource
     */
    public GroupPermissionsCgBuilder readCrmContact() {
        return $_field("readCrmContact");
    }

    /**
     * If `true`, the user can perform `read_crm_contact` on this resource
     */
    public GroupPermissionsCgBuilder readCrmContact(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readCrmContact", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_crm_organization` on this resource
     */
    public GroupPermissionsCgBuilder readCrmOrganization() {
        return $_field("readCrmOrganization");
    }

    /**
     * If `true`, the user can perform `read_crm_organization` on this resource
     */
    public GroupPermissionsCgBuilder readCrmOrganization(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readCrmOrganization", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_cycle_analytics` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readCycleAnalytics() {
        return $_field("readCycleAnalytics");
    }

    /**
     * If `true`, the user can perform `read_cycle_analytics` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readCycleAnalytics(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readCycleAnalytics", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_dora4_analytics` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readDora4Analytics() {
        return $_field("readDora4Analytics");
    }

    /**
     * If `true`, the user can perform `read_dora4_analytics` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readDora4Analytics(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readDora4Analytics", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_group` on this resource
     */
    public GroupPermissionsCgBuilder readGroup() {
        return $_field("readGroup");
    }

    /**
     * If `true`, the user can perform `read_group` on this resource
     */
    public GroupPermissionsCgBuilder readGroup(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readGroup", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_orbit_setting` on this resource Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readOrbitSetting() {
        return $_field("readOrbitSetting");
    }

    /**
     * If `true`, the user can perform `read_orbit_setting` on this resource Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readOrbitSetting(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readOrbitSetting", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_orbit_trial` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readOrbitTrial() {
        return $_field("readOrbitTrial");
    }

    /**
     * If `true`, the user can perform `read_orbit_trial` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readOrbitTrial(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readOrbitTrial", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_pro_ai_analytics` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readProAiAnalytics() {
        return $_field("readProAiAnalytics");
    }

    /**
     * If `true`, the user can perform `read_pro_ai_analytics` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readProAiAnalytics(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readProAiAnalytics", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_runner_cloud_provisioning_info` on this resource Introduced in GitLab 18.8: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readRunnerCloudProvisioningInfo() {
        return $_field("readRunnerCloudProvisioningInfo");
    }

    /**
     * If `true`, the user can perform `read_runner_cloud_provisioning_info` on this resource Introduced in GitLab 18.8: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readRunnerCloudProvisioningInfo(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readRunnerCloudProvisioningInfo", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_security_resource` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readSecurityResource() {
        return $_field("readSecurityResource");
    }

    /**
     * If `true`, the user can perform `read_security_resource` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readSecurityResource(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readSecurityResource", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_security_scan_profiles` on the top-level namespace of this resource. Security scan profiles belong to the top-level namespace, so this ability is evaluated on the root ancestor rather than on this resource. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readSecurityScanProfiles() {
        return $_field("readSecurityScanProfiles");
    }

    /**
     * If `true`, the user can perform `read_security_scan_profiles` on the top-level namespace of this resource. Security scan profiles belong to the top-level namespace, so this ability is evaluated on the root ancestor rather than on this resource. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder readSecurityScanProfiles(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readSecurityScanProfiles", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `remove_group` on this resource
     */
    public GroupPermissionsCgBuilder removeGroup() {
        return $_field("removeGroup");
    }

    /**
     * If `true`, the user can perform `remove_group` on this resource
     */
    public GroupPermissionsCgBuilder removeGroup(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("removeGroup", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `start_orbit_trial` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupPermissionsCgBuilder startOrbitTrial() {
        return $_field("startOrbitTrial");
    }

    /**
     * If `true`, the user can perform `start_orbit_trial` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public GroupPermissionsCgBuilder startOrbitTrial(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startOrbitTrial", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_knowledge_graph_setting` on this resource Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder updateKnowledgeGraphSetting() {
        return $_field("updateKnowledgeGraphSetting");
    }

    /**
     * If `true`, the user can perform `update_knowledge_graph_setting` on this resource Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder updateKnowledgeGraphSetting(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateKnowledgeGraphSetting", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_security_scan_profiles` on the top-level namespace of this resource. Security scan profiles belong to the top-level namespace, so this ability is evaluated on the root ancestor rather than on this resource. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder updateSecurityScanProfiles() {
        return $_field("updateSecurityScanProfiles");
    }

    /**
     * If `true`, the user can perform `update_security_scan_profiles` on the top-level namespace of this resource. Security scan profiles belong to the top-level namespace, so this ability is evaluated on the root ancestor rather than on this resource. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GroupPermissionsCgBuilder updateSecurityScanProfiles(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateSecurityScanProfiles", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `view_edit_page` on this resource
     */
    public GroupPermissionsCgBuilder viewEditPage() {
        return $_field("viewEditPage");
    }

    /**
     * If `true`, the user can perform `view_edit_page` on this resource
     */
    public GroupPermissionsCgBuilder viewEditPage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("viewEditPage", new CgFieldBuilder.WithoutArgs(), options);
    }
}

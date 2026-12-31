package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ProjectPermissionsCgBuilder extends CgTypeBuilder<ProjectPermissionsCgBuilder> {

    public ProjectPermissionsCgBuilder() {
        super("ProjectPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectPermissionsCgBuilder $_addAllFields() {
        $_field("adminAllResources");
        $_field("adminIssue");
        $_field("adminOperations");
        $_field("adminPathLocks");
        $_field("adminProject");
        $_field("adminRemoteMirror");
        $_field("adminWiki");
        $_field("adminWorkItemLifecycle");
        $_field("archiveProject");
        $_field("canLeave");
        $_field("changeNamespace");
        $_field("changeVisibilityLevel");
        $_field("createDeployment");
        $_field("createDesign");
        $_field("createIssue");
        $_field("createLabel");
        $_field("createMergeRequestFrom");
        $_field("createMergeRequestIn");
        $_field("createPages");
        $_field("createPathLock");
        $_field("createPipeline");
        $_field("createPipelineSchedule");
        $_field("createSnippet");
        $_field("createWiki");
        $_field("createWorkItem");
        $_field("destroyDesign");
        $_field("destroyPages");
        $_field("destroyWiki");
        $_field("downloadCode");
        $_field("downloadWikiCode");
        $_field("forkProject");
        $_field("generateDescription");
        $_field("importIssues");
        $_field("moveDesign");
        $_field("pushCode");
        $_field("pushToDeleteProtectedBranch");
        $_field("readCommitStatus");
        $_field("readCrmContact");
        $_field("readCrmOrganization");
        $_field("readCycleAnalytics");
        $_field("readDesign");
        $_field("readEnvironment");
        $_field("readMergeRequest");
        $_field("readPagesContent");
        $_field("readPathLocks");
        $_field("readProject");
        $_field("readProjectMember");
        $_field("readWiki");
        $_field("removeForkProject");
        $_field("removePages");
        $_field("removeProject");
        $_field("renameProject");
        $_field("requestAccess");
        $_field("updateDesign");
        $_field("updatePages");
        $_field("updateWiki");
        $_field("uploadFile");
        $_field("viewEditPage");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_ai_catalog_item` on this resource Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder adminAiCatalogItem() {
        return $_field("adminAiCatalogItem");
    }

    /**
     * If `true`, the user can perform `admin_ai_catalog_item` on this resource Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder adminAiCatalogItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminAiCatalogItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_ai_catalog_item_consumer` on this resource Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder adminAiCatalogItemConsumer() {
        return $_field("adminAiCatalogItemConsumer");
    }

    /**
     * If `true`, the user can perform `admin_ai_catalog_item_consumer` on this resource Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder adminAiCatalogItemConsumer(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminAiCatalogItemConsumer", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user is an instance administrator.
     */
    public ProjectPermissionsCgBuilder adminAllResources() {
        return $_field("adminAllResources");
    }

    /**
     * If `true`, the user is an instance administrator.
     */
    public ProjectPermissionsCgBuilder adminAllResources(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminAllResources", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_issue` on this resource
     */
    public ProjectPermissionsCgBuilder adminIssue() {
        return $_field("adminIssue");
    }

    /**
     * If `true`, the user can perform `admin_issue` on this resource
     */
    public ProjectPermissionsCgBuilder adminIssue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminIssue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_operations` on this resource
     */
    public ProjectPermissionsCgBuilder adminOperations() {
        return $_field("adminOperations");
    }

    /**
     * If `true`, the user can perform `admin_operations` on this resource
     */
    public ProjectPermissionsCgBuilder adminOperations(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminOperations", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_path_locks` on this resource
     */
    public ProjectPermissionsCgBuilder adminPathLocks() {
        return $_field("adminPathLocks");
    }

    /**
     * If `true`, the user can perform `admin_path_locks` on this resource
     */
    public ProjectPermissionsCgBuilder adminPathLocks(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminPathLocks", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_project` on this resource
     */
    public ProjectPermissionsCgBuilder adminProject() {
        return $_field("adminProject");
    }

    /**
     * If `true`, the user can perform `admin_project` on this resource
     */
    public ProjectPermissionsCgBuilder adminProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_remote_mirror` on this resource
     */
    public ProjectPermissionsCgBuilder adminRemoteMirror() {
        return $_field("adminRemoteMirror");
    }

    /**
     * If `true`, the user can perform `admin_remote_mirror` on this resource
     */
    public ProjectPermissionsCgBuilder adminRemoteMirror(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminRemoteMirror", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_wiki` on this resource
     */
    public ProjectPermissionsCgBuilder adminWiki() {
        return $_field("adminWiki");
    }

    /**
     * If `true`, the user can perform `admin_wiki` on this resource
     */
    public ProjectPermissionsCgBuilder adminWiki(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminWiki", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_work_item_lifecycle` on this resource
     */
    public ProjectPermissionsCgBuilder adminWorkItemLifecycle() {
        return $_field("adminWorkItemLifecycle");
    }

    /**
     * If `true`, the user can perform `admin_work_item_lifecycle` on this resource
     */
    public ProjectPermissionsCgBuilder adminWorkItemLifecycle(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminWorkItemLifecycle", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `archive_project` on this resource
     */
    public ProjectPermissionsCgBuilder archiveProject() {
        return $_field("archiveProject");
    }

    /**
     * If `true`, the user can perform `archive_project` on this resource
     */
    public ProjectPermissionsCgBuilder archiveProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("archiveProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can leave this project.
     */
    public ProjectPermissionsCgBuilder canLeave() {
        return $_field("canLeave");
    }

    /**
     * If `true`, the user can leave this project.
     */
    public ProjectPermissionsCgBuilder canLeave(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canLeave", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `change_namespace` on this resource
     */
    public ProjectPermissionsCgBuilder changeNamespace() {
        return $_field("changeNamespace");
    }

    /**
     * If `true`, the user can perform `change_namespace` on this resource
     */
    public ProjectPermissionsCgBuilder changeNamespace(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("changeNamespace", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `change_visibility_level` on this resource
     */
    public ProjectPermissionsCgBuilder changeVisibilityLevel() {
        return $_field("changeVisibilityLevel");
    }

    /**
     * If `true`, the user can perform `change_visibility_level` on this resource
     */
    public ProjectPermissionsCgBuilder changeVisibilityLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("changeVisibilityLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can enable an AI catalog item in this project by creating an item consumer. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder createAiCatalogItemConsumer() {
        return $_field("createAiCatalogItemConsumer");
    }

    /**
     * If `true`, the user can enable an AI catalog item in this project by creating an item consumer. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder createAiCatalogItemConsumer(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createAiCatalogItemConsumer", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_deployment` on this resource
     */
    public ProjectPermissionsCgBuilder createDeployment() {
        return $_field("createDeployment");
    }

    /**
     * If `true`, the user can perform `create_deployment` on this resource
     */
    public ProjectPermissionsCgBuilder createDeployment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createDeployment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_design` on this resource
     */
    public ProjectPermissionsCgBuilder createDesign() {
        return $_field("createDesign");
    }

    /**
     * If `true`, the user can perform `create_design` on this resource
     */
    public ProjectPermissionsCgBuilder createDesign(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createDesign", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_issue` on this resource
     */
    public ProjectPermissionsCgBuilder createIssue() {
        return $_field("createIssue");
    }

    /**
     * If `true`, the user can perform `create_issue` on this resource
     */
    public ProjectPermissionsCgBuilder createIssue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createIssue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_label` on this resource
     */
    public ProjectPermissionsCgBuilder createLabel() {
        return $_field("createLabel");
    }

    /**
     * If `true`, the user can perform `create_label` on this resource
     */
    public ProjectPermissionsCgBuilder createLabel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createLabel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_merge_request_from` on this resource
     */
    public ProjectPermissionsCgBuilder createMergeRequestFrom() {
        return $_field("createMergeRequestFrom");
    }

    /**
     * If `true`, the user can perform `create_merge_request_from` on this resource
     */
    public ProjectPermissionsCgBuilder createMergeRequestFrom(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createMergeRequestFrom", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_merge_request_in` on this resource
     */
    public ProjectPermissionsCgBuilder createMergeRequestIn() {
        return $_field("createMergeRequestIn");
    }

    /**
     * If `true`, the user can perform `create_merge_request_in` on this resource
     */
    public ProjectPermissionsCgBuilder createMergeRequestIn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createMergeRequestIn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_pages` on this resource
     */
    public ProjectPermissionsCgBuilder createPages() {
        return $_field("createPages");
    }

    /**
     * If `true`, the user can perform `create_pages` on this resource
     */
    public ProjectPermissionsCgBuilder createPages(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createPages", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_path_lock` on this resource
     */
    public ProjectPermissionsCgBuilder createPathLock() {
        return $_field("createPathLock");
    }

    /**
     * If `true`, the user can perform `create_path_lock` on this resource
     */
    public ProjectPermissionsCgBuilder createPathLock(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createPathLock", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_pipeline` on this resource
     */
    public ProjectPermissionsCgBuilder createPipeline() {
        return $_field("createPipeline");
    }

    /**
     * If `true`, the user can perform `create_pipeline` on this resource
     */
    public ProjectPermissionsCgBuilder createPipeline(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createPipeline", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_pipeline_schedule` on this resource
     */
    public ProjectPermissionsCgBuilder createPipelineSchedule() {
        return $_field("createPipelineSchedule");
    }

    /**
     * If `true`, the user can perform `create_pipeline_schedule` on this resource
     */
    public ProjectPermissionsCgBuilder createPipelineSchedule(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createPipelineSchedule", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_snippet` on this resource
     */
    public ProjectPermissionsCgBuilder createSnippet() {
        return $_field("createSnippet");
    }

    /**
     * If `true`, the user can perform `create_snippet` on this resource
     */
    public ProjectPermissionsCgBuilder createSnippet(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createSnippet", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_wiki` on this resource
     */
    public ProjectPermissionsCgBuilder createWiki() {
        return $_field("createWiki");
    }

    /**
     * If `true`, the user can perform `create_wiki` on this resource
     */
    public ProjectPermissionsCgBuilder createWiki(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createWiki", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_work_item` on this resource
     */
    public ProjectPermissionsCgBuilder createWorkItem() {
        return $_field("createWorkItem");
    }

    /**
     * If `true`, the user can perform `create_work_item` on this resource
     */
    public ProjectPermissionsCgBuilder createWorkItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createWorkItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `destroy_design` on this resource
     */
    public ProjectPermissionsCgBuilder destroyDesign() {
        return $_field("destroyDesign");
    }

    /**
     * If `true`, the user can perform `destroy_design` on this resource
     */
    public ProjectPermissionsCgBuilder destroyDesign(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyDesign", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `destroy_pages` on this resource
     */
    public ProjectPermissionsCgBuilder destroyPages() {
        return $_field("destroyPages");
    }

    /**
     * If `true`, the user can perform `destroy_pages` on this resource
     */
    public ProjectPermissionsCgBuilder destroyPages(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyPages", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `destroy_wiki` on this resource
     */
    public ProjectPermissionsCgBuilder destroyWiki() {
        return $_field("destroyWiki");
    }

    /**
     * If `true`, the user can perform `destroy_wiki` on this resource
     */
    public ProjectPermissionsCgBuilder destroyWiki(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyWiki", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `download_code` on this resource
     */
    public ProjectPermissionsCgBuilder downloadCode() {
        return $_field("downloadCode");
    }

    /**
     * If `true`, the user can perform `download_code` on this resource
     */
    public ProjectPermissionsCgBuilder downloadCode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downloadCode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `download_wiki_code` on this resource
     */
    public ProjectPermissionsCgBuilder downloadWikiCode() {
        return $_field("downloadWikiCode");
    }

    /**
     * If `true`, the user can perform `download_wiki_code` on this resource
     */
    public ProjectPermissionsCgBuilder downloadWikiCode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downloadWikiCode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `fork_project` on this resource
     */
    public ProjectPermissionsCgBuilder forkProject() {
        return $_field("forkProject");
    }

    /**
     * If `true`, the user can perform `fork_project` on this resource
     */
    public ProjectPermissionsCgBuilder forkProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forkProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `generate_description` on this resource
     */
    public ProjectPermissionsCgBuilder generateDescription() {
        return $_field("generateDescription");
    }

    /**
     * If `true`, the user can perform `generate_description` on this resource
     */
    public ProjectPermissionsCgBuilder generateDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("generateDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `import_issues` on this resource
     */
    public ProjectPermissionsCgBuilder importIssues() {
        return $_field("importIssues");
    }

    /**
     * If `true`, the user can perform `import_issues` on this resource
     */
    public ProjectPermissionsCgBuilder importIssues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("importIssues", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `manage_ai_flow_triggers` on this resource Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder manageAiFlowTriggers() {
        return $_field("manageAiFlowTriggers");
    }

    /**
     * If `true`, the user can perform `manage_ai_flow_triggers` on this resource Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder manageAiFlowTriggers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("manageAiFlowTriggers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `move_design` on this resource
     */
    public ProjectPermissionsCgBuilder moveDesign() {
        return $_field("moveDesign");
    }

    /**
     * If `true`, the user can perform `move_design` on this resource
     */
    public ProjectPermissionsCgBuilder moveDesign(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("moveDesign", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `push_code` on this resource
     */
    public ProjectPermissionsCgBuilder pushCode() {
        return $_field("pushCode");
    }

    /**
     * If `true`, the user can perform `push_code` on this resource
     */
    public ProjectPermissionsCgBuilder pushCode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pushCode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `push_to_delete_protected_branch` on this resource
     */
    public ProjectPermissionsCgBuilder pushToDeleteProtectedBranch() {
        return $_field("pushToDeleteProtectedBranch");
    }

    /**
     * If `true`, the user can perform `push_to_delete_protected_branch` on this resource
     */
    public ProjectPermissionsCgBuilder pushToDeleteProtectedBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pushToDeleteProtectedBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_ai_catalog_item` on this resource Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readAiCatalogItem() {
        return $_field("readAiCatalogItem");
    }

    /**
     * If `true`, the user can perform `read_ai_catalog_item` on this resource Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readAiCatalogItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readAiCatalogItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_ai_catalog_item_consumer` on this resource Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readAiCatalogItemConsumer() {
        return $_field("readAiCatalogItemConsumer");
    }

    /**
     * If `true`, the user can perform `read_ai_catalog_item_consumer` on this resource Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readAiCatalogItemConsumer(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readAiCatalogItemConsumer", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_commit_status` on this resource
     */
    public ProjectPermissionsCgBuilder readCommitStatus() {
        return $_field("readCommitStatus");
    }

    /**
     * If `true`, the user can perform `read_commit_status` on this resource
     */
    public ProjectPermissionsCgBuilder readCommitStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readCommitStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_crm_contact` on this resource
     */
    public ProjectPermissionsCgBuilder readCrmContact() {
        return $_field("readCrmContact");
    }

    /**
     * If `true`, the user can perform `read_crm_contact` on this resource
     */
    public ProjectPermissionsCgBuilder readCrmContact(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readCrmContact", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_crm_organization` on this resource
     */
    public ProjectPermissionsCgBuilder readCrmOrganization() {
        return $_field("readCrmOrganization");
    }

    /**
     * If `true`, the user can perform `read_crm_organization` on this resource
     */
    public ProjectPermissionsCgBuilder readCrmOrganization(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readCrmOrganization", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_cycle_analytics` on this resource
     */
    public ProjectPermissionsCgBuilder readCycleAnalytics() {
        return $_field("readCycleAnalytics");
    }

    /**
     * If `true`, the user can perform `read_cycle_analytics` on this resource
     */
    public ProjectPermissionsCgBuilder readCycleAnalytics(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readCycleAnalytics", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_design` on this resource
     */
    public ProjectPermissionsCgBuilder readDesign() {
        return $_field("readDesign");
    }

    /**
     * If `true`, the user can perform `read_design` on this resource
     */
    public ProjectPermissionsCgBuilder readDesign(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readDesign", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_dora4_analytics` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readDora4Analytics() {
        return $_field("readDora4Analytics");
    }

    /**
     * If `true`, the user can perform `read_dora4_analytics` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readDora4Analytics(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readDora4Analytics", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_environment` on this resource
     */
    public ProjectPermissionsCgBuilder readEnvironment() {
        return $_field("readEnvironment");
    }

    /**
     * If `true`, the user can perform `read_environment` on this resource
     */
    public ProjectPermissionsCgBuilder readEnvironment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readEnvironment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_merge_request` on this resource
     */
    public ProjectPermissionsCgBuilder readMergeRequest() {
        return $_field("readMergeRequest");
    }

    /**
     * If `true`, the user can perform `read_merge_request` on this resource
     */
    public ProjectPermissionsCgBuilder readMergeRequest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readMergeRequest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_pages_content` on this resource
     */
    public ProjectPermissionsCgBuilder readPagesContent() {
        return $_field("readPagesContent");
    }

    /**
     * If `true`, the user can perform `read_pages_content` on this resource
     */
    public ProjectPermissionsCgBuilder readPagesContent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readPagesContent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_path_locks` on this resource
     */
    public ProjectPermissionsCgBuilder readPathLocks() {
        return $_field("readPathLocks");
    }

    /**
     * If `true`, the user can perform `read_path_locks` on this resource
     */
    public ProjectPermissionsCgBuilder readPathLocks(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readPathLocks", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_pro_ai_analytics` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readProAiAnalytics() {
        return $_field("readProAiAnalytics");
    }

    /**
     * If `true`, the user can perform `read_pro_ai_analytics` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readProAiAnalytics(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readProAiAnalytics", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_project` on this resource
     */
    public ProjectPermissionsCgBuilder readProject() {
        return $_field("readProject");
    }

    /**
     * If `true`, the user can perform `read_project` on this resource
     */
    public ProjectPermissionsCgBuilder readProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_project_component_usages` on this resource Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readProjectComponentUsages() {
        return $_field("readProjectComponentUsages");
    }

    /**
     * If `true`, the user can perform `read_project_component_usages` on this resource Introduced in GitLab 19.0: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readProjectComponentUsages(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readProjectComponentUsages", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_project_member` on this resource
     */
    public ProjectPermissionsCgBuilder readProjectMember() {
        return $_field("readProjectMember");
    }

    /**
     * If `true`, the user can perform `read_project_member` on this resource
     */
    public ProjectPermissionsCgBuilder readProjectMember(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readProjectMember", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_runner_cloud_provisioning_info` on this resource Introduced in GitLab 18.8: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readRunnerCloudProvisioningInfo() {
        return $_field("readRunnerCloudProvisioningInfo");
    }

    /**
     * If `true`, the user can perform `read_runner_cloud_provisioning_info` on this resource Introduced in GitLab 18.8: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readRunnerCloudProvisioningInfo(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readRunnerCloudProvisioningInfo", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_security_resource` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readSecurityResource() {
        return $_field("readSecurityResource");
    }

    /**
     * If `true`, the user can perform `read_security_resource` on this resource Introduced in GitLab 19.5: Status: Experiment.
     */
    public ProjectPermissionsCgBuilder readSecurityResource(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readSecurityResource", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_wiki` on this resource
     */
    public ProjectPermissionsCgBuilder readWiki() {
        return $_field("readWiki");
    }

    /**
     * If `true`, the user can perform `read_wiki` on this resource
     */
    public ProjectPermissionsCgBuilder readWiki(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readWiki", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `remove_fork_project` on this resource
     */
    public ProjectPermissionsCgBuilder removeForkProject() {
        return $_field("removeForkProject");
    }

    /**
     * If `true`, the user can perform `remove_fork_project` on this resource
     */
    public ProjectPermissionsCgBuilder removeForkProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("removeForkProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `remove_pages` on this resource
     */
    public ProjectPermissionsCgBuilder removePages() {
        return $_field("removePages");
    }

    /**
     * If `true`, the user can perform `remove_pages` on this resource
     */
    public ProjectPermissionsCgBuilder removePages(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("removePages", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `remove_project` on this resource
     */
    public ProjectPermissionsCgBuilder removeProject() {
        return $_field("removeProject");
    }

    /**
     * If `true`, the user can perform `remove_project` on this resource
     */
    public ProjectPermissionsCgBuilder removeProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("removeProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `rename_project` on this resource
     */
    public ProjectPermissionsCgBuilder renameProject() {
        return $_field("renameProject");
    }

    /**
     * If `true`, the user can perform `rename_project` on this resource
     */
    public ProjectPermissionsCgBuilder renameProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("renameProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `request_access` on this resource
     */
    public ProjectPermissionsCgBuilder requestAccess() {
        return $_field("requestAccess");
    }

    /**
     * If `true`, the user can perform `request_access` on this resource
     */
    public ProjectPermissionsCgBuilder requestAccess(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestAccess", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_design` on this resource
     */
    public ProjectPermissionsCgBuilder updateDesign() {
        return $_field("updateDesign");
    }

    /**
     * If `true`, the user can perform `update_design` on this resource
     */
    public ProjectPermissionsCgBuilder updateDesign(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateDesign", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_pages` on this resource
     */
    public ProjectPermissionsCgBuilder updatePages() {
        return $_field("updatePages");
    }

    /**
     * If `true`, the user can perform `update_pages` on this resource
     */
    public ProjectPermissionsCgBuilder updatePages(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatePages", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_wiki` on this resource
     */
    public ProjectPermissionsCgBuilder updateWiki() {
        return $_field("updateWiki");
    }

    /**
     * If `true`, the user can perform `update_wiki` on this resource
     */
    public ProjectPermissionsCgBuilder updateWiki(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateWiki", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `upload_file` on this resource
     */
    public ProjectPermissionsCgBuilder uploadFile() {
        return $_field("uploadFile");
    }

    /**
     * If `true`, the user can perform `upload_file` on this resource
     */
    public ProjectPermissionsCgBuilder uploadFile(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uploadFile", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `view_edit_page` on this resource
     */
    public ProjectPermissionsCgBuilder viewEditPage() {
        return $_field("viewEditPage");
    }

    /**
     * If `true`, the user can perform `view_edit_page` on this resource
     */
    public ProjectPermissionsCgBuilder viewEditPage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("viewEditPage", new CgFieldBuilder.WithoutArgs(), options);
    }
}

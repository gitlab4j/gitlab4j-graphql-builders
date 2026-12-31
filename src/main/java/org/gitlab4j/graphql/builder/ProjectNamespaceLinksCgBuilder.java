package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ProjectNamespaceLinksCgBuilder extends CgTypeBuilder<ProjectNamespaceLinksCgBuilder> {

    public ProjectNamespaceLinksCgBuilder() {
        super("ProjectNamespaceLinks");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectNamespaceLinksCgBuilder $_addAllFields() {
        $_field("contributionGuidePath");
        $_field("emailsHelpPagePath");
        $_field("epicsList");
        $_field("groupIssues");
        $_field("issuesList");
        $_field("issuesSettings");
        $_field("labelsFetch");
        $_field("labelsManage");
        $_field("markdownHelpPath");
        $_field("newProject");
        $_field("newWorkItemEmailAddress");
        $_field("projectImportJiraPath");
        $_field("quickActionsHelpPath");
        $_field("register");
        $_field("releasesPath");
        $_field("reportAbuse");
        $_field("signIn");
        return this;
    }

    /**
     * Path for autocomplete award emojis. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder autocompleteAwardEmojisPath() {
        return $_field("autocompleteAwardEmojisPath");
    }

    /**
     * Path for autocomplete award emojis. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder autocompleteAwardEmojisPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autocompleteAwardEmojisPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Calendar path for work items. Introduced in GitLab 18.4: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder calendarPath() {
        return $_field("calendarPath");
    }

    /**
     * Calendar path for work items. Introduced in GitLab 18.4: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder calendarPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("calendarPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace contribution guide path.
     */
    public ProjectNamespaceLinksCgBuilder contributionGuidePath() {
        return $_field("contributionGuidePath");
    }

    /**
     * Namespace contribution guide path.
     */
    public ProjectNamespaceLinksCgBuilder contributionGuidePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contributionGuidePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Help page path for emails.
     */
    public ProjectNamespaceLinksCgBuilder emailsHelpPagePath() {
        return $_field("emailsHelpPagePath");
    }

    /**
     * Help page path for emails.
     */
    public ProjectNamespaceLinksCgBuilder emailsHelpPagePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emailsHelpPagePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace epics_list.
     */
    public ProjectNamespaceLinksCgBuilder epicsList() {
        return $_field("epicsList");
    }

    /**
     * Namespace epics_list.
     */
    public ProjectNamespaceLinksCgBuilder epicsList(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("epicsList", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the epics list for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder epicsListPath() {
        return $_field("epicsListPath");
    }

    /**
     * Path to the epics list for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder epicsListPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("epicsListPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CSV export endpoint for work items. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder exportCsvPath() {
        return $_field("exportCsvPath");
    }

    /**
     * CSV export endpoint for work items. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder exportCsvPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("exportCsvPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace group_issues.
     */
    public ProjectNamespaceLinksCgBuilder groupIssues() {
        return $_field("groupIssues");
    }

    /**
     * Namespace group_issues.
     */
    public ProjectNamespaceLinksCgBuilder groupIssues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupIssues", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the group. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder groupPath() {
        return $_field("groupPath");
    }

    /**
     * Full path of the group. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder groupPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace issues_list.
     */
    public ProjectNamespaceLinksCgBuilder issuesList() {
        return $_field("issuesList");
    }

    /**
     * Namespace issues_list.
     */
    public ProjectNamespaceLinksCgBuilder issuesList(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesList", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the issues list for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder issuesListPath() {
        return $_field("issuesListPath");
    }

    /**
     * Path to the issues list for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder issuesListPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesListPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace issues settings path.
     */
    public ProjectNamespaceLinksCgBuilder issuesSettings() {
        return $_field("issuesSettings");
    }

    /**
     * Namespace issues settings path.
     */
    public ProjectNamespaceLinksCgBuilder issuesSettings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesSettings", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace labels_fetch.
     */
    public ProjectNamespaceLinksCgBuilder labelsFetch() {
        return $_field("labelsFetch");
    }

    /**
     * Namespace labels_fetch.
     */
    public ProjectNamespaceLinksCgBuilder labelsFetch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("labelsFetch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace labels_manage.
     */
    public ProjectNamespaceLinksCgBuilder labelsManage() {
        return $_field("labelsManage");
    }

    /**
     * Namespace labels_manage.
     */
    public ProjectNamespaceLinksCgBuilder labelsManage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("labelsManage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Help page path for Markdown.
     */
    public ProjectNamespaceLinksCgBuilder markdownHelpPath() {
        return $_field("markdownHelpPath");
    }

    /**
     * Help page path for Markdown.
     */
    public ProjectNamespaceLinksCgBuilder markdownHelpPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("markdownHelpPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the namespace (project.namespace.full_path or group full_path). Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder namespaceFullPath() {
        return $_field("namespaceFullPath");
    }

    /**
     * Full path of the namespace (project.namespace.full_path or group full_path). Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder namespaceFullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceFullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace new_comment_template_paths.
     */
    public ProjectNamespaceLinksCgBuilder newCommentTemplate(Consumer<CommentTemplatePathCgBuilder> selection) {
        return $_field("newCommentTemplate", new CommentTemplatePathCgBuilder(), selection);
    }

    /**
     * Namespace new_comment_template_paths.
     */
    public ProjectNamespaceLinksCgBuilder newCommentTemplate(CommentTemplatePathCgBuilder selection) {
        return $_field("newCommentTemplate", selection);
    }

    /**
     * Namespace new_comment_template_paths.
     */
    public ProjectNamespaceLinksCgBuilder newCommentTemplate(Consumer<CommentTemplatePathCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newCommentTemplate", new CommentTemplatePathCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace new_comment_template_paths.
     */
    public ProjectNamespaceLinksCgBuilder newCommentTemplate(CommentTemplatePathCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newCommentTemplate", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to create a new issue. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder newIssuePath() {
        return $_field("newIssuePath");
    }

    /**
     * Path to create a new issue. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder newIssuePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newIssuePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace new_project.
     */
    public ProjectNamespaceLinksCgBuilder newProject() {
        return $_field("newProject");
    }

    /**
     * Namespace new_project.
     */
    public ProjectNamespaceLinksCgBuilder newProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * New trial path for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder newTrialPath() {
        return $_field("newTrialPath");
    }

    /**
     * New trial path for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder newTrialPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newTrialPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email address that can be used to create a new work item in this project. Returns null if incoming email is not configured. More details on how to configure incoming email is in this [documentation](https://docs.gitlab.com/administration/incoming_email/#set-it-up).
     */
    public ProjectNamespaceLinksCgBuilder newWorkItemEmailAddress() {
        return $_field("newWorkItemEmailAddress");
    }

    /**
     * Email address that can be used to create a new work item in this project. Returns null if incoming email is not configured. More details on how to configure incoming email is in this [documentation](https://docs.gitlab.com/administration/incoming_email/#set-it-up).
     */
    public ProjectNamespaceLinksCgBuilder newWorkItemEmailAddress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newWorkItemEmailAddress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * JIRA import path.
     */
    public ProjectNamespaceLinksCgBuilder projectImportJiraPath() {
        return $_field("projectImportJiraPath");
    }

    /**
     * JIRA import path.
     */
    public ProjectNamespaceLinksCgBuilder projectImportJiraPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectImportJiraPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Help page path for quick actions.
     */
    public ProjectNamespaceLinksCgBuilder quickActionsHelpPath() {
        return $_field("quickActionsHelpPath");
    }

    /**
     * Help page path for quick actions.
     */
    public ProjectNamespaceLinksCgBuilder quickActionsHelpPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("quickActionsHelpPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace register_path.
     */
    public ProjectNamespaceLinksCgBuilder register() {
        return $_field("register");
    }

    /**
     * Namespace register_path.
     */
    public ProjectNamespaceLinksCgBuilder register(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("register", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project releases path.
     */
    public ProjectNamespaceLinksCgBuilder releasesPath() {
        return $_field("releasesPath");
    }

    /**
     * Project releases path.
     */
    public ProjectNamespaceLinksCgBuilder releasesPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releasesPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace report_abuse.
     */
    public ProjectNamespaceLinksCgBuilder reportAbuse() {
        return $_field("reportAbuse");
    }

    /**
     * Namespace report_abuse.
     */
    public ProjectNamespaceLinksCgBuilder reportAbuse(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportAbuse", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * RSS path for work items. Introduced in GitLab 18.4: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder rssPath() {
        return $_field("rssPath");
    }

    /**
     * RSS path for work items. Introduced in GitLab 18.4: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder rssPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rssPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace sign_in_path.
     */
    public ProjectNamespaceLinksCgBuilder signIn() {
        return $_field("signIn");
    }

    /**
     * Namespace sign_in_path.
     */
    public ProjectNamespaceLinksCgBuilder signIn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("signIn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User email for export CSV. Returns `null` for user namespaces. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder userExportEmail() {
        return $_field("userExportEmail");
    }

    /**
     * User email for export CSV. Returns `null` for user namespaces. Introduced in GitLab 18.3: Status: Experiment.
     */
    public ProjectNamespaceLinksCgBuilder userExportEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userExportEmail", new CgFieldBuilder.WithoutArgs(), options);
    }
}

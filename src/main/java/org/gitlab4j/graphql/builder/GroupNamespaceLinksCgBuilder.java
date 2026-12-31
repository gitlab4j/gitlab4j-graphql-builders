package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class GroupNamespaceLinksCgBuilder extends CgTypeBuilder<GroupNamespaceLinksCgBuilder> {

    public GroupNamespaceLinksCgBuilder() {
        super("GroupNamespaceLinks");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupNamespaceLinksCgBuilder $_addAllFields() {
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
        $_field("quickActionsHelpPath");
        $_field("register");
        $_field("reportAbuse");
        $_field("signIn");
        return this;
    }

    /**
     * Path for autocomplete award emojis. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder autocompleteAwardEmojisPath() {
        return $_field("autocompleteAwardEmojisPath");
    }

    /**
     * Path for autocomplete award emojis. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder autocompleteAwardEmojisPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autocompleteAwardEmojisPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Calendar path for work items. Introduced in GitLab 18.4: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder calendarPath() {
        return $_field("calendarPath");
    }

    /**
     * Calendar path for work items. Introduced in GitLab 18.4: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder calendarPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("calendarPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace contribution guide path.
     */
    public GroupNamespaceLinksCgBuilder contributionGuidePath() {
        return $_field("contributionGuidePath");
    }

    /**
     * Namespace contribution guide path.
     */
    public GroupNamespaceLinksCgBuilder contributionGuidePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contributionGuidePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Help page path for emails.
     */
    public GroupNamespaceLinksCgBuilder emailsHelpPagePath() {
        return $_field("emailsHelpPagePath");
    }

    /**
     * Help page path for emails.
     */
    public GroupNamespaceLinksCgBuilder emailsHelpPagePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emailsHelpPagePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace epics_list.
     */
    public GroupNamespaceLinksCgBuilder epicsList() {
        return $_field("epicsList");
    }

    /**
     * Namespace epics_list.
     */
    public GroupNamespaceLinksCgBuilder epicsList(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("epicsList", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the epics list for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder epicsListPath() {
        return $_field("epicsListPath");
    }

    /**
     * Path to the epics list for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder epicsListPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("epicsListPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace group_issues.
     */
    public GroupNamespaceLinksCgBuilder groupIssues() {
        return $_field("groupIssues");
    }

    /**
     * Namespace group_issues.
     */
    public GroupNamespaceLinksCgBuilder groupIssues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupIssues", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the group. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder groupPath() {
        return $_field("groupPath");
    }

    /**
     * Full path of the group. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder groupPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace issues_list.
     */
    public GroupNamespaceLinksCgBuilder issuesList() {
        return $_field("issuesList");
    }

    /**
     * Namespace issues_list.
     */
    public GroupNamespaceLinksCgBuilder issuesList(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesList", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the issues list for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder issuesListPath() {
        return $_field("issuesListPath");
    }

    /**
     * Path to the issues list for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder issuesListPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesListPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace issues settings path.
     */
    public GroupNamespaceLinksCgBuilder issuesSettings() {
        return $_field("issuesSettings");
    }

    /**
     * Namespace issues settings path.
     */
    public GroupNamespaceLinksCgBuilder issuesSettings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesSettings", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace labels_fetch.
     */
    public GroupNamespaceLinksCgBuilder labelsFetch() {
        return $_field("labelsFetch");
    }

    /**
     * Namespace labels_fetch.
     */
    public GroupNamespaceLinksCgBuilder labelsFetch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("labelsFetch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace labels_manage.
     */
    public GroupNamespaceLinksCgBuilder labelsManage() {
        return $_field("labelsManage");
    }

    /**
     * Namespace labels_manage.
     */
    public GroupNamespaceLinksCgBuilder labelsManage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("labelsManage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Help page path for Markdown.
     */
    public GroupNamespaceLinksCgBuilder markdownHelpPath() {
        return $_field("markdownHelpPath");
    }

    /**
     * Help page path for Markdown.
     */
    public GroupNamespaceLinksCgBuilder markdownHelpPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("markdownHelpPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the namespace (project.namespace.full_path or group full_path). Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder namespaceFullPath() {
        return $_field("namespaceFullPath");
    }

    /**
     * Full path of the namespace (project.namespace.full_path or group full_path). Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder namespaceFullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceFullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace new_comment_template_paths.
     */
    public GroupNamespaceLinksCgBuilder newCommentTemplate(Consumer<CommentTemplatePathCgBuilder> selection) {
        return $_field("newCommentTemplate", new CommentTemplatePathCgBuilder(), selection);
    }

    /**
     * Namespace new_comment_template_paths.
     */
    public GroupNamespaceLinksCgBuilder newCommentTemplate(CommentTemplatePathCgBuilder selection) {
        return $_field("newCommentTemplate", selection);
    }

    /**
     * Namespace new_comment_template_paths.
     */
    public GroupNamespaceLinksCgBuilder newCommentTemplate(Consumer<CommentTemplatePathCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newCommentTemplate", new CommentTemplatePathCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace new_comment_template_paths.
     */
    public GroupNamespaceLinksCgBuilder newCommentTemplate(CommentTemplatePathCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newCommentTemplate", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to create a new issue. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder newIssuePath() {
        return $_field("newIssuePath");
    }

    /**
     * Path to create a new issue. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder newIssuePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newIssuePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace new_project.
     */
    public GroupNamespaceLinksCgBuilder newProject() {
        return $_field("newProject");
    }

    /**
     * Namespace new_project.
     */
    public GroupNamespaceLinksCgBuilder newProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * New trial path for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder newTrialPath() {
        return $_field("newTrialPath");
    }

    /**
     * New trial path for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder newTrialPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newTrialPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Help page path for quick actions.
     */
    public GroupNamespaceLinksCgBuilder quickActionsHelpPath() {
        return $_field("quickActionsHelpPath");
    }

    /**
     * Help page path for quick actions.
     */
    public GroupNamespaceLinksCgBuilder quickActionsHelpPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("quickActionsHelpPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace register_path.
     */
    public GroupNamespaceLinksCgBuilder register() {
        return $_field("register");
    }

    /**
     * Namespace register_path.
     */
    public GroupNamespaceLinksCgBuilder register(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("register", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace report_abuse.
     */
    public GroupNamespaceLinksCgBuilder reportAbuse() {
        return $_field("reportAbuse");
    }

    /**
     * Namespace report_abuse.
     */
    public GroupNamespaceLinksCgBuilder reportAbuse(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportAbuse", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * RSS path for work items. Introduced in GitLab 18.4: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder rssPath() {
        return $_field("rssPath");
    }

    /**
     * RSS path for work items. Introduced in GitLab 18.4: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder rssPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rssPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace sign_in_path.
     */
    public GroupNamespaceLinksCgBuilder signIn() {
        return $_field("signIn");
    }

    /**
     * Namespace sign_in_path.
     */
    public GroupNamespaceLinksCgBuilder signIn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("signIn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User email for export CSV. Returns `null` for user namespaces. Introduced in GitLab 18.3: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder userExportEmail() {
        return $_field("userExportEmail");
    }

    /**
     * User email for export CSV. Returns `null` for user namespaces. Introduced in GitLab 18.3: Status: Experiment.
     */
    public GroupNamespaceLinksCgBuilder userExportEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userExportEmail", new CgFieldBuilder.WithoutArgs(), options);
    }
}

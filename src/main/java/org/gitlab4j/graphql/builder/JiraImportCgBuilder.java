package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class JiraImportCgBuilder extends CgTypeBuilder<JiraImportCgBuilder> {

    public JiraImportCgBuilder() {
        super("JiraImport");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public JiraImportCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("failedToImportCount");
        $_field("importedIssuesCount");
        $_field("jiraProjectKey");
        $_field("scheduledAt");
        $_field("totalIssueCount");
        return this;
    }

    /**
     * Timestamp of when the Jira import was created.
     */
    public JiraImportCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the Jira import was created.
     */
    public JiraImportCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of issues that failed to import.
     */
    public JiraImportCgBuilder failedToImportCount() {
        return $_field("failedToImportCount");
    }

    /**
     * Count of issues that failed to import.
     */
    public JiraImportCgBuilder failedToImportCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("failedToImportCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of issues that were successfully imported.
     */
    public JiraImportCgBuilder importedIssuesCount() {
        return $_field("importedIssuesCount");
    }

    /**
     * Count of issues that were successfully imported.
     */
    public JiraImportCgBuilder importedIssuesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("importedIssuesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project key for the imported Jira project.
     */
    public JiraImportCgBuilder jiraProjectKey() {
        return $_field("jiraProjectKey");
    }

    /**
     * Project key for the imported Jira project.
     */
    public JiraImportCgBuilder jiraProjectKey(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jiraProjectKey", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the Jira import was scheduled.
     */
    public JiraImportCgBuilder scheduledAt() {
        return $_field("scheduledAt");
    }

    /**
     * Timestamp of when the Jira import was scheduled.
     */
    public JiraImportCgBuilder scheduledAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scheduledAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that started the Jira import.
     */
    public JiraImportCgBuilder scheduledBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("scheduledBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that started the Jira import.
     */
    public JiraImportCgBuilder scheduledBy(UserCoreCgBuilder selection) {
        return $_field("scheduledBy", selection);
    }

    /**
     * User that started the Jira import.
     */
    public JiraImportCgBuilder scheduledBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scheduledBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that started the Jira import.
     */
    public JiraImportCgBuilder scheduledBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scheduledBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of issues that were attempted to import.
     */
    public JiraImportCgBuilder totalIssueCount() {
        return $_field("totalIssueCount");
    }

    /**
     * Total count of issues that were attempted to import.
     */
    public JiraImportCgBuilder totalIssueCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalIssueCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}

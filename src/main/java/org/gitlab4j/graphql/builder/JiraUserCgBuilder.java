package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class JiraUserCgBuilder extends CgTypeBuilder<JiraUserCgBuilder> {

    public JiraUserCgBuilder() {
        super("JiraUser");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public JiraUserCgBuilder $_addAllFields() {
        $_field("gitlabId");
        $_field("gitlabName");
        $_field("gitlabUsername");
        $_field("jiraAccountId");
        $_field("jiraDisplayName");
        $_field("jiraEmail");
        return this;
    }

    /**
     * ID of the matched GitLab user.
     */
    public JiraUserCgBuilder gitlabId() {
        return $_field("gitlabId");
    }

    /**
     * ID of the matched GitLab user.
     */
    public JiraUserCgBuilder gitlabId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the matched GitLab user.
     */
    public JiraUserCgBuilder gitlabName() {
        return $_field("gitlabName");
    }

    /**
     * Name of the matched GitLab user.
     */
    public JiraUserCgBuilder gitlabName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username of the matched GitLab user.
     */
    public JiraUserCgBuilder gitlabUsername() {
        return $_field("gitlabUsername");
    }

    /**
     * Username of the matched GitLab user.
     */
    public JiraUserCgBuilder gitlabUsername(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabUsername", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Account ID of the Jira user.
     */
    public JiraUserCgBuilder jiraAccountId() {
        return $_field("jiraAccountId");
    }

    /**
     * Account ID of the Jira user.
     */
    public JiraUserCgBuilder jiraAccountId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jiraAccountId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name of the Jira user.
     */
    public JiraUserCgBuilder jiraDisplayName() {
        return $_field("jiraDisplayName");
    }

    /**
     * Display name of the Jira user.
     */
    public JiraUserCgBuilder jiraDisplayName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jiraDisplayName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email of the Jira user, returned only for users with public emails.
     */
    public JiraUserCgBuilder jiraEmail() {
        return $_field("jiraEmail");
    }

    /**
     * Email of the Jira user, returned only for users with public emails.
     */
    public JiraUserCgBuilder jiraEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jiraEmail", new CgFieldBuilder.WithoutArgs(), options);
    }
}

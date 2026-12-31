package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class JiraUsersMappingInputTypeCgBuilder extends CgInputBuilder<JiraUsersMappingInputTypeCgBuilder> {

    public JiraUsersMappingInputTypeCgBuilder() {
        super("JiraUsersMappingInputType");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public JiraUsersMappingInputTypeCgBuilder $_addAllFields() {
        $_field("gitlabId");
        $_field("jiraAccountId");
        return this;
    }

    /**
     * ID of the GitLab user.
     */
    public JiraUsersMappingInputTypeCgBuilder gitlabId() {
        return $_field("gitlabId");
    }

    /**
     * ID of the GitLab user.
     */
    public JiraUsersMappingInputTypeCgBuilder gitlabId(Consumer<CgInputFieldBuilder> options) {
        return $_field("gitlabId", options);
    }

    /**
     * Jira account ID of the user.
     */
    public JiraUsersMappingInputTypeCgBuilder jiraAccountId() {
        return $_field("jiraAccountId");
    }

    /**
     * Jira account ID of the user.
     */
    public JiraUsersMappingInputTypeCgBuilder jiraAccountId(Consumer<CgInputFieldBuilder> options) {
        return $_field("jiraAccountId", options);
    }
}

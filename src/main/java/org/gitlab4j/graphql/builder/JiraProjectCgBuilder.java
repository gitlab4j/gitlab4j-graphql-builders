package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class JiraProjectCgBuilder extends CgTypeBuilder<JiraProjectCgBuilder> {

    public JiraProjectCgBuilder() {
        super("JiraProject");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public JiraProjectCgBuilder $_addAllFields() {
        $_field("key");
        $_field("name");
        $_field("projectId");
        return this;
    }

    /**
     * Key of the Jira project.
     */
    public JiraProjectCgBuilder key() {
        return $_field("key");
    }

    /**
     * Key of the Jira project.
     */
    public JiraProjectCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the Jira project.
     */
    public JiraProjectCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the Jira project.
     */
    public JiraProjectCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Jira project.
     */
    public JiraProjectCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * ID of the Jira project.
     */
    public JiraProjectCgBuilder projectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectId", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemDescriptionTemplateContentInputCgBuilder extends CgInputBuilder<WorkItemDescriptionTemplateContentInputCgBuilder> {

    public WorkItemDescriptionTemplateContentInputCgBuilder() {
        super("WorkItemDescriptionTemplateContentInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemDescriptionTemplateContentInputCgBuilder $_addAllFields() {
        $_field("fromNamespace");
        $_field("name");
        $_field("projectId");
        return this;
    }

    /**
     * Full path of the group or project using the template.
     */
    public WorkItemDescriptionTemplateContentInputCgBuilder fromNamespace() {
        return $_field("fromNamespace");
    }

    /**
     * Full path of the group or project using the template.
     */
    public WorkItemDescriptionTemplateContentInputCgBuilder fromNamespace(Consumer<CgInputFieldBuilder> options) {
        return $_field("fromNamespace", options);
    }

    /**
     * Name of the description template.
     */
    public WorkItemDescriptionTemplateContentInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the description template.
     */
    public WorkItemDescriptionTemplateContentInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * ID of the project the template belongs to.
     */
    public WorkItemDescriptionTemplateContentInputCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * ID of the project the template belongs to.
     */
    public WorkItemDescriptionTemplateContentInputCgBuilder projectId(Consumer<CgInputFieldBuilder> options) {
        return $_field("projectId", options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemDescriptionTemplateCgBuilder extends CgTypeBuilder<WorkItemDescriptionTemplateCgBuilder> {

    public WorkItemDescriptionTemplateCgBuilder() {
        super("WorkItemDescriptionTemplate");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemDescriptionTemplateCgBuilder $_addAllFields() {
        $_field("category");
        $_field("content");
        $_field("name");
        $_field("projectId");
        return this;
    }

    /**
     * Category of description template.
     */
    public WorkItemDescriptionTemplateCgBuilder category() {
        return $_field("category");
    }

    /**
     * Category of description template.
     */
    public WorkItemDescriptionTemplateCgBuilder category(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("category", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content of Description Template.
     */
    public WorkItemDescriptionTemplateCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of Description Template.
     */
    public WorkItemDescriptionTemplateCgBuilder content(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("content", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of Description Template.
     */
    public WorkItemDescriptionTemplateCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of Description Template.
     */
    public WorkItemDescriptionTemplateCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the description template project.
     */
    public WorkItemDescriptionTemplateCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * ID of the description template project.
     */
    public WorkItemDescriptionTemplateCgBuilder projectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectId", new CgFieldBuilder.WithoutArgs(), options);
    }
}

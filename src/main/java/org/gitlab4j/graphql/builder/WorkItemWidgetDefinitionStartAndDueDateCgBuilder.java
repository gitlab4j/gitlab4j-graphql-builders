package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a start and due date widget definition
 */
public class WorkItemWidgetDefinitionStartAndDueDateCgBuilder extends CgTypeBuilder<WorkItemWidgetDefinitionStartAndDueDateCgBuilder> {

    public WorkItemWidgetDefinitionStartAndDueDateCgBuilder() {
        super("WorkItemWidgetDefinitionStartAndDueDate");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDefinitionStartAndDueDateCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Indicates whether the start and due date widget should roll up dates. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStartAndDueDateCgBuilder canRollUp() {
        return $_field("canRollUp");
    }

    /**
     * Indicates whether the start and due date widget should roll up dates. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemWidgetDefinitionStartAndDueDateCgBuilder canRollUp(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canRollUp", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionStartAndDueDateCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionStartAndDueDateCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}

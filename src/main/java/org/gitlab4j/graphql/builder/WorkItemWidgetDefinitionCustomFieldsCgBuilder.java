package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a custom fields widget definition
 */
public class WorkItemWidgetDefinitionCustomFieldsCgBuilder extends CgTypeBuilder<WorkItemWidgetDefinitionCustomFieldsCgBuilder> {

    public WorkItemWidgetDefinitionCustomFieldsCgBuilder() {
        super("WorkItemWidgetDefinitionCustomFields");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDefinitionCustomFieldsCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Custom field values associated to the work item. Introduced in GitLab 17.10: Status: Experiment.
     */
    public WorkItemWidgetDefinitionCustomFieldsCgBuilder customFieldValues(Consumer<WorkItemCustomFieldValueCgBuilder> selection) {
        return $_field("customFieldValues", new WorkItemCustomFieldValueCgBuilder(), selection);
    }

    /**
     * Custom field values associated to the work item. Introduced in GitLab 17.10: Status: Experiment.
     */
    public WorkItemWidgetDefinitionCustomFieldsCgBuilder customFieldValues(WorkItemCustomFieldValueCgBuilder selection) {
        return $_field("customFieldValues", selection);
    }

    /**
     * Custom field values associated to the work item. Introduced in GitLab 17.10: Status: Experiment.
     */
    public WorkItemWidgetDefinitionCustomFieldsCgBuilder customFieldValues(Consumer<WorkItemCustomFieldValueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customFieldValues", new WorkItemCustomFieldValueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom field values associated to the work item. Introduced in GitLab 17.10: Status: Experiment.
     */
    public WorkItemWidgetDefinitionCustomFieldsCgBuilder customFieldValues(WorkItemCustomFieldValueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customFieldValues", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionCustomFieldsCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionCustomFieldsCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}

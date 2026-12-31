package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemWidgetDefinitionCgBuilder extends CgTypeBuilder<WorkItemWidgetDefinitionCgBuilder> {

    public WorkItemWidgetDefinitionCgBuilder() {
        super("WorkItemWidgetDefinition");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDefinitionCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionAssignees(Consumer<WorkItemWidgetDefinitionAssigneesCgBuilder> selection) {
        return $_on(new WorkItemWidgetDefinitionAssigneesCgBuilder(), selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionAssignees(WorkItemWidgetDefinitionAssigneesCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionCustomFields(Consumer<WorkItemWidgetDefinitionCustomFieldsCgBuilder> selection) {
        return $_on(new WorkItemWidgetDefinitionCustomFieldsCgBuilder(), selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionCustomFields(WorkItemWidgetDefinitionCustomFieldsCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionGeneric(Consumer<WorkItemWidgetDefinitionGenericCgBuilder> selection) {
        return $_on(new WorkItemWidgetDefinitionGenericCgBuilder(), selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionGeneric(WorkItemWidgetDefinitionGenericCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionHierarchy(Consumer<WorkItemWidgetDefinitionHierarchyCgBuilder> selection) {
        return $_on(new WorkItemWidgetDefinitionHierarchyCgBuilder(), selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionHierarchy(WorkItemWidgetDefinitionHierarchyCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionLabels(Consumer<WorkItemWidgetDefinitionLabelsCgBuilder> selection) {
        return $_on(new WorkItemWidgetDefinitionLabelsCgBuilder(), selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionLabels(WorkItemWidgetDefinitionLabelsCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionProgress(Consumer<WorkItemWidgetDefinitionProgressCgBuilder> selection) {
        return $_on(new WorkItemWidgetDefinitionProgressCgBuilder(), selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionProgress(WorkItemWidgetDefinitionProgressCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionStartAndDueDate(Consumer<WorkItemWidgetDefinitionStartAndDueDateCgBuilder> selection) {
        return $_on(new WorkItemWidgetDefinitionStartAndDueDateCgBuilder(), selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionStartAndDueDate(WorkItemWidgetDefinitionStartAndDueDateCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionStatus(Consumer<WorkItemWidgetDefinitionStatusCgBuilder> selection) {
        return $_on(new WorkItemWidgetDefinitionStatusCgBuilder(), selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionStatus(WorkItemWidgetDefinitionStatusCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionWeight(Consumer<WorkItemWidgetDefinitionWeightCgBuilder> selection) {
        return $_on(new WorkItemWidgetDefinitionWeightCgBuilder(), selection);
    }

    public WorkItemWidgetDefinitionCgBuilder $_onWorkItemWidgetDefinitionWeight(WorkItemWidgetDefinitionWeightCgBuilder selection) {
        return $_on(selection);
    }
}

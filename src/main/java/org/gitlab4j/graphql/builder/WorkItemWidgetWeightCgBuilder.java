package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a weight widget
 */
public class WorkItemWidgetWeightCgBuilder extends CgTypeBuilder<WorkItemWidgetWeightCgBuilder> {

    public WorkItemWidgetWeightCgBuilder() {
        super("WorkItemWidgetWeight");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetWeightCgBuilder $_addAllFields() {
        $_field("type");
        $_field("weight");
        return this;
    }

    /**
     * Rolled up weight from closed descendant work items. Introduced in GitLab 17.3: Status: Experiment.
     */
    public WorkItemWidgetWeightCgBuilder rolledUpCompletedWeight() {
        return $_field("rolledUpCompletedWeight");
    }

    /**
     * Rolled up weight from closed descendant work items. Introduced in GitLab 17.3: Status: Experiment.
     */
    public WorkItemWidgetWeightCgBuilder rolledUpCompletedWeight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rolledUpCompletedWeight", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rolled up weight from descendant work items. Introduced in GitLab 17.2: Status: Experiment.
     */
    public WorkItemWidgetWeightCgBuilder rolledUpWeight() {
        return $_field("rolledUpWeight");
    }

    /**
     * Rolled up weight from descendant work items. Introduced in GitLab 17.2: Status: Experiment.
     */
    public WorkItemWidgetWeightCgBuilder rolledUpWeight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rolledUpWeight", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetWeightCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetWeightCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Weight of the work item.
     */
    public WorkItemWidgetWeightCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Weight of the work item.
     */
    public WorkItemWidgetWeightCgBuilder weight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("weight", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Weight widget definition. Deprecated in GitLab 18.11: All work item types with weight widget now support editing and rolled up weight.
     *
     * @deprecated All work item types with weight widget now support editing and rolled up weight. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public WorkItemWidgetWeightCgBuilder widgetDefinition(Consumer<WorkItemWidgetDefinitionWeightCgBuilder> selection) {
        return $_field("widgetDefinition", new WorkItemWidgetDefinitionWeightCgBuilder(), selection);
    }

    /**
     * Weight widget definition. Deprecated in GitLab 18.11: All work item types with weight widget now support editing and rolled up weight.
     *
     * @deprecated All work item types with weight widget now support editing and rolled up weight. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public WorkItemWidgetWeightCgBuilder widgetDefinition(WorkItemWidgetDefinitionWeightCgBuilder selection) {
        return $_field("widgetDefinition", selection);
    }

    /**
     * Weight widget definition. Deprecated in GitLab 18.11: All work item types with weight widget now support editing and rolled up weight.
     *
     * @deprecated All work item types with weight widget now support editing and rolled up weight. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public WorkItemWidgetWeightCgBuilder widgetDefinition(Consumer<WorkItemWidgetDefinitionWeightCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("widgetDefinition", new WorkItemWidgetDefinitionWeightCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Weight widget definition. Deprecated in GitLab 18.11: All work item types with weight widget now support editing and rolled up weight.
     *
     * @deprecated All work item types with weight widget now support editing and rolled up weight. Deprecated in GitLab 18.11.
     */
    @Deprecated
    public WorkItemWidgetWeightCgBuilder widgetDefinition(WorkItemWidgetDefinitionWeightCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("widgetDefinition", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}

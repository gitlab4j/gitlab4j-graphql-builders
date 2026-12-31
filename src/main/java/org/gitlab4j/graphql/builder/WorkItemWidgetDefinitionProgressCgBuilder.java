package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a progress widget definition
 */
public class WorkItemWidgetDefinitionProgressCgBuilder extends CgTypeBuilder<WorkItemWidgetDefinitionProgressCgBuilder> {

    public WorkItemWidgetDefinitionProgressCgBuilder() {
        super("WorkItemWidgetDefinitionProgress");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDefinitionProgressCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Indicates whether to show the progress popover. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemWidgetDefinitionProgressCgBuilder showPopover() {
        return $_field("showPopover");
    }

    /**
     * Indicates whether to show the progress popover. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemWidgetDefinitionProgressCgBuilder showPopover(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("showPopover", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionProgressCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionProgressCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}

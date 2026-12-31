package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a milestone widget
 */
public class WorkItemWidgetMilestoneCgBuilder extends CgTypeBuilder<WorkItemWidgetMilestoneCgBuilder> {

    public WorkItemWidgetMilestoneCgBuilder() {
        super("WorkItemWidgetMilestone");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetMilestoneCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Milestone of the work item.
     */
    public WorkItemWidgetMilestoneCgBuilder milestone(Consumer<MilestoneCgBuilder> selection) {
        return $_field("milestone", new MilestoneCgBuilder(), selection);
    }

    /**
     * Milestone of the work item.
     */
    public WorkItemWidgetMilestoneCgBuilder milestone(MilestoneCgBuilder selection) {
        return $_field("milestone", selection);
    }

    /**
     * Milestone of the work item.
     */
    public WorkItemWidgetMilestoneCgBuilder milestone(Consumer<MilestoneCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", new MilestoneCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone of the work item.
     */
    public WorkItemWidgetMilestoneCgBuilder milestone(MilestoneCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetMilestoneCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetMilestoneCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}

package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an iteration widget
 */
public class WorkItemWidgetIterationCgBuilder extends CgTypeBuilder<WorkItemWidgetIterationCgBuilder> {

    public WorkItemWidgetIterationCgBuilder() {
        super("WorkItemWidgetIteration");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetIterationCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Iteration of the work item.
     */
    public WorkItemWidgetIterationCgBuilder iteration(Consumer<IterationCgBuilder> selection) {
        return $_field("iteration", new IterationCgBuilder(), selection);
    }

    /**
     * Iteration of the work item.
     */
    public WorkItemWidgetIterationCgBuilder iteration(IterationCgBuilder selection) {
        return $_field("iteration", selection);
    }

    /**
     * Iteration of the work item.
     */
    public WorkItemWidgetIterationCgBuilder iteration(Consumer<IterationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iteration", new IterationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Iteration of the work item.
     */
    public WorkItemWidgetIterationCgBuilder iteration(IterationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iteration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetIterationCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetIterationCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
